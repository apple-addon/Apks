package p446w0;

/* JADX INFO: renamed from: w0.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6453m3 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<U0.f, kotlin.Unit> f79395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f79396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w0.J5.b f79397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0.G0.b f79398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final S.T0 f79399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f79400f;

    public C6453m3() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C6453m3(p308oi.l r1, boolean r2, w0.J5.b r3, x0.G0.b r4, S.T0 r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.f79395a = r1
            r0.f79396b = r2
            r0.f79397c = r3
            r0.f79398d = r4
            r0.f79399e = r5
            r0.f79400f = r6
            return
    }

    public static final int e(int r1, p446w0.C6453m3 r2, int r3, int r4, p252m1.y0 r5, p252m1.y0 r6) {
            boolean r0 = r2.f79396b
            if (r0 == 0) goto L14
            int r4 = r6.f65020b
            int r3 = r3 - r4
            float r3 = (float) r3
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            r4 = 1
            float r4 = (float) r4
            r6 = 0
            float r4 = r4 + r6
            float r4 = r4 * r3
            int r4 = java.lang.Math.round(r4)
        L14:
            int r1 = r1 + r4
            w0.J5$b r2 = r2.f79397c
            if (r5 == 0) goto L1c
            int r2 = r5.f65020b
            goto L1d
        L1c:
            r2 = 0
        L1d:
            int r2 = r2 / 2
            int r1 = java.lang.Math.max(r1, r2)
            return r1
    }

    public final int a(p252m1.InterfaceC5474v r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, long r12, boolean r14, float r15) {
            r2 = this;
            r0 = 0
            if (r14 == 0) goto L5
            r1 = r0
            goto L9
        L5:
            int r1 = O1.q.n(r15, r9, r0)
        L9:
            int[] r6 = new int[]{r10, r6, r7, r1}
            r7 = r0
        Le:
            r10 = 4
            if (r7 >= r10) goto L1a
            r10 = r6[r7]
            int r8 = java.lang.Math.max(r8, r10)
            int r7 = r7 + 1
            goto Le
        L1a:
            S.T0 r2 = r2.f79399e
            float r6 = r2.f18671c
            float r6 = r3.A1(r6)
            if (r14 == 0) goto L25
            goto L31
        L25:
            float r7 = (float) r9
            r10 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r10
            float r7 = java.lang.Math.max(r6, r7)
            float r6 = O1.q.m(r6, r7, r15)
        L31:
            float r2 = r2.f18673e
            float r2 = r3.A1(r2)
            float r3 = (float) r8
            float r6 = r6 + r3
            float r6 = r6 + r2
            if (r14 == 0) goto L3d
            goto L3e
        L3d:
            r9 = r0
        L3e:
            int r2 = p347qi.a.b(r6)
            int r2 = java.lang.Math.max(r5, r2)
            int r2 = java.lang.Math.max(r4, r2)
            int r2 = r2 + r9
            int r2 = r2 + r11
            int r2 = O1.b.f(r2, r12)
            return r2
    }

    public final int b(p252m1.InterfaceC5474v r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, long r9, float r11) {
            r0 = this;
            int r4 = r4 + r5
            int r6 = r6 + r4
            int r8 = r8 + r4
            r4 = 0
            int r4 = O1.q.n(r11, r7, r4)
            int r4 = java.lang.Math.max(r8, r4)
            int r4 = java.lang.Math.max(r6, r4)
            int r4 = r4 + r2
            int r4 = r4 + r3
            O1.n r2 = O1.n.Ltr
            S.T0 r0 = r0.f79399e
            float r3 = r0.c(r2)
            float r0 = r0.b(r2)
            float r0 = r0 + r3
            float r0 = r1.A1(r0)
            float r1 = (float) r7
            float r1 = r1 + r0
            float r1 = r1 * r11
            int r0 = p347qi.a.b(r1)
            int r0 = java.lang.Math.max(r4, r0)
            int r0 = O1.b.g(r0, r9)
            return r0
    }

    public final int c(p252m1.InterfaceC5474v r21, java.util.List<? extends p252m1.InterfaceC5472u> r22, int r23, p308oi.p<? super p252m1.InterfaceC5472u, ? super java.lang.Integer, java.lang.Integer> r24) {
            r20 = this;
            r0 = r22
            r1 = r23
            r2 = r20
            r3 = r24
            x0.G0$b r4 = r2.f79398d
            float r13 = r4.invoke()
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            int r5 = r4.size()
            r7 = 0
        L16:
            if (r7 >= r5) goto L2f
            java.lang.Object r9 = r0.get(r7)
            r10 = r9
            m1.u r10 = (p252m1.InterfaceC5472u) r10
            java.lang.Object r10 = com.apple.android.music.library3.librarypin.q.k(r10)
            java.lang.String r11 = "Leading"
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto L2c
            goto L30
        L2c:
            int r7 = r7 + 1
            goto L16
        L2f:
            r9 = 0
        L30:
            m1.u r9 = (p252m1.InterfaceC5472u) r9
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r9 == 0) goto L4e
            int r7 = r9.x(r5)
            int r7 = com.apple.android.music.library3.librarypin.q.o(r1, r7)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            java.lang.Object r9 = r3.invoke(r9, r10)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            goto L50
        L4e:
            r7 = r1
            r9 = 0
        L50:
            int r10 = r4.size()
            r11 = 0
        L55:
            if (r11 >= r10) goto L6e
            java.lang.Object r12 = r0.get(r11)
            r14 = r12
            m1.u r14 = (p252m1.InterfaceC5472u) r14
            java.lang.Object r14 = com.apple.android.music.library3.librarypin.q.k(r14)
            java.lang.String r15 = "Trailing"
            boolean r14 = kotlin.jvm.internal.l.c(r14, r15)
            if (r14 == 0) goto L6b
            goto L6f
        L6b:
            int r11 = r11 + 1
            goto L55
        L6e:
            r12 = 0
        L6f:
            m1.u r12 = (p252m1.InterfaceC5472u) r12
            if (r12 == 0) goto L8a
            int r10 = r12.x(r5)
            int r7 = com.apple.android.music.library3.librarypin.q.o(r7, r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            java.lang.Object r10 = r3.invoke(r12, r10)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            goto L8b
        L8a:
            r10 = 0
        L8b:
            int r11 = r4.size()
            r12 = 0
        L90:
            if (r12 >= r11) goto La9
            java.lang.Object r14 = r0.get(r12)
            r15 = r14
            m1.u r15 = (p252m1.InterfaceC5472u) r15
            java.lang.Object r15 = com.apple.android.music.library3.librarypin.q.k(r15)
            java.lang.String r8 = "Label"
            boolean r8 = kotlin.jvm.internal.l.c(r15, r8)
            if (r8 == 0) goto La6
            goto Laa
        La6:
            int r12 = r12 + 1
            goto L90
        La9:
            r14 = 0
        Laa:
            m1.u r14 = (p252m1.InterfaceC5472u) r14
            if (r14 == 0) goto Lc1
            int r8 = O1.q.n(r13, r7, r1)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r3.invoke(r14, r8)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            goto Lc2
        Lc1:
            r8 = 0
        Lc2:
            int r11 = r4.size()
            r12 = 0
        Lc7:
            if (r12 >= r11) goto Le0
            java.lang.Object r14 = r0.get(r12)
            r15 = r14
            m1.u r15 = (p252m1.InterfaceC5472u) r15
            java.lang.Object r15 = com.apple.android.music.library3.librarypin.q.k(r15)
            java.lang.String r6 = "Prefix"
            boolean r6 = kotlin.jvm.internal.l.c(r15, r6)
            if (r6 == 0) goto Ldd
            goto Le1
        Ldd:
            int r12 = r12 + 1
            goto Lc7
        Le0:
            r14 = 0
        Le1:
            m1.u r14 = (p252m1.InterfaceC5472u) r14
            if (r14 == 0) goto Lfc
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            java.lang.Object r6 = r3.invoke(r14, r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r11 = r14.x(r5)
            int r7 = com.apple.android.music.library3.librarypin.q.o(r7, r11)
            goto Lfd
        Lfc:
            r6 = 0
        Lfd:
            int r11 = r4.size()
            r12 = 0
        L102:
            if (r12 >= r11) goto L11e
            java.lang.Object r14 = r0.get(r12)
            r15 = r14
            m1.u r15 = (p252m1.InterfaceC5472u) r15
            java.lang.Object r15 = com.apple.android.music.library3.librarypin.q.k(r15)
            java.lang.String r5 = "Suffix"
            boolean r5 = kotlin.jvm.internal.l.c(r15, r5)
            if (r5 == 0) goto L118
            goto L11f
        L118:
            int r12 = r12 + 1
            r5 = 2147483647(0x7fffffff, float:NaN)
            goto L102
        L11e:
            r14 = 0
        L11f:
            m1.u r14 = (p252m1.InterfaceC5472u) r14
            if (r14 == 0) goto L13d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            java.lang.Object r5 = r3.invoke(r14, r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r11 = 2147483647(0x7fffffff, float:NaN)
            int r11 = r14.x(r11)
            int r7 = com.apple.android.music.library3.librarypin.q.o(r7, r11)
            goto L13e
        L13d:
            r5 = 0
        L13e:
            int r11 = r4.size()
            r12 = 0
        L143:
            if (r12 >= r11) goto L1fe
            java.lang.Object r14 = r0.get(r12)
            r15 = r14
            m1.u r15 = (p252m1.InterfaceC5472u) r15
            java.lang.Object r15 = com.apple.android.music.library3.librarypin.q.k(r15)
            java.lang.String r1 = "TextField"
            boolean r1 = kotlin.jvm.internal.l.c(r15, r1)
            if (r1 == 0) goto L1ef
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.Object r1 = r3.invoke(r14, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r11 = r4.size()
            r12 = 0
        L16b:
            if (r12 >= r11) goto L188
            java.lang.Object r14 = r0.get(r12)
            r15 = r14
            m1.u r15 = (p252m1.InterfaceC5472u) r15
            java.lang.Object r15 = com.apple.android.music.library3.librarypin.q.k(r15)
            r17 = r1
            java.lang.String r1 = "Hint"
            boolean r1 = kotlin.jvm.internal.l.c(r15, r1)
            if (r1 == 0) goto L183
            goto L18b
        L183:
            int r12 = r12 + 1
            r1 = r17
            goto L16b
        L188:
            r17 = r1
            r14 = 0
        L18b:
            m1.u r14 = (p252m1.InterfaceC5472u) r14
            if (r14 == 0) goto L19e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.Object r1 = r3.invoke(r14, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            goto L19f
        L19e:
            r1 = 0
        L19f:
            int r4 = r4.size()
            r7 = 0
        L1a4:
            if (r7 >= r4) goto L1bd
            java.lang.Object r11 = r0.get(r7)
            r12 = r11
            m1.u r12 = (p252m1.InterfaceC5472u) r12
            java.lang.Object r12 = com.apple.android.music.library3.librarypin.q.k(r12)
            java.lang.String r14 = "Supporting"
            boolean r12 = kotlin.jvm.internal.l.c(r12, r14)
            if (r12 == 0) goto L1ba
            goto L1be
        L1ba:
            int r7 = r7 + 1
            goto L1a4
        L1bd:
            r11 = 0
        L1be:
            m1.u r11 = (p252m1.InterfaceC5472u) r11
            if (r11 == 0) goto L1d1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r23)
            java.lang.Object r0 = r3.invoke(r11, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            goto L1d2
        L1d1:
            r0 = 0
        L1d2:
            r3 = 15
            r14 = 0
            long r3 = O1.b.b(r14, r14, r3)
            r12 = 0
            r7 = r9
            r9 = r0
            r0 = r2
            r2 = r7
            r18 = r3
            r3 = r10
            r10 = r18
            r4 = r6
            r7 = r8
            r6 = r17
            r8 = r1
            r1 = r21
            int r0 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            return r0
        L1ef:
            r16 = r6
            r2 = r9
            r6 = r10
            r14 = 0
            int r12 = r12 + 1
            r1 = r23
            r6 = r16
            r2 = r20
            goto L143
        L1fe:
            java.lang.String r0 = "Collection contains no element matching the predicate."
            Q1.a.c(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }

    public final int d(p252m1.InterfaceC5474v r18, java.util.List<? extends p252m1.InterfaceC5472u> r19, int r20, p308oi.p<? super p252m1.InterfaceC5472u, ? super java.lang.Integer, java.lang.Integer> r21) {
            r17 = this;
            r0 = r19
            r1 = r21
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            int r3 = r2.size()
            r4 = 0
            r5 = r4
        Ld:
            if (r5 >= r3) goto L182
            java.lang.Object r6 = r0.get(r5)
            r7 = r6
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            java.lang.Object r7 = com.apple.android.music.library3.librarypin.q.k(r7)
            java.lang.String r8 = "TextField"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L17e
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r3 = r1.invoke(r6, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r11 = r3.intValue()
            int r3 = r2.size()
            r5 = r4
        L35:
            r6 = 0
            if (r5 >= r3) goto L4f
            java.lang.Object r7 = r0.get(r5)
            r8 = r7
            m1.u r8 = (p252m1.InterfaceC5472u) r8
            java.lang.Object r8 = com.apple.android.music.library3.librarypin.q.k(r8)
            java.lang.String r9 = "Label"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L4c
            goto L50
        L4c:
            int r5 = r5 + 1
            goto L35
        L4f:
            r7 = r6
        L50:
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            if (r7 == 0) goto L64
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r3 = r1.invoke(r7, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r12 = r3
            goto L65
        L64:
            r12 = r4
        L65:
            int r3 = r2.size()
            r5 = r4
        L6a:
            if (r5 >= r3) goto L83
            java.lang.Object r7 = r0.get(r5)
            r8 = r7
            m1.u r8 = (p252m1.InterfaceC5472u) r8
            java.lang.Object r8 = com.apple.android.music.library3.librarypin.q.k(r8)
            java.lang.String r9 = "Trailing"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L80
            goto L84
        L80:
            int r5 = r5 + 1
            goto L6a
        L83:
            r7 = r6
        L84:
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            if (r7 == 0) goto L98
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r3 = r1.invoke(r7, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r8 = r3
            goto L99
        L98:
            r8 = r4
        L99:
            int r3 = r2.size()
            r5 = r4
        L9e:
            if (r5 >= r3) goto Lb7
            java.lang.Object r7 = r0.get(r5)
            r9 = r7
            m1.u r9 = (p252m1.InterfaceC5472u) r9
            java.lang.Object r9 = com.apple.android.music.library3.librarypin.q.k(r9)
            java.lang.String r10 = "Leading"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto Lb4
            goto Lb8
        Lb4:
            int r5 = r5 + 1
            goto L9e
        Lb7:
            r7 = r6
        Lb8:
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            if (r7 == 0) goto Lcc
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r3 = r1.invoke(r7, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r7 = r3
            goto Lcd
        Lcc:
            r7 = r4
        Lcd:
            int r3 = r2.size()
            r5 = r4
        Ld2:
            if (r5 >= r3) goto Leb
            java.lang.Object r9 = r0.get(r5)
            r10 = r9
            m1.u r10 = (p252m1.InterfaceC5472u) r10
            java.lang.Object r10 = com.apple.android.music.library3.librarypin.q.k(r10)
            java.lang.String r13 = "Prefix"
            boolean r10 = kotlin.jvm.internal.l.c(r10, r13)
            if (r10 == 0) goto Le8
            goto Lec
        Le8:
            int r5 = r5 + 1
            goto Ld2
        Leb:
            r9 = r6
        Lec:
            m1.u r9 = (p252m1.InterfaceC5472u) r9
            if (r9 == 0) goto L100
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r3 = r1.invoke(r9, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r9 = r3
            goto L101
        L100:
            r9 = r4
        L101:
            int r3 = r2.size()
            r5 = r4
        L106:
            if (r5 >= r3) goto L11f
            java.lang.Object r10 = r0.get(r5)
            r13 = r10
            m1.u r13 = (p252m1.InterfaceC5472u) r13
            java.lang.Object r13 = com.apple.android.music.library3.librarypin.q.k(r13)
            java.lang.String r14 = "Suffix"
            boolean r13 = kotlin.jvm.internal.l.c(r13, r14)
            if (r13 == 0) goto L11c
            goto L120
        L11c:
            int r5 = r5 + 1
            goto L106
        L11f:
            r10 = r6
        L120:
            m1.u r10 = (p252m1.InterfaceC5472u) r10
            if (r10 == 0) goto L134
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r3 = r1.invoke(r10, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r10 = r3
            goto L135
        L134:
            r10 = r4
        L135:
            int r2 = r2.size()
            r3 = r4
        L13a:
            if (r3 >= r2) goto L154
            java.lang.Object r5 = r0.get(r3)
            r13 = r5
            m1.u r13 = (p252m1.InterfaceC5472u) r13
            java.lang.Object r13 = com.apple.android.music.library3.librarypin.q.k(r13)
            java.lang.String r14 = "Hint"
            boolean r13 = kotlin.jvm.internal.l.c(r13, r14)
            if (r13 == 0) goto L151
            r6 = r5
            goto L154
        L151:
            int r3 = r3 + 1
            goto L13a
        L154:
            m1.u r6 = (p252m1.InterfaceC5472u) r6
            if (r6 == 0) goto L168
            java.lang.Integer r0 = java.lang.Integer.valueOf(r20)
            java.lang.Object r0 = r1.invoke(r6, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r13 = r0
            goto L169
        L168:
            r13 = r4
        L169:
            r0 = 15
            long r14 = O1.b.b(r4, r4, r0)
            r5 = r17
            x0.G0$b r0 = r5.f79398d
            float r16 = r0.invoke()
            r6 = r18
            int r0 = r5.b(r6, r7, r8, r9, r10, r11, r12, r13, r14, r16)
            return r0
        L17e:
            int r5 = r5 + 1
            goto Ld
        L182:
            java.lang.String r0 = "Collection contains no element matching the predicate."
            Q1.a.c(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(p252m1.InterfaceC5474v r2, java.util.List<? extends p252m1.InterfaceC5472u> r3, int r4) {
            r1 = this;
            w0.l3 r0 = new w0.l3
            r0.<init>()
            int r1 = r1.d(r2, r3, r4, r0)
            return r1
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r52, java.util.List<? extends p252m1.Z> r53, long r54) {
            r51 = this;
            r0 = r51
            r1 = r52
            r14 = r53
            x0.G0$b r2 = r0.f79398d
            float r11 = r2.invoke()
            S.T0 r2 = r0.f79399e
            float r3 = r2.f18673e
            int r3 = r1.x0(r3)
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r10 = 10
            r4 = r54
            long r12 = O1.a.a(r4, r6, r7, r8, r9, r10)
            r4 = r14
            java.util.Collection r4 = (java.util.Collection) r4
            int r5 = r4.size()
            r15 = 0
            r6 = r15
        L29:
            r16 = 0
            if (r6 >= r5) goto L44
            java.lang.Object r7 = r14.get(r6)
            r8 = r7
            m1.Z r8 = (p252m1.Z) r8
            java.lang.Object r8 = p252m1.D.a(r8)
            java.lang.String r9 = "Leading"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L41
            goto L46
        L41:
            int r6 = r6 + 1
            goto L29
        L44:
            r7 = r16
        L46:
            m1.Z r7 = (p252m1.Z) r7
            if (r7 == 0) goto L4f
            m1.y0 r5 = r7.z(r12)
            goto L51
        L4f:
            r5 = r16
        L51:
            if (r5 == 0) goto L56
            int r6 = r5.f65019a
            goto L57
        L56:
            r6 = r15
        L57:
            if (r5 == 0) goto L5c
            int r7 = r5.f65020b
            goto L5d
        L5c:
            r7 = r15
        L5d:
            int r7 = java.lang.Math.max(r15, r7)
            int r8 = r4.size()
            r9 = r15
        L66:
            if (r9 >= r8) goto L85
            java.lang.Object r10 = r14.get(r9)
            r17 = r10
            m1.Z r17 = (p252m1.Z) r17
            java.lang.Object r15 = p252m1.D.a(r17)
            r17 = r4
            java.lang.String r4 = "Trailing"
            boolean r4 = kotlin.jvm.internal.l.c(r15, r4)
            if (r4 == 0) goto L7f
            goto L89
        L7f:
            int r9 = r9 + 1
            r4 = r17
            r15 = 0
            goto L66
        L85:
            r17 = r4
            r10 = r16
        L89:
            m1.Z r10 = (p252m1.Z) r10
            r4 = 2
            if (r10 == 0) goto L9c
            int r8 = -r6
            r15 = r5
            r19 = r6
            r9 = 0
            long r5 = O1.b.j(r8, r9, r12, r4)
            m1.y0 r5 = r10.z(r5)
            goto La1
        L9c:
            r15 = r5
            r19 = r6
            r5 = r16
        La1:
            if (r5 == 0) goto La6
            int r6 = r5.f65019a
            goto La7
        La6:
            r6 = 0
        La7:
            int r6 = r19 + r6
            if (r5 == 0) goto Lae
            int r8 = r5.f65020b
            goto Laf
        Lae:
            r8 = 0
        Laf:
            int r7 = java.lang.Math.max(r7, r8)
            int r8 = r17.size()
            r9 = 0
        Lb8:
            if (r9 >= r8) goto Ld7
            java.lang.Object r10 = r14.get(r9)
            r19 = r10
            m1.Z r19 = (p252m1.Z) r19
            java.lang.Object r4 = p252m1.D.a(r19)
            r19 = r8
            java.lang.String r8 = "Prefix"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r8)
            if (r4 == 0) goto Ld1
            goto Ld9
        Ld1:
            int r9 = r9 + 1
            r8 = r19
            r4 = 2
            goto Lb8
        Ld7:
            r10 = r16
        Ld9:
            m1.Z r10 = (p252m1.Z) r10
            if (r10 == 0) goto Leb
            int r4 = -r6
            r19 = r5
            r8 = 2
            r9 = 0
            long r4 = O1.b.j(r4, r9, r12, r8)
            m1.y0 r4 = r10.z(r4)
            goto Lef
        Leb:
            r19 = r5
            r4 = r16
        Lef:
            if (r4 == 0) goto Lf4
            int r5 = r4.f65019a
            goto Lf5
        Lf4:
            r5 = 0
        Lf5:
            int r6 = r6 + r5
            if (r4 == 0) goto Lfb
            int r5 = r4.f65020b
            goto Lfc
        Lfb:
            r5 = 0
        Lfc:
            int r5 = java.lang.Math.max(r7, r5)
            int r7 = r17.size()
            r8 = 0
        L105:
            if (r8 >= r7) goto L122
            java.lang.Object r9 = r14.get(r8)
            r10 = r9
            m1.Z r10 = (p252m1.Z) r10
            java.lang.Object r10 = p252m1.D.a(r10)
            r21 = r7
            java.lang.String r7 = "Suffix"
            boolean r7 = kotlin.jvm.internal.l.c(r10, r7)
            if (r7 == 0) goto L11d
            goto L124
        L11d:
            int r8 = r8 + 1
            r7 = r21
            goto L105
        L122:
            r9 = r16
        L124:
            m1.Z r9 = (p252m1.Z) r9
            if (r9 == 0) goto L136
            int r7 = -r6
            r21 = r6
            r8 = 0
            r10 = 2
            long r6 = O1.b.j(r7, r8, r12, r10)
            m1.y0 r6 = r9.z(r6)
            goto L13a
        L136:
            r21 = r6
            r6 = r16
        L13a:
            if (r6 == 0) goto L13f
            int r7 = r6.f65019a
            goto L140
        L13f:
            r7 = 0
        L140:
            int r7 = r21 + r7
            if (r6 == 0) goto L147
            int r8 = r6.f65020b
            goto L148
        L147:
            r8 = 0
        L148:
            int r5 = java.lang.Math.max(r5, r8)
            r21 = 0
            int r8 = r17.size()
            r9 = 0
        L153:
            if (r9 >= r8) goto L173
            java.lang.Object r10 = r14.get(r9)
            r22 = r10
            m1.Z r22 = (p252m1.Z) r22
            r23 = r8
            java.lang.Object r8 = p252m1.D.a(r22)
            r22 = r9
            java.lang.String r9 = "Label"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L16e
            goto L175
        L16e:
            int r9 = r22 + 1
            r8 = r23
            goto L153
        L173:
            r10 = r16
        L175:
            m1.Z r10 = (p252m1.Z) r10
            kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
            r8.<init>()
            oi.l<U0.f, kotlin.Unit> r9 = r0.f79395a
            r22 = 0
            r24 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r26 = 32
            O1.n r0 = r1.getLayoutDirection()
            float r0 = r2.c(r0)
            int r0 = r1.x0(r0)
            r27 = r0
            O1.n r0 = r1.getLayoutDirection()
            float r0 = r2.b(r0)
            int r0 = r1.x0(r0)
            int r0 = r0 + r27
            r27 = r15
            int r15 = r7 + r0
            int r0 = O1.q.n(r11, r15, r0)
            int r0 = -r0
            int r15 = -r3
            r28 = r4
            r29 = r5
            long r4 = O1.b.i(r0, r15, r12)
            if (r10 == 0) goto L1bc
            m1.y0 r0 = r10.z(r4)
            goto L1be
        L1bc:
            r0 = r16
        L1be:
            r8.f62969a = r0
            if (r0 == 0) goto L1da
            int r4 = r0.f65019a
            float r4 = (float) r4
            int r0 = r0.f65020b
            float r0 = (float) r0
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r22 = r4
            long r4 = (long) r0
            long r22 = r22 << r26
            long r4 = r4 & r24
            long r22 = r22 | r4
        L1da:
            r4 = r22
            U0.f r0 = new U0.f
            r0.<init>(r4)
            r9.invoke(r0)
            int r0 = r17.size()
            r4 = 0
        L1e9:
            if (r4 >= r0) goto L202
            java.lang.Object r5 = r14.get(r4)
            r9 = r5
            m1.Z r9 = (p252m1.Z) r9
            java.lang.Object r9 = p252m1.D.a(r9)
            java.lang.String r10 = "Supporting"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L1ff
            goto L204
        L1ff:
            int r4 = r4 + 1
            goto L1e9
        L202:
            r5 = r16
        L204:
            r15 = r5
            m1.Z r15 = (p252m1.Z) r15
            if (r15 == 0) goto L212
            int r0 = O1.a.j(r54)
            int r0 = r15.o(r0)
            goto L213
        L212:
            r0 = 0
        L213:
            float r2 = r2.f18671c
            T r4 = r8.f62969a
            m1.y0 r4 = (p252m1.y0) r4
            if (r4 == 0) goto L220
            int r4 = r4.f65020b
        L21d:
            r20 = 2
            goto L222
        L220:
            r4 = 0
            goto L21d
        L222:
            int r4 = r4 / 2
            int r2 = r1.x0(r2)
            int r2 = java.lang.Math.max(r4, r2)
            int r4 = -r7
            int r5 = -r3
            int r5 = r5 - r2
            r18 = 0
            int r5 = r5 + 0
            int r5 = r5 - r0
            r9 = r54
            long r30 = O1.b.i(r4, r5, r9)
            r34 = 0
            r35 = 0
            r32 = 0
            r33 = 0
            r36 = 11
            long r4 = O1.a.a(r30, r32, r33, r34, r35, r36)
            int r0 = r17.size()
            r7 = 0
        L24d:
            java.lang.String r17 = "Collection contains no element matching the predicate."
            if (r7 >= r0) goto L48f
            java.lang.Object r20 = r14.get(r7)
            r22 = r0
            r0 = r20
            m1.Z r0 = (p252m1.Z) r0
            java.lang.Object r1 = p252m1.D.a(r0)
            r20 = r2
            java.lang.String r2 = "TextField"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L46d
            m1.y0 r0 = r0.z(r4)
            r41 = 0
            r42 = 0
            r39 = 0
            r40 = 0
            r43 = 14
            r37 = r4
            long r1 = O1.a.a(r37, r39, r40, r41, r42, r43)
            r22 = r14
            java.util.Collection r22 = (java.util.Collection) r22
            int r4 = r22.size()
            r5 = 0
        L286:
            if (r5 >= r4) goto L2a8
            java.lang.Object r7 = r14.get(r5)
            r23 = r7
            m1.Z r23 = (p252m1.Z) r23
            r24 = r3
            java.lang.Object r3 = p252m1.D.a(r23)
            r23 = r4
            java.lang.String r4 = "Hint"
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L2a1
            goto L2ac
        L2a1:
            int r5 = r5 + 1
            r4 = r23
            r3 = r24
            goto L286
        L2a8:
            r24 = r3
            r7 = r16
        L2ac:
            m1.Z r7 = (p252m1.Z) r7
            if (r7 == 0) goto L2b5
            m1.y0 r1 = r7.z(r1)
            goto L2b7
        L2b5:
            r1 = r16
        L2b7:
            int r2 = r0.f65020b
            if (r1 == 0) goto L2be
            int r3 = r1.f65020b
            goto L2bf
        L2be:
            r3 = 0
        L2bf:
            int r2 = java.lang.Math.max(r2, r3)
            int r2 = r2 + r20
            int r2 = r2 + r24
            r3 = r29
            int r2 = java.lang.Math.max(r3, r2)
            r4 = r27
            if (r27 == 0) goto L2d9
            int r3 = r4.f65019a
            r50 = r3
            r3 = r2
            r2 = r50
            goto L2db
        L2d9:
            r3 = r2
            r2 = 0
        L2db:
            r5 = r19
            if (r19 == 0) goto L2e7
            int r7 = r5.f65019a
            r50 = r7
            r7 = r3
            r3 = r50
            goto L2e9
        L2e7:
            r7 = r3
            r3 = 0
        L2e9:
            r19 = r2
            r20 = r3
            r2 = r28
            if (r28 == 0) goto L2f7
            int r3 = r2.f65019a
            r27 = r4
            r4 = r3
            goto L2fa
        L2f7:
            r27 = r4
            r4 = 0
        L2fa:
            if (r6 == 0) goto L306
            int r3 = r6.f65019a
            r23 = r5
            r5 = r3
            r3 = r23
        L303:
            r23 = r6
            goto L309
        L306:
            r3 = r5
            r5 = 0
            goto L303
        L309:
            int r6 = r0.f65019a
            r25 = r0
            T r0 = r8.f62969a
            m1.y0 r0 = (p252m1.y0) r0
            if (r0 == 0) goto L31b
            int r0 = r0.f65019a
            r50 = r7
            r7 = r0
            r0 = r50
            goto L31d
        L31b:
            r0 = r7
            r7 = 0
        L31d:
            if (r1 == 0) goto L33b
            r24 = r0
            int r0 = r1.f65019a
            r47 = r8
            r14 = r24
            r8 = r0
            r49 = r1
            r45 = r2
            r44 = r3
            r2 = r19
            r3 = r20
            r46 = r23
            r48 = r25
            r1 = r52
            r0 = r51
            goto L351
        L33b:
            r14 = r0
            r47 = r8
            r8 = 0
            r49 = r1
            r45 = r2
            r44 = r3
            r2 = r19
            r3 = r20
            r46 = r23
            r48 = r25
            r0 = r51
            r1 = r52
        L351:
            int r31 = r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11)
            int r0 = -r14
            r1 = 1
            r9 = 0
            long r28 = O1.b.j(r9, r0, r12, r1)
            r32 = 0
            r33 = 0
            r30 = 0
            r34 = 9
            long r0 = O1.a.a(r28, r30, r31, r32, r33, r34)
            r14 = r31
            if (r15 == 0) goto L370
            m1.y0 r16 = r15.z(r0)
        L370:
            r15 = r16
            if (r15 == 0) goto L379
            int r9 = r15.f65020b
            r16 = r9
            goto L37b
        L379:
            r16 = 0
        L37b:
            r0 = r27
            if (r27 == 0) goto L385
            int r9 = r0.f65020b
            r2 = r9
        L382:
            r1 = r44
            goto L387
        L385:
            r2 = 0
            goto L382
        L387:
            if (r1 == 0) goto L38f
            int r9 = r1.f65020b
            r3 = r9
        L38c:
            r4 = r45
            goto L391
        L38f:
            r3 = 0
            goto L38c
        L391:
            if (r4 == 0) goto L398
            int r9 = r4.f65020b
        L395:
            r5 = r46
            goto L39a
        L398:
            r9 = 0
            goto L395
        L39a:
            if (r5 == 0) goto L3a1
            int r6 = r5.f65020b
        L39e:
            r7 = r48
            goto L3a3
        L3a1:
            r6 = 0
            goto L39e
        L3a3:
            int r8 = r7.f65020b
            r10 = r47
            T r12 = r10.f62969a
            m1.y0 r12 = (p252m1.y0) r12
            if (r12 == 0) goto L3b2
            int r12 = r12.f65020b
        L3af:
            r13 = r49
            goto L3b4
        L3b2:
            r12 = 0
            goto L3af
        L3b4:
            r27 = r0
            if (r13 == 0) goto L3c0
            int r0 = r13.f65020b
            r46 = r5
            r5 = r6
            r6 = r8
            r8 = r0
            goto L3c5
        L3c0:
            r46 = r5
            r5 = r6
            r6 = r8
            r8 = 0
        L3c5:
            if (r15 == 0) goto L3e0
            int r0 = r15.f65020b
            r28 = r4
            r4 = r9
            r9 = r0
            r44 = r1
            r48 = r7
            r47 = r10
            r7 = r12
            r49 = r13
            r12 = r21
            r1 = r52
            r13 = r11
            r0 = r51
        L3dd:
            r10 = r54
            goto L3f5
        L3e0:
            r28 = r4
            r4 = r9
            r9 = 0
            r0 = r51
            r44 = r1
            r48 = r7
            r47 = r10
            r7 = r12
            r49 = r13
            r12 = r21
            r1 = r52
            r13 = r11
            goto L3dd
        L3f5:
            int r2 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            r11 = r13
            int r0 = r2 - r16
            r18 = 0
            int r0 = r0 + 0
            int r1 = r22.size()
            r9 = r18
        L406:
            if (r9 >= r1) goto L464
            r4 = r53
            java.lang.Object r3 = r4.get(r9)
            m1.Z r3 = (p252m1.Z) r3
            java.lang.Object r5 = p252m1.D.a(r3)
            java.lang.String r6 = "Container"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L45a
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r14 == r1) goto L423
            r9 = r14
            goto L425
        L423:
            r9 = r18
        L425:
            if (r0 == r1) goto L429
            r1 = r0
            goto L42b
        L429:
            r1 = r18
        L42b:
            long r0 = O1.b.a(r9, r14, r1, r0)
            m1.y0 r0 = r3.z(r0)
            r13 = r11
            r11 = r0
            w0.k3 r0 = new w0.k3
            r1 = r51
            r3 = r14
            r4 = r27
            r6 = r28
            r5 = r44
            r7 = r46
            r9 = r47
            r8 = r48
            r10 = r49
            r14 = r12
            r12 = r15
            r15 = r13
            r13 = r52
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r14 = r3
            r3 = r2
            r2 = r13
            bi.y r1 = p042bi.y.f36259a
            m1.b0 r0 = r2.G0(r14, r3, r1, r0)
            return r0
        L45a:
            r3 = r2
            r5 = r12
            r12 = r15
            r2 = r52
            int r9 = r9 + 1
            r2 = r3
            r12 = r5
            goto L406
        L464:
            Q1.a.c(r17)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L46d:
            r2 = r52
            r24 = r3
            r37 = r4
            r46 = r6
            r47 = r8
            r4 = r14
            r44 = r19
            r5 = r21
            r3 = r29
            r18 = 0
            int r7 = r7 + 1
            r9 = r54
            r1 = r2
            r2 = r20
            r0 = r22
            r3 = r24
            r4 = r37
            goto L24d
        L48f:
            Q1.a.c(r17)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            K.o1 r0 = new K.o1
            r1 = 2
            r0.<init>(r1)
            int r2 = r2.c(r3, r4, r5, r0)
            return r2
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            L0.h r0 = new L0.h
            r1 = 1
            r0.<init>(r1)
            int r2 = r2.c(r3, r4, r5, r0)
            return r2
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            com.apple.android.music.ui.modal.d r0 = new com.apple.android.music.ui.modal.d
            r1 = 2
            r0.<init>(r1)
            int r2 = r2.d(r3, r4, r5, r0)
            return r2
    }
}
