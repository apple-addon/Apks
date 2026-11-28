package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p070d2.p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList<p070d2.p> f56525k;
    public int l;

    public c(p048c2.e r5, int r6) {
            r4 = this;
            r4.<init>(r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.f56525k = r5
            r4.f56564f = r6
            c2.e r5 = r4.f56560b
            c2.e r6 = r5.r(r6)
        L12:
            r3 = r6
            r6 = r5
            r5 = r3
            if (r5 == 0) goto L1e
            int r6 = r4.f56564f
            c2.e r6 = r5.r(r6)
            goto L12
        L1e:
            r4.f56560b = r6
            int r5 = r4.f56564f
            r0 = 0
            r1 = 1
            if (r5 != 0) goto L29
            d2.l r5 = r6.f36433d
            goto L2f
        L29:
            if (r5 != r1) goto L2e
            d2.n r5 = r6.f36435e
            goto L2f
        L2e:
            r5 = r0
        L2f:
            java.util.ArrayList<d2.p> r2 = r4.f56525k
            r2.add(r5)
            int r5 = r4.f56564f
            c2.e r5 = r6.q(r5)
        L3a:
            if (r5 == 0) goto L53
            int r6 = r4.f56564f
            if (r6 != 0) goto L43
            d2.l r6 = r5.f36433d
            goto L49
        L43:
            if (r6 != r1) goto L48
            d2.n r6 = r5.f36435e
            goto L49
        L48:
            r6 = r0
        L49:
            r2.add(r6)
            int r6 = r4.f56564f
            c2.e r5 = r5.q(r6)
            goto L3a
        L53:
            java.util.Iterator r5 = r2.iterator()
        L57:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L73
            java.lang.Object r6 = r5.next()
            d2.p r6 = (p070d2.p) r6
            int r0 = r4.f56564f
            if (r0 != 0) goto L6c
            c2.e r6 = r6.f56560b
            r6.f36429b = r4
            goto L57
        L6c:
            if (r0 != r1) goto L57
            c2.e r6 = r6.f56560b
            r6.f36431c = r4
            goto L57
        L73:
            int r5 = r4.f56564f
            if (r5 != 0) goto L91
            c2.e r5 = r4.f56560b
            c2.e r5 = r5.f36423W
            c2.f r5 = (p048c2.f) r5
            boolean r5 = r5.f36473A0
            if (r5 == 0) goto L91
            int r5 = r2.size()
            if (r5 <= r1) goto L91
            java.lang.Object r5 = J3.C1330c.b(r1, r2)
            d2.p r5 = (p070d2.p) r5
            c2.e r5 = r5.f56560b
            r4.f56560b = r5
        L91:
            int r5 = r4.f56564f
            if (r5 != 0) goto L9a
            c2.e r5 = r4.f56560b
            int r5 = r5.f36451m0
            goto L9e
        L9a:
            c2.e r5 = r4.f56560b
            int r5 = r5.f36453n0
        L9e:
            r4.l = r5
            return
    }

    @Override // p070d2.p, p070d2.d
    public final void a(p070d2.d r27) {
            r26 = this;
            r0 = r26
            d2.f r1 = r0.f56566h
            boolean r2 = r1.f56543j
            if (r2 == 0) goto L3bf
            d2.f r2 = r0.f56567i
            boolean r3 = r2.f56543j
            if (r3 != 0) goto L10
            goto L3bf
        L10:
            c2.e r3 = r0.f56560b
            c2.e r3 = r3.f36423W
            boolean r4 = r3 instanceof p048c2.f
            if (r4 == 0) goto L1d
            c2.f r3 = (p048c2.f) r3
            boolean r3 = r3.f36473A0
            goto L1e
        L1d:
            r3 = 0
        L1e:
            int r4 = r2.f56540g
            int r6 = r1.f56540g
            int r4 = r4 - r6
            java.util.ArrayList<d2.p> r6 = r0.f56525k
            int r7 = r6.size()
            r8 = 0
        L2a:
            r9 = -1
            r10 = 8
            if (r8 >= r7) goto L3e
            java.lang.Object r11 = r6.get(r8)
            d2.p r11 = (p070d2.p) r11
            c2.e r11 = r11.f56560b
            int r11 = r11.f36446j0
            if (r11 != r10) goto L3f
            int r8 = r8 + 1
            goto L2a
        L3e:
            r8 = r9
        L3f:
            int r11 = r7 + (-1)
            r12 = r11
        L42:
            if (r12 < 0) goto L54
            java.lang.Object r13 = r6.get(r12)
            d2.p r13 = (p070d2.p) r13
            c2.e r13 = r13.f56560b
            int r13 = r13.f36446j0
            if (r13 != r10) goto L53
            int r12 = r12 + (-1)
            goto L42
        L53:
            r9 = r12
        L54:
            r12 = 0
        L55:
            r15 = 2
            if (r12 >= r15) goto L107
            r27 = 0
            r5 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
        L62:
            if (r14 >= r7) goto Lf3
            java.lang.Object r19 = r6.get(r14)
            r15 = r19
            d2.p r15 = (p070d2.p) r15
            c2.e r13 = r15.f56560b
            r21 = r3
            int r3 = r13.f36446j0
            if (r3 != r10) goto L76
            goto Lea
        L76:
            int r17 = r17 + 1
            if (r14 <= 0) goto L81
            if (r14 < r8) goto L81
            d2.f r3 = r15.f56566h
            int r3 = r3.f56539f
            int r5 = r5 + r3
        L81:
            d2.g r3 = r15.f56563e
            int r10 = r3.f56540g
            r22 = r5
            c2.e$b r5 = r15.f56562d
            r23 = r10
            c2.e$b r10 = c2.e.b.MATCH_CONSTRAINT
            if (r5 == r10) goto L91
            r5 = 1
            goto L92
        L91:
            r5 = 0
        L92:
            if (r5 == 0) goto Lb2
            int r3 = r0.f56564f
            if (r3 != 0) goto La2
            d2.l r10 = r13.f36433d
            d2.g r10 = r10.f56563e
            boolean r10 = r10.f56543j
            if (r10 != 0) goto La2
            goto L3bf
        La2:
            r10 = 1
            if (r3 != r10) goto Laf
            d2.n r3 = r13.f36435e
            d2.g r3 = r3.f56563e
            boolean r3 = r3.f56543j
            if (r3 != 0) goto Laf
            goto L3bf
        Laf:
            r24 = r5
            goto Lc9
        Lb2:
            r24 = r5
            r10 = 1
            int r5 = r15.f56559a
            if (r5 != r10) goto Lc2
            if (r12 != 0) goto Lc2
            int r10 = r3.f56545m
            int r16 = r16 + 1
        Lbf:
            r24 = 1
            goto Lcb
        Lc2:
            boolean r3 = r3.f56543j
            if (r3 == 0) goto Lc9
            r10 = r23
            goto Lbf
        Lc9:
            r10 = r23
        Lcb:
            if (r24 != 0) goto Lde
            int r16 = r16 + 1
            float[] r3 = r13.f36455o0
            int r5 = r0.f56564f
            r3 = r3[r5]
            int r5 = (r3 > r27 ? 1 : (r3 == r27 ? 0 : -1))
            if (r5 < 0) goto Ldb
            float r18 = r18 + r3
        Ldb:
            r5 = r22
            goto Le0
        Lde:
            int r5 = r22 + r10
        Le0:
            if (r14 >= r11) goto Lea
            if (r14 >= r9) goto Lea
            d2.f r3 = r15.f56567i
            int r3 = r3.f56539f
            int r3 = -r3
            int r5 = r5 + r3
        Lea:
            int r14 = r14 + 1
            r3 = r21
            r10 = 8
            r15 = 2
            goto L62
        Lf3:
            r21 = r3
            if (r5 < r4) goto L102
            if (r16 != 0) goto Lfa
            goto L102
        Lfa:
            int r12 = r12 + 1
            r3 = r21
            r10 = 8
            goto L55
        L102:
            r3 = r16
            r10 = r17
            goto L110
        L107:
            r21 = r3
            r27 = 0
            r18 = r27
            r3 = 0
            r5 = 0
            r10 = 0
        L110:
            int r1 = r1.f56540g
            if (r21 == 0) goto L116
            int r1 = r2.f56540g
        L116:
            r2 = 1056964608(0x3f000000, float:0.5)
            if (r5 <= r4) goto L12d
            r12 = 1073741824(0x40000000, float:2.0)
            if (r21 == 0) goto L126
            int r13 = r5 - r4
            float r13 = (float) r13
            float r13 = r13 / r12
            float r13 = r13 + r2
            int r12 = (int) r13
            int r1 = r1 + r12
            goto L12d
        L126:
            int r13 = r5 - r4
            float r13 = (float) r13
            float r13 = r13 / r12
            float r13 = r13 + r2
            int r12 = (int) r13
            int r1 = r1 - r12
        L12d:
            if (r3 <= 0) goto L203
            int r12 = r4 - r5
            float r12 = (float) r12
            float r13 = (float) r3
            float r13 = r12 / r13
            float r13 = r13 + r2
            int r13 = (int) r13
            r14 = 0
            r15 = 0
        L139:
            if (r14 >= r7) goto L1b8
            java.lang.Object r16 = r6.get(r14)
            r17 = r2
            r2 = r16
            d2.p r2 = (p070d2.p) r2
            r16 = r1
            c2.e r1 = r2.f56560b
            r22 = r3
            int r3 = r1.f36446j0
            r23 = r5
            r5 = 8
            if (r3 != r5) goto L158
        L153:
            r24 = r12
            r25 = r13
            goto L1a9
        L158:
            c2.e$b r3 = r2.f56562d
            c2.e$b r5 = c2.e.b.MATCH_CONSTRAINT
            if (r3 != r5) goto L153
            d2.g r3 = r2.f56563e
            boolean r5 = r3.f56543j
            if (r5 != 0) goto L153
            int r5 = (r18 > r27 ? 1 : (r18 == r27 ? 0 : -1))
            if (r5 <= 0) goto L179
            float[] r5 = r1.f36455o0
            r24 = r5
            int r5 = r0.f56564f
            r5 = r24[r5]
            float r5 = r5 * r12
            float r5 = r5 / r18
            float r5 = r5 + r17
            int r5 = (int) r5
        L176:
            r24 = r12
            goto L17b
        L179:
            r5 = r13
            goto L176
        L17b:
            int r12 = r0.f56564f
            if (r12 != 0) goto L184
            int r12 = r1.w
            int r1 = r1.f36468v
            goto L188
        L184:
            int r12 = r1.f36471z
            int r1 = r1.f36470y
        L188:
            int r2 = r2.f56559a
            r25 = r13
            r13 = 1
            if (r2 != r13) goto L196
            int r2 = r3.f56545m
            int r2 = java.lang.Math.min(r5, r2)
            goto L197
        L196:
            r2 = r5
        L197:
            int r1 = java.lang.Math.max(r1, r2)
            if (r12 <= 0) goto L1a1
            int r1 = java.lang.Math.min(r12, r1)
        L1a1:
            if (r1 == r5) goto L1a6
            int r15 = r15 + 1
            r5 = r1
        L1a6:
            r3.d(r5)
        L1a9:
            int r14 = r14 + 1
            r1 = r16
            r2 = r17
            r3 = r22
            r5 = r23
            r12 = r24
            r13 = r25
            goto L139
        L1b8:
            r16 = r1
            r17 = r2
            r22 = r3
            r23 = r5
            if (r15 <= 0) goto L1f2
            int r3 = r22 - r15
            r1 = 0
            r5 = 0
        L1c6:
            if (r1 >= r7) goto L1f6
            java.lang.Object r2 = r6.get(r1)
            d2.p r2 = (p070d2.p) r2
            c2.e r12 = r2.f56560b
            int r12 = r12.f36446j0
            r13 = 8
            if (r12 != r13) goto L1d7
            goto L1ef
        L1d7:
            if (r1 <= 0) goto L1e0
            if (r1 < r8) goto L1e0
            d2.f r12 = r2.f56566h
            int r12 = r12.f56539f
            int r5 = r5 + r12
        L1e0:
            d2.g r12 = r2.f56563e
            int r12 = r12.f56540g
            int r5 = r5 + r12
            if (r1 >= r11) goto L1ef
            if (r1 >= r9) goto L1ef
            d2.f r2 = r2.f56567i
            int r2 = r2.f56539f
            int r2 = -r2
            int r5 = r5 + r2
        L1ef:
            int r1 = r1 + 1
            goto L1c6
        L1f2:
            r3 = r22
            r5 = r23
        L1f6:
            int r1 = r0.l
            r2 = 2
            if (r1 != r2) goto L201
            if (r15 != 0) goto L201
            r1 = 0
            r0.l = r1
            goto L20d
        L201:
            r1 = 0
            goto L20d
        L203:
            r16 = r1
            r17 = r2
            r22 = r3
            r23 = r5
            r1 = 0
            r2 = 2
        L20d:
            if (r5 <= r4) goto L211
            r0.l = r2
        L211:
            if (r10 <= 0) goto L219
            if (r3 != 0) goto L219
            if (r8 != r9) goto L219
            r0.l = r2
        L219:
            int r2 = r0.l
            r13 = 1
            if (r2 != r13) goto L2a8
            if (r10 <= r13) goto L224
            int r4 = r4 - r5
            int r10 = r10 - r13
            int r4 = r4 / r10
            goto L22d
        L224:
            if (r10 != r13) goto L22c
            int r4 = r4 - r5
            r20 = 2
            int r4 = r4 / 2
            goto L22d
        L22c:
            r4 = r1
        L22d:
            if (r3 <= 0) goto L230
            r4 = r1
        L230:
            r5 = r1
            r1 = r16
        L233:
            if (r5 >= r7) goto L3bf
            if (r21 == 0) goto L23c
            int r0 = r5 + 1
            int r0 = r7 - r0
            goto L23d
        L23c:
            r0 = r5
        L23d:
            java.lang.Object r0 = r6.get(r0)
            d2.p r0 = (p070d2.p) r0
            c2.e r2 = r0.f56560b
            int r2 = r2.f36446j0
            d2.f r3 = r0.f56567i
            d2.f r10 = r0.f56566h
            r13 = 8
            if (r2 != r13) goto L256
            r10.d(r1)
            r3.d(r1)
            goto L2a5
        L256:
            if (r5 <= 0) goto L25d
            if (r21 == 0) goto L25c
            int r1 = r1 - r4
            goto L25d
        L25c:
            int r1 = r1 + r4
        L25d:
            if (r5 <= 0) goto L26a
            if (r5 < r8) goto L26a
            if (r21 == 0) goto L267
            int r2 = r10.f56539f
            int r1 = r1 - r2
            goto L26a
        L267:
            int r2 = r10.f56539f
            int r1 = r1 + r2
        L26a:
            if (r21 == 0) goto L270
            r3.d(r1)
            goto L273
        L270:
            r10.d(r1)
        L273:
            d2.g r2 = r0.f56563e
            int r12 = r2.f56540g
            c2.e$b r13 = r0.f56562d
            c2.e$b r14 = c2.e.b.MATCH_CONSTRAINT
            if (r13 != r14) goto L284
            int r13 = r0.f56559a
            r14 = 1
            if (r13 != r14) goto L284
            int r12 = r2.f56545m
        L284:
            if (r21 == 0) goto L288
            int r1 = r1 - r12
            goto L289
        L288:
            int r1 = r1 + r12
        L289:
            if (r21 == 0) goto L290
            r10.d(r1)
        L28e:
            r13 = 1
            goto L294
        L290:
            r3.d(r1)
            goto L28e
        L294:
            r0.f56565g = r13
            if (r5 >= r11) goto L2a5
            if (r5 >= r9) goto L2a5
            if (r21 == 0) goto L2a1
            int r0 = r3.f56539f
            int r0 = -r0
            int r1 = r1 - r0
            goto L2a5
        L2a1:
            int r0 = r3.f56539f
            int r0 = -r0
            int r1 = r1 + r0
        L2a5:
            int r5 = r5 + 1
            goto L233
        L2a8:
            if (r2 != 0) goto L329
            int r4 = r4 - r5
            r19 = 1
            int r10 = r10 + 1
            int r4 = r4 / r10
            if (r3 <= 0) goto L2b3
            r4 = r1
        L2b3:
            r5 = r1
            r1 = r16
        L2b6:
            if (r5 >= r7) goto L3bf
            if (r21 == 0) goto L2bf
            int r0 = r5 + 1
            int r0 = r7 - r0
            goto L2c0
        L2bf:
            r0 = r5
        L2c0:
            java.lang.Object r0 = r6.get(r0)
            d2.p r0 = (p070d2.p) r0
            c2.e r2 = r0.f56560b
            int r2 = r2.f36446j0
            d2.f r3 = r0.f56567i
            d2.f r10 = r0.f56566h
            r13 = 8
            if (r2 != r13) goto L2d9
            r10.d(r1)
            r3.d(r1)
            goto L326
        L2d9:
            if (r21 == 0) goto L2dd
            int r1 = r1 - r4
            goto L2de
        L2dd:
            int r1 = r1 + r4
        L2de:
            if (r5 <= 0) goto L2eb
            if (r5 < r8) goto L2eb
            if (r21 == 0) goto L2e8
            int r2 = r10.f56539f
            int r1 = r1 - r2
            goto L2eb
        L2e8:
            int r2 = r10.f56539f
            int r1 = r1 + r2
        L2eb:
            if (r21 == 0) goto L2f1
            r3.d(r1)
            goto L2f4
        L2f1:
            r10.d(r1)
        L2f4:
            d2.g r2 = r0.f56563e
            int r12 = r2.f56540g
            c2.e$b r13 = r0.f56562d
            c2.e$b r14 = c2.e.b.MATCH_CONSTRAINT
            if (r13 != r14) goto L309
            int r0 = r0.f56559a
            r13 = 1
            if (r0 != r13) goto L309
            int r0 = r2.f56545m
            int r12 = java.lang.Math.min(r12, r0)
        L309:
            if (r21 == 0) goto L30d
            int r1 = r1 - r12
            goto L30e
        L30d:
            int r1 = r1 + r12
        L30e:
            if (r21 == 0) goto L314
            r10.d(r1)
            goto L317
        L314:
            r3.d(r1)
        L317:
            if (r5 >= r11) goto L326
            if (r5 >= r9) goto L326
            if (r21 == 0) goto L322
            int r0 = r3.f56539f
            int r0 = -r0
            int r1 = r1 - r0
            goto L326
        L322:
            int r0 = r3.f56539f
            int r0 = -r0
            int r1 = r1 + r0
        L326:
            int r5 = r5 + 1
            goto L2b6
        L329:
            r10 = 2
            if (r2 != r10) goto L3bf
            int r2 = r0.f56564f
            if (r2 != 0) goto L335
            c2.e r0 = r0.f56560b
            float r0 = r0.f36440g0
            goto L339
        L335:
            c2.e r0 = r0.f56560b
            float r0 = r0.f36442h0
        L339:
            if (r21 == 0) goto L33f
            r2 = 1065353216(0x3f800000, float:1.0)
            float r0 = r2 - r0
        L33f:
            int r4 = r4 - r5
            float r2 = (float) r4
            float r2 = r2 * r0
            float r2 = r2 + r17
            int r0 = (int) r2
            if (r0 < 0) goto L349
            if (r3 <= 0) goto L34a
        L349:
            r0 = r1
        L34a:
            if (r21 == 0) goto L34f
            int r0 = r16 - r0
            goto L351
        L34f:
            int r0 = r16 + r0
        L351:
            r5 = r1
        L352:
            if (r5 >= r7) goto L3bf
            if (r21 == 0) goto L35b
            int r1 = r5 + 1
            int r1 = r7 - r1
            goto L35c
        L35b:
            r1 = r5
        L35c:
            java.lang.Object r1 = r6.get(r1)
            d2.p r1 = (p070d2.p) r1
            c2.e r2 = r1.f56560b
            int r2 = r2.f36446j0
            d2.f r3 = r1.f56567i
            d2.f r4 = r1.f56566h
            r13 = 8
            if (r2 != r13) goto L376
            r4.d(r0)
            r3.d(r0)
            r14 = 1
            goto L3bc
        L376:
            if (r5 <= 0) goto L383
            if (r5 < r8) goto L383
            if (r21 == 0) goto L380
            int r2 = r4.f56539f
            int r0 = r0 - r2
            goto L383
        L380:
            int r2 = r4.f56539f
            int r0 = r0 + r2
        L383:
            if (r21 == 0) goto L389
            r3.d(r0)
            goto L38c
        L389:
            r4.d(r0)
        L38c:
            d2.g r2 = r1.f56563e
            int r10 = r2.f56540g
            c2.e$b r12 = r1.f56562d
            c2.e$b r14 = c2.e.b.MATCH_CONSTRAINT
            if (r12 != r14) goto L39e
            int r1 = r1.f56559a
            r14 = 1
            if (r1 != r14) goto L39f
            int r10 = r2.f56545m
            goto L39f
        L39e:
            r14 = 1
        L39f:
            if (r21 == 0) goto L3a3
            int r0 = r0 - r10
            goto L3a4
        L3a3:
            int r0 = r0 + r10
        L3a4:
            if (r21 == 0) goto L3aa
            r4.d(r0)
            goto L3ad
        L3aa:
            r3.d(r0)
        L3ad:
            if (r5 >= r11) goto L3bc
            if (r5 >= r9) goto L3bc
            if (r21 == 0) goto L3b8
            int r1 = r3.f56539f
            int r1 = -r1
            int r0 = r0 - r1
            goto L3bc
        L3b8:
            int r1 = r3.f56539f
            int r1 = -r1
            int r0 = r0 + r1
        L3bc:
            int r5 = r5 + 1
            goto L352
        L3bf:
            return
    }

    @Override // p070d2.p
    public final void d() {
            r7 = this;
            java.util.ArrayList<d2.p> r0 = r7.f56525k
            java.util.Iterator r1 = r0.iterator()
        L6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L16
            java.lang.Object r2 = r1.next()
            d2.p r2 = (p070d2.p) r2
            r2.d()
            goto L6
        L16:
            int r1 = r0.size()
            r2 = 1
            if (r1 >= r2) goto L1e
            return
        L1e:
            r3 = 0
            java.lang.Object r4 = r0.get(r3)
            d2.p r4 = (p070d2.p) r4
            c2.e r4 = r4.f56560b
            int r1 = r1 - r2
            java.lang.Object r0 = r0.get(r1)
            d2.p r0 = (p070d2.p) r0
            c2.e r0 = r0.f56560b
            int r1 = r7.f56564f
            d2.f r5 = r7.f56567i
            d2.f r6 = r7.f56566h
            if (r1 != 0) goto L70
            c2.d r1 = r4.f36411K
            c2.d r0 = r0.f36413M
            d2.f r2 = p070d2.p.i(r1, r3)
            int r1 = r1.e()
            c2.e r4 = r7.m()
            if (r4 == 0) goto L50
            c2.d r1 = r4.f36411K
            int r1 = r1.e()
        L50:
            if (r2 == 0) goto L55
            p070d2.p.b(r6, r2, r1)
        L55:
            d2.f r1 = p070d2.p.i(r0, r3)
            int r0 = r0.e()
            c2.e r2 = r7.n()
            if (r2 == 0) goto L69
            c2.d r0 = r2.f36413M
            int r0 = r0.e()
        L69:
            if (r1 == 0) goto La7
            int r0 = -r0
            p070d2.p.b(r5, r1, r0)
            goto La7
        L70:
            c2.d r1 = r4.f36412L
            c2.d r0 = r0.f36414N
            d2.f r3 = p070d2.p.i(r1, r2)
            int r1 = r1.e()
            c2.e r4 = r7.m()
            if (r4 == 0) goto L88
            c2.d r1 = r4.f36412L
            int r1 = r1.e()
        L88:
            if (r3 == 0) goto L8d
            p070d2.p.b(r6, r3, r1)
        L8d:
            d2.f r1 = p070d2.p.i(r0, r2)
            int r0 = r0.e()
            c2.e r2 = r7.n()
            if (r2 == 0) goto La1
            c2.d r0 = r2.f36414N
            int r0 = r0.e()
        La1:
            if (r1 == 0) goto La7
            int r0 = -r0
            p070d2.p.b(r5, r1, r0)
        La7:
            r6.f56534a = r7
            r5.f56534a = r7
            return
    }

    @Override // p070d2.p
    public final void e() {
            r3 = this;
            r0 = 0
        L1:
            java.util.ArrayList<d2.p> r1 = r3.f56525k
            int r2 = r1.size()
            if (r0 >= r2) goto L15
            java.lang.Object r1 = r1.get(r0)
            d2.p r1 = (p070d2.p) r1
            r1.e()
            int r0 = r0 + 1
            goto L1
        L15:
            return
    }

    @Override // p070d2.p
    public final void f() {
            r1 = this;
            r0 = 0
            r1.f56561c = r0
            java.util.ArrayList<d2.p> r1 = r1.f56525k
            java.util.Iterator r1 = r1.iterator()
        L9:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L19
            java.lang.Object r0 = r1.next()
            d2.p r0 = (p070d2.p) r0
            r0.f()
            goto L9
        L19:
            return
    }

    @Override // p070d2.p
    public final long j() {
            r7 = this;
            java.util.ArrayList<d2.p> r7 = r7.f56525k
            int r0 = r7.size()
            r1 = 0
            r3 = 0
        L9:
            if (r3 >= r0) goto L25
            java.lang.Object r4 = r7.get(r3)
            d2.p r4 = (p070d2.p) r4
            d2.f r5 = r4.f56566h
            int r5 = r5.f56539f
            long r5 = (long) r5
            long r1 = r1 + r5
            long r5 = r4.j()
            long r5 = r5 + r1
            d2.f r1 = r4.f56567i
            int r1 = r1.f56539f
            long r1 = (long) r1
            long r1 = r1 + r5
            int r3 = r3 + 1
            goto L9
        L25:
            return r1
    }

    @Override // p070d2.p
    public final boolean k() {
            r4 = this;
            java.util.ArrayList<d2.p> r4 = r4.f56525k
            int r0 = r4.size()
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L1a
            java.lang.Object r3 = r4.get(r2)
            d2.p r3 = (p070d2.p) r3
            boolean r3 = r3.k()
            if (r3 != 0) goto L17
            return r1
        L17:
            int r2 = r2 + 1
            goto L8
        L1a:
            r4 = 1
            return r4
    }

    public final p048c2.e m() {
            r4 = this;
            r0 = 0
        L1:
            java.util.ArrayList<d2.p> r1 = r4.f56525k
            int r2 = r1.size()
            if (r0 >= r2) goto L1b
            java.lang.Object r1 = r1.get(r0)
            d2.p r1 = (p070d2.p) r1
            c2.e r1 = r1.f56560b
            int r2 = r1.f36446j0
            r3 = 8
            if (r2 == r3) goto L18
            return r1
        L18:
            int r0 = r0 + 1
            goto L1
        L1b:
            r4 = 0
            return r4
    }

    public final p048c2.e n() {
            r4 = this;
            java.util.ArrayList<d2.p> r4 = r4.f56525k
            int r0 = r4.size()
            int r0 = r0 + (-1)
        L8:
            if (r0 < 0) goto L1c
            java.lang.Object r1 = r4.get(r0)
            d2.p r1 = (p070d2.p) r1
            c2.e r1 = r1.f56560b
            int r2 = r1.f36446j0
            r3 = 8
            if (r2 == r3) goto L19
            return r1
        L19:
            int r0 = r0 + (-1)
            goto L8
        L1c:
            r4 = 0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ChainRun "
            r0.<init>(r1)
            int r1 = r3.f56564f
            if (r1 != 0) goto Le
            java.lang.String r1 = "horizontal : "
            goto L10
        Le:
            java.lang.String r1 = "vertical : "
        L10:
            r0.append(r1)
            java.util.ArrayList<d2.p> r3 = r3.f56525k
            java.util.Iterator r3 = r3.iterator()
        L19:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L33
            java.lang.Object r1 = r3.next()
            d2.p r1 = (p070d2.p) r1
            java.lang.String r2 = "<"
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = "> "
            r0.append(r1)
            goto L19
        L33:
            java.lang.String r3 = r0.toString()
            return r3
    }
}
