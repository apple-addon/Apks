package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lo0/g;", "Lo1/Y;", "Lo0/h;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g extends p291o1.Y<p290o0.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7015c f66357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.X f66358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D1.f.a f66359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<p507z1.Q, kotlin.Unit> f66360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f66362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f66364h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<p507z1.A>> f66365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p308oi.l<java.util.List<U0.d>, kotlin.Unit> f66366k;
    public final p290o0.i l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final V0.C f66367x;

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public g(p507z1.C7015c r1, p507z1.X r2, D1.f.a r3, p308oi.l r4, int r5, boolean r6, int r7, int r8, java.util.List r9, p308oi.l r10, p290o0.i r11, V0.C r12) {
            r0 = this;
            r0.<init>()
            r0.f66357a = r1
            r0.f66358b = r2
            r0.f66359c = r3
            r0.f66360d = r4
            r0.f66361e = r5
            r0.f66362f = r6
            r0.f66363g = r7
            r0.f66364h = r8
            r0.f66365j = r9
            r0.f66366k = r10
            r0.l = r11
            r0.f66367x = r12
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r13 = this;
            o0.h r0 = new o0.h
            o0.i r11 = r13.l
            V0.C r12 = r13.f66367x
            z1.c r1 = r13.f66357a
            z1.X r2 = r13.f66358b
            D1.f$a r3 = r13.f66359c
            oi.l<z1.Q, kotlin.Unit> r4 = r13.f66360d
            int r5 = r13.f66361e
            boolean r6 = r13.f66362f
            int r7 = r13.f66363g
            int r8 = r13.f66364h
            java.util.List<z1.c$d<z1.A>> r9 = r13.f66365j
            oi.l<java.util.List<U0.d>, kotlin.Unit> r10 = r13.f66366k
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r12) {
            r11 = this;
            o0.h r12 = (p290o0.h) r12
            o0.o r0 = r12.f66369T
            V0.C r1 = r0.f66410b0
            V0.C r2 = r11.f66367x
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            r0.f66410b0 = r2
            z1.X r4 = r11.f66358b
            if (r1 == 0) goto L26
            z1.X r1 = r0.f66400M
            if (r4 == r1) goto L21
            z1.L r2 = r4.f86331a
            z1.L r1 = r1.f86331a
            boolean r1 = r2.b(r1)
            if (r1 == 0) goto L26
            goto L24
        L21:
            r4.getClass()
        L24:
            r1 = 0
            goto L27
        L26:
            r1 = 1
        L27:
            z1.c r2 = r11.f66357a
            boolean r2 = r0.w2(r2)
            boolean r8 = r11.f66362f
            D1.f$a r9 = r11.f66359c
            o0.o r3 = r12.f66369T
            java.util.List<z1.c$d<z1.A>> r5 = r11.f66365j
            int r6 = r11.f66364h
            int r7 = r11.f66363g
            int r10 = r11.f66361e
            boolean r3 = r3.v2(r4, r5, r6, r7, r8, r9, r10)
            r4 = 0
            oi.l<z1.Q, kotlin.Unit> r5 = r11.f66360d
            oi.l<java.util.List<U0.d>, kotlin.Unit> r6 = r11.f66366k
            o0.i r11 = r11.l
            boolean r4 = r0.u2(r5, r6, r11, r4)
            r0.r2(r1, r2, r3, r4)
            r12.f66368Q = r11
            o1.E r11 = p291o1.C5571k.g(r12)
            r11.P()
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p290o0.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            o0.g r5 = (p290o0.g) r5
            V0.C r1 = r5.f66367x
            V0.C r3 = r4.f66367x
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z1.c r1 = r4.f66357a
            z1.c r3 = r5.f66357a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            z1.X r1 = r4.f66358b
            z1.X r3 = r5.f66358b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.List<z1.c$d<z1.A>> r1 = r4.f66365j
            java.util.List<z1.c$d<z1.A>> r3 = r5.f66365j
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            D1.f$a r1 = r4.f66359c
            D1.f$a r3 = r5.f66359c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            r5.getClass()
            oi.l<z1.Q, kotlin.Unit> r1 = r4.f66360d
            oi.l<z1.Q, kotlin.Unit> r3 = r5.f66360d
            if (r1 == r3) goto L4d
            return r2
        L4d:
            int r1 = r5.f66361e
            int r3 = r4.f66361e
            if (r3 != r1) goto L7b
            boolean r1 = r4.f66362f
            boolean r3 = r5.f66362f
            if (r1 == r3) goto L5a
            return r2
        L5a:
            int r1 = r4.f66363g
            int r3 = r5.f66363g
            if (r1 == r3) goto L61
            return r2
        L61:
            int r1 = r4.f66364h
            int r3 = r5.f66364h
            if (r1 == r3) goto L68
            return r2
        L68:
            oi.l<java.util.List<U0.d>, kotlin.Unit> r1 = r4.f66366k
            oi.l<java.util.List<U0.d>, kotlin.Unit> r3 = r5.f66366k
            if (r1 == r3) goto L6f
            return r2
        L6f:
            o0.i r4 = r4.l
            o0.i r5 = r5.l
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L7a
            return r2
        L7a:
            return r0
        L7b:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            z1.c r0 = r4.f66357a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z1.X r2 = r4.f66358b
            int r0 = J3.C.c(r0, r1, r2)
            D1.f$a r2 = r4.f66359c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 0
            oi.l<z1.Q, kotlin.Unit> r3 = r4.f66360d
            if (r3 == 0) goto L21
            int r3 = r3.hashCode()
            goto L22
        L21:
            r3 = r0
        L22:
            int r2 = r2 + r3
            int r2 = r2 * r1
            int r3 = r4.f66361e
            int r2 = I.W.a(r3, r2, r1)
            boolean r3 = r4.f66362f
            int r2 = F9.j.b(r2, r1, r3)
            int r3 = r4.f66363g
            int r2 = r2 + r3
            int r2 = r2 * r1
            int r3 = r4.f66364h
            int r2 = r2 + r3
            int r2 = r2 * r1
            java.util.List<z1.c$d<z1.A>> r3 = r4.f66365j
            if (r3 == 0) goto L41
            int r3 = r3.hashCode()
            goto L42
        L41:
            r3 = r0
        L42:
            int r2 = r2 + r3
            int r2 = r2 * r1
            oi.l<java.util.List<U0.d>, kotlin.Unit> r3 = r4.f66366k
            if (r3 == 0) goto L4d
            int r3 = r3.hashCode()
            goto L4e
        L4d:
            r3 = r0
        L4e:
            int r2 = r2 + r3
            int r2 = r2 * r1
            o0.i r1 = r4.l
            if (r1 == 0) goto L59
            int r1 = r1.hashCode()
            goto L5a
        L59:
            r1 = r0
        L5a:
            int r2 = r2 + r1
            int r2 = r2 * 961
            V0.C r4 = r4.f66367x
            if (r4 == 0) goto L65
            int r0 = r4.hashCode()
        L65:
            int r2 = r2 + r0
            return r2
    }
}
