package com.apple.android.music.model.search;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StoreResults {

    @SerializedName("name")
    @Expose
    private String name;

    @SerializedName("results")
    @Expose
    private List<Result> results = new ArrayList();

    @SerializedName("totalCount")
    @Expose
    private Integer totalCount;

    public String getName() {
        return this.name;
    }

    public List<Result> getResults() {
        return this.results;
    }

    public Integer getTotalCount() {
        return this.totalCount;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setResults(List<Result> list) {
        this.results = list;
    }

    public void setTotalCount(Integer num) {
        this.totalCount = num;
    }
}
