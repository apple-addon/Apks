package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends hk.C5033o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gk.AbstractC5005c f59369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59370d;

    public r(hk.H r2, gk.AbstractC5005c r3) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2)
            r1.f59369c = r3
            return
    }

    @Override // hk.C5033o
    public final void a() {
            r2 = this;
            r0 = 1
            r2.f59366b = r0
            int r1 = r2.f59370d
            int r1 = r1 + r0
            r2.f59370d = r1
            return
    }

    @Override // hk.C5033o
    public final void b() {
            r3 = this;
            r0 = 0
            r3.f59366b = r0
            java.lang.String r1 = "\n"
            r3.h(r1)
            int r1 = r3.f59370d
        La:
            if (r0 >= r1) goto L18
            gk.c r2 = r3.f59369c
            gk.i r2 = r2.f58900a
            java.lang.String r2 = r2.f58926f
            r3.h(r2)
            int r0 = r0 + 1
            goto La
        L18:
            return
    }

    @Override // hk.C5033o
    public final void c() {
            r1 = this;
            boolean r0 = r1.f59366b
            if (r0 == 0) goto L8
            r0 = 0
            r1.f59366b = r0
            return
        L8:
            r1.b()
            return
    }

    @Override // hk.C5033o
    public final void k() {
            r1 = this;
            r0 = 32
            r1.e(r0)
            return
    }

    @Override // hk.C5033o
    public final void l() {
            r1 = this;
            int r0 = r1.f59370d
            int r0 = r0 + (-1)
            r1.f59370d = r0
            return
    }
}
