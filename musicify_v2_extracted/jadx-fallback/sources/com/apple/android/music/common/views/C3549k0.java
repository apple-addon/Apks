package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3549k0 extends androidx.recyclerview.widget.RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z6.d.b f42606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.C3551l0 f42607b;

    public C3549k0(com.apple.android.music.common.views.C3551l0 r1, Z6.d.b r2) {
            r0 = this;
            r0.f42607b = r1
            r0.f42606a = r2
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(androidx.recyclerview.widget.RecyclerView r1, int r2) {
            r0 = this;
            if (r2 != 0) goto L9
            Z6.d$b r2 = r0.f42606a
            com.apple.android.music.common.views.l0 r0 = r0.f42607b
            r0.a(r1, r2)
        L9:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3) {
            r0 = this;
            Z6.d$b r1 = r0.f42606a
            java.lang.String r1 = r1.v()
            if (r1 == 0) goto L11
            if (r2 == 0) goto L11
            com.apple.android.music.common.views.l0 r0 = r0.f42607b
            java.util.HashSet r0 = r0.f42610a
            r0.add(r1)
        L11:
            return
    }
}
