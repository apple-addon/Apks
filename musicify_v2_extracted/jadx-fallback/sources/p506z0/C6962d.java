package p506z0;

/* JADX INFO: renamed from: z0.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6962d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f86004a;

    public /* synthetic */ C6962d(long r1) {
            r0 = this;
            r0.<init>()
            r0.f86004a = r1
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.f86004a
            z0.e$a r3 = (p506z0.C6965e.a) r3
            oi.l<? super java.lang.Long, ? extends R> r2 = r3.f86012b
            if (r2 != 0) goto L9
            goto L1e
        L9:
            Nj.l r3 = r3.f86011a
            if (r3 == 0) goto L1e
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r2 = r2.invoke(r0)     // Catch: java.lang.Throwable -> L16
            goto L1b
        L16:
            r2 = move-exception
            ai.q$a r2 = p020ai.r.a(r2)
        L1b:
            r3.resumeWith(r2)
        L1e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
