package p459wd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements p440vd.c<p459wd.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hd.A.b f82311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public hd.A.a f82312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f82313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p440vd.b f82314d;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82315a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f82316b = null;

        static {
                hd.A$b[] r0 = hd.A.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                wd.i.a.f82316b = r0
                r1 = 1
                hd.A$b r2 = hd.A.b.CLASS     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = wd.i.a.f82316b     // Catch: java.lang.NoSuchFieldError -> L1d
                hd.A$b r3 = hd.A.b.MINIMAL_CLASS     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                r2 = 3
                int[] r3 = wd.i.a.f82316b     // Catch: java.lang.NoSuchFieldError -> L28
                hd.A$b r4 = hd.A.b.NAME     // Catch: java.lang.NoSuchFieldError -> L28
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                r3 = 4
                int[] r4 = wd.i.a.f82316b     // Catch: java.lang.NoSuchFieldError -> L33
                hd.A$b r5 = hd.A.b.NONE     // Catch: java.lang.NoSuchFieldError -> L33
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r4[r5] = r3     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                r4 = 5
                int[] r5 = wd.i.a.f82316b     // Catch: java.lang.NoSuchFieldError -> L3e
                hd.A$b r6 = hd.A.b.CUSTOM     // Catch: java.lang.NoSuchFieldError -> L3e
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r5[r6] = r4     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                hd.A$a[] r5 = hd.A.a.values()
                int r5 = r5.length
                int[] r5 = new int[r5]
                wd.i.a.f82315a = r5
                hd.A$a r6 = hd.A.a.WRAPPER_ARRAY     // Catch: java.lang.NoSuchFieldError -> L4f
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4f
                r5[r6] = r1     // Catch: java.lang.NoSuchFieldError -> L4f
            L4f:
                int[] r1 = wd.i.a.f82315a     // Catch: java.lang.NoSuchFieldError -> L59
                hd.A$a r5 = hd.A.a.PROPERTY     // Catch: java.lang.NoSuchFieldError -> L59
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L59
                r1[r5] = r0     // Catch: java.lang.NoSuchFieldError -> L59
            L59:
                int[] r0 = wd.i.a.f82315a     // Catch: java.lang.NoSuchFieldError -> L63
                hd.A$a r1 = hd.A.a.WRAPPER_OBJECT     // Catch: java.lang.NoSuchFieldError -> L63
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L63
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L63
            L63:
                int[] r0 = wd.i.a.f82315a     // Catch: java.lang.NoSuchFieldError -> L6d
                hd.A$a r1 = hd.A.a.EXTERNAL_PROPERTY     // Catch: java.lang.NoSuchFieldError -> L6d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6d
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L6d
            L6d:
                int[] r0 = wd.i.a.f82315a     // Catch: java.lang.NoSuchFieldError -> L77
                hd.A$a r1 = hd.A.a.EXISTING_PROPERTY     // Catch: java.lang.NoSuchFieldError -> L77
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L77
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L77
            L77:
                return
        }
    }

    @Override // p440vd.c
    public final p459wd.l a(p303od.u r10, p303od.g r11, java.util.ArrayList r12) {
            r9 = this;
            hd.A$b r0 = r9.f82311a
            hd.A$b r1 = hd.A.b.NONE
            r2 = 0
            if (r0 != r1) goto L8
            goto L10
        L8:
            java.lang.Class<?> r0 = r11.f67370b
            boolean r0 = r0.isPrimitive()
            if (r0 == 0) goto L11
        L10:
            return r2
        L11:
            vd.b r0 = r9.f82314d
            r1 = 1
            r3 = 4
            r4 = 3
            r5 = 2
            if (r0 == 0) goto L1b
            goto L9a
        L1b:
            hd.A$b r0 = r9.f82311a
            if (r0 == 0) goto Le9
            int[] r6 = wd.i.a.f82316b
            int r0 = r0.ordinal()
            r0 = r6[r0]
            if (r0 == r1) goto L91
            if (r0 == r5) goto L87
            if (r0 == r4) goto L47
            if (r0 != r3) goto L31
            r0 = r2
            goto L9a
        L31:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Do not know how to construct standard type id resolver for idType: "
            r11.<init>(r12)
            hd.A$b r9 = r9.f82311a
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r10.<init>(r9)
            throw r10
        L47:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r12 == 0) goto L80
            java.util.Iterator r12 = r12.iterator()
        L52:
            boolean r6 = r12.hasNext()
            if (r6 == 0) goto L80
            java.lang.Object r6 = r12.next()
            vd.a r6 = (p440vd.a) r6
            java.lang.Class<?> r7 = r6.f77660a
            java.lang.String r6 = r6.f77662c
            if (r6 == 0) goto L65
            goto L78
        L65:
            java.lang.String r6 = r7.getName()
            r8 = 46
            int r8 = r6.lastIndexOf(r8)
            if (r8 >= 0) goto L72
            goto L78
        L72:
            int r8 = r8 + 1
            java.lang.String r6 = r6.substring(r8)
        L78:
            java.lang.String r7 = r7.getName()
            r0.put(r7, r6)
            goto L52
        L80:
            wd.k r12 = new wd.k
            r12.<init>(r10, r11, r0, r2)
            r0 = r12
            goto L9a
        L87:
            wd.g r0 = new wd.g
            qd.a r10 = r10.f74283b
            Ad.n r10 = r10.f74271c
            r0.<init>(r11, r10)
            goto L9a
        L91:
            wd.f r0 = new wd.f
            qd.a r10 = r10.f74283b
            Ad.n r10 = r10.f74271c
            r0.<init>(r11, r10)
        L9a:
            int[] r10 = wd.i.a.f82315a
            hd.A$a r11 = r9.f82312b
            int r11 = r11.ordinal()
            r10 = r10[r11]
            if (r10 == r1) goto Le3
            if (r10 == r5) goto Ldb
            if (r10 == r4) goto Ld5
            if (r10 == r3) goto Lcd
            r11 = 5
            if (r10 != r11) goto Lb7
            wd.b r10 = new wd.b
            java.lang.String r9 = r9.f82313c
            r10.<init>(r0, r2, r9)
            return r10
        Lb7:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Do not know how to construct standard type serializer for inclusion type: "
            r11.<init>(r12)
            hd.A$a r9 = r9.f82312b
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r10.<init>(r9)
            throw r10
        Lcd:
            wd.c r10 = new wd.c
            java.lang.String r9 = r9.f82313c
            r10.<init>(r0, r2, r9)
            return r10
        Ld5:
            wd.e r9 = new wd.e
            r9.<init>(r0, r2)
            return r9
        Ldb:
            wd.d r10 = new wd.d
            java.lang.String r9 = r9.f82313c
            r10.<init>(r0, r2, r9)
            return r10
        Le3:
            wd.a r9 = new wd.a
            r9.<init>(r0, r2)
            return r9
        Le9:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Cannot build, 'init()' not yet called"
            r9.<init>(r10)
            throw r9
    }

    @Override // p440vd.c
    public final p459wd.i b(hd.A.b r1, p440vd.b r2) {
            r0 = this;
            if (r1 == 0) goto Ld
            r0.f82311a = r1
            r0.f82314d = r2
            java.lang.String r1 = r1.a()
            r0.f82313c = r1
            return r0
        Ld:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "idType cannot be null"
            r0.<init>(r1)
            throw r0
    }
}
