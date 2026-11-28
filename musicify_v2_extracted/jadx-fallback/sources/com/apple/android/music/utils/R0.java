package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class R0 extends Sh.a<java.lang.Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f51167b;

    public R0(Nj.C1709l r1) {
            r0 = this;
            r0.f51167b = r1
            r0.<init>()
            return
    }

    @Override // p522zh.k
    public final void b() {
            r0 = this;
            return
    }

    @Override // p522zh.k
    public final void c(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = "t"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.dispose()
            Nj.l r1 = r1.f51167b
            boolean r0 = r1.isActive()
            if (r0 == 0) goto L13
            r1.resumeWith(r2)
        L13:
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            Nj.l r1 = r1.f51167b
            boolean r0 = r1.isActive()
            if (r0 == 0) goto L15
            ai.q$a r2 = p020ai.r.a(r2)
            r1.resumeWith(r2)
            return
        L15:
            r2.getMessage()
            return
    }
}
