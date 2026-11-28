package com.apple.android.music.settings.fragment;

import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import p870s8.C23128j;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC14802i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f50568a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C14798e f50569b;

    public RunnableC14802i(C14798e c14798e, ArrayList arrayList) {
        this.f50569b = c14798e;
        this.f50568a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (CollectionItemView collectionItemView : this.f50568a) {
            C23128j.m29421b(this.f50569b.getContext().getApplicationContext(), collectionItemView.getPersistentId(), collectionItemView.getContentType(), "deleteLocalFilesForSelectedItems", null);
        }
    }
}
