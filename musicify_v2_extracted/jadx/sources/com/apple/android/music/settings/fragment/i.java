package com.apple.android.music.settings.fragment;

import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f49200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f49201b;

    public i(e eVar, ArrayList arrayList) {
        this.f49201b = eVar;
        this.f49200a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (CollectionItemView collectionItemView : this.f49200a) {
            p379s8.j.b(this.f49201b.getContext().getApplicationContext(), collectionItemView.getPersistentId(), collectionItemView.getContentType(), "deleteLocalFilesForSelectedItems", null);
        }
    }
}
