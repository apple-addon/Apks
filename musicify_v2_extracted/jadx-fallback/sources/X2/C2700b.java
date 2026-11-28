package X2;

/* JADX INFO: renamed from: X2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2700b extends p310p.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25506d;

    public C2700b(X2.p r1) {
            r0 = this;
            r0.<init>(r1)
            int r1 = r1.f25529a
            r0.f25506d = r1
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void c(int r3, int r4, int r5) {
            r2 = this;
            java.util.ArrayList r2 = r2.p()
            if (r3 <= r4) goto L8
            r0 = r4
            goto La
        L8:
            int r0 = r4 - r5
        La:
            r1 = 1
            if (r5 != r1) goto L2a
            int r5 = r4 + 1
            if (r3 == r5) goto L1e
            int r5 = r4 + (-1)
            if (r3 != r5) goto L16
            goto L1e
        L16:
            java.lang.Object r3 = r2.remove(r3)
            r2.add(r0, r3)
            return
        L1e:
            java.lang.Object r5 = r2.get(r3)
            java.lang.Object r4 = r2.set(r4, r5)
            r2.set(r3, r4)
            return
        L2a:
            int r5 = r5 + r3
            java.util.List r3 = r2.subList(r3, r5)
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.ArrayList r4 = p042bi.v.O0(r4)
            r3.clear()
            r2.addAll(r0, r4)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void d(int r2, int r3) {
            r1 = this;
            java.util.ArrayList r1 = r1.p()
            r0 = 1
            if (r3 != r0) goto Lb
            r1.remove(r2)
            return
        Lb:
            int r3 = r3 + r2
            java.util.List r1 = r1.subList(r2, r3)
            r1.clear()
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void e(int r4, java.lang.Object r5) {
            r3 = this;
            X2.k r5 = (X2.k) r5
            java.lang.Object r0 = r3.f67475c
            java.lang.String r1 = "null cannot be cast to non-null type androidx.glance.EmittableWithChildren"
            kotlin.jvm.internal.l.e(r0, r1)
            X2.p r0 = (X2.p) r0
            int r0 = r0.f25529a
            if (r0 <= 0) goto L29
            boolean r1 = r5 instanceof X2.p
            if (r1 == 0) goto L21
            r1 = r5
            X2.p r1 = (X2.p) r1
            boolean r2 = r1.f25530b
            if (r2 == 0) goto L1d
            int r0 = r3.f25506d
            goto L1f
        L1d:
            int r0 = r0 + (-1)
        L1f:
            r1.f25529a = r0
        L21:
            java.util.ArrayList r3 = r3.p()
            r3.add(r4, r5)
            return
        L29:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Too many embedded views for the current surface. The maximum depth is: "
            r4.<init>(r5)
            java.lang.Object r3 = r3.f67473a
            kotlin.jvm.internal.l.e(r3, r1)
            X2.p r3 = (X2.p) r3
            int r3 = r3.f25529a
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    @Override // p506z0.InterfaceC6959c
    public final /* bridge */ /* synthetic */ void i(int r1, java.lang.Object r2) {
            r0 = this;
            X2.k r2 = (X2.k) r2
            return
    }

    @Override // p310p.b
    public final void o() {
            r1 = this;
            java.lang.Object r1 = r1.f67473a
            java.lang.String r0 = "null cannot be cast to non-null type androidx.glance.EmittableWithChildren"
            kotlin.jvm.internal.l.e(r1, r0)
            X2.p r1 = (X2.p) r1
            java.util.ArrayList r1 = r1.f25531c
            r1.clear()
            return
    }

    public final java.util.ArrayList p() {
            r1 = this;
            java.lang.Object r1 = r1.f67475c
            X2.k r1 = (X2.k) r1
            boolean r0 = r1 instanceof X2.p
            if (r0 == 0) goto Ld
            X2.p r1 = (X2.p) r1
            java.util.ArrayList r1 = r1.f25531c
            return r1
        Ld:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Current node cannot accept children"
            r1.<init>(r0)
            throw r1
    }
}
