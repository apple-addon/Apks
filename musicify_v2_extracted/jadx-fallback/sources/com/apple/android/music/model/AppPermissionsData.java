package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AppPermissionsData extends com.apple.android.music.model.BaseCollectionItemView {

    @com.google.gson.annotations.SerializedName("created")
    private long created;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("id")
    private java.lang.String f45522id;

    @com.google.gson.annotations.SerializedName("name")
    private java.lang.String name;

    public AppPermissionsData() {
            r0 = this;
            r0.<init>()
            return
    }

    public long getCreated() {
            r2 = this;
            long r0 = r2.created
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45522id
            return r0
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public void setCreated(long r1) {
            r0 = this;
            r0.created = r1
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f45522id = r1
            return
    }

    public void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }
}
