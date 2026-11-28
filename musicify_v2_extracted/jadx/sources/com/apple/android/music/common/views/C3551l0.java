package com.apple.android.music.common.views;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: com.apple.android.music.common.views.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3551l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet f42610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f42611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f42612c;

    public final void a(RecyclerView recyclerView, Z6.d.b bVar) {
        RecyclerView.n layoutManager;
        String strV = bVar.v();
        if (strV == null) {
            return;
        }
        HashSet hashSet = this.f42610a;
        if (!hashSet.contains(strV) || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        Parcelable parcelableW0 = layoutManager.w0();
        if (parcelableW0 != null) {
            this.f42611b.put(strV, parcelableW0);
        }
        hashSet.remove(strV);
    }

    public final void b(Bundle bundle) {
        HashMap map = this.f42611b;
        for (String str : map.keySet()) {
            bundle.putParcelable(str, (Parcelable) map.get(str));
        }
    }
}
