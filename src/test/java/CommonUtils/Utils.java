package CommonUtils;

import java.util.Arrays;

import com.fasterxml.jackson.databind.ObjectMapper;

import baseTest.BaseClass;
import jsonFiles.Pet;

public class Utils extends BaseClass {

    private static final Utils getUtils = new Utils();

    public static Utils getInstance() {
        return getUtils;
    }

    Pet pet = new Pet();
    Pet.Category category = new Pet.Category();
    Pet.Tag tag = new Pet.Tag();

    public String getCreatePetOrUpdatePet() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(excelhashmapValues);
            System.out.println("Intermediate JSON: " + json);

            int id = Integer.parseInt(excelhashmapValues.get("id"));
            String name = excelhashmapValues.get("name");
            int categoryid = Integer.parseInt(excelhashmapValues.get("category.id"));
            String categoryname = excelhashmapValues.get("category.name");
            String photoUrls = excelhashmapValues.get("photoUrls");
            int tagsid = Integer.parseInt(excelhashmapValues.get("tags.id"));
            String tagsname = excelhashmapValues.get("tags.name");
            String status = excelhashmapValues.get("status");

            pet.setId(id);
            pet.setName(name);
            category.setId(categoryid);
            category.setName(categoryname);
            pet.setCategory(category);
            tag.setId(tagsid);
            tag.setName(tagsname);
            pet.setTags(Arrays.asList(tag));
            pet.setPhotoUrls(Arrays.asList(photoUrls));
            pet.setStatus(status);


            String Updatedjson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(pet);
            System.out.println(Updatedjson);
            return Updatedjson;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


}
