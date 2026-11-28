package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O5 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f78449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0.J5.b f78450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x0.G0.b f78451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S.T0 f78452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78453e;

    public O5(boolean r1, w0.J5.b r2, x0.G0.b r3, S.T0 r4, float r5) {
            r0 = this;
            r0.<init>()
            r0.f78449a = r1
            r0.f78450b = r2
            r0.f78451c = r3
            r0.f78452d = r4
            r0.f78453e = r5
            return
    }

    public static int c(int r13, java.util.List r14, p308oi.p r15) {
            r0 = r14
            java.util.Collection r0 = (java.util.Collection) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L9:
            if (r3 >= r1) goto L17b
            java.lang.Object r4 = r14.get(r3)
            r5 = r4
            m1.u r5 = (p252m1.InterfaceC5472u) r5
            java.lang.Object r5 = com.apple.android.music.library3.librarypin.q.k(r5)
            java.lang.String r6 = "TextField"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L177
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            java.lang.Object r1 = r15.invoke(r4, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r3 = r0.size()
            r4 = r2
        L31:
            r5 = 0
            if (r4 >= r3) goto L4b
            java.lang.Object r6 = r14.get(r4)
            r7 = r6
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            java.lang.Object r7 = com.apple.android.music.library3.librarypin.q.k(r7)
            java.lang.String r8 = "Label"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto L48
            goto L4c
        L48:
            int r4 = r4 + 1
            goto L31
        L4b:
            r6 = r5
        L4c:
            m1.u r6 = (p252m1.InterfaceC5472u) r6
            if (r6 == 0) goto L5f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            java.lang.Object r3 = r15.invoke(r6, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            goto L60
        L5f:
            r3 = r2
        L60:
            int r4 = r0.size()
            r6 = r2
        L65:
            if (r6 >= r4) goto L7e
            java.lang.Object r7 = r14.get(r6)
            r8 = r7
            m1.u r8 = (p252m1.InterfaceC5472u) r8
            java.lang.Object r8 = com.apple.android.music.library3.librarypin.q.k(r8)
            java.lang.String r9 = "Trailing"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L7b
            goto L7f
        L7b:
            int r6 = r6 + 1
            goto L65
        L7e:
            r7 = r5
        L7f:
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            if (r7 == 0) goto L92
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            java.lang.Object r4 = r15.invoke(r7, r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            goto L93
        L92:
            r4 = r2
        L93:
            int r6 = r0.size()
            r7 = r2
        L98:
            if (r7 >= r6) goto Lb1
            java.lang.Object r8 = r14.get(r7)
            r9 = r8
            m1.u r9 = (p252m1.InterfaceC5472u) r9
            java.lang.Object r9 = com.apple.android.music.library3.librarypin.q.k(r9)
            java.lang.String r10 = "Prefix"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto Lae
            goto Lb2
        Lae:
            int r7 = r7 + 1
            goto L98
        Lb1:
            r8 = r5
        Lb2:
            m1.u r8 = (p252m1.InterfaceC5472u) r8
            if (r8 == 0) goto Lc5
            java.lang.Integer r6 = java.lang.Integer.valueOf(r13)
            java.lang.Object r6 = r15.invoke(r8, r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            goto Lc6
        Lc5:
            r6 = r2
        Lc6:
            int r7 = r0.size()
            r8 = r2
        Lcb:
            if (r8 >= r7) goto Le4
            java.lang.Object r9 = r14.get(r8)
            r10 = r9
            m1.u r10 = (p252m1.InterfaceC5472u) r10
            java.lang.Object r10 = com.apple.android.music.library3.librarypin.q.k(r10)
            java.lang.String r11 = "Suffix"
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 == 0) goto Le1
            goto Le5
        Le1:
            int r8 = r8 + 1
            goto Lcb
        Le4:
            r9 = r5
        Le5:
            m1.u r9 = (p252m1.InterfaceC5472u) r9
            if (r9 == 0) goto Lf8
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            java.lang.Object r7 = r15.invoke(r9, r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto Lf9
        Lf8:
            r7 = r2
        Lf9:
            int r8 = r0.size()
            r9 = r2
        Lfe:
            if (r9 >= r8) goto L117
            java.lang.Object r10 = r14.get(r9)
            r11 = r10
            m1.u r11 = (p252m1.InterfaceC5472u) r11
            java.lang.Object r11 = com.apple.android.music.library3.librarypin.q.k(r11)
            java.lang.String r12 = "Leading"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto L114
            goto L118
        L114:
            int r9 = r9 + 1
            goto Lfe
        L117:
            r10 = r5
        L118:
            m1.u r10 = (p252m1.InterfaceC5472u) r10
            if (r10 == 0) goto L12b
            java.lang.Integer r8 = java.lang.Integer.valueOf(r13)
            java.lang.Object r8 = r15.invoke(r10, r8)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            goto L12c
        L12b:
            r8 = r2
        L12c:
            int r0 = r0.size()
            r9 = r2
        L131:
            if (r9 >= r0) goto L14b
            java.lang.Object r10 = r14.get(r9)
            r11 = r10
            m1.u r11 = (p252m1.InterfaceC5472u) r11
            java.lang.Object r11 = com.apple.android.music.library3.librarypin.q.k(r11)
            java.lang.String r12 = "Hint"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto L148
            r5 = r10
            goto L14b
        L148:
            int r9 = r9 + 1
            goto L131
        L14b:
            m1.u r5 = (p252m1.InterfaceC5472u) r5
            if (r5 == 0) goto L15e
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r13 = r15.invoke(r5, r13)
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            goto L15f
        L15e:
            r13 = r2
        L15f:
            r14 = 15
            long r14 = O1.b.b(r2, r2, r14)
            int r6 = r6 + r7
            int r1 = r1 + r6
            int r13 = r13 + r6
            int r13 = java.lang.Math.max(r13, r3)
            int r13 = java.lang.Math.max(r1, r13)
            int r13 = r13 + r8
            int r13 = r13 + r4
            int r13 = O1.b.g(r13, r14)
            return r13
        L177:
            int r3 = r3 + 1
            goto L9
        L17b:
            java.lang.String r13 = "Collection contains no element matching the predicate."
            Q1.a.c(r13)
            ai.h r13 = new ai.h
            r13.<init>()
            throw r13
    }

    public static final int d(p446w0.O5 r0, int r1, int r2, p252m1.y0 r3) {
            boolean r0 = r0.f78449a
            if (r0 == 0) goto L15
            int r0 = r3.f65020b
            int r1 = r1 - r0
            float r0 = (float) r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            r1 = 1
            float r1 = (float) r1
            r2 = 0
            float r1 = r1 + r2
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            return r0
        L15:
            return r2
    }

    public final int a(p252m1.InterfaceC5474v r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, long r16, boolean r18, float r19) {
            r6 = this;
            r0 = r19
            S.T0 r1 = r6.f78452d
            float r2 = r1.f18671c
            float r1 = r1.f18673e
            float r1 = r1 + r2
            int r1 = r7.x0(r1)
            r2 = 0
            if (r18 == 0) goto L12
            r3 = r2
            goto L16
        L12:
            int r3 = O1.q.n(r0, r9, r2)
        L16:
            int[] r3 = new int[]{r14, r12, r13, r3}
            r4 = r2
        L1b:
            r5 = 4
            if (r4 >= r5) goto L27
            r5 = r3[r4]
            int r8 = java.lang.Math.max(r8, r5)
            int r4 = r4 + 1
            goto L1b
        L27:
            if (r9 <= 0) goto L43
            if (r18 != 0) goto L43
            r3 = 2
            float r3 = (float) r3
            float r6 = r6.f78453e
            float r6 = r6 * r3
            int r6 = r7.x0(r6)
            I.w r7 = p486y0.B.f84180a
            float r7 = r7.a(r0)
            int r7 = O1.q.n(r7, r2, r9)
            int r6 = java.lang.Math.max(r6, r7)
            goto L44
        L43:
            r6 = r2
        L44:
            int r1 = r1 + r6
            int r1 = r1 + r8
            if (r18 == 0) goto L49
            goto L4a
        L49:
            r9 = r2
        L4a:
            int r6 = java.lang.Math.max(r11, r1)
            int r6 = java.lang.Math.max(r10, r6)
            int r6 = r6 + r9
            int r6 = r6 + r15
            r7 = r16
            int r6 = O1.b.f(r6, r7)
            return r6
    }

    public final int b(p252m1.InterfaceC5474v r22, java.util.List<? extends p252m1.InterfaceC5472u> r23, int r24, p308oi.p<? super p252m1.InterfaceC5472u, ? super java.lang.Integer, java.lang.Integer> r25) {
            r21 = this;
            r0 = r23
            r1 = r25
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            int r3 = r2.size()
            r5 = 0
        Lc:
            if (r5 >= r3) goto L25
            java.lang.Object r7 = r0.get(r5)
            r8 = r7
            m1.u r8 = (p252m1.InterfaceC5472u) r8
            java.lang.Object r8 = com.apple.android.music.library3.librarypin.q.k(r8)
            java.lang.String r9 = "Leading"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto L22
            goto L26
        L22:
            int r5 = r5 + 1
            goto Lc
        L25:
            r7 = 0
        L26:
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r7 == 0) goto L47
            int r5 = r7.x(r3)
            r8 = r24
            int r5 = com.apple.android.music.library3.librarypin.q.o(r8, r5)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            java.lang.Object r7 = r1.invoke(r7, r9)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r11 = r7
            goto L4b
        L47:
            r8 = r24
            r5 = r8
            r11 = 0
        L4b:
            int r7 = r2.size()
            r9 = 0
        L50:
            if (r9 >= r7) goto L69
            java.lang.Object r10 = r0.get(r9)
            r12 = r10
            m1.u r12 = (p252m1.InterfaceC5472u) r12
            java.lang.Object r12 = com.apple.android.music.library3.librarypin.q.k(r12)
            java.lang.String r13 = "Trailing"
            boolean r12 = kotlin.jvm.internal.l.c(r12, r13)
            if (r12 == 0) goto L66
            goto L6a
        L66:
            int r9 = r9 + 1
            goto L50
        L69:
            r10 = 0
        L6a:
            m1.u r10 = (p252m1.InterfaceC5472u) r10
            if (r10 == 0) goto L86
            int r7 = r10.x(r3)
            int r5 = com.apple.android.music.library3.librarypin.q.o(r5, r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            java.lang.Object r7 = r1.invoke(r10, r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r12 = r7
            goto L87
        L86:
            r12 = 0
        L87:
            int r7 = r2.size()
            r9 = 0
        L8c:
            if (r9 >= r7) goto La5
            java.lang.Object r10 = r0.get(r9)
            r13 = r10
            m1.u r13 = (p252m1.InterfaceC5472u) r13
            java.lang.Object r13 = com.apple.android.music.library3.librarypin.q.k(r13)
            java.lang.String r14 = "Label"
            boolean r13 = kotlin.jvm.internal.l.c(r13, r14)
            if (r13 == 0) goto La2
            goto La6
        La2:
            int r9 = r9 + 1
            goto L8c
        La5:
            r10 = 0
        La6:
            m1.u r10 = (p252m1.InterfaceC5472u) r10
            if (r10 == 0) goto Lba
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Object r7 = r1.invoke(r10, r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r10 = r7
            goto Lbb
        Lba:
            r10 = 0
        Lbb:
            int r7 = r2.size()
            r9 = 0
        Lc0:
            if (r9 >= r7) goto Ld9
            java.lang.Object r13 = r0.get(r9)
            r14 = r13
            m1.u r14 = (p252m1.InterfaceC5472u) r14
            java.lang.Object r14 = com.apple.android.music.library3.librarypin.q.k(r14)
            java.lang.String r15 = "Prefix"
            boolean r14 = kotlin.jvm.internal.l.c(r14, r15)
            if (r14 == 0) goto Ld6
            goto Lda
        Ld6:
            int r9 = r9 + 1
            goto Lc0
        Ld9:
            r13 = 0
        Lda:
            m1.u r13 = (p252m1.InterfaceC5472u) r13
            if (r13 == 0) goto Lf6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Object r7 = r1.invoke(r13, r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            int r9 = r13.x(r3)
            int r5 = com.apple.android.music.library3.librarypin.q.o(r5, r9)
            r13 = r7
            goto Lf7
        Lf6:
            r13 = 0
        Lf7:
            int r7 = r2.size()
            r9 = 0
        Lfc:
            if (r9 >= r7) goto L115
            java.lang.Object r14 = r0.get(r9)
            r15 = r14
            m1.u r15 = (p252m1.InterfaceC5472u) r15
            java.lang.Object r15 = com.apple.android.music.library3.librarypin.q.k(r15)
            java.lang.String r6 = "Suffix"
            boolean r6 = kotlin.jvm.internal.l.c(r15, r6)
            if (r6 == 0) goto L112
            goto L116
        L112:
            int r9 = r9 + 1
            goto Lfc
        L115:
            r14 = 0
        L116:
            m1.u r14 = (p252m1.InterfaceC5472u) r14
            if (r14 == 0) goto L132
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.Object r6 = r1.invoke(r14, r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r3 = r14.x(r3)
            int r5 = com.apple.android.music.library3.librarypin.q.o(r5, r3)
            r14 = r6
            goto L133
        L132:
            r14 = 0
        L133:
            int r3 = r2.size()
            r6 = 0
        L138:
            if (r6 >= r3) goto L1e3
            java.lang.Object r7 = r0.get(r6)
            r9 = r7
            m1.u r9 = (p252m1.InterfaceC5472u) r9
            java.lang.Object r9 = com.apple.android.music.library3.librarypin.q.k(r9)
            java.lang.String r15 = "TextField"
            boolean r9 = kotlin.jvm.internal.l.c(r9, r15)
            if (r9 == 0) goto L1de
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            java.lang.Object r3 = r1.invoke(r7, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r9 = r3.intValue()
            int r3 = r2.size()
            r6 = 0
        L160:
            if (r6 >= r3) goto L179
            java.lang.Object r7 = r0.get(r6)
            r15 = r7
            m1.u r15 = (p252m1.InterfaceC5472u) r15
            java.lang.Object r15 = com.apple.android.music.library3.librarypin.q.k(r15)
            java.lang.String r4 = "Hint"
            boolean r4 = kotlin.jvm.internal.l.c(r15, r4)
            if (r4 == 0) goto L176
            goto L17a
        L176:
            int r6 = r6 + 1
            goto L160
        L179:
            r7 = 0
        L17a:
            m1.u r7 = (p252m1.InterfaceC5472u) r7
            if (r7 == 0) goto L18e
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            java.lang.Object r3 = r1.invoke(r7, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r15 = r3
            goto L18f
        L18e:
            r15 = 0
        L18f:
            int r2 = r2.size()
            r3 = 0
        L194:
            if (r3 >= r2) goto L1ae
            java.lang.Object r4 = r0.get(r3)
            r5 = r4
            m1.u r5 = (p252m1.InterfaceC5472u) r5
            java.lang.Object r5 = com.apple.android.music.library3.librarypin.q.k(r5)
            java.lang.String r6 = "Supporting"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto L1ab
            r6 = r4
            goto L1af
        L1ab:
            int r3 = r3 + 1
            goto L194
        L1ae:
            r6 = 0
        L1af:
            m1.u r6 = (p252m1.InterfaceC5472u) r6
            if (r6 == 0) goto L1c4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            java.lang.Object r0 = r1.invoke(r6, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r16 = r0
            goto L1c6
        L1c4:
            r16 = 0
        L1c6:
            r0 = 15
            r4 = 0
            long r17 = O1.b.b(r4, r4, r0)
            r19 = 0
            r7 = r21
            x0.G0$b r0 = r7.f78451c
            float r20 = r0.invoke()
            r8 = r22
            int r0 = r7.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r20)
            return r0
        L1de:
            r4 = 0
            int r6 = r6 + 1
            goto L138
        L1e3:
            java.lang.String r0 = "Collection contains no element matching the predicate."
            Q1.a.c(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(p252m1.InterfaceC5474v r1, java.util.List<? extends p252m1.InterfaceC5472u> r2, int r3) {
            r0 = this;
            w0.L5 r0 = new w0.L5
            r0.<init>()
            int r0 = c(r3, r2, r0)
            return r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r40, java.util.List<? extends p252m1.Z> r41, long r42) {
            r39 = this;
            r0 = r39
            r1 = r40
            r14 = r41
            x0.G0$b r2 = r0.f78451c
            float r13 = r2.invoke()
            S.T0 r2 = r0.f78452d
            float r3 = r2.f18671c
            int r15 = r1.x0(r3)
            float r2 = r2.f18673e
            int r2 = r1.x0(r2)
            r7 = 0
            r8 = 0
            r5 = 0
            r6 = 0
            r9 = 10
            r3 = r42
            long r5 = O1.a.a(r3, r5, r6, r7, r8, r9)
            r3 = r14
            java.util.Collection r3 = (java.util.Collection) r3
            int r4 = r3.size()
            r8 = r7
        L2e:
            if (r8 >= r4) goto L47
            java.lang.Object r10 = r14.get(r8)
            r11 = r10
            m1.Z r11 = (p252m1.Z) r11
            java.lang.Object r11 = p252m1.D.a(r11)
            java.lang.String r12 = "Leading"
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto L44
            goto L48
        L44:
            int r8 = r8 + 1
            goto L2e
        L47:
            r10 = 0
        L48:
            m1.Z r10 = (p252m1.Z) r10
            if (r10 == 0) goto L51
            m1.y0 r4 = r10.z(r5)
            goto L52
        L51:
            r4 = 0
        L52:
            if (r4 == 0) goto L57
            int r8 = r4.f65019a
            goto L58
        L57:
            r8 = r7
        L58:
            if (r4 == 0) goto L5d
            int r10 = r4.f65020b
            goto L5e
        L5d:
            r10 = r7
        L5e:
            int r10 = java.lang.Math.max(r7, r10)
            int r11 = r3.size()
            r12 = r7
        L67:
            if (r12 >= r11) goto L82
            java.lang.Object r16 = r14.get(r12)
            r17 = r16
            m1.Z r17 = (p252m1.Z) r17
            java.lang.Object r9 = p252m1.D.a(r17)
            java.lang.String r7 = "Trailing"
            boolean r7 = kotlin.jvm.internal.l.c(r9, r7)
            if (r7 == 0) goto L7e
            goto L84
        L7e:
            int r12 = r12 + 1
            r7 = 0
            goto L67
        L82:
            r16 = 0
        L84:
            r7 = r16
            m1.Z r7 = (p252m1.Z) r7
            r9 = 2
            if (r7 == 0) goto L96
            int r11 = -r8
            r12 = 0
            long r0 = O1.b.j(r11, r12, r5, r9)
            m1.y0 r0 = r7.z(r0)
            goto L97
        L96:
            r0 = 0
        L97:
            if (r0 == 0) goto L9c
            int r1 = r0.f65019a
            goto L9d
        L9c:
            r1 = 0
        L9d:
            int r8 = r8 + r1
            if (r0 == 0) goto La3
            int r1 = r0.f65020b
            goto La4
        La3:
            r1 = 0
        La4:
            int r1 = java.lang.Math.max(r10, r1)
            int r7 = r3.size()
            r10 = 0
        Lad:
            if (r10 >= r7) goto Lc7
            java.lang.Object r11 = r14.get(r10)
            r12 = r11
            m1.Z r12 = (p252m1.Z) r12
            java.lang.Object r12 = p252m1.D.a(r12)
            java.lang.String r9 = "Prefix"
            boolean r9 = kotlin.jvm.internal.l.c(r12, r9)
            if (r9 == 0) goto Lc3
            goto Lc8
        Lc3:
            int r10 = r10 + 1
            r9 = 2
            goto Lad
        Lc7:
            r11 = 0
        Lc8:
            m1.Z r11 = (p252m1.Z) r11
            if (r11 == 0) goto Ld9
            int r7 = -r8
            r10 = r8
            r9 = 2
            r12 = 0
            long r7 = O1.b.j(r7, r12, r5, r9)
            m1.y0 r7 = r11.z(r7)
            goto Ldb
        Ld9:
            r10 = r8
            r7 = 0
        Ldb:
            if (r7 == 0) goto Le0
            int r8 = r7.f65019a
            goto Le1
        Le0:
            r8 = 0
        Le1:
            int r8 = r8 + r10
            if (r7 == 0) goto Le7
            int r9 = r7.f65020b
            goto Le8
        Le7:
            r9 = 0
        Le8:
            int r1 = java.lang.Math.max(r1, r9)
            int r9 = r3.size()
            r10 = 0
        Lf1:
            if (r10 >= r9) goto L10e
            java.lang.Object r11 = r14.get(r10)
            r12 = r11
            m1.Z r12 = (p252m1.Z) r12
            java.lang.Object r12 = p252m1.D.a(r12)
            r25 = r3
            java.lang.String r3 = "Suffix"
            boolean r3 = kotlin.jvm.internal.l.c(r12, r3)
            if (r3 == 0) goto L109
            goto L111
        L109:
            int r10 = r10 + 1
            r3 = r25
            goto Lf1
        L10e:
            r25 = r3
            r11 = 0
        L111:
            m1.Z r11 = (p252m1.Z) r11
            if (r11 == 0) goto L121
            int r3 = -r8
            r9 = 2
            r12 = 0
            long r9 = O1.b.j(r3, r12, r5, r9)
            m1.y0 r3 = r11.z(r9)
            goto L122
        L121:
            r3 = 0
        L122:
            if (r3 == 0) goto L127
            int r9 = r3.f65019a
            goto L128
        L127:
            r9 = 0
        L128:
            int r8 = r8 + r9
            if (r3 == 0) goto L12e
            int r9 = r3.f65020b
            goto L12f
        L12e:
            r9 = 0
        L12f:
            int r1 = java.lang.Math.max(r1, r9)
            int r9 = r25.size()
            r10 = 0
        L138:
            if (r10 >= r9) goto L156
            java.lang.Object r11 = r14.get(r10)
            r16 = r11
            m1.Z r16 = (p252m1.Z) r16
            java.lang.Object r12 = p252m1.D.a(r16)
            r16 = r9
            java.lang.String r9 = "Label"
            boolean r9 = kotlin.jvm.internal.l.c(r12, r9)
            if (r9 == 0) goto L151
            goto L157
        L151:
            int r10 = r10 + 1
            r9 = r16
            goto L138
        L156:
            r11 = 0
        L157:
            m1.Z r11 = (p252m1.Z) r11
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
            r9.<init>()
            int r10 = -r2
            int r12 = -r8
            r27 = r13
            long r12 = O1.b.i(r12, r10, r5)
            if (r11 == 0) goto L16d
            m1.y0 r10 = r11.z(r12)
            goto L16e
        L16d:
            r10 = 0
        L16e:
            r9.f62969a = r10
            int r10 = r25.size()
            r11 = 0
        L175:
            if (r11 >= r10) goto L192
            java.lang.Object r12 = r14.get(r11)
            r13 = r12
            m1.Z r13 = (p252m1.Z) r13
            java.lang.Object r13 = p252m1.D.a(r13)
            r28 = r2
            java.lang.String r2 = "Supporting"
            boolean r2 = kotlin.jvm.internal.l.c(r13, r2)
            if (r2 == 0) goto L18d
            goto L195
        L18d:
            int r11 = r11 + 1
            r2 = r28
            goto L175
        L192:
            r28 = r2
            r12 = 0
        L195:
            m1.Z r12 = (p252m1.Z) r12
            if (r12 == 0) goto L1a2
            int r2 = O1.a.j(r42)
            int r2 = r12.o(r2)
            goto L1a3
        L1a2:
            r2 = 0
        L1a3:
            T r10 = r9.f62969a
            m1.y0 r10 = (p252m1.y0) r10
            if (r10 == 0) goto L1af
            int r10 = r10.f65020b
            r24 = r10
        L1ad:
            r10 = 0
            goto L1b2
        L1af:
            r24 = 0
            goto L1ad
        L1b2:
            int r11 = r24 + 0
            int r11 = r11 + r15
            r20 = 0
            r21 = 0
            r18 = 0
            r19 = 0
            r22 = 11
            r16 = r42
            r10 = r12
            long r12 = O1.a.a(r16, r18, r19, r20, r21, r22)
            r16 = r2
            int r2 = -r11
            int r2 = r2 - r28
            int r2 = r2 - r16
            int r8 = -r8
            long r12 = O1.b.i(r8, r2, r12)
            int r2 = r25.size()
            r8 = 0
        L1d7:
            java.lang.String r25 = "Collection contains no element matching the predicate."
            if (r8 >= r2) goto L3f8
            java.lang.Object r16 = r14.get(r8)
            r17 = r2
            r2 = r16
            m1.Z r2 = (p252m1.Z) r2
            r16 = r8
            java.lang.Object r8 = p252m1.D.a(r2)
            r29 = r10
            java.lang.String r10 = "TextField"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r10)
            if (r8 == 0) goto L3d1
            m1.y0 r2 = r2.z(r12)
            r20 = 0
            r21 = 0
            r18 = 0
            r19 = 0
            r22 = 14
            r16 = r12
            long r12 = O1.a.a(r16, r18, r19, r20, r21, r22)
            r16 = r14
            java.util.Collection r16 = (java.util.Collection) r16
            int r8 = r16.size()
            r10 = 0
        L212:
            if (r10 >= r8) goto L232
            java.lang.Object r17 = r14.get(r10)
            r18 = r17
            m1.Z r18 = (p252m1.Z) r18
            r19 = r8
            java.lang.Object r8 = p252m1.D.a(r18)
            r18 = r10
            java.lang.String r10 = "Hint"
            boolean r8 = kotlin.jvm.internal.l.c(r8, r10)
            if (r8 == 0) goto L22d
            goto L234
        L22d:
            int r10 = r18 + 1
            r8 = r19
            goto L212
        L232:
            r17 = 0
        L234:
            r8 = r17
            m1.Z r8 = (p252m1.Z) r8
            if (r8 == 0) goto L23f
            m1.y0 r8 = r8.z(r12)
            goto L240
        L23f:
            r8 = 0
        L240:
            int r10 = r2.f65020b
            if (r8 == 0) goto L247
            int r12 = r8.f65020b
            goto L248
        L247:
            r12 = 0
        L248:
            int r10 = java.lang.Math.max(r10, r12)
            int r10 = r10 + r11
            int r10 = r10 + r28
            int r1 = java.lang.Math.max(r1, r10)
            if (r4 == 0) goto L258
            int r12 = r4.f65019a
            goto L259
        L258:
            r12 = 0
        L259:
            if (r0 == 0) goto L25e
            int r10 = r0.f65019a
            goto L25f
        L25e:
            r10 = 0
        L25f:
            if (r7 == 0) goto L264
            int r11 = r7.f65019a
            goto L265
        L264:
            r11 = 0
        L265:
            if (r3 == 0) goto L26c
            int r13 = r3.f65019a
        L269:
            r17 = r10
            goto L26e
        L26c:
            r13 = 0
            goto L269
        L26e:
            int r10 = r2.f65019a
            r18 = r10
            T r10 = r9.f62969a
            m1.y0 r10 = (p252m1.y0) r10
            if (r10 == 0) goto L27b
            int r10 = r10.f65019a
            goto L27c
        L27b:
            r10 = 0
        L27c:
            r19 = r11
            if (r8 == 0) goto L283
            int r11 = r8.f65019a
            goto L284
        L283:
            r11 = 0
        L284:
            int r13 = r19 + r13
            r19 = r11
            int r11 = r18 + r13
            int r13 = r19 + r13
            int r10 = java.lang.Math.max(r13, r10)
            int r10 = java.lang.Math.max(r11, r10)
            int r10 = r10 + r12
            int r10 = r10 + r17
            r11 = r42
            int r33 = O1.b.g(r10, r11)
            int r1 = -r1
            r10 = 1
            r13 = 0
            long r30 = O1.b.j(r13, r1, r5, r10)
            r34 = 0
            r35 = 0
            r32 = 0
            r36 = 9
            long r5 = O1.a.a(r30, r32, r33, r34, r35, r36)
            if (r29 == 0) goto L2b9
            r10 = r29
            m1.y0 r1 = r10.z(r5)
            goto L2ba
        L2b9:
            r1 = 0
        L2ba:
            if (r1 == 0) goto L2c2
            int r5 = r1.f65020b
            r17 = r5
        L2c0:
            r5 = r2
            goto L2c5
        L2c2:
            r17 = r13
            goto L2c0
        L2c5:
            int r2 = r5.f65020b
            T r6 = r9.f62969a
            m1.y0 r6 = (p252m1.y0) r6
            if (r6 == 0) goto L2d0
            int r6 = r6.f65020b
            goto L2d1
        L2d0:
            r6 = r13
        L2d1:
            if (r4 == 0) goto L2db
            int r10 = r4.f65020b
            r37 = r10
            r10 = r4
            r4 = r37
            goto L2dd
        L2db:
            r10 = r4
            r4 = r13
        L2dd:
            if (r0 == 0) goto L2e7
            int r13 = r0.f65020b
            r37 = r13
            r13 = r5
            r5 = r37
            goto L2e9
        L2e7:
            r13 = r5
            r5 = 0
        L2e9:
            r18 = r0
            if (r7 == 0) goto L2f5
            int r0 = r7.f65020b
            r37 = r6
            r6 = r0
            r0 = r37
            goto L2f7
        L2f5:
            r0 = r6
            r6 = 0
        L2f7:
            r19 = r0
            if (r3 == 0) goto L301
            int r0 = r3.f65020b
            r23 = r7
            r7 = r0
            goto L304
        L301:
            r23 = r7
            r7 = 0
        L304:
            if (r8 == 0) goto L30e
            int r0 = r8.f65020b
            r37 = r8
            r8 = r0
            r0 = r37
            goto L310
        L30e:
            r0 = r8
            r8 = 0
        L310:
            if (r1 == 0) goto L33a
            r20 = r0
            int r0 = r1.f65020b
            r21 = r9
            r26 = r20
            r9 = r0
            r22 = r13
            r28 = r16
            r13 = r27
            r24 = 0
            r16 = r1
            r20 = r3
            r27 = r15
            r3 = r19
            r19 = r23
            r15 = r33
            r0 = r39
            r1 = r40
            r23 = r18
        L335:
            r18 = r10
            r10 = r11
            r12 = 0
            goto L35a
        L33a:
            r26 = r0
            r21 = r9
            r9 = 0
            r20 = r3
            r22 = r13
            r28 = r16
            r3 = r19
            r19 = r23
            r13 = r27
            r24 = 0
            r0 = r39
            r16 = r1
            r27 = r15
            r23 = r18
            r15 = r33
            r1 = r40
            goto L335
        L35a:
            int r8 = r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13)
            int r0 = r8 - r17
            int r4 = r0 + 0
            int r0 = r28.size()
            r7 = r24
        L368:
            if (r7 >= r0) goto L3c8
            java.lang.Object r1 = r14.get(r7)
            m1.Z r1 = (p252m1.Z) r1
            java.lang.Object r2 = p252m1.D.a(r1)
            java.lang.String r3 = "Container"
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L3bd
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r15 == r0) goto L383
            r7 = r15
            goto L385
        L383:
            r7 = r24
        L385:
            if (r4 == r0) goto L389
            r0 = r4
            goto L38b
        L389:
            r0 = r24
        L38b:
            long r2 = O1.b.a(r7, r15, r0, r4)
            m1.y0 r0 = r1.z(r2)
            r33 = r15
            r15 = r0
            w0.M5 r0 = new w0.M5
            r3 = r39
            r6 = r40
            r2 = r12
            r17 = r13
            r11 = r18
            r13 = r19
            r14 = r20
            r1 = r21
            r9 = r22
            r12 = r23
            r10 = r26
            r5 = r27
            r7 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r2 = r6
            r15 = r7
            bi.y r1 = p042bi.y.f36259a
            m1.b0 r0 = r2.G0(r15, r8, r1, r0)
            return r0
        L3bd:
            r2 = r40
            r3 = r12
            r5 = r22
            r12 = r23
            int r7 = r7 + 1
            r12 = r3
            goto L368
        L3c8:
            Q1.a.c(r25)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L3d1:
            r2 = r40
            r20 = r3
            r18 = r4
            r19 = r7
            r21 = r9
            r7 = r12
            r13 = r27
            r10 = r29
            r3 = 0
            r24 = 0
            r12 = r0
            r27 = r15
            int r0 = r16 + 1
            r2 = r17
            r3 = r20
            r27 = r13
            r37 = r7
            r8 = r0
            r0 = r12
            r7 = r19
            r12 = r37
            goto L1d7
        L3f8:
            Q1.a.c(r25)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(p252m1.InterfaceC5474v r2, java.util.List<? extends p252m1.InterfaceC5472u> r3, int r4) {
            r1 = this;
            w0.N5 r0 = new w0.N5
            r0.<init>()
            int r1 = r1.b(r2, r3, r4, r0)
            return r1
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(p252m1.InterfaceC5474v r3, java.util.List<? extends p252m1.InterfaceC5472u> r4, int r5) {
            r2 = this;
            cb.U r0 = new cb.U
            r1 = 1
            r0.<init>(r1)
            int r2 = r2.b(r3, r4, r5, r0)
            return r2
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(p252m1.InterfaceC5474v r1, java.util.List<? extends p252m1.InterfaceC5472u> r2, int r3) {
            r0 = this;
            j3.l r0 = new j3.l
            r1 = 1
            r0.<init>(r1)
            int r0 = c(r3, r2, r0)
            return r0
    }
}
