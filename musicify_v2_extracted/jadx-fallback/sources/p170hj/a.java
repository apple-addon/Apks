package p170hj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p426uj.H implements p484xj.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p426uj.d0 f59254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p170hj.c f59255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f59256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p426uj.W f59257e;

    public a(p426uj.d0 r2, p170hj.c r3, boolean r4, p426uj.W r5) {
            r1 = this;
            java.lang.String r0 = "typeProjection"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "constructor"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "attributes"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f59254b = r2
            r1.f59255c = r3
            r1.f59256d = r4
            r1.f59257e = r5
            return
    }

    @Override // p426uj.AbstractC6333z
    public final boolean I0() {
            r0 = this;
            boolean r0 = r0.f59256d
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.AbstractC6333z J0(vj.g r4) {
            r3 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r4, r0)
            hj.a r0 = new hj.a
            uj.d0 r1 = r3.f59254b
            uj.d0 r4 = r1.a(r4)
            uj.W r1 = r3.f59257e
            hj.c r2 = r3.f59255c
            boolean r3 = r3.f59256d
            r0.<init>(r4, r2, r3, r1)
            return r0
    }

    @Override // p426uj.H, p426uj.o0
    public final p426uj.o0 L0(boolean r4) {
            r3 = this;
            boolean r0 = r3.f59256d
            if (r4 != r0) goto L5
            return r3
        L5:
            hj.a r0 = new hj.a
            uj.W r1 = r3.f59257e
            uj.d0 r2 = r3.f59254b
            hj.c r3 = r3.f59255c
            r0.<init>(r2, r3, r4, r1)
            return r0
    }

    @Override // p426uj.o0
    public final p426uj.o0 M0(vj.g r4) {
            r3 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r4, r0)
            hj.a r0 = new hj.a
            uj.d0 r1 = r3.f59254b
            uj.d0 r4 = r1.a(r4)
            uj.W r1 = r3.f59257e
            hj.c r2 = r3.f59255c
            boolean r3 = r3.f59256d
            r0.<init>(r4, r2, r3, r1)
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H O0(boolean r4) {
            r3 = this;
            boolean r0 = r3.f59256d
            if (r4 != r0) goto L5
            return r3
        L5:
            hj.a r0 = new hj.a
            uj.W r1 = r3.f59257e
            uj.d0 r2 = r3.f59254b
            hj.c r3 = r3.f59255c
            r0.<init>(r2, r3, r4, r1)
            return r0
    }

    @Override // p426uj.H
    public final p426uj.H P0(p426uj.W r4) {
            r3 = this;
            java.lang.String r0 = "newAttributes"
            kotlin.jvm.internal.l.g(r4, r0)
            hj.a r0 = new hj.a
            hj.c r1 = r3.f59255c
            boolean r2 = r3.f59256d
            uj.d0 r3 = r3.f59254b
            r0.<init>(r3, r1, r2, r4)
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.W U() {
            r0 = this;
            uj.W r0 = r0.f59257e
            return r0
    }

    @Override // p426uj.AbstractC6333z
    public final p288nj.l l() {
            r2 = this;
            wj.h r2 = wj.h.CAPTURED_TYPE_SCOPE
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 1
            wj.g r2 = wj.l.a(r2, r1, r0)
            return r2
    }

    @Override // p426uj.AbstractC6333z
    public final p426uj.Y n0() {
            r0 = this;
            hj.c r0 = r0.f59255c
            return r0
    }

    @Override // p426uj.H
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Captured("
            r0.<init>(r1)
            uj.d0 r1 = r2.f59254b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            boolean r2 = r2.f59256d
            if (r2 == 0) goto L18
            java.lang.String r2 = "?"
            goto L1a
        L18:
            java.lang.String r2 = ""
        L1a:
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // p426uj.AbstractC6333z
    public final java.util.List<p426uj.d0> y() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }
}
