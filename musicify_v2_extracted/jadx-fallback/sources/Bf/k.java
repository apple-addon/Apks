package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bf.m[] f1370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Matrix[] f1371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Matrix[] f1372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.PointF f1373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.Path f1374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Path f1375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bf.m f1376g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f1377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f1378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.graphics.Path f1379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.graphics.Path f1380k;
    public final boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Bf.k f1381a = null;

        static {
                Bf.k r0 = new Bf.k
                r0.<init>()
                Bf.k.a.f1381a = r0
                return
        }
    }

    public k() {
            r4 = this;
            r4.<init>()
            r0 = 4
            Bf.m[] r1 = new Bf.m[r0]
            r4.f1370a = r1
            android.graphics.Matrix[] r1 = new android.graphics.Matrix[r0]
            r4.f1371b = r1
            android.graphics.Matrix[] r1 = new android.graphics.Matrix[r0]
            r4.f1372c = r1
            android.graphics.PointF r1 = new android.graphics.PointF
            r1.<init>()
            r4.f1373d = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r4.f1374e = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r4.f1375f = r1
            Bf.m r1 = new Bf.m
            r1.<init>()
            r4.f1376g = r1
            r1 = 2
            float[] r2 = new float[r1]
            r4.f1377h = r2
            float[] r1 = new float[r1]
            r4.f1378i = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r4.f1379j = r1
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r4.f1380k = r1
            r1 = 1
            r4.l = r1
            r1 = 0
        L47:
            if (r1 >= r0) goto L67
            Bf.m[] r2 = r4.f1370a
            Bf.m r3 = new Bf.m
            r3.<init>()
            r2[r1] = r3
            android.graphics.Matrix[] r2 = r4.f1371b
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            r2[r1] = r3
            android.graphics.Matrix[] r2 = r4.f1372c
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L47
        L67:
            return
    }

    public final void a(Bf.j r24, float r25, android.graphics.RectF r26, Bf.g.a r27, android.graphics.Path r28) {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r5.rewind()
            android.graphics.Path r6 = r0.f1374e
            r6.rewind()
            android.graphics.Path r7 = r0.f1375f
            r7.rewind()
            android.graphics.Path$Direction r8 = android.graphics.Path.Direction.CW
            r7.addRect(r3, r8)
            r9 = 0
        L1f:
            android.graphics.Matrix[] r10 = r0.f1372c
            android.graphics.Matrix[] r11 = r0.f1371b
            Bf.m[] r12 = r0.f1370a
            r13 = 1
            r14 = 4
            r15 = 2
            r16 = 0
            float[] r8 = r0.f1377h
            if (r9 >= r14) goto Ld3
            if (r9 == r13) goto L3e
            if (r9 == r15) goto L3b
            r14 = 3
            if (r9 == r14) goto L38
            Bf.c r14 = r1.f1353f
            goto L40
        L38:
            Bf.c r14 = r1.f1352e
            goto L40
        L3b:
            Bf.c r14 = r1.f1355h
            goto L40
        L3e:
            Bf.c r14 = r1.f1354g
        L40:
            if (r9 == r13) goto L50
            if (r9 == r15) goto L4d
            r15 = 3
            if (r9 == r15) goto L4a
            Bf.d r15 = r1.f1349b
            goto L52
        L4a:
            Bf.d r15 = r1.f1348a
            goto L52
        L4d:
            Bf.d r15 = r1.f1351d
            goto L52
        L50:
            Bf.d r15 = r1.f1350c
        L52:
            r13 = r12[r9]
            r15.getClass()
            float r14 = r14.a(r3)
            r15.c(r13, r2, r14)
            int r13 = r9 + 1
            int r14 = r13 % 4
            int r14 = r14 * 90
            float r14 = (float) r14
            r15 = r11[r9]
            r15.reset()
            android.graphics.PointF r15 = r0.f1373d
            r19 = r10
            r10 = 1
            if (r9 == r10) goto L95
            r10 = 2
            if (r9 == r10) goto L8b
            r10 = 3
            if (r9 == r10) goto L81
            float r10 = r3.right
            r17 = r9
            float r9 = r3.top
            r15.set(r10, r9)
            goto L9e
        L81:
            r17 = r9
            float r9 = r3.left
            float r10 = r3.top
            r15.set(r9, r10)
            goto L9e
        L8b:
            r17 = r9
            float r9 = r3.left
            float r10 = r3.bottom
            r15.set(r9, r10)
            goto L9e
        L95:
            r17 = r9
            float r9 = r3.right
            float r10 = r3.bottom
            r15.set(r9, r10)
        L9e:
            r9 = r11[r17]
            float r10 = r15.x
            float r15 = r15.y
            r9.setTranslate(r10, r15)
            r9 = r11[r17]
            r9.preRotate(r14)
            r9 = r12[r17]
            float r10 = r9.f1385b
            r8[r16] = r10
            float r9 = r9.f1386c
            r18 = 1
            r8[r18] = r9
            r9 = r11[r17]
            r9.mapPoints(r8)
            r9 = r19[r17]
            r9.reset()
            r9 = r19[r17]
            r10 = r8[r16]
            r8 = r8[r18]
            r9.setTranslate(r10, r8)
            r8 = r19[r17]
            r8.preRotate(r14)
            r9 = r13
            goto L1f
        Ld3:
            r19 = r10
            r9 = r16
        Ld7:
            if (r9 >= r14) goto L23f
            r10 = r12[r9]
            r10.getClass()
            r13 = 0
            r8[r16] = r13
            float r10 = r10.f1384a
            r18 = 1
            r8[r18] = r10
            r10 = r11[r9]
            r10.mapPoints(r8)
            if (r9 != 0) goto Lf6
            r10 = r8[r16]
            r15 = r8[r18]
            r5.moveTo(r10, r15)
            goto Lfd
        Lf6:
            r10 = r8[r16]
            r15 = r8[r18]
            r5.lineTo(r10, r15)
        Lfd:
            r10 = r12[r9]
            r15 = r11[r9]
            r10.c(r15, r5)
            if (r4 == 0) goto L130
            r10 = r12[r9]
            r15 = r11[r9]
            Bf.g r14 = r4.f1328a
            r20 = r13
            java.util.BitSet r13 = r14.f1319d
            boolean r3 = r10.f1391h
            r13.set(r9, r3)
            float r3 = r10.f1388e
            r10.b(r3)
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>(r15)
            java.util.ArrayList r13 = new java.util.ArrayList
            java.util.ArrayList r10 = r10.f1390g
            r13.<init>(r10)
            Bf.l r10 = new Bf.l
            r10.<init>(r13, r3)
            Bf.m$g[] r3 = r14.f1317b
            r3[r9] = r10
            goto L132
        L130:
            r20 = r13
        L132:
            int r3 = r9 + 1
            int r10 = r3 % 4
            r13 = r12[r9]
            float r14 = r13.f1385b
            r8[r16] = r14
            float r13 = r13.f1386c
            r18 = 1
            r8[r18] = r13
            r13 = r11[r9]
            r13.mapPoints(r8)
            r13 = r12[r10]
            r13.getClass()
            float[] r14 = r0.f1378i
            r14[r16] = r20
            float r13 = r13.f1384a
            r18 = 1
            r14[r18] = r13
            r13 = r11[r10]
            r13.mapPoints(r14)
            r13 = r8[r16]
            r15 = r14[r16]
            float r13 = r13 - r15
            r21 = r11
            r15 = r12
            double r11 = (double) r13
            r13 = r8[r18]
            r14 = r14[r18]
            float r13 = r13 - r14
            double r13 = (double) r13
            double r11 = java.lang.Math.hypot(r11, r13)
            float r11 = (float) r11
            r12 = 981668463(0x3a83126f, float:0.001)
            float r11 = r11 - r12
            r12 = r20
            float r11 = java.lang.Math.max(r11, r12)
            r12 = r15[r9]
            float r13 = r12.f1385b
            r8[r16] = r13
            float r12 = r12.f1386c
            r13 = 1
            r8[r13] = r12
            r12 = r21[r9]
            r12.mapPoints(r8)
            if (r9 == r13) goto L19a
            r14 = 3
            if (r9 == r14) goto L19a
            float r12 = r26.centerY()
            r14 = r8[r13]
            float r12 = r12 - r14
            float r12 = java.lang.Math.abs(r12)
            goto L1a5
        L19a:
            float r12 = r26.centerX()
            r13 = r8[r16]
            float r12 = r12 - r13
            float r12 = java.lang.Math.abs(r12)
        L1a5:
            r13 = 1132920832(0x43870000, float:270.0)
            Bf.m r14 = r0.f1376g
            r22 = r3
            r3 = 0
            r14.f(r3, r13, r3)
            r13 = 1
            if (r9 == r13) goto L1c2
            r3 = 2
            if (r9 == r3) goto L1be
            r13 = 3
            if (r9 == r13) goto L1bb
            Bf.f r3 = r1.f1357j
            goto L1c5
        L1bb:
            Bf.f r3 = r1.f1356i
            goto L1c5
        L1be:
            r13 = 3
            Bf.f r3 = r1.l
            goto L1c5
        L1c2:
            r13 = 3
            Bf.f r3 = r1.f1358k
        L1c5:
            r3.a(r11, r12, r2, r14)
            android.graphics.Path r3 = r0.f1379j
            r3.reset()
            r11 = r19[r9]
            r14.c(r11, r3)
            boolean r11 = r0.l
            if (r11 == 0) goto L1e3
            boolean r11 = r0.b(r3, r9)
            if (r11 != 0) goto L1e6
            boolean r10 = r0.b(r3, r10)
            if (r10 == 0) goto L1e3
            goto L1e6
        L1e3:
            r18 = 1
            goto L207
        L1e6:
            android.graphics.Path$Op r10 = android.graphics.Path.Op.DIFFERENCE
            r3.op(r3, r7, r10)
            r20 = 0
            r8[r16] = r20
            float r3 = r14.f1384a
            r18 = 1
            r8[r18] = r3
            r3 = r19[r9]
            r3.mapPoints(r8)
            r3 = r8[r16]
            r10 = r8[r18]
            r6.moveTo(r3, r10)
            r3 = r19[r9]
            r14.c(r3, r6)
            goto L20c
        L207:
            r3 = r19[r9]
            r14.c(r3, r5)
        L20c:
            if (r4 == 0) goto L235
            r3 = r19[r9]
            Bf.g r10 = r4.f1328a
            java.util.BitSet r11 = r10.f1319d
            int r12 = r9 + 4
            boolean r13 = r14.f1391h
            r11.set(r12, r13)
            float r11 = r14.f1388e
            r14.b(r11)
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            java.util.ArrayList r12 = r14.f1390g
            r3.<init>(r12)
            Bf.l r12 = new Bf.l
            r12.<init>(r3, r11)
            Bf.m$g[] r3 = r10.f1318c
            r3[r9] = r12
        L235:
            r3 = r26
            r12 = r15
            r11 = r21
            r9 = r22
            r14 = 4
            goto Ld7
        L23f:
            r5.close()
            r6.close()
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L250
            android.graphics.Path$Op r0 = android.graphics.Path.Op.UNION
            r5.op(r6, r0)
        L250:
            return
    }

    public final boolean b(android.graphics.Path r3, int r4) {
            r2 = this;
            android.graphics.Path r0 = r2.f1380k
            r0.reset()
            Bf.m[] r1 = r2.f1370a
            r1 = r1[r4]
            android.graphics.Matrix[] r2 = r2.f1371b
            r2 = r2[r4]
            r1.c(r2, r0)
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r4 = 1
            r3.computeBounds(r2, r4)
            r0.computeBounds(r2, r4)
            android.graphics.Path$Op r1 = android.graphics.Path.Op.INTERSECT
            r3.op(r0, r1)
            r3.computeBounds(r2, r4)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L3f
            float r3 = r2.width()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 <= 0) goto L3d
            float r2 = r2.height()
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L3d
            goto L3f
        L3d:
            r2 = 0
            return r2
        L3f:
            return r4
    }
}
