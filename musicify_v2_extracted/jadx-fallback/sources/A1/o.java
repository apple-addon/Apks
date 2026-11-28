package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.text.Layout f145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean[] f148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f149e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f152c;

        public a(int r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f150a = r1
                r0.f151b = r2
                r0.f152c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof A1.o.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                A1.o$a r5 = (A1.o.a) r5
                int r1 = r5.f150a
                int r3 = r4.f150a
                if (r3 == r1) goto L13
                return r2
            L13:
                int r1 = r4.f151b
                int r3 = r5.f151b
                if (r1 == r3) goto L1a
                return r2
            L1a:
                boolean r4 = r4.f152c
                boolean r5 = r5.f152c
                if (r4 == r5) goto L21
                return r2
            L21:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f150a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f151b
                int r0 = I.W.a(r2, r0, r1)
                boolean r3 = r3.f152c
                int r3 = java.lang.Boolean.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "BidiRun(start="
                r0.<init>(r1)
                int r1 = r2.f150a
                r0.append(r1)
                java.lang.String r1 = ", end="
                r0.append(r1)
                int r1 = r2.f151b
                r0.append(r1)
                java.lang.String r1 = ", isRtl="
                r0.append(r1)
                boolean r2 = r2.f152c
                r1 = 41
                java.lang.String r2 = I8.a.a(r0, r2, r1)
                return r2
        }
    }

    public o(android.text.Layout r6) {
            r5 = this;
            r5.<init>()
            r5.f145a = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r0 = 0
            r1 = r0
        Lc:
            android.text.Layout r2 = r5.f145a
            java.lang.CharSequence r2 = r2.getText()
            r3 = 4
            r4 = 10
            int r1 = Gj.A.N(r2, r4, r1, r3)
            if (r1 >= 0) goto L26
            android.text.Layout r1 = r5.f145a
            java.lang.CharSequence r1 = r1.getText()
            int r1 = r1.length()
            goto L28
        L26:
            int r1 = r1 + 1
        L28:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r6.add(r2)
            android.text.Layout r2 = r5.f145a
            java.lang.CharSequence r2 = r2.getText()
            int r2 = r2.length()
            if (r1 < r2) goto Lc
            r5.f146b = r6
            int r6 = r6.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r6)
        L46:
            if (r0 >= r6) goto L4f
            r2 = 0
            r1.add(r2)
            int r0 = r0 + 1
            goto L46
        L4f:
            r5.f147c = r1
            java.util.ArrayList r6 = r5.f146b
            int r6 = r6.size()
            boolean[] r6 = new boolean[r6]
            r5.f148d = r6
            java.util.ArrayList r5 = r5.f146b
            r5.size()
            return
    }

    public final java.text.Bidi a(int r14) {
            r13 = this;
            boolean[] r0 = r13.f148d
            boolean r1 = r0[r14]
            java.util.ArrayList r2 = r13.f147c
            if (r1 == 0) goto Lf
            java.lang.Object r13 = r2.get(r14)
            java.text.Bidi r13 = (java.text.Bidi) r13
            return r13
        Lf:
            java.util.ArrayList r1 = r13.f146b
            r3 = 0
            if (r14 != 0) goto L16
            r4 = r3
            goto L22
        L16:
            int r4 = r14 + (-1)
            java.lang.Object r4 = r1.get(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
        L22:
            java.lang.Object r1 = r1.get(r14)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r10 = r1 - r4
            char[] r5 = r13.f149e
            if (r5 == 0) goto L38
            int r6 = r5.length
            if (r6 >= r10) goto L36
            goto L38
        L36:
            r6 = r5
            goto L3b
        L38:
            char[] r5 = new char[r10]
            goto L36
        L3b:
            android.text.Layout r5 = r13.f145a
            java.lang.CharSequence r7 = r5.getText()
            android.text.TextUtils.getChars(r7, r4, r1, r6, r3)
            boolean r1 = java.text.Bidi.requiresBidi(r6, r3, r10)
            r4 = 1
            r12 = 0
            if (r1 == 0) goto L6c
            int r1 = r13.e(r14)
            int r1 = r5.getLineForOffset(r1)
            int r1 = r5.getParagraphDirection(r1)
            r5 = -1
            if (r1 != r5) goto L5d
            r11 = r4
            goto L5e
        L5d:
            r11 = r3
        L5e:
            java.text.Bidi r5 = new java.text.Bidi
            r9 = 0
            r7 = 0
            r8 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            int r1 = r5.getRunCount()
            if (r1 != r4) goto L6d
        L6c:
            r5 = r12
        L6d:
            r2.set(r14, r5)
            r0[r14] = r4
            if (r5 == 0) goto L7b
            char[] r14 = r13.f149e
            if (r6 != r14) goto L7a
            r6 = r12
            goto L7b
        L7a:
            r6 = r14
        L7b:
            r13.f149e = r6
            return r5
    }

    public final float b(int r2, boolean r3) {
            r1 = this;
            android.text.Layout r1 = r1.f145a
            int r0 = r1.getLineForOffset(r2)
            int r0 = r1.getLineEnd(r0)
            if (r2 <= r0) goto Ld
            r2 = r0
        Ld:
            if (r3 == 0) goto L14
            float r1 = r1.getPrimaryHorizontal(r2)
            return r1
        L14:
            float r1 = r1.getSecondaryHorizontal(r2)
            return r1
    }

    public final float c(int r18, boolean r19, boolean r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r20
            if (r2 != 0) goto Ld
            float r0 = r17.b(r18, r19)
            return r0
        Ld:
            android.text.Layout r3 = r0.f145a
            int r4 = p378s7.x.d(r3, r1, r2)
            int r5 = r3.getLineStart(r4)
            int r6 = r3.getLineEnd(r4)
            if (r1 == r5) goto L24
            if (r1 == r6) goto L24
            float r0 = r17.b(r18, r19)
            return r0
        L24:
            if (r1 == 0) goto L169
            java.lang.CharSequence r7 = r3.getText()
            int r7 = r7.length()
            if (r1 != r7) goto L32
            goto L169
        L32:
            int r2 = r0.d(r1, r2)
            int r7 = r0.e(r2)
            int r7 = r3.getLineForOffset(r7)
            int r7 = r3.getParagraphDirection(r7)
            r9 = -1
            r10 = 1
            if (r7 != r9) goto L48
            r7 = r10
            goto L49
        L48:
            r7 = 0
        L49:
            int r6 = r0.f(r6, r5)
            int r11 = r0.e(r2)
            int r12 = r5 - r11
            int r11 = r6 - r11
            java.text.Bidi r2 = r0.a(r2)
            if (r2 == 0) goto L60
            java.text.Bidi r2 = r2.createLineBidi(r12, r11)
            goto L61
        L60:
            r2 = 0
        L61:
            if (r2 == 0) goto L69
            int r11 = r2.getRunCount()
            if (r11 != r10) goto L6c
        L69:
            r13 = 0
            goto L147
        L6c:
            int r11 = r2.getRunCount()
            A1.o$a[] r12 = new A1.o.a[r11]
            r13 = 0
        L73:
            if (r13 >= r11) goto L96
            A1.o$a r14 = new A1.o$a
            int r15 = r2.getRunStart(r13)
            int r15 = r15 + r5
            int r16 = r2.getRunLimit(r13)
            int r9 = r16 + r5
            int r16 = r2.getRunLevel(r13)
            int r8 = r16 % 2
            if (r8 != r10) goto L8c
            r8 = r10
            goto L8d
        L8c:
            r8 = 0
        L8d:
            r14.<init>(r15, r9, r8)
            r12[r13] = r14
            int r13 = r13 + 1
            r9 = -1
            goto L73
        L96:
            int r8 = r2.getRunCount()
            byte[] r9 = new byte[r8]
            r13 = 0
        L9d:
            if (r13 >= r8) goto La9
            int r14 = r2.getRunLevel(r13)
            byte r14 = (byte) r14
            r9[r13] = r14
            int r13 = r13 + 1
            goto L9d
        La9:
            r13 = 0
            java.text.Bidi.reorderVisually(r9, r13, r12, r13, r11)
            if (r1 != r5) goto Lf7
            r0 = r13
        Lb0:
            if (r0 >= r11) goto Lbd
            r2 = r12[r0]
            int r2 = r2.f150a
            if (r2 != r1) goto Lba
            r9 = r0
            goto Lbe
        Lba:
            int r0 = r0 + 1
            goto Lb0
        Lbd:
            r9 = -1
        Lbe:
            r0 = r12[r9]
            if (r19 != 0) goto Lc9
            boolean r0 = r0.f152c
            if (r7 != r0) goto Lc7
            goto Lc9
        Lc7:
            r8 = r7
            goto Lce
        Lc9:
            if (r7 != 0) goto Lcd
            r8 = r10
            goto Lce
        Lcd:
            r8 = r13
        Lce:
            if (r9 != 0) goto Ld7
            if (r8 == 0) goto Ld7
            float r0 = r3.getLineLeft(r4)
            return r0
        Ld7:
            int r11 = r11 - r10
            if (r9 != r11) goto Le1
            if (r8 != 0) goto Le1
            float r0 = r3.getLineRight(r4)
            return r0
        Le1:
            if (r8 == 0) goto Led
            int r9 = r9 - r10
            r0 = r12[r9]
            int r0 = r0.f150a
            float r0 = r3.getPrimaryHorizontal(r0)
            return r0
        Led:
            int r9 = r9 + r10
            r0 = r12[r9]
            int r0 = r0.f150a
            float r0 = r3.getPrimaryHorizontal(r0)
            return r0
        Lf7:
            if (r1 <= r6) goto Lfe
            int r0 = r0.f(r1, r5)
            goto Lff
        Lfe:
            r0 = r1
        Lff:
            r1 = r13
        L100:
            if (r1 >= r11) goto L10d
            r2 = r12[r1]
            int r2 = r2.f151b
            if (r2 != r0) goto L10a
            r9 = r1
            goto L10e
        L10a:
            int r1 = r1 + 1
            goto L100
        L10d:
            r9 = -1
        L10e:
            r0 = r12[r9]
            if (r19 != 0) goto L11d
            boolean r0 = r0.f152c
            if (r7 != r0) goto L117
            goto L11d
        L117:
            if (r7 != 0) goto L11b
            r8 = r10
            goto L11e
        L11b:
            r8 = r13
            goto L11e
        L11d:
            r8 = r7
        L11e:
            if (r9 != 0) goto L127
            if (r8 == 0) goto L127
            float r0 = r3.getLineLeft(r4)
            return r0
        L127:
            int r11 = r11 - r10
            if (r9 != r11) goto L131
            if (r8 != 0) goto L131
            float r0 = r3.getLineRight(r4)
            return r0
        L131:
            if (r8 == 0) goto L13d
            int r9 = r9 - r10
            r0 = r12[r9]
            int r0 = r0.f151b
            float r0 = r3.getPrimaryHorizontal(r0)
            return r0
        L13d:
            int r9 = r9 + r10
            r0 = r12[r9]
            int r0 = r0.f151b
            float r0 = r3.getPrimaryHorizontal(r0)
            return r0
        L147:
            boolean r0 = r3.isRtlCharAt(r5)
            if (r19 != 0) goto L14f
            if (r7 != r0) goto L154
        L14f:
            if (r7 != 0) goto L153
            r7 = r10
            goto L154
        L153:
            r7 = r13
        L154:
            if (r1 != r5) goto L158
            r8 = r7
            goto L15d
        L158:
            if (r7 != 0) goto L15c
            r8 = r10
            goto L15d
        L15c:
            r8 = r13
        L15d:
            if (r8 == 0) goto L164
            float r0 = r3.getLineLeft(r4)
            return r0
        L164:
            float r0 = r3.getLineRight(r4)
            return r0
        L169:
            float r0 = r17.b(r18, r19)
            return r0
    }

    public final int d(int r2, boolean r3) {
            r1 = this;
            java.util.ArrayList r1 = r1.f146b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            int r0 = p042bi.o.q(r1, r0)
            if (r0 >= 0) goto L10
            int r0 = r0 + 1
            int r0 = -r0
            goto L12
        L10:
            int r0 = r0 + 1
        L12:
            if (r3 == 0) goto L25
            if (r0 <= 0) goto L25
            int r3 = r0 + (-1)
            java.lang.Object r1 = r1.get(r3)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r2 != r1) goto L25
            return r3
        L25:
            return r0
    }

    public final int e(int r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            java.util.ArrayList r0 = r0.f146b
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    public final int f(int r3, int r4) {
            r2 = this;
        L0:
            if (r3 <= r4) goto L3b
            android.text.Layout r0 = r2.f145a
            java.lang.CharSequence r0 = r0.getText()
            int r1 = r3 + (-1)
            char r0 = r0.charAt(r1)
            r1 = 32
            if (r0 == r1) goto L38
            r1 = 10
            if (r0 == r1) goto L38
            r1 = 5760(0x1680, float:8.071E-42)
            if (r0 == r1) goto L38
            r1 = 8192(0x2000, float:1.148E-41)
            int r1 = kotlin.jvm.internal.l.h(r0, r1)
            if (r1 < 0) goto L2e
            r1 = 8202(0x200a, float:1.1493E-41)
            int r1 = kotlin.jvm.internal.l.h(r0, r1)
            if (r1 > 0) goto L2e
            r1 = 8199(0x2007, float:1.1489E-41)
            if (r0 != r1) goto L38
        L2e:
            r1 = 8287(0x205f, float:1.1613E-41)
            if (r0 == r1) goto L38
            r1 = 12288(0x3000, float:1.7219E-41)
            if (r0 != r1) goto L37
            goto L38
        L37:
            return r3
        L38:
            int r3 = r3 + (-1)
            goto L0
        L3b:
            return r3
    }
}
