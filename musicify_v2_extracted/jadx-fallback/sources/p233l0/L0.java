package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ll0/L0;", "Lo1/Y;", "Ll0/P0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class L0 extends p291o1.Y<p233l0.P0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f63057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f63058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p233l0.l1 f63059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p233l0.m1 f63060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p251m0.q f63061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V0.i0 f63062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f63063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final K.p1 f63064h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final O.D0 f63065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p153h0.q f63066k;
    public final p311p0.InterfaceC5635s l;

    public L0(boolean r1, boolean r2, p233l0.l1 r3, p233l0.m1 r4, p251m0.q r5, V0.i0 r6, boolean r7, K.p1 r8, O.D0 r9, p153h0.q r10, p311p0.InterfaceC5635s r11) {
            r0 = this;
            r0.<init>()
            r0.f63057a = r1
            r0.f63058b = r2
            r0.f63059c = r3
            r0.f63060d = r4
            r0.f63061e = r5
            r0.f63062f = r6
            r0.f63063g = r7
            r0.f63064h = r8
            r0.f63065j = r9
            r0.f63066k = r10
            r0.l = r11
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r12 = this;
            l0.P0 r0 = new l0.P0
            h0.q r10 = r12.f63066k
            p0.s r11 = r12.l
            boolean r1 = r12.f63057a
            boolean r2 = r12.f63058b
            l0.l1 r3 = r12.f63059c
            l0.m1 r4 = r12.f63060d
            m0.q r5 = r12.f63061e
            V0.i0 r6 = r12.f63062f
            boolean r7 = r12.f63063g
            K.p1 r8 = r12.f63064h
            O.D0 r9 = r12.f63065j
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r14) {
            r13 = this;
            l0.P0 r14 = (p233l0.P0) r14
            boolean r0 = r14.u2()
            boolean r1 = r14.f63076Q
            l0.m1 r2 = r14.f63079V
            l0.l1 r3 = r14.f63078U
            m0.q r4 = r14.f63080W
            K.p1 r5 = r14.f63083Z
            boolean r6 = r13.f63057a
            r14.f63076Q = r6
            boolean r7 = r13.f63058b
            r14.f63077T = r7
            l0.l1 r8 = r13.f63059c
            r14.f63078U = r8
            l0.m1 r9 = r13.f63060d
            r14.f63079V = r9
            m0.q r10 = r13.f63061e
            r14.f63080W = r10
            V0.i0 r11 = r13.f63062f
            r14.f63081X = r11
            boolean r11 = r13.f63063g
            r14.f63082Y = r11
            K.p1 r11 = r13.f63064h
            r14.f63083Z = r11
            O.D0 r12 = r13.f63065j
            r14.f63084a0 = r12
            h0.q r12 = r13.f63066k
            r14.f63085b0 = r12
            p0.s r13 = r13.l
            r14.f63086c0 = r13
            if (r6 != 0) goto L43
            if (r7 == 0) goto L41
            goto L43
        L41:
            r13 = 0
            goto L44
        L43:
            r13 = 1
        L44:
            m0.g r6 = r14.f63093j0
            r6.u2(r9, r10, r8, r13)
            h0.o r13 = r14.f63094k0
            h0.q r6 = r13.f58998Q
            r7 = 0
            r6.f59005a = r7
            r13.f58998Q = r12
            r12.f59005a = r13
            boolean r13 = r13.f14366H
            if (r13 == 0) goto L5b
            h0.p r13 = p153h0.p.Attached
            goto L5d
        L5b:
            h0.p r13 = p153h0.p.Detached
        L5d:
            r12.f59006b = r13
            boolean r13 = r14.u2()
            if (r13 != 0) goto L80
            Nj.J0 r13 = r14.f63088e0
            if (r13 == 0) goto L6c
            r13.a(r7)
        L6c:
            r14.f63088e0 = r7
            l0.D r13 = r14.f63087d0
            if (r13 == 0) goto L8d
            java.util.concurrent.atomic.AtomicReference<Nj.r0> r13 = r13.f63024b
            java.lang.Object r13 = r13.getAndSet(r7)
            Nj.r0 r13 = (Nj.InterfaceC1721r0) r13
            if (r13 == 0) goto L8d
            r13.a(r7)
            goto L8d
        L80:
            if (r1 == 0) goto L8a
            boolean r13 = kotlin.jvm.internal.l.c(r2, r9)
            if (r13 == 0) goto L8a
            if (r0 != 0) goto L8d
        L8a:
            r14.v2()
        L8d:
            boolean r13 = kotlin.jvm.internal.l.c(r2, r9)
            if (r13 == 0) goto La7
            boolean r13 = kotlin.jvm.internal.l.c(r3, r8)
            if (r13 == 0) goto La7
            boolean r13 = kotlin.jvm.internal.l.c(r4, r10)
            if (r13 == 0) goto La7
            boolean r13 = kotlin.jvm.internal.l.c(r5, r11)
            if (r13 != 0) goto La6
            goto La7
        La6:
            return
        La7:
            o1.E r13 = p291o1.C5571k.g(r14)
            r13.P()
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L77
        L4:
            boolean r0 = r3 instanceof p233l0.L0
            if (r0 != 0) goto La
            goto L75
        La:
            l0.L0 r3 = (p233l0.L0) r3
            boolean r0 = r3.f63057a
            boolean r1 = r2.f63057a
            if (r1 == r0) goto L14
            goto L75
        L14:
            boolean r0 = r2.f63058b
            boolean r1 = r3.f63058b
            if (r0 == r1) goto L1b
            goto L75
        L1b:
            l0.l1 r0 = r2.f63059c
            l0.l1 r1 = r3.f63059c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L26
            goto L75
        L26:
            l0.m1 r0 = r2.f63060d
            l0.m1 r1 = r3.f63060d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L31
            goto L75
        L31:
            m0.q r0 = r2.f63061e
            m0.q r1 = r3.f63061e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L3c
            goto L75
        L3c:
            V0.i0 r0 = r2.f63062f
            V0.i0 r1 = r3.f63062f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L47
            goto L75
        L47:
            boolean r0 = r2.f63063g
            boolean r1 = r3.f63063g
            if (r0 == r1) goto L4e
            goto L75
        L4e:
            K.p1 r0 = r2.f63064h
            K.p1 r1 = r3.f63064h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L59
            goto L75
        L59:
            O.D0 r0 = r2.f63065j
            O.D0 r1 = r3.f63065j
            if (r0 == r1) goto L60
            goto L75
        L60:
            h0.q r0 = r2.f63066k
            h0.q r1 = r3.f63066k
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L6b
            goto L75
        L6b:
            p0.s r2 = r2.l
            p0.s r3 = r3.l
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L77
        L75:
            r2 = 0
            return r2
        L77:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f63057a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f63058b
            int r0 = F9.j.b(r0, r1, r2)
            l0.l1 r2 = r3.f63059c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            l0.m1 r0 = r3.f63060d
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            m0.q r2 = r3.f63061e
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            V0.i0 r0 = r3.f63062f
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r3.f63063g
            int r0 = F9.j.b(r0, r1, r2)
            K.p1 r2 = r3.f63064h
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            O.D0 r0 = r3.f63065j
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            h0.q r2 = r3.f63066k
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            p0.s r3 = r3.l
            if (r3 != 0) goto L53
            r3 = 0
            goto L57
        L53:
            int r3 = r3.hashCode()
        L57:
            int r2 = r2 + r3
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextFieldCoreModifier(isFocused="
            r0.<init>(r1)
            boolean r1 = r2.f63057a
            r0.append(r1)
            java.lang.String r1 = ", isDragHovered="
            r0.append(r1)
            boolean r1 = r2.f63058b
            r0.append(r1)
            java.lang.String r1 = ", textLayoutState="
            r0.append(r1)
            l0.l1 r1 = r2.f63059c
            r0.append(r1)
            java.lang.String r1 = ", textFieldState="
            r0.append(r1)
            l0.m1 r1 = r2.f63060d
            r0.append(r1)
            java.lang.String r1 = ", textFieldSelectionState="
            r0.append(r1)
            m0.q r1 = r2.f63061e
            r0.append(r1)
            java.lang.String r1 = ", cursorBrush="
            r0.append(r1)
            V0.i0 r1 = r2.f63062f
            r0.append(r1)
            java.lang.String r1 = ", writeable="
            r0.append(r1)
            boolean r1 = r2.f63063g
            r0.append(r1)
            java.lang.String r1 = ", scrollState="
            r0.append(r1)
            K.p1 r1 = r2.f63064h
            r0.append(r1)
            java.lang.String r1 = ", orientation="
            r0.append(r1)
            O.D0 r1 = r2.f63065j
            r0.append(r1)
            java.lang.String r1 = ", toolbarRequester="
            r0.append(r1)
            h0.q r1 = r2.f63066k
            r0.append(r1)
            java.lang.String r1 = ", platformSelectionBehaviors="
            r0.append(r1)
            p0.s r2 = r2.l
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
