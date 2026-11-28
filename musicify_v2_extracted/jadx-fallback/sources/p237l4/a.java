package p237l4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f63422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f63423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f63424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f63425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f63426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f63427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f63428h;

    public a(int r1, java.lang.String r2, java.lang.String r3, int r4, int r5, int r6, int r7, byte[] r8) {
            r0 = this;
            r0.<init>()
            r0.f63421a = r1
            r0.f63422b = r2
            r0.f63423c = r3
            r0.f63424d = r4
            r0.f63425e = r5
            r0.f63426f = r6
            r0.f63427g = r7
            r0.f63428h = r8
            return
    }

    public static p237l4.a b(C3.K r10) {
            int r1 = r10.m()
            int r0 = r10.m()
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.US_ASCII
            java.lang.String r0 = r10.y(r0, r2)
            java.lang.String r2 = p509z3.A.n(r0)
            int r0 = r10.m()
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r3 = r10.y(r0, r3)
            int r4 = r10.m()
            int r5 = r10.m()
            int r6 = r10.m()
            int r7 = r10.m()
            int r0 = r10.m()
            byte[] r8 = new byte[r0]
            r9 = 0
            r10.k(r8, r9, r0)
            l4.a r0 = new l4.a
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // z3.z.a
    public final void a(z3.y.a r2) {
            r1 = this;
            byte[] r0 = r1.f63428h
            int r1 = r1.f63421a
            r2.a(r1, r0)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L4f
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<l4.a> r3 = p237l4.a.class
            if (r3 == r2) goto L10
            goto L4f
        L10:
            l4.a r5 = (p237l4.a) r5
            int r2 = r4.f63421a
            int r3 = r5.f63421a
            if (r2 != r3) goto L4f
            java.lang.String r2 = r4.f63422b
            java.lang.String r3 = r5.f63422b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L4f
            java.lang.String r2 = r4.f63423c
            java.lang.String r3 = r5.f63423c
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L4f
            int r2 = r4.f63424d
            int r3 = r5.f63424d
            if (r2 != r3) goto L4f
            int r2 = r4.f63425e
            int r3 = r5.f63425e
            if (r2 != r3) goto L4f
            int r2 = r4.f63426f
            int r3 = r5.f63426f
            if (r2 != r3) goto L4f
            int r2 = r4.f63427g
            int r3 = r5.f63427g
            if (r2 != r3) goto L4f
            byte[] r4 = r4.f63428h
            byte[] r5 = r5.f63428h
            boolean r4 = java.util.Arrays.equals(r4, r5)
            if (r4 == 0) goto L4f
            return r0
        L4f:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r3.f63421a
            int r0 = r0 + r1
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f63422b
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.f63423c
            int r0 = J3.C.a(r0, r1, r2)
            int r2 = r3.f63424d
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.f63425e
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.f63426f
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.f63427g
            int r0 = r0 + r2
            int r0 = r0 * r1
            byte[] r3 = r3.f63428h
            int r3 = java.util.Arrays.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Picture: mimeType="
            r0.<init>(r1)
            java.lang.String r1 = r2.f63422b
            r0.append(r1)
            java.lang.String r1 = ", description="
            r0.append(r1)
            java.lang.String r2 = r2.f63423c
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
