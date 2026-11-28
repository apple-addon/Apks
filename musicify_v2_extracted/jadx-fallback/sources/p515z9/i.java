package p515z9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends Sh.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f87312c;

    public i(Nj.C1709l r1) {
            r0 = this;
            r0.f87312c = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p522zh.o
    public final void onError(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.getMessage()
            Nj.l r1 = r1.f87312c
            boolean r0 = r1.isActive()
            if (r0 == 0) goto L18
            ai.q$a r2 = p020ai.r.a(r2)
            r1.resumeWith(r2)
            return
        L18:
            r2.getMessage()
            return
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r2, r0)
            Nj.l r1 = r1.f87312c
            boolean r0 = r1.isActive()
            if (r0 == 0) goto L10
            r1.resumeWith(r2)
        L10:
            return
    }
}
