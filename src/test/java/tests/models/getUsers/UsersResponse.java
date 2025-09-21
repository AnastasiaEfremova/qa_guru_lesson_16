package tests.models.getUsers;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import tests.models.Support;
import tests.models.UsersData;

import java.util.ArrayList;

@Data
public class UsersResponse {

    private Integer page;
    @JsonProperty("per_page")
    private Integer perPage;
    private Integer total;
    @JsonProperty("total_pages")
    private Integer totalPages;
    private ArrayList<UsersData> data;
    private Support support;
}
