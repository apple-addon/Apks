package p138g6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X5.n f58635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.v f58636b;

    public c(X5.n r1, p178i6.n r2, D1.v r3) {
            r0 = this;
            r0.<init>()
            r0.f58635a = r1
            r0.f58636b = r3
            return
    }

    public static p178i6.o c(p074d6.k r8, p178i6.g r9, g6.b.a r10, p138g6.b.C0694b r11) {
            i6.o r0 = new i6.o
            android.graphics.Bitmap r1 = r11.f58633a
            android.content.Context r2 = r9.f59590a
            android.content.res.Resources r2 = r2.getResources()
            r3 = r1
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            r1.<init>(r2, r3)
            Z5.f r3 = Z5.f.MEMORY_CACHE
            java.lang.String r2 = "coil#disk_cache_key"
            java.util.Map<java.lang.String, java.lang.Object> r11 = r11.f58634b
            java.lang.Object r2 = r11.get(r2)
            boolean r4 = r2 instanceof java.lang.String
            r5 = 0
            if (r4 == 0) goto L22
            java.lang.String r2 = (java.lang.String) r2
            goto L23
        L22:
            r2 = r5
        L23:
            java.lang.String r4 = "coil#is_sampled"
            java.lang.Object r11 = r11.get(r4)
            boolean r4 = r11 instanceof java.lang.Boolean
            if (r4 == 0) goto L30
            r5 = r11
            java.lang.Boolean r5 = (java.lang.Boolean) r5
        L30:
            r11 = 0
            if (r5 == 0) goto L39
            boolean r4 = r5.booleanValue()
            r6 = r4
            goto L3a
        L39:
            r6 = r11
        L3a:
            android.graphics.Bitmap$Config[] r4 = p276n6.g.f65741a
            if (r8 == 0) goto L43
            boolean r8 = r8.f56662g
            if (r8 == 0) goto L43
            r11 = 1
        L43:
            r4 = r10
            r7 = r11
            r5 = r2
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public final p138g6.b.C0694b a(p178i6.g r25, g6.b.a r26, p198j6.g r27, p198j6.f r28) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            i6.b r5 = r1.f59603o
            boolean r5 = r5.a()
            r6 = 0
            if (r5 != 0) goto L17
        L13:
            r16 = r6
            goto L1b2
        L17:
            X5.n r5 = r0.f58635a
            g6.b r5 = r5.d()
            if (r5 == 0) goto L24
            g6.b$b r5 = r5.b(r2)
            goto L25
        L24:
            r5 = r6
        L25:
            if (r5 == 0) goto L13
            android.graphics.Bitmap r7 = r5.f58633a
            android.graphics.Bitmap$Config r8 = r7.getConfig()
            if (r8 != 0) goto L31
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ARGB_8888
        L31:
            boolean r8 = p178i6.n.b(r1, r8)
            java.lang.Object r10 = r1.f59591b
            r11 = 3
            java.lang.String r12 = "MemoryCacheService"
            D1.v r0 = r0.f58636b
            if (r8 != 0) goto L57
            if (r0 == 0) goto L54
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            java.lang.String r2 = ": Cached bitmap is hardware-backed, which is incompatible with the request."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.h(r12, r11, r1, r6)
        L54:
            r9 = 0
            goto L1ad
        L57:
            java.lang.String r8 = "coil#is_sampled"
            java.util.Map<java.lang.String, java.lang.Object> r13 = r5.f58634b
            java.lang.Object r8 = r13.get(r8)
            boolean r13 = r8 instanceof java.lang.Boolean
            if (r13 == 0) goto L66
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            goto L67
        L66:
            r8 = r6
        L67:
            if (r8 == 0) goto L6e
            boolean r8 = r8.booleanValue()
            goto L6f
        L6e:
            r8 = 0
        L6f:
            j6.g r13 = p198j6.g.f60224c
            boolean r13 = r3.equals(r13)
            if (r13 == 0) goto L93
            if (r8 == 0) goto L90
            if (r0 == 0) goto L54
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            java.lang.String r2 = ": Requested original size, but cached image is sampled."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.h(r12, r11, r1, r6)
            goto L54
        L90:
            r14 = 1
            goto L1ac
        L93:
            java.lang.String r13 = "coil#transformation_size"
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.f58632b
            java.lang.Object r2 = r2.get(r13)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto La9
            java.lang.String r0 = r3.toString()
            boolean r9 = r2.equals(r0)
            goto L1ad
        La9:
            int r2 = r7.getWidth()
            int r7 = r7.getHeight()
            j6.a r13 = r3.f60225a
            boolean r15 = r13 instanceof p198j6.a.C0719a
            r9 = 2147483647(0x7fffffff, float:NaN)
            if (r15 == 0) goto Lc0
            r15 = r13
            j6.a$a r15 = (p198j6.a.C0719a) r15
            int r15 = r15.f60219a
            goto Lc1
        Lc0:
            r15 = r9
        Lc1:
            j6.a r3 = r3.f60226b
            boolean r6 = r3 instanceof p198j6.a.C0719a
            if (r6 == 0) goto Lcd
            r6 = r3
            j6.a$a r6 = (p198j6.a.C0719a) r6
            int r6 = r6.f60219a
            goto Lce
        Lcd:
            r6 = r9
        Lce:
            double r17 = Z5.h.a(r2, r7, r15, r6, r4)
            boolean r1 = p276n6.f.a(r1)
            r19 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r1 == 0) goto L104
            int r9 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r9 <= 0) goto Le3
            r21 = r19
        Le0:
            r23 = r12
            goto Le6
        Le3:
            r21 = r17
            goto Le0
        Le6:
            double r11 = (double) r15
            double r14 = (double) r2
            double r14 = r14 * r21
            double r11 = r11 - r14
            double r11 = java.lang.Math.abs(r11)
            int r9 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r9 <= 0) goto L90
            double r11 = (double) r6
            double r14 = (double) r7
            double r21 = r21 * r14
            double r11 = r11 - r21
            double r11 = java.lang.Math.abs(r11)
            int r6 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r6 > 0) goto L102
            goto L90
        L102:
            r14 = 1
            goto L125
        L104:
            r23 = r12
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r15 == r11) goto L10c
            if (r15 != r9) goto L10e
        L10c:
            r14 = 1
            goto L116
        L10e:
            int r15 = r15 - r2
            int r12 = java.lang.Math.abs(r15)
            r14 = 1
            if (r12 > r14) goto L125
        L116:
            if (r6 == r11) goto L1ac
            if (r6 != r9) goto L11c
            goto L1ac
        L11c:
            int r6 = r6 - r7
            int r6 = java.lang.Math.abs(r6)
            if (r6 > r14) goto L125
            goto L1ac
        L125:
            int r6 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            java.lang.String r9 = ")."
            java.lang.String r11 = ": Cached image's request size ("
            java.lang.String r12 = ", "
            if (r6 != 0) goto L132
        L12f:
            r6 = r23
            goto L16e
        L132:
            if (r1 != 0) goto L12f
            if (r0 == 0) goto L54
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            r1.append(r11)
            r1.append(r2)
            r1.append(r12)
            r1.append(r7)
            java.lang.String r2 = ") does not exactly match the requested size ("
            r1.append(r2)
            r1.append(r13)
            r1.append(r12)
            r1.append(r3)
            r1.append(r12)
            r1.append(r4)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            r6 = r23
            r2 = 0
            r3 = 3
            r0.h(r6, r3, r1, r2)
            goto L54
        L16e:
            int r1 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r1 <= 0) goto L1ac
            if (r8 == 0) goto L1ac
            if (r0 == 0) goto L54
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            r1.append(r11)
            r1.append(r2)
            r1.append(r12)
            r1.append(r7)
            java.lang.String r2 = ") is smaller than the requested size ("
            r1.append(r2)
            r1.append(r13)
            r1.append(r12)
            r1.append(r3)
            r1.append(r12)
            r1.append(r4)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            r2 = 0
            r3 = 3
            r0.h(r6, r3, r1, r2)
            goto L54
        L1ac:
            r9 = r14
        L1ad:
            if (r9 == 0) goto L1b0
            return r5
        L1b0:
            r16 = 0
        L1b2:
            return r16
    }

    public final g6.b.a b(p178i6.g r7, java.lang.Object r8, p178i6.k r9, X5.c r10) {
            r6 = this;
            X5.n r6 = r6.f58635a
            X5.b r6 = r6.f25841h
            java.util.List<kotlin.Pair<e6.b<? extends java.lang.Object>, java.lang.Class<? extends java.lang.Object>>> r6 = r6.f25791c
            int r10 = r6.size()
            r0 = 0
            r1 = r0
        Lc:
            r2 = 0
            if (r1 >= r10) goto L3a
            java.lang.Object r3 = r6.get(r1)
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r4 = r3.component1()
            e6.b r4 = (p096e6.b) r4
            java.lang.Object r3 = r3.component2()
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.Class r5 = r8.getClass()
            boolean r3 = r3.isAssignableFrom(r5)
            if (r3 == 0) goto L37
            java.lang.String r3 = "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>"
            kotlin.jvm.internal.l.e(r4, r3)
            java.lang.String r3 = r4.a(r8, r9)
            if (r3 == 0) goto L37
            goto L3b
        L37:
            int r1 = r1 + 1
            goto Lc
        L3a:
            r3 = r2
        L3b:
            if (r3 != 0) goto L3e
            return r2
        L3e:
            i6.l r6 = r7.f59612y
            java.util.Map<java.lang.String, i6.l$b> r6 = r6.f59651a
            boolean r8 = r6.isEmpty()
            bi.y r10 = p042bi.y.f36259a
            if (r8 == 0) goto L4c
            r8 = r10
            goto L77
        L4c:
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L59:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L77
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            i6.l$b r2 = (i6.l.b) r2
            java.lang.String r2 = r2.f59654b
            if (r2 == 0) goto L59
            java.lang.Object r1 = r1.getKey()
            r8.put(r1, r2)
            goto L59
        L77:
            java.util.List<l6.c> r6 = r7.f59596g
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L8b
            boolean r7 = r8.isEmpty()
            if (r7 == 0) goto L8b
            g6.b$a r6 = new g6.b$a
            r6.<init>(r3, r10)
            return r6
        L8b:
            java.util.LinkedHashMap r7 = p042bi.H.B(r8)
            r8 = r6
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto Lbf
            int r8 = r6.size()
        L9c:
            if (r0 >= r8) goto Lb4
            java.lang.Object r10 = r6.get(r0)
            l6.c r10 = (p238l6.c) r10
            java.lang.String r1 = "coil#transformation_"
            java.lang.String r1 = F9.c.a(r0, r1)
            java.lang.String r10 = r10.a()
            r7.put(r1, r10)
            int r0 = r0 + 1
            goto L9c
        Lb4:
            j6.g r6 = r9.f59639d
            java.lang.String r6 = r6.toString()
            java.lang.String r8 = "coil#transformation_size"
            r7.put(r8, r6)
        Lbf:
            g6.b$a r6 = new g6.b$a
            r6.<init>(r3, r7)
            return r6
    }
}
