package com.apple.android.music.model;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface CollectionChildrenSource {
    Map<String, CollectionItemView> getChildren();

    List<String> getChildrenIds();

    void setChildren(Map<String, CollectionItemView> map);

    void setChildrenIds(List<String> list);
}
