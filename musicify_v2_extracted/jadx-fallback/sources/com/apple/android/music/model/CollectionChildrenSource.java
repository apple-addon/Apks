package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface CollectionChildrenSource {
    java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getChildren();

    java.util.List<java.lang.String> getChildrenIds();

    void setChildren(java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r1);

    void setChildrenIds(java.util.List<java.lang.String> r1);
}
