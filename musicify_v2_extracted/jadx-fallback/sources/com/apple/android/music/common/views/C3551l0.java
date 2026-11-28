package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3551l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.HashSet f42610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.HashMap f42611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.Bundle f42612c;

    public final void a(androidx.recyclerview.widget.RecyclerView r3, Z6.d.b r4) {
            r2 = this;
            java.lang.String r4 = r4.v()
            if (r4 != 0) goto L7
            goto L24
        L7:
            java.util.HashSet r0 = r2.f42610a
            boolean r1 = r0.contains(r4)
            if (r1 == 0) goto L24
            androidx.recyclerview.widget.RecyclerView$n r3 = r3.getLayoutManager()
            if (r3 != 0) goto L16
            goto L24
        L16:
            android.os.Parcelable r3 = r3.w0()
            if (r3 == 0) goto L21
            java.util.HashMap r2 = r2.f42611b
            r2.put(r4, r3)
        L21:
            r0.remove(r4)
        L24:
            return
    }

    public final void b(android.os.Bundle r4) {
            r3 = this;
            java.util.HashMap r3 = r3.f42611b
            java.util.Set r0 = r3.keySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L20
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r3.get(r1)
            android.os.Parcelable r2 = (android.os.Parcelable) r2
            r4.putParcelable(r1, r2)
            goto La
        L20:
            return
    }
}
