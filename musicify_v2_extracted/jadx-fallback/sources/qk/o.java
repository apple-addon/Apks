package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk.f f74590e;

    public o(java.lang.String r1, qk.f r2) {
            r0 = this;
            r0.f74590e = r2
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // mk.a
    public final long a() {
            r3 = this;
            qk.f r3 = r3.f74590e
            r3.getClass()
            qk.s r0 = r3.f74538Y     // Catch: java.io.IOException -> Ld
            r1 = 0
            r2 = 2
            r0.j(r2, r1, r1)     // Catch: java.io.IOException -> Ld
            goto L11
        Ld:
            r0 = move-exception
            r3.b(r0)
        L11:
            r0 = -1
            return r0
    }
}
