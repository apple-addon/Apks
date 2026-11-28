package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk.f f74573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f74575g;

    public i(java.lang.String r1, qk.f r2, int r3, int r4) {
            r0 = this;
            r0.f74573e = r2
            r0.f74574f = r3
            r0.f74575g = r4
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // mk.a
    public final long a() {
            r4 = this;
            int r0 = r4.f74574f
            int r1 = r4.f74575g
            qk.f r4 = r4.f74573e
            r4.getClass()
            qk.s r2 = r4.f74538Y     // Catch: java.io.IOException -> L10
            r3 = 1
            r2.j(r0, r1, r3)     // Catch: java.io.IOException -> L10
            goto L14
        L10:
            r0 = move-exception
            r4.b(r0)
        L14:
            r0 = -1
            return r0
    }
}
