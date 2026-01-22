package net.engineeringdigest.journalApp.entity;

import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class EmailRequest {
    private List<String> emails;
}

