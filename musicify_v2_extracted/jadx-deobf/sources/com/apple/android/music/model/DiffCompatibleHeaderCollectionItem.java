package com.apple.android.music.model;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/model/DiffCompatibleHeaderCollectionItem;", "Lcom/apple/android/music/model/CommonHeaderCollectionItem;", "headerId", "", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class DiffCompatibleHeaderCollectionItem extends CommonHeaderCollectionItem {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiffCompatibleHeaderCollectionItem(String headerId, String title) {
        super(title);
        C19981l.m26525g(headerId, "headerId");
        C19981l.m26525g(title, "title");
        this.f46767id = headerId;
    }
}
