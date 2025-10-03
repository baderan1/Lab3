import java.util.ArrayList;
import java.util.List;

import model.Project;


public class ProjectsManager {

    private int nextProjectId = 1;
    private final List<Project> projects = new ArrayList<>();


    public ProjectsManager() {
        this.nextProjectId = nextProjectId;
    }


    public void setProjects(List<Project> incomingProjects) {

        projects.clear();
        projects.addAll(incomingProjects);
        nextProjectId = getHighestId() + 1;
    }

    /**
     * finds the highest id in a list of projects
     * @return highest id.
     */

    private int getHighestId() {

        int highest = 0;
        for (Project p : projects) {
            if (p.getId() > highest) {
                highest = p.getId();
            }
        }
        return highest;
    }


    /**
     *
     * @param title the title to compare.
     * @return true if the title is unique.
     */



    public boolean isTitleUnique(String title) {

        for (Project p : projects) {

            if (p.getTitle().equals(title)) {
                return false;

            }

        }
        return true;
    }

    /**
     * adds a new project to our List of projects based on title and descr,
     * @param title the title of a project.
     * @param descr ?
     * @return
     */
    public Project addProject(String title, String descr) {

        if (!isTitleUnique(title)) {
            throw new TitleNotUniqueException();
        }

        Project newProject = new Project(nextProjectId++, title, descr);
        projects.add(newProject);

        return newProject;

    }


    public boolean removeProject(Project project) {

        return projects.remove(project);

    }

    /**
    * Searches for a project based on the given id.
     * if it finds one with the same id return that specific project.
    */
    public Project getProjectById(int id) {

        for (Project p: projects){
            if (p.getId() == id){
                return p;
            }

        }
        return null;
    }

    /**
     * finds projects based on a string input.
     * @param titleStr is a refrence to what we are searchning for.
     * @return List of projects we found from the project list.
     */



    public List<Project> findProjects(String titleStr){

        List<Project> searchedProjects = new ArrayList<>();

        for (Project p : projects){
            if (p.getTitle().contains(titleStr)){
                searchedProjects.add(p);
            }
        }
        return searchedProjects;

    }


    public List<Project> getArrayCopy(){

        return new ArrayList<>(projects);

    }



}



