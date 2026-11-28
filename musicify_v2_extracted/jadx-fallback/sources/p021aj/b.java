package p021aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final aj.b.a f29136A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final aj.b.a f29137B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final aj.b.a f29138C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final aj.b.a f29139D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final aj.b.a f29140E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final aj.b.a f29141F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final aj.b.a f29142G = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final aj.b.a f29143H = null;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final aj.b.a f29144I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final aj.b.a f29145J = null;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final aj.b.a f29146K = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final aj.b.a f29147L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final aj.b.a f29148M = null;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final aj.b.a f29149N = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj.b.a f29150a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final aj.b.a f29151b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final aj.b.a f29152c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p021aj.b.C0336b f29153d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p021aj.b.C0336b f29154e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p021aj.b.C0336b f29155f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final aj.b.a f29156g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final aj.b.a f29157h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final aj.b.a f29158i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final aj.b.a f29159j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final aj.b.a f29160k = null;
    public static final aj.b.a l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final aj.b.a f29161m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final aj.b.a f29162n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final aj.b.a f29163o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p021aj.b.C0336b f29164p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final aj.b.a f29165q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final aj.b.a f29166r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final aj.b.a f29167s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final aj.b.a f29168t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final aj.b.a f29169u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final aj.b.a f29170v = null;
    public static final aj.b.a w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final aj.b.a f29171x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final aj.b.a f29172y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final aj.b.a f29173z = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends aj.b.c<java.lang.Boolean> {
        public final java.lang.Boolean c(int r2) {
                r1 = this;
                int r1 = r1.f29175a
                r0 = 1
                int r1 = r0 << r1
                r1 = r1 & r2
                if (r1 == 0) goto L9
                goto La
            L9:
                r0 = 0
            La:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: aj.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0336b<E extends ej.i.a> extends aj.b.c<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E[] f29174c;

        public C0336b(int r5, E[] r6) {
                r4 = this;
                if (r6 == 0) goto L33
                int r0 = r6.length
                r1 = 1
                int r0 = r0 - r1
                if (r0 != 0) goto L8
                goto L12
            L8:
                r2 = 31
            La:
                if (r2 < 0) goto L1b
                int r3 = r1 << r2
                r3 = r3 & r0
                if (r3 == 0) goto L18
                int r1 = r1 + r2
            L12:
                r4.<init>(r5, r1)
                r4.f29174c = r6
                return
            L18:
                int r2 = r2 + (-1)
                goto La
            L1b:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r0 = "Empty enum: "
                r5.<init>(r0)
                java.lang.Class r6 = r6.getClass()
                r5.append(r6)
                java.lang.String r5 = r5.toString()
                r4.<init>(r5)
                throw r4
            L33:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r5 = "Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null"
                r4.<init>(r5)
                throw r4
        }

        public final java.lang.Object c(int r5) {
                r4 = this;
                int r0 = r4.f29176b
                r1 = 1
                int r0 = r1 << r0
                int r0 = r0 - r1
                int r1 = r4.f29175a
                int r0 = r0 << r1
                r5 = r5 & r0
                int r5 = r5 >> r1
                E extends ej.i$a[] r4 = r4.f29174c
                int r0 = r4.length
                r1 = 0
            Lf:
                if (r1 >= r0) goto L1d
                r2 = r4[r1]
                int r3 = r2.getNumber()
                if (r3 != r5) goto L1a
                return r2
            L1a:
                int r1 = r1 + 1
                goto Lf
            L1d:
                r4 = 0
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29176b;

        public c(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f29175a = r1
                r0.f29176b = r2
                return
        }

        public static aj.b.a a(aj.b.c<?> r2) {
                int r0 = r2.f29175a
                int r2 = r2.f29176b
                int r0 = r0 + r2
                aj.b$a r2 = new aj.b$a
                r1 = 1
                r2.<init>(r0, r1)
                return r2
        }

        public static aj.b.a b() {
                aj.b$a r0 = new aj.b$a
                r1 = 1
                r2 = 0
                r0.<init>(r2, r1)
                return r0
        }
    }

    static {
            aj.b$a r0 = aj.b.c.b()
            p021aj.b.f29150a = r0
            aj.b$a r0 = aj.b.c.a(r0)
            p021aj.b.f29151b = r0
            aj.b$a r0 = aj.b.c.b()
            p021aj.b.f29152c = r0
            Yi.w[] r1 = Yi.w.values()
            int r2 = r0.f29175a
            int r3 = r0.f29176b
            int r2 = r2 + r3
            aj.b$b r3 = new aj.b$b
            r3.<init>(r2, r1)
            p021aj.b.f29153d = r3
            Yi.j[] r1 = Yi.j.values()
            int r4 = r3.f29176b
            int r2 = r2 + r4
            aj.b$b r4 = new aj.b$b
            r4.<init>(r2, r1)
            p021aj.b.f29154e = r4
            Yi.b$c[] r1 = Yi.b.c.values()
            int r5 = r4.f29176b
            int r6 = r2 + r5
            aj.b$b r7 = new aj.b$b
            r7.<init>(r6, r1)
            p021aj.b.f29155f = r7
            aj.b$a r1 = aj.b.c.a(r7)
            p021aj.b.f29156g = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29157h = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29158i = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29159j = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29160k = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.l = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29161m = r1
            aj.b$a r1 = aj.b.c.a(r3)
            p021aj.b.f29162n = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29163o = r1
            Yi.i[] r1 = Yi.i.values()
            int r2 = r2 + r5
            aj.b$b r3 = new aj.b$b
            r3.<init>(r2, r1)
            p021aj.b.f29164p = r3
            aj.b$a r1 = aj.b.c.a(r3)
            p021aj.b.f29165q = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29166r = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29167s = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29168t = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29169u = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29170v = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.w = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29171x = r1
            aj.b$a r1 = aj.b.c.a(r3)
            p021aj.b.f29172y = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29173z = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29136A = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29137B = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29138C = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29139D = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29140E = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29141F = r1
            aj.b$a r1 = aj.b.c.a(r1)
            p021aj.b.f29142G = r1
            aj.b$a r0 = aj.b.c.a(r0)
            p021aj.b.f29143H = r0
            aj.b$a r0 = aj.b.c.a(r0)
            p021aj.b.f29144I = r0
            aj.b$a r0 = aj.b.c.a(r0)
            p021aj.b.f29145J = r0
            aj.b$a r0 = aj.b.c.a(r4)
            p021aj.b.f29146K = r0
            aj.b$a r0 = aj.b.c.a(r0)
            p021aj.b.f29147L = r0
            aj.b$a r0 = aj.b.c.a(r0)
            p021aj.b.f29148M = r0
            aj.b$a r0 = aj.b.c.b()
            p021aj.b.f29149N = r0
            return
    }

    public static /* synthetic */ void a(int r5) {
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 1
            r2 = 0
            r3 = 2
            if (r5 == r1) goto L2b
            if (r5 == r3) goto L26
            r4 = 5
            if (r5 == r4) goto L2b
            r4 = 6
            if (r5 == r4) goto L21
            r4 = 8
            if (r5 == r4) goto L2b
            r4 = 9
            if (r5 == r4) goto L21
            r4 = 11
            if (r5 == r4) goto L2b
            java.lang.String r4 = "visibility"
            r0[r2] = r4
            goto L2f
        L21:
            java.lang.String r4 = "memberKind"
            r0[r2] = r4
            goto L2f
        L26:
            java.lang.String r4 = "kind"
            r0[r2] = r4
            goto L2f
        L2b:
            java.lang.String r4 = "modality"
            r0[r2] = r4
        L2f:
            java.lang.String r2 = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags"
            r0[r1] = r2
            switch(r5) {
                case 3: goto L4a;
                case 4: goto L45;
                case 5: goto L45;
                case 6: goto L45;
                case 7: goto L40;
                case 8: goto L40;
                case 9: goto L40;
                case 10: goto L3b;
                case 11: goto L3b;
                default: goto L36;
            }
        L36:
            java.lang.String r5 = "getClassFlags"
            r0[r3] = r5
            goto L4e
        L3b:
            java.lang.String r5 = "getAccessorFlags"
            r0[r3] = r5
            goto L4e
        L40:
            java.lang.String r5 = "getPropertyFlags"
            r0[r3] = r5
            goto L4e
        L45:
            java.lang.String r5 = "getFunctionFlags"
            r0[r3] = r5
            goto L4e
        L4a:
            java.lang.String r5 = "getConstructorFlags"
            r0[r3] = r5
        L4e:
            java.lang.String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r5 = java.lang.String.format(r5, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
    }
}
