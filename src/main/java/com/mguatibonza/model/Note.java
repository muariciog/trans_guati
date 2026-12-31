package com.mguatibonza.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Note {
    private String noteId;
    private Route route;
    private String noteTitle;
    private String noteDescription;
}
