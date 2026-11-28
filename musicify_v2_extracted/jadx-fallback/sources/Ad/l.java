package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends p303od.g implements p303od.k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Ad.m f433k = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p303od.g f434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p303od.g[] f435h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Ad.m f436j;

    static {
            Ad.m r0 = Ad.m.f439g
            Ad.l.f433k = r0
            return
    }

    public l(java.lang.Class<?> r7, Ad.m r8, p303od.g r9, p303od.g[] r10, int r11, java.lang.Object r12, java.lang.Object r13, boolean r14) {
            r6 = this;
            r0 = r6
            r1 = r7
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r0.<init>(r1, r2, r3, r4, r5)
            if (r8 != 0) goto Ld
            Ad.m r8 = Ad.l.f433k
        Ld:
            r0.f436j = r8
            r0.f434g = r9
            r0.f435h = r10
            return
    }

    public static void H1(java.lang.Class r4, java.lang.StringBuilder r5) {
            boolean r0 = r4.isPrimitive()
            if (r0 == 0) goto L70
            java.lang.Class r0 = java.lang.Boolean.TYPE
            if (r4 != r0) goto L10
            r4 = 90
            r5.append(r4)
            return
        L10:
            java.lang.Class r0 = java.lang.Byte.TYPE
            if (r4 != r0) goto L1a
            r4 = 66
            r5.append(r4)
            return
        L1a:
            java.lang.Class r0 = java.lang.Short.TYPE
            if (r4 != r0) goto L24
            r4 = 83
            r5.append(r4)
            return
        L24:
            java.lang.Class r0 = java.lang.Character.TYPE
            if (r4 != r0) goto L2e
            r4 = 67
            r5.append(r4)
            return
        L2e:
            java.lang.Class r0 = java.lang.Integer.TYPE
            if (r4 != r0) goto L38
            r4 = 73
            r5.append(r4)
            return
        L38:
            java.lang.Class r0 = java.lang.Long.TYPE
            if (r4 != r0) goto L42
            r4 = 74
            r5.append(r4)
            return
        L42:
            java.lang.Class r0 = java.lang.Float.TYPE
            if (r4 != r0) goto L4c
            r4 = 70
            r5.append(r4)
            return
        L4c:
            java.lang.Class r0 = java.lang.Double.TYPE
            if (r4 != r0) goto L56
            r4 = 68
            r5.append(r4)
            return
        L56:
            java.lang.Class r0 = java.lang.Void.TYPE
            if (r4 != r0) goto L60
            r4 = 86
            r5.append(r4)
            return
        L60:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.getName()
            java.lang.String r0 = "Unrecognized primitive type: "
            java.lang.String r4 = r0.concat(r4)
            r5.<init>(r4)
            throw r5
        L70:
            r0 = 76
            r5.append(r0)
            java.lang.String r4 = r4.getName()
            int r0 = r4.length()
            r1 = 0
        L7e:
            if (r1 >= r0) goto L90
            char r2 = r4.charAt(r1)
            r3 = 46
            if (r2 != r3) goto L8a
            r2 = 47
        L8a:
            r5.append(r2)
            int r1 = r1 + 1
            goto L7e
        L90:
            return
    }

    @Override // p303od.k
    public final void F(com.fasterxml.jackson.core.f r1, p303od.w r2) throws java.io.IOException, com.fasterxml.jackson.core.i {
            r0 = this;
            java.lang.String r0 = r0.I1()
            r1.o0(r0)
            return
    }

    public java.lang.String I1() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f67370b
            java.lang.String r0 = r0.getName()
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.String f1() {
            r0 = this;
            java.lang.String r0 = r0.I1()
            return r0
    }

    @Override // p303od.g
    public final p303od.g h1(int r2) {
            r1 = this;
            Ad.m r1 = r1.f436j
            if (r2 < 0) goto Ld
            od.g[] r1 = r1.f441b
            int r0 = r1.length
            if (r2 < r0) goto La
            goto L10
        La:
            r1 = r1[r2]
            return r1
        Ld:
            r1.getClass()
        L10:
            r1 = 0
            return r1
    }

    @Override // p303od.g
    public final int i1() {
            r0 = this;
            Ad.m r0 = r0.f436j
            od.g[] r0 = r0.f441b
            int r0 = r0.length
            return r0
    }

    @Override // p303od.g
    public final p303od.g j1(java.lang.Class<?> r5) {
            r4 = this;
            java.lang.Class<?> r0 = r4.f67370b
            if (r5 != r0) goto L5
            return r4
        L5:
            boolean r0 = r5.isInterface()
            if (r0 == 0) goto L1f
            od.g[] r0 = r4.f435h
            if (r0 == 0) goto L1f
            int r1 = r0.length
            r2 = 0
        L11:
            if (r2 >= r1) goto L1f
            r3 = r0[r2]
            od.g r3 = r3.j1(r5)
            if (r3 == 0) goto L1c
            return r3
        L1c:
            int r2 = r2 + 1
            goto L11
        L1f:
            od.g r4 = r4.f434g
            if (r4 == 0) goto L2a
            od.g r4 = r4.j1(r5)
            if (r4 == 0) goto L2a
            return r4
        L2a:
            r4 = 0
            return r4
    }

    @Override // p303od.g
    public Ad.m k1() {
            r0 = this;
            Ad.m r0 = r0.f436j
            return r0
    }

    @Override // p303od.g
    public final java.util.List<p303od.g> n1() {
            r2 = this;
            od.g[] r2 = r2.f435h
            if (r2 != 0) goto L7
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
        L7:
            int r0 = r2.length
            if (r0 == 0) goto L1a
            r1 = 1
            if (r0 == r1) goto L12
            java.util.List r2 = java.util.Arrays.asList(r2)
            return r2
        L12:
            r0 = 0
            r2 = r2[r0]
            java.util.List r2 = java.util.Collections.singletonList(r2)
            return r2
        L1a:
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            return r2
    }

    @Override // p303od.k
    public final void q0(com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r2 = this;
            md.a r0 = new md.a
            com.fasterxml.jackson.core.k r1 = com.fasterxml.jackson.core.k.VALUE_STRING
            r0.<init>(r2, r1)
            r5.e(r3, r0)
            r2.F(r3, r4)
            r5.f(r3, r0)
            return
    }

    @Override // p303od.g
    public p303od.g r1() {
            r0 = this;
            od.g r0 = r0.f434g
            return r0
    }
}
