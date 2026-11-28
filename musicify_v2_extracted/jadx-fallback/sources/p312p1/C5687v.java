package p312p1;

/* JADX INFO: renamed from: p1.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5687v {

    /* JADX INFO: renamed from: p1.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68043a = null;

        static {
                y1.a[] r0 = p487y1.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                y1.a r1 = p487y1.a.On     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                y1.a r1 = p487y1.a.Off     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                y1.a r1 = p487y1.a.Indeterminate     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                p312p1.C5687v.a.f68043a = r0
                return
        }
    }

    public static final boolean a(p447w1.y r1) {
            w1.q r1 = r1.k()
            w1.K<kotlin.Unit> r0 = p447w1.D.f80074i
            F.K<w1.K<?>, java.lang.Object> r1 = r1.f80178a
            boolean r1 = r1.b(r0)
            r1 = r1 ^ 1
            return r1
    }

    public static final boolean b(p447w1.y r3, android.content.res.Resources r4) {
            w1.q r0 = r3.f80189d
            w1.K<java.util.List<java.lang.String>> r1 = p447w1.D.f80066a
            java.lang.Object r0 = p447w1.r.a(r0, r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L13
            java.lang.Object r0 = p042bi.v.d0(r0)
            java.lang.String r0 = (java.lang.String) r0
            goto L14
        L13:
            r0 = 0
        L14:
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L2d
            z1.c r0 = f(r3)
            if (r0 != 0) goto L2d
            java.lang.String r4 = e(r3, r4)
            if (r4 != 0) goto L2d
            boolean r4 = d(r3)
            if (r4 == 0) goto L2b
            goto L2d
        L2b:
            r4 = r2
            goto L2e
        L2d:
            r4 = r1
        L2e:
            boolean r0 = p447w1.C.c(r3)
            if (r0 != 0) goto L43
            w1.q r0 = r3.f80189d
            boolean r0 = r0.f80180c
            if (r0 != 0) goto L42
            boolean r3 = r3.o()
            if (r3 == 0) goto L43
            if (r4 == 0) goto L43
        L42:
            return r1
        L43:
            return r2
    }

    public static final p291o1.E c(p291o1.E r1, p308oi.l<? super p291o1.E, java.lang.Boolean> r2) {
            o1.E r1 = r1.H()
        L4:
            if (r1 == 0) goto L18
            java.lang.Object r0 = r2.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L13
            return r1
        L13:
            o1.E r1 = r1.H()
            goto L4
        L18:
            r1 = 0
            return r1
    }

    public static final boolean d(p447w1.y r4) {
            w1.q r0 = r4.f80189d
            w1.K<y1.a> r1 = p447w1.D.f80059J
            java.lang.Object r0 = p447w1.r.a(r0, r1)
            y1.a r0 = (p487y1.a) r0
            w1.K<w1.l> r1 = p447w1.D.f80088y
            w1.q r4 = r4.f80189d
            java.lang.Object r1 = p447w1.r.a(r4, r1)
            w1.l r1 = (p447w1.C6557l) r1
            r2 = 1
            if (r0 == 0) goto L19
            r0 = r2
            goto L1a
        L19:
            r0 = 0
        L1a:
            w1.K<java.lang.Boolean> r3 = p447w1.D.f80058I
            java.lang.Object r4 = p447w1.r.a(r4, r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 == 0) goto L2e
            if (r1 != 0) goto L27
            goto L2d
        L27:
            r4 = 4
            int r1 = r1.f80145a
            if (r1 != r4) goto L2d
            goto L2e
        L2d:
            return r2
        L2e:
            return r0
    }

    public static final java.lang.String e(p447w1.y r7, android.content.res.Resources r8) {
            w1.q r0 = r7.f80189d
            w1.K<java.lang.String> r1 = p447w1.D.f80067b
            java.lang.Object r0 = p447w1.r.a(r0, r1)
            w1.K<y1.a> r1 = p447w1.D.f80059J
            w1.q r2 = r7.f80189d
            java.lang.Object r1 = p447w1.r.a(r2, r1)
            y1.a r1 = (p487y1.a) r1
            w1.K<w1.l> r3 = p447w1.D.f80088y
            java.lang.Object r3 = p447w1.r.a(r2, r3)
            w1.l r3 = (p447w1.C6557l) r3
            r4 = 1
            if (r1 == 0) goto L5e
            int[] r5 = p312p1.C5687v.a.f68043a
            int r1 = r1.ordinal()
            r1 = r5[r1]
            r5 = 2
            if (r1 == r4) goto L4e
            if (r1 == r5) goto L3d
            r5 = 3
            if (r1 != r5) goto L37
            if (r0 != 0) goto L5e
            r0 = 2132018610(0x7f1405b2, float:1.9675532E38)
            java.lang.String r0 = r8.getString(r0)
            goto L5e
        L37:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L3d:
            if (r3 != 0) goto L40
            goto L5e
        L40:
            int r1 = r3.f80145a
            if (r1 != r5) goto L5e
            if (r0 != 0) goto L5e
            r0 = 2132019918(0x7f140ace, float:1.9678184E38)
            java.lang.String r0 = r8.getString(r0)
            goto L5e
        L4e:
            if (r3 != 0) goto L51
            goto L5e
        L51:
            int r1 = r3.f80145a
            if (r1 != r5) goto L5e
            if (r0 != 0) goto L5e
            r0 = 2132019919(0x7f140acf, float:1.9678186E38)
            java.lang.String r0 = r8.getString(r0)
        L5e:
            w1.K<java.lang.Boolean> r1 = p447w1.D.f80058I
            java.lang.Object r1 = p447w1.r.a(r2, r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L88
            boolean r1 = r1.booleanValue()
            if (r3 != 0) goto L6f
            goto L75
        L6f:
            r5 = 4
            int r3 = r3.f80145a
            if (r3 != r5) goto L75
            goto L88
        L75:
            if (r0 != 0) goto L88
            if (r1 == 0) goto L81
            r0 = 2132019472(0x7f140910, float:1.967728E38)
            java.lang.String r0 = r8.getString(r0)
            goto L88
        L81:
            r0 = 2132019096(0x7f140798, float:1.9676517E38)
            java.lang.String r0 = r8.getString(r0)
        L88:
            w1.K<w1.k> r1 = p447w1.D.f80068c
            java.lang.Object r1 = p447w1.r.a(r2, r1)
            w1.k r1 = (p447w1.C6556k) r1
            if (r1 == 0) goto L114
            w1.k r3 = p447w1.C6556k.f80141d
            if (r1 == r3) goto L10b
            if (r0 != 0) goto L114
            ui.a r0 = r1.f80143b
            float r3 = r0.f76975b
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            float r3 = r3.floatValue()
            float r5 = r0.f76974a
            java.lang.Float r6 = java.lang.Float.valueOf(r5)
            float r6 = r6.floatValue()
            float r3 = r3 - r6
            r6 = 0
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto Lb6
            r1 = r6
            goto Ld5
        Lb6:
            java.lang.Float r3 = java.lang.Float.valueOf(r5)
            float r3 = r3.floatValue()
            float r1 = r1.f80142a
            float r1 = r1 - r3
            float r0 = r0.f76975b
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r0 = r0.floatValue()
            java.lang.Float r3 = java.lang.Float.valueOf(r5)
            float r3 = r3.floatValue()
            float r0 = r0 - r3
            float r1 = r1 / r0
        Ld5:
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lda
            r1 = r6
        Lda:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r3 <= 0) goto Le1
            r1 = r0
        Le1:
            int r3 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r3 != 0) goto Le7
            r0 = 0
            goto Lfb
        Le7:
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r3 = 100
            if (r0 != 0) goto Lef
            r0 = r3
            goto Lfb
        Lef:
            float r0 = (float) r3
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            r1 = 99
            int r0 = p425ui.j.h(r0, r4, r1)
        Lfb:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2132019994(0x7f140b1a, float:1.9678339E38)
            java.lang.String r0 = r8.getString(r1, r0)
            goto L114
        L10b:
            if (r0 != 0) goto L114
            r0 = 2132018609(0x7f1405b1, float:1.967553E38)
            java.lang.String r0 = r8.getString(r0)
        L114:
            w1.K<z1.c> r1 = p447w1.D.f80055F
            F.K<w1.K<?>, java.lang.Object> r3 = r2.f80178a
            boolean r3 = r3.b(r1)
            if (r3 == 0) goto L165
            w1.y r0 = new w1.y
            O0.i$c r3 = r7.f80186a
            o1.E r7 = r7.f80188c
            r0.<init>(r3, r4, r7, r2)
            w1.q r7 = r0.k()
            w1.K<java.util.List<java.lang.String>> r0 = p447w1.D.f80066a
            java.lang.Object r0 = p447w1.r.a(r7, r0)
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L13b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15a
        L13b:
            w1.K<java.util.List<z1.c>> r0 = p447w1.D.f80051B
            java.lang.Object r0 = p447w1.r.a(r7, r0)
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L14b
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15a
        L14b:
            java.lang.Object r7 = p447w1.r.a(r7, r1)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            if (r7 == 0) goto L15d
            int r7 = r7.length()
            if (r7 != 0) goto L15a
            goto L15d
        L15a:
            r7 = 0
        L15b:
            r0 = r7
            goto L165
        L15d:
            r7 = 2132019917(0x7f140acd, float:1.9678182E38)
            java.lang.String r7 = r8.getString(r7)
            goto L15b
        L165:
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public static final p507z1.C7015c f(p447w1.y r2) {
            w1.q r0 = r2.f80189d
            w1.K<java.util.List<java.lang.String>> r1 = p447w1.D.f80066a
            w1.K<z1.c> r1 = p447w1.D.f80055F
            java.lang.Object r0 = p447w1.r.a(r0, r1)
            z1.c r0 = (p507z1.C7015c) r0
            w1.K<java.util.List<z1.c>> r1 = p447w1.D.f80051B
            w1.q r2 = r2.f80189d
            java.lang.Object r2 = p447w1.r.a(r2, r1)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L1f
            java.lang.Object r2 = p042bi.v.d0(r2)
            z1.c r2 = (p507z1.C7015c) r2
            goto L20
        L1f:
            r2 = 0
        L20:
            if (r0 != 0) goto L23
            return r2
        L23:
            return r0
    }
}
