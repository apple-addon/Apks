package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Di.k f2928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.c f2929b;

    public h(Di.k r1, p408tj.c r2) {
            r0 = this;
            r0.<init>()
            r0.f2928a = r1
            r0.f2929b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            Di.t r0 = new Di.t
            Di.k r1 = r5.f2928a
            Hi.N r2 = r1.l()
            java.lang.String r3 = "getBuiltInsModule(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            Di.j r3 = new Di.j
            r4 = 0
            r3.<init>(r1, r4)
            tj.c r5 = r5.f2929b
            r0.<init>(r2, r5, r3)
            return r0
    }
}
