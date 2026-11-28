package p233l0;

/* JADX INFO: renamed from: l0.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ll0/u0;", "Lo1/Y;", "Ll0/w0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C5308u0 extends p291o1.Y<p233l0.C5312w0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.A0 f63379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p024b0.U0 f63380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p311p0.p0 f63381c;

    public C5308u0(p233l0.A0 r1, p024b0.U0 r2, p311p0.p0 r3) {
            r0 = this;
            r0.<init>()
            r0.f63379a = r1
            r0.f63380b = r2
            r0.f63381c = r3
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r3 = this;
            l0.w0 r0 = new l0.w0
            l0.A0 r1 = r3.f63379a
            b0.U0 r2 = r3.f63380b
            p0.p0 r3 = r3.f63381c
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            l0.w0 r3 = (p233l0.C5312w0) r3
            boolean r0 = r3.f14366H
            if (r0 == 0) goto L12
            l0.A0 r0 = r3.f63385L
            l0.c r0 = (p233l0.C5272c) r0
            r0.c()
            l0.A0 r0 = r3.f63385L
            r0.j(r3)
        L12:
            l0.A0 r0 = r2.f63379a
            r3.f63385L = r0
            boolean r1 = r3.f14366H
            if (r1 == 0) goto L26
            l0.w0 r1 = r0.f62992a
            if (r1 != 0) goto L1f
            goto L24
        L1f:
            java.lang.String r1 = "Expected textInputModifierNode to be null"
            R.d.c(r1)
        L24:
            r0.f62992a = r3
        L26:
            b0.U0 r0 = r2.f63380b
            r3.f63386M = r0
            p0.p0 r2 = r2.f63381c
            r3.f63387Q = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p233l0.C5308u0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l0.u0 r5 = (p233l0.C5308u0) r5
            l0.A0 r1 = r5.f63379a
            l0.A0 r3 = r4.f63379a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            b0.U0 r1 = r4.f63380b
            b0.U0 r3 = r5.f63380b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            p0.p0 r4 = r4.f63381c
            p0.p0 r5 = r5.f63381c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            l0.A0 r0 = r2.f63379a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            b0.U0 r1 = r2.f63380b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            p0.p0 r2 = r2.f63381c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LegacyAdaptingPlatformTextInputModifier(serviceAdapter="
            r0.<init>(r1)
            l0.A0 r1 = r2.f63379a
            r0.append(r1)
            java.lang.String r1 = ", legacyTextFieldState="
            r0.append(r1)
            b0.U0 r1 = r2.f63380b
            r0.append(r1)
            java.lang.String r1 = ", textFieldSelectionManager="
            r0.append(r1)
            p0.p0 r2 = r2.f63381c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
