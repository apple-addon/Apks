package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3536e implements androidx.recyclerview.widget.RecyclerView.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f42576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42577b;

    public C3536e(androidx.recyclerview.widget.RecyclerView r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f42576a = r1
            r0.f42577b = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.recyclerview.widget.RecyclerView r2 = r1.f42576a
            java.util.ArrayList r2 = r2.f33185i0
            if (r2 != 0) goto Lc
            goto Lf
        Lc:
            r2.remove(r1)
        Lf:
            Nj.l r1 = r1.f42577b
            boolean r2 = r1.isActive()
            if (r2 == 0) goto L1c
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r1.resumeWith(r2)
        L1c:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void d(android.view.View r2) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.recyclerview.widget.RecyclerView r2 = r1.f42576a
            java.util.ArrayList r2 = r2.f33185i0
            if (r2 != 0) goto Lc
            goto Lf
        Lc:
            r2.remove(r1)
        Lf:
            Nj.l r1 = r1.f42577b
            boolean r2 = r1.isActive()
            if (r2 == 0) goto L1c
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r1.resumeWith(r2)
        L1c:
            return
    }
}
