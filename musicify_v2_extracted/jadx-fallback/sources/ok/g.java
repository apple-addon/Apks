package ok;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends jk.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f67443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wk.C f67445c;

    public g(java.lang.String r1, long r2, wk.C r4) {
            r0 = this;
            r0.<init>()
            r0.f67443a = r1
            r0.f67444b = r2
            r0.f67445c = r4
            return
    }

    @Override // jk.F
    public final long b() {
            r2 = this;
            long r0 = r2.f67444b
            return r0
    }

    @Override // jk.F
    public final jk.w c() {
            r1 = this;
            java.lang.String r1 = r1.f67443a
            if (r1 == 0) goto Lb
            java.util.regex.Pattern r0 = jk.w.f61470e
            jk.w r1 = jk.w.a.b(r1)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // jk.F
    public final wk.InterfaceC6718h h() {
            r0 = this;
            wk.C r0 = r0.f67445c
            return r0
    }
}
