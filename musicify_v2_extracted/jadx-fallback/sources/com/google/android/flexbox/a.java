package com.google.android.flexbox;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ud.a f52687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean[] f52688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f52689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f52690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f52691e;

    /* JADX INFO: renamed from: com.google.android.flexbox.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0628a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.List<Ud.c> f52692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52693b;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements java.lang.Comparable<com.google.android.flexbox.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f52695b;

        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // java.lang.Comparable
        public final int compareTo(com.google.android.flexbox.a.b r3) {
                r2 = this;
                com.google.android.flexbox.a$b r3 = (com.google.android.flexbox.a.b) r3
                int r0 = r2.f52695b
                int r1 = r3.f52695b
                if (r0 == r1) goto La
                int r0 = r0 - r1
                return r0
            La:
                int r2 = r2.f52694a
                int r3 = r3.f52694a
                int r2 = r2 - r3
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Order{order="
                r0.<init>(r1)
                int r1 = r2.f52695b
                r0.append(r1)
                java.lang.String r1 = ", index="
                r0.append(r1)
                int r2 = r2.f52694a
                r1 = 125(0x7d, float:1.75E-43)
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    public a(Ud.a r1) {
            r0 = this;
            r0.<init>()
            r0.f52687a = r1
            return
    }

    public static java.util.ArrayList e(int r3, int r4, java.util.List r5) {
            int r3 = r3 - r4
            int r3 = r3 / 2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            Ud.c r0 = new Ud.c
            r0.<init>()
            r0.f22633g = r3
            int r3 = r5.size()
            r1 = 0
        L14:
            if (r1 >= r3) goto L32
            if (r1 != 0) goto L1b
            r4.add(r0)
        L1b:
            java.lang.Object r2 = r5.get(r1)
            Ud.c r2 = (Ud.c) r2
            r4.add(r2)
            int r2 = r5.size()
            int r2 = r2 + (-1)
            if (r1 != r2) goto L2f
            r4.add(r0)
        L2f:
            int r1 = r1 + 1
            goto L14
        L32:
            return r4
    }

    public static int[] r(int r3, java.util.ArrayList r4, android.util.SparseIntArray r5) {
            java.util.Collections.sort(r4)
            r5.clear()
            int[] r3 = new int[r3]
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
        Ld:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r4.next()
            com.google.android.flexbox.a$b r1 = (com.google.android.flexbox.a.b) r1
            int r2 = r1.f52694a
            r3[r0] = r2
            int r1 = r1.f52695b
            r5.append(r2, r1)
            int r0 = r0 + 1
            goto Ld
        L25:
            return r3
    }

    public final void a(java.util.List<Ud.c> r1, Ud.c r2, int r3, int r4) {
            r0 = this;
            r2.f22638m = r4
            Ud.a r0 = r0.f52687a
            r0.i(r2)
            r2.f22641p = r3
            r1.add(r2)
            return
    }

    public final void b(com.google.android.flexbox.a.C0628a r28, int r29, int r30, int r31, int r32, int r33, java.util.List<Ud.c> r34) {
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r33
            Ud.a r5 = r0.f52687a
            boolean r6 = r5.l()
            int r7 = android.view.View.MeasureSpec.getMode(r2)
            int r8 = android.view.View.MeasureSpec.getSize(r2)
            if (r34 != 0) goto L20
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            goto L22
        L20:
            r9 = r34
        L22:
            r1.f52692a = r9
            r11 = -1
            if (r4 != r11) goto L29
            r13 = 1
            goto L2a
        L29:
            r13 = 0
        L2a:
            if (r6 == 0) goto L31
            int r14 = r5.getPaddingStart()
            goto L35
        L31:
            int r14 = r5.getPaddingTop()
        L35:
            if (r6 == 0) goto L3c
            int r15 = r5.getPaddingEnd()
            goto L40
        L3c:
            int r15 = r5.getPaddingBottom()
        L40:
            if (r6 == 0) goto L47
            int r16 = r5.getPaddingTop()
            goto L4b
        L47:
            int r16 = r5.getPaddingStart()
        L4b:
            if (r6 == 0) goto L52
            int r17 = r5.getPaddingBottom()
            goto L56
        L52:
            int r17 = r5.getPaddingEnd()
        L56:
            Ud.c r12 = new Ud.c
            r12.<init>()
            r10 = r32
            r18 = 1
            r12.f22640o = r10
            int r14 = r14 + r15
            r12.f22631e = r14
            int r15 = r5.getFlexItemCount()
            r19 = -2147483648(0xffffffff80000000, float:-0.0)
            r20 = r6
            r32 = r13
            r21 = r19
            r6 = 0
            r11 = 0
            r13 = 0
        L73:
            if (r10 >= r15) goto L38d
            r22 = r15
            android.view.View r15 = r5.j(r10)
            if (r15 != 0) goto L8b
            int r15 = r22 + (-1)
            if (r10 != r15) goto Lac
            int r15 = r12.a()
            if (r15 == 0) goto Lac
            r0.a(r9, r12, r10, r11)
            goto Lac
        L8b:
            int r1 = r15.getVisibility()
            r4 = 8
            if (r1 != r4) goto Lb4
            int r1 = r12.f22635i
            int r1 = r1 + 1
            r12.f22635i = r1
            int r1 = r12.f22634h
            int r1 = r1 + 1
            r12.f22634h = r1
            int r15 = r22 + (-1)
            if (r10 != r15) goto Lac
            int r1 = r12.a()
            if (r1 == 0) goto Lac
            r0.a(r9, r12, r10, r11)
        Lac:
            r15 = r31
            r2 = r32
            r4 = r33
            goto L392
        Lb4:
            boolean r1 = r15 instanceof android.widget.CompoundButton
            if (r1 == 0) goto Lf6
            r1 = r15
            android.widget.CompoundButton r1 = (android.widget.CompoundButton) r1
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
            Ud.b r4 = (Ud.b) r4
            r23 = r1
            int r1 = r4.A()
            r24 = r14
            int r14 = r4.Y()
            android.graphics.drawable.Drawable r23 = r23.getButtonDrawable()
            if (r23 != 0) goto Ld6
            r25 = 0
            goto Lda
        Ld6:
            int r25 = r23.getMinimumWidth()
        Lda:
            if (r23 != 0) goto Le2
            r23 = 0
        Lde:
            r26 = r9
            r9 = -1
            goto Le7
        Le2:
            int r23 = r23.getMinimumHeight()
            goto Lde
        Le7:
            if (r1 != r9) goto Leb
            r1 = r25
        Leb:
            r4.Q(r1)
            if (r14 != r9) goto Lf2
            r14 = r23
        Lf2:
            r4.D(r14)
            goto Lfa
        Lf6:
            r26 = r9
            r24 = r14
        Lfa:
            android.view.ViewGroup$LayoutParams r1 = r15.getLayoutParams()
            Ud.b r1 = (Ud.b) r1
            int r4 = r1.s()
            r9 = 4
            if (r4 != r9) goto L110
            java.util.ArrayList r4 = r12.f22639n
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r4.add(r9)
        L110:
            if (r20 == 0) goto L117
            int r4 = r1.g()
            goto L11b
        L117:
            int r4 = r1.e()
        L11b:
            float r9 = r1.I()
            r14 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r9 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1))
            if (r9 == 0) goto L133
            r9 = 1073741824(0x40000000, float:2.0)
            if (r7 != r9) goto L133
            float r4 = (float) r8
            float r9 = r1.I()
            float r9 = r9 * r4
            int r4 = java.lang.Math.round(r9)
        L133:
            if (r20 == 0) goto L160
            int r9 = r1.T()
            int r9 = r9 + r24
            int r14 = r1.W()
            int r14 = r14 + r9
            int r4 = r5.c(r2, r14, r4)
            int r9 = r16 + r17
            int r14 = r1.B()
            int r14 = r14 + r9
            int r9 = r1.R()
            int r9 = r9 + r14
            int r9 = r9 + r11
            int r14 = r1.e()
            int r9 = r5.e(r3, r9, r14)
            r15.measure(r4, r9)
            r0.v(r10, r4, r9, r15)
            goto L18b
        L160:
            int r9 = r16 + r17
            int r14 = r1.T()
            int r14 = r14 + r9
            int r9 = r1.W()
            int r9 = r9 + r14
            int r9 = r9 + r11
            int r14 = r1.g()
            int r9 = r5.c(r3, r9, r14)
            int r14 = r1.B()
            int r14 = r14 + r24
            int r23 = r1.R()
            int r14 = r23 + r14
            int r4 = r5.e(r2, r14, r4)
            r15.measure(r9, r4)
            r0.v(r10, r9, r4, r15)
        L18b:
            r5.g(r15, r10)
            r0.c(r15, r10)
            int r9 = r15.getMeasuredState()
            int r6 = android.view.View.combineMeasuredStates(r6, r9)
            int r9 = r12.f22631e
            if (r20 == 0) goto L1a2
            int r14 = r15.getMeasuredWidth()
            goto L1a6
        L1a2:
            int r14 = r15.getMeasuredHeight()
        L1a6:
            if (r20 == 0) goto L1ad
            int r23 = r1.T()
            goto L1b1
        L1ad:
            int r23 = r1.B()
        L1b1:
            int r14 = r14 + r23
            if (r20 == 0) goto L1ba
            int r23 = r1.W()
            goto L1be
        L1ba:
            int r23 = r1.R()
        L1be:
            int r14 = r14 + r23
            int r23 = r26.size()
            int r25 = r5.getFlexWrap()
            if (r25 != 0) goto L1d4
        L1ca:
            r25 = r1
        L1cc:
            r1 = r18
            r14 = r24
            r9 = r26
            goto L278
        L1d4:
            boolean r25 = r1.K()
            if (r25 == 0) goto L1dd
            r25 = r1
            goto L1f8
        L1dd:
            if (r7 != 0) goto L1e0
            goto L1ca
        L1e0:
            r25 = r1
            int r1 = r5.getMaxLine()
            r2 = -1
            if (r1 == r2) goto L1ee
            int r2 = r23 + 1
            if (r1 > r2) goto L1ee
            goto L1cc
        L1ee:
            int r1 = r5.k(r15, r10, r13)
            if (r1 <= 0) goto L1f5
            int r14 = r14 + r1
        L1f5:
            int r9 = r9 + r14
            if (r8 >= r9) goto L1cc
        L1f8:
            int r1 = r12.a()
            if (r1 <= 0) goto L20e
            if (r10 <= 0) goto L205
            int r1 = r10 + (-1)
        L202:
            r9 = r26
            goto L207
        L205:
            r1 = 0
            goto L202
        L207:
            r0.a(r9, r12, r1, r11)
            int r1 = r12.f22633g
            int r11 = r11 + r1
            goto L210
        L20e:
            r9 = r26
        L210:
            if (r20 == 0) goto L23c
            int r1 = r25.e()
            r2 = -1
            if (r1 != r2) goto L265
            int r1 = r5.getPaddingTop()
            int r2 = r5.getPaddingBottom()
            int r2 = r2 + r1
            int r1 = r25.B()
            int r1 = r1 + r2
            int r2 = r25.R()
            int r2 = r2 + r1
            int r2 = r2 + r11
            int r1 = r25.e()
            int r1 = r5.e(r3, r2, r1)
            r15.measure(r4, r1)
            r0.c(r15, r10)
            goto L265
        L23c:
            int r1 = r25.g()
            r2 = -1
            if (r1 != r2) goto L265
            int r1 = r5.getPaddingLeft()
            int r2 = r5.getPaddingRight()
            int r2 = r2 + r1
            int r1 = r25.T()
            int r1 = r1 + r2
            int r2 = r25.W()
            int r2 = r2 + r1
            int r2 = r2 + r11
            int r1 = r25.g()
            int r1 = r5.c(r3, r2, r1)
            r15.measure(r1, r4)
            r0.c(r15, r10)
        L265:
            Ud.c r12 = new Ud.c
            r12.<init>()
            r1 = r18
            r12.f22634h = r1
            r14 = r24
            r12.f22631e = r14
            r12.f22640o = r10
            r1 = r19
            r13 = 0
            goto L281
        L278:
            int r2 = r12.f22634h
            int r2 = r2 + r1
            r12.f22634h = r2
            int r13 = r13 + 1
            r1 = r21
        L281:
            boolean r2 = r12.f22642q
            float r4 = r25.E()
            r21 = 0
            int r4 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r4 == 0) goto L28f
            r4 = 1
            goto L290
        L28f:
            r4 = 0
        L290:
            r2 = r2 | r4
            r12.f22642q = r2
            boolean r2 = r12.f22643r
            float r4 = r25.y()
            int r4 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r4 == 0) goto L29f
            r4 = 1
            goto L2a0
        L29f:
            r4 = 0
        L2a0:
            r2 = r2 | r4
            r12.f22643r = r2
            int[] r2 = r0.f52689c
            if (r2 == 0) goto L2ad
            int r4 = r9.size()
            r2[r10] = r4
        L2ad:
            int r2 = r12.f22631e
            if (r20 == 0) goto L2b6
            int r4 = r15.getMeasuredWidth()
            goto L2ba
        L2b6:
            int r4 = r15.getMeasuredHeight()
        L2ba:
            if (r20 == 0) goto L2c1
            int r21 = r25.T()
            goto L2c5
        L2c1:
            int r21 = r25.B()
        L2c5:
            int r4 = r4 + r21
            if (r20 == 0) goto L2ce
            int r21 = r25.W()
            goto L2d2
        L2ce:
            int r21 = r25.R()
        L2d2:
            int r4 = r4 + r21
            int r4 = r4 + r2
            r12.f22631e = r4
            float r2 = r12.f22636j
            float r4 = r25.E()
            float r4 = r4 + r2
            r12.f22636j = r4
            float r2 = r12.f22637k
            float r4 = r25.y()
            float r4 = r4 + r2
            r12.f22637k = r4
            r5.b(r15, r10, r13, r12)
            if (r20 == 0) goto L2f3
            int r2 = r15.getMeasuredHeight()
            goto L2f7
        L2f3:
            int r2 = r15.getMeasuredWidth()
        L2f7:
            if (r20 == 0) goto L2fe
            int r4 = r25.B()
            goto L302
        L2fe:
            int r4 = r25.T()
        L302:
            int r2 = r2 + r4
            if (r20 == 0) goto L30a
            int r4 = r25.R()
            goto L30e
        L30a:
            int r4 = r25.W()
        L30e:
            int r2 = r2 + r4
            int r4 = r5.h(r15)
            int r4 = r4 + r2
            int r1 = java.lang.Math.max(r1, r4)
            int r2 = r12.f22633g
            int r2 = java.lang.Math.max(r2, r1)
            r12.f22633g = r2
            if (r20 == 0) goto L351
            int r2 = r5.getFlexWrap()
            r4 = 2
            if (r2 == r4) goto L33b
            int r2 = r12.l
            int r4 = r15.getBaseline()
            int r15 = r25.B()
            int r15 = r15 + r4
            int r2 = java.lang.Math.max(r2, r15)
            r12.l = r2
            goto L351
        L33b:
            int r2 = r12.l
            int r4 = r15.getMeasuredHeight()
            int r15 = r15.getBaseline()
            int r4 = r4 - r15
            int r15 = r25.R()
            int r15 = r15 + r4
            int r2 = java.lang.Math.max(r2, r15)
            r12.l = r2
        L351:
            int r15 = r22 + (-1)
            if (r10 != r15) goto L361
            int r2 = r12.a()
            if (r2 == 0) goto L361
            r0.a(r9, r12, r10, r11)
            int r2 = r12.f22633g
            int r11 = r11 + r2
        L361:
            r4 = r33
            r2 = -1
            if (r4 == r2) goto L385
            int r15 = r9.size()
            if (r15 <= 0) goto L385
            r15 = 1
            java.lang.Object r18 = J3.C1366x.b(r15, r9)
            r2 = r18
            Ud.c r2 = (Ud.c) r2
            int r2 = r2.f22641p
            if (r2 < r4) goto L386
            if (r10 < r4) goto L386
            if (r32 != 0) goto L386
            int r2 = r12.f22633g
            int r2 = -r2
            r11 = r2
            r2 = r15
        L382:
            r15 = r31
            goto L389
        L385:
            r15 = 1
        L386:
            r2 = r32
            goto L382
        L389:
            if (r11 <= r15) goto L390
            if (r2 == 0) goto L390
        L38d:
            r1 = r28
            goto L3a0
        L390:
            r21 = r1
        L392:
            int r10 = r10 + 1
            r1 = r28
            r32 = r2
            r15 = r22
            r18 = 1
            r2 = r29
            goto L73
        L3a0:
            r1.f52693b = r6
            return
    }

    public final void c(android.view.View r7, int r8) {
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            Ud.b r0 = (Ud.b) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.A()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.A()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.N()
            if (r1 <= r3) goto L26
            int r1 = r0.N()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.Y()
            if (r2 >= r5) goto L32
            int r2 = r0.Y()
            goto L3e
        L32:
            int r5 = r0.Z()
            if (r2 <= r5) goto L3d
            int r2 = r0.Z()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.v(r8, r1, r0, r7)
            Ud.a r6 = r6.f52687a
            r6.g(r7, r8)
        L55:
            return
    }

    public final void d(int r4, java.util.List r5) {
            r3 = this;
            int[] r0 = r3.f52689c
            r0 = r0[r4]
            r1 = -1
            if (r0 != r1) goto L8
            r0 = 0
        L8:
            int r2 = r5.size()
            if (r2 <= r0) goto L19
            int r2 = r5.size()
            java.util.List r5 = r5.subList(r0, r2)
            r5.clear()
        L19:
            int[] r5 = r3.f52689c
            int r0 = r5.length
            int r0 = r0 + (-1)
            if (r4 <= r0) goto L24
            java.util.Arrays.fill(r5, r1)
            goto L27
        L24:
            java.util.Arrays.fill(r5, r4, r0, r1)
        L27:
            long[] r3 = r3.f52690d
            int r5 = r3.length
            int r5 = r5 + (-1)
            r0 = 0
            if (r4 <= r5) goto L34
            java.util.Arrays.fill(r3, r0)
            return
        L34:
            java.util.Arrays.fill(r3, r4, r5, r0)
            return
    }

    public final java.util.ArrayList f(int r5) {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r5)
            r1 = 0
        L6:
            if (r1 >= r5) goto L27
            Ud.a r2 = r4.f52687a
            android.view.View r2 = r2.d(r1)
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            Ud.b r2 = (Ud.b) r2
            com.google.android.flexbox.a$b r3 = new com.google.android.flexbox.a$b
            r3.<init>()
            int r2 = r2.getOrder()
            r3.f52695b = r2
            r3.f52694a = r1
            r0.add(r3)
            int r1 = r1 + 1
            goto L6
        L27:
            return r0
    }

    public final void g(int r13, int r14, int r15) {
            r12 = this;
            Ud.a r12 = r12.f52687a
            int r0 = r12.getFlexDirection()
            r1 = 1
            r2 = 3
            r3 = 2
            if (r0 == 0) goto L27
            if (r0 == r1) goto L27
            if (r0 == r3) goto L1e
            if (r0 != r2) goto L12
            goto L1e
        L12:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "Invalid flex direction: "
            java.lang.String r13 = F9.c.a(r0, r13)
            r12.<init>(r13)
            throw r12
        L1e:
            int r14 = android.view.View.MeasureSpec.getMode(r13)
            int r13 = android.view.View.MeasureSpec.getSize(r13)
            goto L32
        L27:
            int r13 = android.view.View.MeasureSpec.getMode(r14)
            int r14 = android.view.View.MeasureSpec.getSize(r14)
            r11 = r14
            r14 = r13
            r13 = r11
        L32:
            java.util.List r0 = r12.getFlexLinesInternal()
            r4 = 1073741824(0x40000000, float:2.0)
            if (r14 != r4) goto L167
            int r14 = r12.getSumOfCrossSize()
            int r14 = r14 + r15
            int r4 = r0.size()
            r5 = 0
            if (r4 != r1) goto L50
            java.lang.Object r12 = r0.get(r5)
            Ud.c r12 = (Ud.c) r12
            int r13 = r13 - r15
            r12.f22633g = r13
            return
        L50:
            int r15 = r0.size()
            if (r15 < r3) goto L167
            int r15 = r12.getAlignContent()
            if (r15 == r1) goto L15c
            if (r15 == r3) goto L154
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6 = 0
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r15 == r2) goto Leb
            r2 = 4
            if (r15 == r2) goto Lb0
            r12 = 5
            if (r15 == r12) goto L6d
            goto L167
        L6d:
            if (r14 < r13) goto L71
            goto L167
        L71:
            int r13 = r13 - r14
            float r12 = (float) r13
            int r13 = r0.size()
            float r13 = (float) r13
            float r12 = r12 / r13
            int r13 = r0.size()
            r14 = r6
        L7e:
            if (r5 >= r13) goto L167
            java.lang.Object r15 = r0.get(r5)
            Ud.c r15 = (Ud.c) r15
            int r2 = r15.f22633g
            float r2 = (float) r2
            float r2 = r2 + r12
            int r3 = r0.size()
            int r3 = r3 - r1
            if (r5 != r3) goto L93
            float r2 = r2 + r14
            r14 = r6
        L93:
            int r3 = java.lang.Math.round(r2)
            float r8 = (float) r3
            float r2 = r2 - r8
            float r2 = r2 + r14
            int r14 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r14 <= 0) goto La3
            int r3 = r3 + 1
            float r2 = r2 - r7
        La1:
            r14 = r2
            goto Lab
        La3:
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r14 >= 0) goto La1
            int r3 = r3 + (-1)
            float r2 = r2 + r7
            goto La1
        Lab:
            r15.f22633g = r3
            int r5 = r5 + 1
            goto L7e
        Lb0:
            if (r14 < r13) goto Lba
            java.util.ArrayList r13 = e(r13, r14, r0)
            r12.setFlexLines(r13)
            return
        Lba:
            int r13 = r13 - r14
            int r14 = r0.size()
            int r14 = r14 * r3
            int r13 = r13 / r14
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            Ud.c r15 = new Ud.c
            r15.<init>()
            r15.f22633g = r13
            java.util.Iterator r13 = r0.iterator()
        Ld1:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto Le7
            java.lang.Object r0 = r13.next()
            Ud.c r0 = (Ud.c) r0
            r14.add(r15)
            r14.add(r0)
            r14.add(r15)
            goto Ld1
        Le7:
            r12.setFlexLines(r14)
            return
        Leb:
            if (r14 < r13) goto Lef
            goto L167
        Lef:
            int r13 = r13 - r14
            float r13 = (float) r13
            int r14 = r0.size()
            int r14 = r14 - r1
            float r14 = (float) r14
            float r13 = r13 / r14
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            int r15 = r0.size()
            r2 = r6
        L102:
            if (r5 >= r15) goto L150
            java.lang.Object r8 = r0.get(r5)
            Ud.c r8 = (Ud.c) r8
            r14.add(r8)
            int r8 = r0.size()
            int r8 = r8 - r1
            if (r5 == r8) goto L14d
            Ud.c r8 = new Ud.c
            r8.<init>()
            int r9 = r0.size()
            int r9 = r9 - r3
            if (r5 != r9) goto L129
            float r2 = r2 + r13
            int r2 = java.lang.Math.round(r2)
            r8.f22633g = r2
            r2 = r6
            goto L12f
        L129:
            int r9 = java.lang.Math.round(r13)
            r8.f22633g = r9
        L12f:
            int r9 = r8.f22633g
            float r10 = (float) r9
            float r10 = r13 - r10
            float r10 = r10 + r2
            int r2 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r2 <= 0) goto L140
            int r9 = r9 + 1
            r8.f22633g = r9
            float r10 = r10 - r7
        L13e:
            r2 = r10
            goto L14a
        L140:
            int r2 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r2 >= 0) goto L13e
            int r9 = r9 + (-1)
            r8.f22633g = r9
            float r10 = r10 + r7
            goto L13e
        L14a:
            r14.add(r8)
        L14d:
            int r5 = r5 + 1
            goto L102
        L150:
            r12.setFlexLines(r14)
            return
        L154:
            java.util.ArrayList r13 = e(r13, r14, r0)
            r12.setFlexLines(r13)
            return
        L15c:
            int r13 = r13 - r14
            Ud.c r12 = new Ud.c
            r12.<init>()
            r12.f22633g = r13
            r0.add(r5, r12)
        L167:
            return
    }

    public final void h(int r13, int r14, int r15) {
            r12 = this;
            Ud.a r0 = r12.f52687a
            int r1 = r0.getFlexItemCount()
            boolean[] r2 = r12.f52688b
            r3 = 0
            r4 = 2
            if (r2 != 0) goto L17
            r2 = 10
            int r1 = java.lang.Math.max(r1, r2)
            boolean[] r1 = new boolean[r1]
            r12.f52688b = r1
            goto L28
        L17:
            int r5 = r2.length
            if (r5 >= r1) goto L25
            int r2 = r2.length
            int r2 = r2 * r4
            int r1 = java.lang.Math.max(r2, r1)
            boolean[] r1 = new boolean[r1]
            r12.f52688b = r1
            goto L28
        L25:
            java.util.Arrays.fill(r2, r3)
        L28:
            int r1 = r0.getFlexItemCount()
            if (r15 < r1) goto L30
            goto Lc3
        L30:
            int r1 = r0.getFlexDirection()
            int r2 = r0.getFlexDirection()
            r5 = 1073741824(0x40000000, float:2.0)
            if (r2 == 0) goto L6c
            r6 = 1
            if (r2 == r6) goto L6c
            if (r2 == r4) goto L51
            r4 = 3
            if (r2 != r4) goto L45
            goto L51
        L45:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "Invalid flex direction: "
            java.lang.String r13 = F9.c.a(r1, r13)
            r12.<init>(r13)
            throw r12
        L51:
            int r1 = android.view.View.MeasureSpec.getMode(r14)
            int r2 = android.view.View.MeasureSpec.getSize(r14)
            if (r1 != r5) goto L5c
            goto L60
        L5c:
            int r2 = r0.getLargestMainSize()
        L60:
            int r1 = r0.getPaddingTop()
            int r4 = r0.getPaddingBottom()
        L68:
            int r4 = r4 + r1
            r9 = r2
            r10 = r4
            goto L89
        L6c:
            int r1 = android.view.View.MeasureSpec.getMode(r13)
            int r2 = android.view.View.MeasureSpec.getSize(r13)
            int r4 = r0.getLargestMainSize()
            if (r1 != r5) goto L7b
            goto L80
        L7b:
            int r1 = java.lang.Math.min(r4, r2)
            r2 = r1
        L80:
            int r1 = r0.getPaddingLeft()
            int r4 = r0.getPaddingRight()
            goto L68
        L89:
            int[] r1 = r12.f52689c
            if (r1 == 0) goto L8f
            r3 = r1[r15]
        L8f:
            java.util.List r15 = r0.getFlexLinesInternal()
            int r0 = r15.size()
        L97:
            if (r3 >= r0) goto Lc3
            java.lang.Object r1 = r15.get(r3)
            r8 = r1
            Ud.c r8 = (Ud.c) r8
            int r1 = r8.f22631e
            if (r1 >= r9) goto Lb0
            boolean r2 = r8.f22642q
            if (r2 == 0) goto Lb0
            r11 = 0
            r5 = r12
            r6 = r13
            r7 = r14
            r5.l(r6, r7, r8, r9, r10, r11)
            goto Lbd
        Lb0:
            r5 = r12
            r6 = r13
            r7 = r14
            if (r1 <= r9) goto Lbd
            boolean r12 = r8.f22643r
            if (r12 == 0) goto Lbd
            r11 = 0
            r5.q(r6, r7, r8, r9, r10, r11)
        Lbd:
            int r3 = r3 + 1
            r12 = r5
            r13 = r6
            r14 = r7
            goto L97
        Lc3:
            return
    }

    public final void i(int r3) {
            r2 = this;
            int[] r0 = r2.f52689c
            if (r0 != 0) goto Lf
            r0 = 10
            int r3 = java.lang.Math.max(r3, r0)
            int[] r3 = new int[r3]
            r2.f52689c = r3
            return
        Lf:
            int r1 = r0.length
            if (r1 >= r3) goto L21
            int r0 = r0.length
            int r0 = r0 * 2
            int r3 = java.lang.Math.max(r0, r3)
            int[] r0 = r2.f52689c
            int[] r3 = java.util.Arrays.copyOf(r0, r3)
            r2.f52689c = r3
        L21:
            return
    }

    public final void j(int r3) {
            r2 = this;
            long[] r0 = r2.f52690d
            if (r0 != 0) goto Lf
            r0 = 10
            int r3 = java.lang.Math.max(r3, r0)
            long[] r3 = new long[r3]
            r2.f52690d = r3
            return
        Lf:
            int r1 = r0.length
            if (r1 >= r3) goto L21
            int r0 = r0.length
            int r0 = r0 * 2
            int r3 = java.lang.Math.max(r0, r3)
            long[] r0 = r2.f52690d
            long[] r3 = java.util.Arrays.copyOf(r0, r3)
            r2.f52690d = r3
        L21:
            return
    }

    public final void k(int r3) {
            r2 = this;
            long[] r0 = r2.f52691e
            if (r0 != 0) goto Lf
            r0 = 10
            int r3 = java.lang.Math.max(r3, r0)
            long[] r3 = new long[r3]
            r2.f52691e = r3
            return
        Lf:
            int r1 = r0.length
            if (r1 >= r3) goto L21
            int r0 = r0.length
            int r0 = r0 * 2
            int r3 = java.lang.Math.max(r0, r3)
            long[] r0 = r2.f52691e
            long[] r3 = java.util.Arrays.copyOf(r0, r3)
            r2.f52691e = r3
        L21:
            return
    }

    public final void l(int r25, int r26, Ud.c r27, int r28, int r29, boolean r30) {
            r24 = this;
            r0 = r24
            r3 = r27
            r4 = r28
            float r1 = r3.f22636j
            r2 = 0
            int r5 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r5 <= 0) goto L206
            int r5 = r3.f22631e
            if (r4 >= r5) goto L13
            goto L206
        L13:
            int r6 = r4 - r5
            float r6 = (float) r6
            float r6 = r6 / r1
            int r1 = r3.f22632f
            int r1 = r29 + r1
            r3.f22631e = r1
            if (r30 != 0) goto L23
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.f22633g = r1
        L23:
            r1 = 0
            r7 = r1
            r8 = r7
            r9 = r2
        L27:
            int r10 = r3.f22634h
            if (r1 >= r10) goto L1f3
            int r10 = r3.f22640o
            int r10 = r10 + r1
            Ud.a r11 = r0.f52687a
            android.view.View r12 = r11.j(r10)
            if (r12 == 0) goto L3e
            int r13 = r12.getVisibility()
            r14 = 8
            if (r13 != r14) goto L48
        L3e:
            r14 = r26
            r16 = r2
            r22 = r6
            r23 = r7
            goto L1e9
        L48:
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            Ud.b r13 = (Ud.b) r13
            int r14 = r11.getFlexDirection()
            r15 = 1
            r16 = r2
            r17 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r19 = 32
            r20 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r14 == 0) goto L5f
            if (r14 != r15) goto L67
        L5f:
            r22 = r6
            r23 = r7
            r30 = r15
            goto L126
        L67:
            int r14 = r12.getMeasuredHeight()
            r30 = r15
            long[] r15 = r0.f52691e
            if (r15 == 0) goto L76
            r14 = r15[r10]
            long r14 = r14 >> r19
            int r14 = (int) r14
        L76:
            int r15 = r12.getMeasuredWidth()
            long[] r2 = r0.f52691e
            r22 = r6
            r23 = r7
            if (r2 == 0) goto L85
            r6 = r2[r10]
            int r15 = (int) r6
        L85:
            boolean[] r2 = r0.f52688b
            boolean r2 = r2[r10]
            if (r2 != 0) goto Lfe
            float r2 = r13.E()
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 <= 0) goto Lfe
            float r2 = (float) r14
            float r6 = r13.E()
            float r6 = r6 * r22
            float r6 = r6 + r2
            int r2 = r3.f22634h
            int r2 = r2 + (-1)
            if (r1 != r2) goto La4
            float r6 = r6 + r9
            r9 = r16
        La4:
            int r2 = java.lang.Math.round(r6)
            int r7 = r13.Z()
            if (r2 <= r7) goto Lc2
            int r2 = r13.Z()
            boolean[] r6 = r0.f52688b
            r6[r10] = r30
            float r6 = r3.f22636j
            float r7 = r13.E()
            float r6 = r6 - r7
            r3.f22636j = r6
            r7 = r30
            goto Ldc
        Lc2:
            float r7 = (float) r2
            float r6 = r6 - r7
            float r6 = r6 + r9
            double r14 = (double) r6
            int r7 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
            if (r7 <= 0) goto Ld3
            int r2 = r2 + 1
            double r14 = r14 - r20
        Lce:
            float r6 = (float) r14
        Lcf:
            r9 = r6
            r7 = r23
            goto Ldc
        Ld3:
            int r7 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r7 >= 0) goto Lcf
            int r2 = r2 + (-1)
            double r14 = r14 + r20
            goto Lce
        Ldc:
            int r6 = r3.f22638m
            r14 = r25
            int r6 = r0.n(r14, r13, r6)
            r15 = 1073741824(0x40000000, float:2.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r15)
            r12.measure(r6, r2)
            int r15 = r12.getMeasuredWidth()
            int r17 = r12.getMeasuredHeight()
            r0.v(r10, r6, r2, r12)
            r11.g(r12, r10)
            r14 = r17
            goto L100
        Lfe:
            r7 = r23
        L100:
            int r2 = r13.T()
            int r2 = r2 + r15
            int r6 = r13.W()
            int r6 = r6 + r2
            int r2 = r11.h(r12)
            int r2 = r2 + r6
            int r2 = java.lang.Math.max(r8, r2)
            int r6 = r3.f22631e
            int r8 = r13.B()
            int r8 = r8 + r14
            int r10 = r13.R()
            int r10 = r10 + r8
            int r10 = r10 + r6
            r3.f22631e = r10
            r14 = r26
            goto L1df
        L126:
            int r2 = r12.getMeasuredWidth()
            long[] r6 = r0.f52691e
            if (r6 == 0) goto L131
            r6 = r6[r10]
            int r2 = (int) r6
        L131:
            int r6 = r12.getMeasuredHeight()
            long[] r7 = r0.f52691e
            if (r7 == 0) goto L13e
            r6 = r7[r10]
            long r6 = r6 >> r19
            int r6 = (int) r6
        L13e:
            boolean[] r7 = r0.f52688b
            boolean r7 = r7[r10]
            if (r7 != 0) goto L1b8
            float r7 = r13.E()
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 <= 0) goto L1b8
            float r2 = (float) r2
            float r6 = r13.E()
            float r6 = r6 * r22
            float r6 = r6 + r2
            int r2 = r3.f22634h
            int r2 = r2 + (-1)
            if (r1 != r2) goto L15d
            float r6 = r6 + r9
            r9 = r16
        L15d:
            int r2 = java.lang.Math.round(r6)
            int r7 = r13.N()
            if (r2 <= r7) goto L17b
            int r2 = r13.N()
            boolean[] r6 = r0.f52688b
            r6[r10] = r30
            float r6 = r3.f22636j
            float r7 = r13.E()
            float r6 = r6 - r7
            r3.f22636j = r6
            r7 = r30
            goto L195
        L17b:
            float r7 = (float) r2
            float r6 = r6 - r7
            float r6 = r6 + r9
            double r14 = (double) r6
            int r7 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
            if (r7 <= 0) goto L18c
            int r2 = r2 + 1
            double r14 = r14 - r20
        L187:
            float r6 = (float) r14
        L188:
            r9 = r6
            r7 = r23
            goto L195
        L18c:
            int r7 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r7 >= 0) goto L188
            int r2 = r2 + (-1)
            double r14 = r14 + r20
            goto L187
        L195:
            int r6 = r3.f22638m
            r14 = r26
            int r6 = r0.m(r14, r13, r6)
            r15 = 1073741824(0x40000000, float:2.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r15)
            r12.measure(r2, r6)
            int r15 = r12.getMeasuredWidth()
            int r17 = r12.getMeasuredHeight()
            r0.v(r10, r2, r6, r12)
            r11.g(r12, r10)
            r2 = r15
            r6 = r17
            goto L1bc
        L1b8:
            r14 = r26
            r7 = r23
        L1bc:
            int r10 = r13.B()
            int r10 = r10 + r6
            int r6 = r13.R()
            int r6 = r6 + r10
            int r10 = r11.h(r12)
            int r10 = r10 + r6
            int r6 = java.lang.Math.max(r8, r10)
            int r8 = r3.f22631e
            int r10 = r13.T()
            int r10 = r10 + r2
            int r2 = r13.W()
            int r2 = r2 + r10
            int r2 = r2 + r8
            r3.f22631e = r2
            r2 = r6
        L1df:
            int r6 = r3.f22633g
            int r6 = java.lang.Math.max(r6, r2)
            r3.f22633g = r6
            r8 = r2
            goto L1eb
        L1e9:
            r7 = r23
        L1eb:
            int r1 = r1 + 1
            r2 = r16
            r6 = r22
            goto L27
        L1f3:
            r14 = r26
            r23 = r7
            if (r23 == 0) goto L206
            int r1 = r3.f22631e
            if (r5 == r1) goto L206
            r6 = 1
            r1 = r25
            r5 = r29
            r2 = r14
            r0.l(r1, r2, r3, r4, r5, r6)
        L206:
            return
    }

    public final int m(int r3, Ud.b r4, int r5) {
            r2 = this;
            Ud.a r2 = r2.f52687a
            int r0 = r2.getPaddingTop()
            int r1 = r2.getPaddingBottom()
            int r1 = r1 + r0
            int r0 = r4.B()
            int r0 = r0 + r1
            int r1 = r4.R()
            int r1 = r1 + r0
            int r1 = r1 + r5
            int r5 = r4.e()
            int r2 = r2.e(r3, r1, r5)
            int r3 = android.view.View.MeasureSpec.getSize(r2)
            int r5 = r4.Z()
            if (r3 <= r5) goto L35
            int r3 = r4.Z()
            int r2 = android.view.View.MeasureSpec.getMode(r2)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            return r2
        L35:
            int r5 = r4.Y()
            if (r3 >= r5) goto L47
            int r3 = r4.Y()
            int r2 = android.view.View.MeasureSpec.getMode(r2)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
        L47:
            return r2
    }

    public final int n(int r3, Ud.b r4, int r5) {
            r2 = this;
            Ud.a r2 = r2.f52687a
            int r0 = r2.getPaddingLeft()
            int r1 = r2.getPaddingRight()
            int r1 = r1 + r0
            int r0 = r4.T()
            int r0 = r0 + r1
            int r1 = r4.W()
            int r1 = r1 + r0
            int r1 = r1 + r5
            int r5 = r4.g()
            int r2 = r2.c(r3, r1, r5)
            int r3 = android.view.View.MeasureSpec.getSize(r2)
            int r5 = r4.N()
            if (r3 <= r5) goto L35
            int r3 = r4.N()
            int r2 = android.view.View.MeasureSpec.getMode(r2)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            return r2
        L35:
            int r5 = r4.A()
            if (r3 >= r5) goto L47
            int r3 = r4.A()
            int r2 = android.view.View.MeasureSpec.getMode(r2)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
        L47:
            return r2
    }

    public final void o(android.view.View r6, Ud.c r7, int r8, int r9, int r10, int r11) {
            r5 = this;
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            Ud.b r0 = (Ud.b) r0
            Ud.a r5 = r5.f52687a
            int r1 = r5.getAlignItems()
            int r2 = r0.s()
            r3 = -1
            if (r2 == r3) goto L17
            int r1 = r0.s()
        L17:
            int r2 = r7.f22633g
            r3 = 2
            if (r1 == 0) goto Lbc
            r4 = 1
            if (r1 == r4) goto L87
            if (r1 == r3) goto L5d
            r2 = 3
            if (r1 == r2) goto L28
            r7 = 4
            if (r1 == r7) goto Lbc
            return
        L28:
            int r5 = r5.getFlexWrap()
            if (r5 == r3) goto L43
            int r5 = r7.l
            int r7 = r6.getBaseline()
            int r5 = r5 - r7
            int r7 = r0.B()
            int r5 = java.lang.Math.max(r5, r7)
            int r9 = r9 + r5
            int r11 = r11 + r5
            r6.layout(r8, r9, r10, r11)
            return
        L43:
            int r5 = r7.l
            int r7 = r6.getMeasuredHeight()
            int r5 = r5 - r7
            int r7 = r6.getBaseline()
            int r7 = r7 + r5
            int r5 = r0.R()
            int r5 = java.lang.Math.max(r7, r5)
            int r9 = r9 - r5
            int r11 = r11 - r5
            r6.layout(r8, r9, r10, r11)
            return
        L5d:
            int r7 = r6.getMeasuredHeight()
            int r2 = r2 - r7
            int r7 = r0.B()
            int r7 = r7 + r2
            int r11 = r0.R()
            int r7 = r7 - r11
            int r7 = r7 / r3
            int r5 = r5.getFlexWrap()
            if (r5 == r3) goto L7d
            int r9 = r9 + r7
            int r5 = r6.getMeasuredHeight()
            int r5 = r5 + r9
            r6.layout(r8, r9, r10, r5)
            return
        L7d:
            int r9 = r9 - r7
            int r5 = r6.getMeasuredHeight()
            int r5 = r5 + r9
            r6.layout(r8, r9, r10, r5)
            return
        L87:
            int r5 = r5.getFlexWrap()
            if (r5 == r3) goto La2
            int r9 = r9 + r2
            int r5 = r6.getMeasuredHeight()
            int r5 = r9 - r5
            int r7 = r0.R()
            int r5 = r5 - r7
            int r7 = r0.R()
            int r9 = r9 - r7
            r6.layout(r8, r5, r10, r9)
            return
        La2:
            int r9 = r9 - r2
            int r5 = r6.getMeasuredHeight()
            int r5 = r5 + r9
            int r7 = r0.B()
            int r7 = r7 + r5
            int r11 = r11 - r2
            int r5 = r6.getMeasuredHeight()
            int r5 = r5 + r11
            int r9 = r0.B()
            int r9 = r9 + r5
            r6.layout(r8, r7, r10, r9)
            return
        Lbc:
            int r5 = r5.getFlexWrap()
            if (r5 == r3) goto Ld0
            int r5 = r0.B()
            int r5 = r5 + r9
            int r7 = r0.B()
            int r7 = r7 + r11
            r6.layout(r8, r5, r10, r7)
            return
        Ld0:
            int r5 = r0.R()
            int r9 = r9 - r5
            int r5 = r0.R()
            int r11 = r11 - r5
            r6.layout(r8, r9, r10, r11)
            return
    }

    public final void p(android.view.View r4, Ud.c r5, boolean r6, int r7, int r8, int r9, int r10) {
            r3 = this;
            android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
            Ud.b r0 = (Ud.b) r0
            Ud.a r3 = r3.f52687a
            int r3 = r3.getAlignItems()
            int r1 = r0.s()
            r2 = -1
            if (r1 == r2) goto L17
            int r3 = r0.s()
        L17:
            int r5 = r5.f22633g
            if (r3 == 0) goto L82
            r1 = 1
            if (r3 == r1) goto L4c
            r1 = 2
            if (r3 == r1) goto L28
            r5 = 3
            if (r3 == r5) goto L82
            r5 = 4
            if (r3 == r5) goto L82
            return
        L28:
            android.view.ViewGroup$LayoutParams r3 = r4.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            int r0 = r4.getMeasuredWidth()
            int r5 = r5 - r0
            int r0 = r3.getMarginStart()
            int r0 = r0 + r5
            int r3 = r3.getMarginEnd()
            int r0 = r0 - r3
            int r0 = r0 / r1
            if (r6 != 0) goto L46
            int r7 = r7 + r0
            int r9 = r9 + r0
            r4.layout(r7, r8, r9, r10)
            return
        L46:
            int r7 = r7 - r0
            int r9 = r9 - r0
            r4.layout(r7, r8, r9, r10)
            return
        L4c:
            if (r6 != 0) goto L68
            int r7 = r7 + r5
            int r3 = r4.getMeasuredWidth()
            int r7 = r7 - r3
            int r3 = r0.W()
            int r7 = r7 - r3
            int r9 = r9 + r5
            int r3 = r4.getMeasuredWidth()
            int r9 = r9 - r3
            int r3 = r0.W()
            int r9 = r9 - r3
            r4.layout(r7, r8, r9, r10)
            return
        L68:
            int r7 = r7 - r5
            int r3 = r4.getMeasuredWidth()
            int r3 = r3 + r7
            int r6 = r0.T()
            int r6 = r6 + r3
            int r9 = r9 - r5
            int r3 = r4.getMeasuredWidth()
            int r3 = r3 + r9
            int r5 = r0.T()
            int r5 = r5 + r3
            r4.layout(r6, r8, r5, r10)
            return
        L82:
            if (r6 != 0) goto L92
            int r3 = r0.T()
            int r3 = r3 + r7
            int r5 = r0.T()
            int r5 = r5 + r9
            r4.layout(r3, r8, r5, r10)
            return
        L92:
            int r3 = r0.W()
            int r7 = r7 - r3
            int r3 = r0.W()
            int r9 = r9 - r3
            r4.layout(r7, r8, r9, r10)
            return
    }

    public final void q(int r24, int r25, Ud.c r26, int r27, int r28, boolean r29) {
            r23 = this;
            r0 = r23
            r3 = r26
            r4 = r27
            int r1 = r3.f22631e
            float r2 = r3.f22637k
            r5 = 0
            int r6 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r6 <= 0) goto L1ec
            if (r4 <= r1) goto L13
            goto L1ec
        L13:
            int r6 = r1 - r4
            float r6 = (float) r6
            float r6 = r6 / r2
            int r2 = r3.f22632f
            int r2 = r28 + r2
            r3.f22631e = r2
            if (r29 != 0) goto L23
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.f22633g = r2
        L23:
            r2 = 0
            r7 = r2
            r8 = r7
            r9 = r5
        L27:
            int r10 = r3.f22634h
            if (r2 >= r10) goto L1d9
            int r10 = r3.f22640o
            int r10 = r10 + r2
            Ud.a r11 = r0.f52687a
            android.view.View r12 = r11.j(r10)
            if (r12 == 0) goto L3e
            int r13 = r12.getVisibility()
            r14 = 8
            if (r13 != r14) goto L44
        L3e:
            r14 = r25
            r16 = r5
            goto L1d1
        L44:
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            Ud.b r13 = (Ud.b) r13
            int r14 = r11.getFlexDirection()
            r15 = 1
            r16 = r5
            r17 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r19 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r21 = 32
            r22 = 1065353216(0x3f800000, float:1.0)
            if (r14 == 0) goto L5d
            if (r14 != r15) goto L61
        L5d:
            r29 = r15
            goto L115
        L61:
            int r14 = r12.getMeasuredHeight()
            r29 = r15
            long[] r15 = r0.f52691e
            if (r15 == 0) goto L70
            r14 = r15[r10]
            long r14 = r14 >> r21
            int r14 = (int) r14
        L70:
            int r15 = r12.getMeasuredWidth()
            long[] r5 = r0.f52691e
            if (r5 == 0) goto L7b
            r4 = r5[r10]
            int r15 = (int) r4
        L7b:
            boolean[] r4 = r0.f52688b
            boolean r4 = r4[r10]
            if (r4 != 0) goto Lef
            float r4 = r13.y()
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 <= 0) goto Lef
            float r4 = (float) r14
            float r5 = r13.y()
            float r5 = r5 * r6
            float r4 = r4 - r5
            int r5 = r3.f22634h
            int r5 = r5 + (-1)
            if (r2 != r5) goto L99
            float r4 = r4 + r9
            r9 = r16
        L99:
            int r5 = java.lang.Math.round(r4)
            int r14 = r13.Y()
            if (r5 >= r14) goto Lb7
            int r5 = r13.Y()
            boolean[] r4 = r0.f52688b
            r4[r10] = r29
            float r4 = r3.f22637k
            float r7 = r13.y()
            float r4 = r4 - r7
            r3.f22637k = r4
            r7 = r29
            goto Lce
        Lb7:
            float r14 = (float) r5
            float r4 = r4 - r14
            float r4 = r4 + r9
            double r14 = (double) r4
            int r9 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r9 <= 0) goto Lc5
            int r5 = r5 + 1
            float r4 = r4 - r22
        Lc3:
            r9 = r4
            goto Lce
        Lc5:
            int r9 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r9 >= 0) goto Lc3
            int r5 = r5 + (-1)
            float r4 = r4 + r22
            goto Lc3
        Lce:
            int r4 = r3.f22638m
            r14 = r24
            int r4 = r0.n(r14, r13, r4)
            r15 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r15)
            r12.measure(r4, r5)
            int r15 = r12.getMeasuredWidth()
            int r17 = r12.getMeasuredHeight()
            r0.v(r10, r4, r5, r12)
            r11.g(r12, r10)
            r14 = r17
        Lef:
            int r4 = r13.T()
            int r4 = r4 + r15
            int r5 = r13.W()
            int r5 = r5 + r4
            int r4 = r11.h(r12)
            int r4 = r4 + r5
            int r4 = java.lang.Math.max(r8, r4)
            int r5 = r3.f22631e
            int r8 = r13.B()
            int r8 = r8 + r14
            int r10 = r13.R()
            int r10 = r10 + r8
            int r10 = r10 + r5
            r3.f22631e = r10
            r14 = r25
            goto L1c8
        L115:
            int r4 = r12.getMeasuredWidth()
            long[] r5 = r0.f52691e
            if (r5 == 0) goto L120
            r4 = r5[r10]
            int r4 = (int) r4
        L120:
            int r5 = r12.getMeasuredHeight()
            long[] r14 = r0.f52691e
            if (r14 == 0) goto L12d
            r14 = r14[r10]
            long r14 = r14 >> r21
            int r5 = (int) r14
        L12d:
            boolean[] r14 = r0.f52688b
            boolean r14 = r14[r10]
            if (r14 != 0) goto L1a3
            float r14 = r13.y()
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 <= 0) goto L1a3
            float r4 = (float) r4
            float r5 = r13.y()
            float r5 = r5 * r6
            float r4 = r4 - r5
            int r5 = r3.f22634h
            int r5 = r5 + (-1)
            if (r2 != r5) goto L14b
            float r4 = r4 + r9
            r9 = r16
        L14b:
            int r5 = java.lang.Math.round(r4)
            int r14 = r13.A()
            if (r5 >= r14) goto L169
            int r5 = r13.A()
            boolean[] r4 = r0.f52688b
            r4[r10] = r29
            float r4 = r3.f22637k
            float r7 = r13.y()
            float r4 = r4 - r7
            r3.f22637k = r4
            r7 = r29
            goto L180
        L169:
            float r14 = (float) r5
            float r4 = r4 - r14
            float r4 = r4 + r9
            double r14 = (double) r4
            int r9 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r9 <= 0) goto L177
            int r5 = r5 + 1
            float r4 = r4 - r22
        L175:
            r9 = r4
            goto L180
        L177:
            int r9 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r9 >= 0) goto L175
            int r5 = r5 + (-1)
            float r4 = r4 + r22
            goto L175
        L180:
            int r4 = r3.f22638m
            r14 = r25
            int r4 = r0.m(r14, r13, r4)
            r15 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r15)
            r12.measure(r5, r4)
            int r15 = r12.getMeasuredWidth()
            int r17 = r12.getMeasuredHeight()
            r0.v(r10, r5, r4, r12)
            r11.g(r12, r10)
            r4 = r15
            r5 = r17
            goto L1a5
        L1a3:
            r14 = r25
        L1a5:
            int r10 = r13.B()
            int r10 = r10 + r5
            int r5 = r13.R()
            int r5 = r5 + r10
            int r10 = r11.h(r12)
            int r10 = r10 + r5
            int r5 = java.lang.Math.max(r8, r10)
            int r8 = r3.f22631e
            int r10 = r13.T()
            int r10 = r10 + r4
            int r4 = r13.W()
            int r4 = r4 + r10
            int r4 = r4 + r8
            r3.f22631e = r4
            r4 = r5
        L1c8:
            int r5 = r3.f22633g
            int r5 = java.lang.Math.max(r5, r4)
            r3.f22633g = r5
            r8 = r4
        L1d1:
            int r2 = r2 + 1
            r4 = r27
            r5 = r16
            goto L27
        L1d9:
            r14 = r25
            if (r7 == 0) goto L1ec
            int r2 = r3.f22631e
            if (r1 == r2) goto L1ec
            r6 = 1
            r1 = r24
            r4 = r27
            r5 = r28
            r2 = r14
            r0.q(r1, r2, r3, r4, r5, r6)
        L1ec:
            return
    }

    public final void s(android.view.View r5, int r6, int r7) {
            r4 = this;
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            Ud.b r0 = (Ud.b) r0
            int r1 = r0.T()
            int r6 = r6 - r1
            int r1 = r0.W()
            int r6 = r6 - r1
            Ud.a r1 = r4.f52687a
            int r2 = r1.h(r5)
            int r6 = r6 - r2
            int r2 = r0.A()
            int r6 = java.lang.Math.max(r6, r2)
            int r0 = r0.N()
            int r6 = java.lang.Math.min(r6, r0)
            long[] r0 = r4.f52691e
            if (r0 == 0) goto L32
            r2 = r0[r7]
            r0 = 32
            long r2 = r2 >> r0
            int r0 = (int) r2
            goto L36
        L32:
            int r0 = r5.getMeasuredHeight()
        L36:
            r2 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r2)
            r5.measure(r6, r0)
            r4.v(r7, r6, r0, r5)
            r1.g(r5, r7)
            return
    }

    public final void t(android.view.View r5, int r6, int r7) {
            r4 = this;
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            Ud.b r0 = (Ud.b) r0
            int r1 = r0.B()
            int r6 = r6 - r1
            int r1 = r0.R()
            int r6 = r6 - r1
            Ud.a r1 = r4.f52687a
            int r2 = r1.h(r5)
            int r6 = r6 - r2
            int r2 = r0.Y()
            int r6 = java.lang.Math.max(r6, r2)
            int r0 = r0.Z()
            int r6 = java.lang.Math.min(r6, r0)
            long[] r0 = r4.f52691e
            if (r0 == 0) goto L2f
            r2 = r0[r7]
            int r0 = (int) r2
            goto L33
        L2f:
            int r0 = r5.getMeasuredWidth()
        L33:
            r2 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r2)
            r5.measure(r0, r6)
            r4.v(r7, r0, r6, r5)
            r1.g(r5, r7)
            return
    }

    public final void u(int r17) {
            r16 = this;
            r0 = r16
            r1 = r17
            Ud.a r2 = r0.f52687a
            int r3 = r2.getFlexItemCount()
            if (r1 < r3) goto Le
            goto Le5
        Le:
            int r3 = r2.getFlexDirection()
            int r4 = r2.getAlignItems()
            java.lang.String r6 = "Invalid flex direction: "
            r9 = 4
            if (r4 != r9) goto L8c
            int[] r4 = r0.f52689c
            if (r4 == 0) goto L22
            r1 = r4[r1]
            goto L23
        L22:
            r1 = 0
        L23:
            java.util.List r4 = r2.getFlexLinesInternal()
            int r11 = r4.size()
        L2b:
            if (r1 >= r11) goto Le5
            java.lang.Object r12 = r4.get(r1)
            Ud.c r12 = (Ud.c) r12
            int r13 = r12.f22634h
            r14 = 0
        L36:
            if (r14 >= r13) goto L89
            int r15 = r12.f22640o
            int r15 = r15 + r14
            int r10 = r2.getFlexItemCount()
            if (r14 < r10) goto L42
            goto L86
        L42:
            android.view.View r10 = r2.j(r15)
            if (r10 == 0) goto L86
            int r7 = r10.getVisibility()
            r8 = 8
            if (r7 != r8) goto L51
            goto L86
        L51:
            android.view.ViewGroup$LayoutParams r7 = r10.getLayoutParams()
            Ud.b r7 = (Ud.b) r7
            int r8 = r7.s()
            r5 = -1
            if (r8 == r5) goto L65
            int r5 = r7.s()
            if (r5 == r9) goto L65
            goto L86
        L65:
            if (r3 == 0) goto L81
            r5 = 1
            if (r3 == r5) goto L81
            r5 = 2
            if (r3 == r5) goto L7b
            r5 = 3
            if (r3 != r5) goto L71
            goto L7b
        L71:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = F9.c.a(r3, r6)
            r0.<init>(r1)
            throw r0
        L7b:
            int r5 = r12.f22633g
            r0.s(r10, r5, r15)
            goto L86
        L81:
            int r5 = r12.f22633g
            r0.t(r10, r5, r15)
        L86:
            int r14 = r14 + 1
            goto L36
        L89:
            int r1 = r1 + 1
            goto L2b
        L8c:
            java.util.List r1 = r2.getFlexLinesInternal()
            java.util.Iterator r1 = r1.iterator()
        L94:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Le5
            java.lang.Object r4 = r1.next()
            Ud.c r4 = (Ud.c) r4
            java.util.ArrayList r5 = r4.f22639n
            java.util.Iterator r5 = r5.iterator()
        La6:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L94
            java.lang.Object r7 = r5.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r8 = r7.intValue()
            android.view.View r8 = r2.j(r8)
            r9 = 1
            r10 = 2
            if (r3 == 0) goto Lda
            if (r3 == r9) goto Lda
            r11 = 3
            if (r3 == r10) goto Ld0
            if (r3 != r11) goto Lc6
            goto Ld0
        Lc6:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = F9.c.a(r3, r6)
            r0.<init>(r1)
            throw r0
        Ld0:
            int r12 = r4.f22633g
            int r7 = r7.intValue()
            r0.s(r8, r12, r7)
            goto La6
        Lda:
            r11 = 3
            int r12 = r4.f22633g
            int r7 = r7.intValue()
            r0.t(r8, r12, r7)
            goto La6
        Le5:
            return
    }

    public final void v(int r7, int r8, int r9, android.view.View r10) {
            r6 = this;
            long[] r0 = r6.f52690d
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r3 = 32
            if (r0 == 0) goto L12
            long r4 = (long) r9
            long r4 = r4 << r3
            long r8 = (long) r8
            long r8 = r8 & r1
            long r8 = r8 | r4
            r0[r7] = r8
        L12:
            long[] r6 = r6.f52691e
            if (r6 == 0) goto L27
            int r8 = r10.getMeasuredWidth()
            int r9 = r10.getMeasuredHeight()
            long r9 = (long) r9
            long r9 = r9 << r3
            long r3 = (long) r8
            long r0 = r3 & r1
            long r8 = r9 | r0
            r6[r7] = r8
        L27:
            return
    }
}
