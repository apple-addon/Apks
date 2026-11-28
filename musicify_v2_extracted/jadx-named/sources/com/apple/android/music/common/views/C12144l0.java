package com.apple.android.music.common.views;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.HashSet;
import p524Z6.C8237d;

/* JADX INFO: renamed from: com.apple.android.music.common.views.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12144l0 {

    /* JADX INFO: renamed from: a */
    public HashSet f43816a;

    /* JADX INFO: renamed from: b */
    public HashMap f43817b;

    /* JADX INFO: renamed from: c */
    public Bundle f43818c;

    /* JADX INFO: renamed from: a */
    public final void m16196a(RecyclerView recyclerView, C8237d.b bVar) {
        RecyclerView.AbstractC9413n layoutManager;
        String strM10775v = bVar.m10775v();
        if (strM10775v == null) {
            return;
        }
        HashSet hashSet = this.f43816a;
        if (!hashSet.contains(strM10775v) || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        Parcelable parcelableMo13422w0 = layoutManager.mo13422w0();
        if (parcelableMo13422w0 != null) {
            this.f43817b.put(strM10775v, parcelableMo13422w0);
        }
        hashSet.remove(strM10775v);
    }

    /* JADX INFO: renamed from: b */
    public final void m16197b(Bundle bundle) {
        HashMap map = this.f43817b;
        for (String str : map.keySet()) {
            bundle.putParcelable(str, (Parcelable) map.get(str));
        }
    }
}
