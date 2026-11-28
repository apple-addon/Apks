package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3558q implements androidx.recyclerview.widget.RecyclerView.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f42633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42634b;

    public C3558q(androidx.recyclerview.widget.RecyclerView r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f42633a = r1
            r0.f42634b = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void a(androidx.recyclerview.widget.RecyclerView r1, android.view.MotionEvent r2) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(androidx.recyclerview.widget.RecyclerView r4, android.view.MotionEvent r5) {
            r3 = this;
            java.lang.String r0 = "rv"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r4 = "e"
            kotlin.jvm.internal.l.g(r5, r4)
            int r4 = r5.getAction()
            Nj.l r5 = r3.f42634b
            r0 = 1
            androidx.recyclerview.widget.RecyclerView r1 = r3.f42633a
            if (r4 != r0) goto L1e
            r1.k0(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r5.resumeWith(r3)
            goto L30
        L1e:
            r2 = 3
            if (r4 == r2) goto L23
            if (r4 != r0) goto L30
        L23:
            r1.k0(r3)
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r4 = "Touch Up or Cancel action received. The pressed gesture has finished. Cancel coroutine"
            r3.<init>(r4)
            r5.q(r3)
        L30:
            r3 = 0
            return r3
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void e(boolean r1) {
            r0 = this;
            return
    }
}
