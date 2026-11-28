package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {
    public static final float a(float[] r0, int r1, int r2) {
            int r1 = r1 - r2
            int r1 = r1 * 2
            int r1 = r1 + 1
            r0 = r0[r1]
            return r0
    }

    public static final int b(A1.D r19, android.text.Layout r20, A1.o r21, int r22, android.graphics.RectF r23, B1.c r24, p507z1.C7013a r25, boolean r26) {
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            int r7 = r1.getLineTop(r3)
            int r8 = r1.getLineBottom(r3)
            int r9 = r1.getLineStart(r3)
            int r1 = r1.getLineEnd(r3)
            if (r9 != r1) goto L23
        L20:
            r10 = -1
            goto L2d1
        L23:
            int r1 = r1 - r9
            int r1 = r1 * 2
            float[] r11 = new float[r1]
            android.text.Layout r12 = r0.f124f
            int r13 = r12.getLineStart(r3)
            int r14 = r0.f(r3)
            int r15 = r14 - r13
            int r15 = r15 * 2
            if (r1 < r15) goto L39
            goto L3e
        L39:
            java.lang.String r1 = "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2"
            F1.a.a(r1)
        L3e:
            A1.m r1 = new A1.m
            r1.<init>(r0)
            int r0 = r12.getParagraphDirection(r3)
            r15 = 0
            r10 = 1
            if (r0 != r10) goto L4d
            r0 = r10
            goto L4e
        L4d:
            r0 = r15
        L4e:
            r16 = r15
        L50:
            if (r13 >= r14) goto La7
            boolean r17 = r12.isRtlCharAt(r13)
            if (r0 == 0) goto L67
            if (r17 != 0) goto L67
            float r17 = r1.a(r15, r15, r10, r13)
            int r15 = r13 + 1
            float r15 = r1.a(r10, r10, r10, r15)
            r18 = r0
            goto L99
        L67:
            if (r0 == 0) goto L7d
            if (r17 == 0) goto L7d
            r15 = 0
            float r17 = r1.a(r15, r15, r15, r13)
            r18 = r0
            int r0 = r13 + 1
            float r0 = r1.a(r10, r10, r15, r0)
            r15 = r17
            r17 = r0
            goto L99
        L7d:
            r18 = r0
            r15 = 0
            if (r17 == 0) goto L8e
            float r0 = r1.a(r15, r15, r10, r13)
            int r15 = r13 + 1
            float r17 = r1.a(r10, r10, r10, r15)
        L8c:
            r15 = r0
            goto L99
        L8e:
            float r17 = r1.a(r15, r15, r15, r13)
            int r0 = r13 + 1
            float r0 = r1.a(r10, r10, r15, r0)
            goto L8c
        L99:
            r11[r16] = r17
            int r0 = r16 + 1
            r11[r0] = r15
            int r16 = r16 + 2
            int r13 = r13 + 1
            r0 = r18
            r15 = 0
            goto L50
        La7:
            android.text.Layout r0 = r2.f145a
            int r1 = r0.getLineStart(r3)
            int r3 = r0.getLineEnd(r3)
            r15 = 0
            int r12 = r2.d(r1, r15)
            int r13 = r2.e(r12)
            int r14 = r1 - r13
            int r13 = r3 - r13
            java.text.Bidi r2 = r2.a(r12)
            if (r2 == 0) goto Lf7
            java.text.Bidi r2 = r2.createLineBidi(r14, r13)
            if (r2 != 0) goto Lcb
            goto Lf7
        Lcb:
            int r0 = r2.getRunCount()
            A1.o$a[] r3 = new A1.o.a[r0]
            r15 = 0
        Ld2:
            if (r15 >= r0) goto L104
            A1.o$a r12 = new A1.o$a
            int r13 = r2.getRunStart(r15)
            int r13 = r13 + r1
            int r14 = r2.getRunLimit(r15)
            int r14 = r14 + r1
            int r16 = r2.getRunLevel(r15)
            r21 = r0
            int r0 = r16 % 2
            if (r0 != r10) goto Lec
            r0 = r10
            goto Led
        Lec:
            r0 = 0
        Led:
            r12.<init>(r13, r14, r0)
            r3[r15] = r12
            int r15 = r15 + 1
            r0 = r21
            goto Ld2
        Lf7:
            A1.o$a r2 = new A1.o$a
            boolean r0 = r0.isRtlCharAt(r1)
            r2.<init>(r1, r3, r0)
            A1.o$a[] r3 = new A1.o.a[]{r2}
        L104:
            if (r26 == 0) goto L10f
            ui.f r0 = new ui.f
            int r1 = r3.length
            int r1 = r1 - r10
            r15 = 0
            r0.<init>(r15, r1, r10)
            goto L119
        L10f:
            r15 = 0
            int r0 = r3.length
            int r0 = r0 - r10
            ui.d r1 = new ui.d
            r2 = -1
            r1.<init>(r0, r15, r2)
            r0 = r1
        L119:
            int r1 = r0.f76976a
            int r2 = r0.f76977b
            int r0 = r0.f76978c
            if (r0 <= 0) goto L123
            if (r1 <= r2) goto L127
        L123:
            if (r0 >= 0) goto L20
            if (r2 > r1) goto L20
        L127:
            r12 = r3[r1]
            boolean r13 = r12.f152c
            int r14 = r12.f150a
            int r15 = r12.f151b
            if (r13 == 0) goto L13a
            int r16 = r15 + (-1)
            int r16 = r16 - r9
            int r16 = r16 * 2
            r16 = r11[r16]
            goto L140
        L13a:
            int r16 = r14 - r9
            int r16 = r16 * 2
            r16 = r11[r16]
        L140:
            if (r13 == 0) goto L147
            float r13 = a(r11, r14, r9)
            goto L14d
        L147:
            int r13 = r15 + (-1)
            float r13 = a(r11, r13, r9)
        L14d:
            boolean r12 = r12.f152c
            if (r26 == 0) goto L20c
            float r10 = r4.left
            int r17 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r17 < 0) goto L209
            r17 = r0
            float r0 = r4.right
            int r18 = (r16 > r0 ? 1 : (r16 == r0 ? 0 : -1))
            if (r18 > 0) goto L1a7
            if (r12 != 0) goto L165
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 <= 0) goto L16b
        L165:
            if (r12 == 0) goto L16d
            int r0 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
            if (r0 < 0) goto L16d
        L16b:
            r0 = r14
            goto L1a0
        L16d:
            r10 = r14
            r0 = r15
        L16f:
            int r13 = r0 - r10
            r22 = r0
            r0 = 1
            if (r13 <= r0) goto L19a
            int r0 = r22 + r10
            int r0 = r0 / 2
            int r13 = r0 - r9
            int r13 = r13 * 2
            r13 = r11[r13]
            r16 = r0
            if (r12 != 0) goto L18a
            float r0 = r4.left
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 > 0) goto L192
        L18a:
            if (r12 == 0) goto L195
            float r0 = r4.right
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 >= 0) goto L195
        L192:
            r0 = r16
            goto L16f
        L195:
            r0 = r22
            r10 = r16
            goto L16f
        L19a:
            if (r12 == 0) goto L19f
            r0 = r22
            goto L1a0
        L19f:
            r0 = r10
        L1a0:
            int r0 = r5.c(r0)
            r10 = -1
            if (r0 != r10) goto L1ac
        L1a7:
            r18 = r3
        L1a9:
            r14 = -1
            goto L2c3
        L1ac:
            int r10 = r5.b(r0)
            if (r10 < r15) goto L1b3
            goto L1a7
        L1b3:
            if (r10 >= r14) goto L1b6
            goto L1b7
        L1b6:
            r14 = r10
        L1b7:
            if (r0 <= r15) goto L1ba
            r0 = r15
        L1ba:
            android.graphics.RectF r10 = new android.graphics.RectF
            float r13 = (float) r7
            r22 = r0
            float r0 = (float) r8
            r18 = r3
            r3 = 0
            r10.<init>(r3, r13, r3, r0)
            r0 = r22
        L1c8:
            if (r12 == 0) goto L1d2
            int r3 = r0 + (-1)
            int r3 = r3 - r9
            int r3 = r3 * 2
            r3 = r11[r3]
            goto L1d8
        L1d2:
            int r3 = r14 - r9
            int r3 = r3 * 2
            r3 = r11[r3]
        L1d8:
            r10.left = r3
            if (r12 == 0) goto L1e1
            float r0 = a(r11, r14, r9)
            goto L1e7
        L1e1:
            int r0 = r0 + (-1)
            float r0 = a(r11, r0, r9)
        L1e7:
            r10.right = r0
            java.lang.Object r0 = r6.invoke(r10, r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1f7
            goto L2c3
        L1f7:
            int r14 = r5.a(r14)
            r0 = -1
            if (r14 == r0) goto L1a9
            if (r14 < r15) goto L201
            goto L1a9
        L201:
            int r0 = r5.c(r14)
            if (r0 <= r15) goto L1c8
            r0 = r15
            goto L1c8
        L209:
            r17 = r0
            goto L1a7
        L20c:
            r17 = r0
            r18 = r3
            float r0 = r4.left
            int r3 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r3 < 0) goto L266
            float r3 = r4.right
            int r10 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            if (r10 > 0) goto L266
            if (r12 != 0) goto L222
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 >= 0) goto L228
        L222:
            if (r12 == 0) goto L22c
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 > 0) goto L22c
        L228:
            int r0 = r15 + (-1)
        L22a:
            r13 = 1
            goto L25e
        L22c:
            r3 = r14
            r0 = r15
        L22e:
            int r10 = r0 - r3
            r13 = 1
            if (r10 <= r13) goto L255
            int r10 = r0 + r3
            int r10 = r10 / 2
            int r13 = r10 - r9
            int r13 = r13 * 2
            r13 = r11[r13]
            r22 = r0
            if (r12 != 0) goto L247
            float r0 = r4.right
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 > 0) goto L24f
        L247:
            if (r12 == 0) goto L251
            float r0 = r4.left
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 >= 0) goto L251
        L24f:
            r0 = r10
            goto L22e
        L251:
            r0 = r22
            r3 = r10
            goto L22e
        L255:
            r22 = r0
            if (r12 == 0) goto L25c
            r0 = r22
            goto L22a
        L25c:
            r0 = r3
            goto L22a
        L25e:
            int r0 = r0 + r13
            int r0 = r5.b(r0)
            r10 = -1
            if (r0 != r10) goto L268
        L266:
            r15 = -1
            goto L2c2
        L268:
            int r3 = r5.c(r0)
            if (r3 > r14) goto L26f
            goto L266
        L26f:
            if (r0 >= r14) goto L272
            r0 = r14
        L272:
            if (r3 <= r15) goto L275
            goto L276
        L275:
            r15 = r3
        L276:
            android.graphics.RectF r3 = new android.graphics.RectF
            float r10 = (float) r7
            float r13 = (float) r8
            r22 = r0
            r0 = 0
            r3.<init>(r0, r10, r0, r13)
            r0 = r22
        L282:
            if (r12 == 0) goto L28c
            int r10 = r15 + (-1)
            int r10 = r10 - r9
            int r10 = r10 * 2
            r10 = r11[r10]
            goto L292
        L28c:
            int r10 = r0 - r9
            int r10 = r10 * 2
            r10 = r11[r10]
        L292:
            r3.left = r10
            if (r12 == 0) goto L29b
            float r0 = a(r11, r0, r9)
            goto L2a1
        L29b:
            int r0 = r15 + (-1)
            float r0 = a(r11, r0, r9)
        L2a1:
            r3.right = r0
            java.lang.Object r0 = r6.invoke(r3, r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2b0
            goto L2c2
        L2b0:
            int r15 = r5.d(r15)
            r10 = -1
            if (r15 == r10) goto L266
            if (r15 > r14) goto L2ba
            goto L266
        L2ba:
            int r0 = r5.b(r15)
            if (r0 >= r14) goto L282
            r0 = r14
            goto L282
        L2c2:
            r14 = r15
        L2c3:
            if (r14 < 0) goto L2c6
            return r14
        L2c6:
            if (r1 == r2) goto L20
            int r1 = r1 + r17
            r0 = r17
            r3 = r18
            r10 = 1
            goto L127
        L2d1:
            return r10
    }
}
