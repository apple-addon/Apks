package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AppPermissionsData extends BaseCollectionItemView {

    @SerializedName("created")
    private long created;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private String f45522id;

    @SerializedName("name")
    private String name;

    public long getCreated() {
        return this.created;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getId() {
        return this.f45522id;
    }

    public String getName() {
        return this.name;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getTitle() {
        return this.name;
    }

    public void setCreated(long j10) {
        this.created = j10;
    }

    public void setId(String str) {
        this.f45522id = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
