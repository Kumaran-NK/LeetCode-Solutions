class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        List<List<Integer>> graph = new ArrayList<>();

        for(int i = 0; i < s.length(); i++){
            graph.add(new ArrayList<>());
        }

        for(List<Integer> pair : pairs){
            int u = pair.get(0);
            int v = pair.get(1);

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[s.length()];

        StringBuilder result = new StringBuilder(s);

        for(int i = 0; i < s.length(); i++){

            if(!visited[i]){

                List<Integer> component = new ArrayList<>();

                
                dfs(i, graph, visited, component);
                List<Character> chars = new ArrayList<>();

                for(int index : component){
                    chars.add(s.charAt(index));
                }

        
                Collections.sort(component);
                Collections.sort(chars);

                for(int j = 0; j < component.size(); j++){
                    result.setCharAt(component.get(j), chars.get(j));
                }
            }
        }

        return result.toString();
    }

    public void dfs(int node, List<List<Integer>> graph,
                    boolean[] visited, List<Integer> component){

        visited[node] = true;
        component.add(node);

        for(int neighbor : graph.get(node)){
            if(!visited[neighbor]){
                dfs(neighbor, graph, visited, component);
            }
        }
    }
}