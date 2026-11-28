package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @java.lang.Deprecated
    public float f1384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @java.lang.Deprecated
    public float f1385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @java.lang.Deprecated
    public float f1386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @java.lang.Deprecated
    public float f1387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @java.lang.Deprecated
    public float f1388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f1389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f1390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1391h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Bf.m.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bf.m.c f1392c;

        public a(Bf.m.c r1) {
                r0 = this;
                r0.<init>()
                r0.f1392c = r1
                return
        }

        @Override // Bf.m.g
        public final void a(android.graphics.Matrix r19, Af.a r20, int r21, android.graphics.Canvas r22) {
                r18 = this;
                r0 = r20
                r1 = r21
                r2 = r22
                r3 = r18
                Bf.m$c r3 = r3.f1392c
                float r4 = r3.f1401f
                float r5 = r3.f1402g
                android.graphics.RectF r6 = new android.graphics.RectF
                float r7 = r3.f1397b
                float r8 = r3.f1398c
                float r9 = r3.f1399d
                float r3 = r3.f1400e
                r6.<init>(r7, r8, r9, r3)
                r0.getClass()
                r3 = 0
                int r7 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                r8 = 1
                r9 = 0
                if (r7 >= 0) goto L27
                r7 = r8
                goto L28
            L27:
                r7 = r9
            L28:
                android.graphics.Path r10 = r0.f484g
                int[] r15 = Af.a.f477k
                r11 = 3
                r12 = 2
                if (r7 == 0) goto L3f
                r15[r9] = r9
                int r9 = r0.f483f
                r15[r8] = r9
                int r9 = r0.f482e
                r15[r12] = r9
                int r9 = r0.f481d
                r15[r11] = r9
                goto L66
            L3f:
                r10.rewind()
                float r13 = r6.centerX()
                float r14 = r6.centerY()
                r10.moveTo(r13, r14)
                r10.arcTo(r6, r4, r5)
                r10.close()
                int r13 = -r1
                float r13 = (float) r13
                r6.inset(r13, r13)
                r15[r9] = r9
                int r9 = r0.f481d
                r15[r8] = r9
                int r9 = r0.f482e
                r15[r12] = r9
                int r9 = r0.f483f
                r15[r11] = r9
            L66:
                float r9 = r6.width()
                r11 = 1073741824(0x40000000, float:2.0)
                float r14 = r9 / r11
                int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
                if (r3 > 0) goto L73
                return
            L73:
                float r1 = (float) r1
                float r1 = r1 / r14
                r3 = 1065353216(0x3f800000, float:1.0)
                float r1 = r3 - r1
                float r9 = r3 - r1
                float r9 = r9 / r11
                float r9 = r9 + r1
                float[] r16 = Af.a.l
                r16[r8] = r1
                r16[r12] = r9
                android.graphics.RadialGradient r11 = new android.graphics.RadialGradient
                float r12 = r6.centerX()
                float r13 = r6.centerY()
                android.graphics.Shader$TileMode r17 = android.graphics.Shader.TileMode.CLAMP
                r11.<init>(r12, r13, r14, r15, r16, r17)
                r1 = r5
                android.graphics.Paint r5 = r0.f479b
                r5.setShader(r11)
                r2.save()
                r8 = r19
                r2.concat(r8)
                float r8 = r6.height()
                float r9 = r6.width()
                float r8 = r8 / r9
                r2.scale(r3, r8)
                if (r7 != 0) goto Lb8
                android.graphics.Region$Op r3 = android.graphics.Region.Op.DIFFERENCE
                r2.clipPath(r10, r3)
                android.graphics.Paint r0 = r0.f485h
                r2.drawPath(r10, r0)
            Lb8:
                r2 = r4
                r4 = 1
                r0 = r22
                r3 = r1
                r1 = r6
                r0.drawArc(r1, r2, r3, r4, r5)
                r22.restore()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Bf.m.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bf.m.e f1393c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f1394d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f1395e;

        public b(Bf.m.e r1, float r2, float r3) {
                r0 = this;
                r0.<init>()
                r0.f1393c = r1
                r0.f1394d = r2
                r0.f1395e = r3
                return
        }

        @Override // Bf.m.g
        public final void a(android.graphics.Matrix r18, Af.a r19, int r20, android.graphics.Canvas r21) {
                r17 = this;
                r0 = r17
                r1 = r19
                r2 = r20
                r3 = r21
                Bf.m$e r4 = r0.f1393c
                float r5 = r4.f1410c
                float r6 = r0.f1395e
                float r5 = r5 - r6
                float r4 = r4.f1409b
                float r7 = r0.f1394d
                float r4 = r4 - r7
                android.graphics.RectF r8 = new android.graphics.RectF
                double r9 = (double) r5
                double r4 = (double) r4
                double r4 = java.lang.Math.hypot(r9, r4)
                float r4 = (float) r4
                r5 = 0
                r8.<init>(r5, r5, r4, r5)
                android.graphics.Matrix r4 = r0.f1413a
                r9 = r18
                r4.set(r9)
                r4.preTranslate(r7, r6)
                float r0 = r0.b()
                r4.preRotate(r0)
                r1.getClass()
                float r0 = r8.bottom
                float r6 = (float) r2
                float r0 = r0 + r6
                r8.bottom = r0
                int r0 = -r2
                float r0 = (float) r0
                r8.offset(r5, r0)
                int[] r14 = Af.a.f475i
                r0 = 0
                int r2 = r1.f483f
                r14[r0] = r2
                r0 = 1
                int r2 = r1.f482e
                r14[r0] = r2
                r0 = 2
                int r2 = r1.f481d
                r14[r0] = r2
                android.graphics.Paint r0 = r1.f480c
                android.graphics.LinearGradient r9 = new android.graphics.LinearGradient
                float r10 = r8.left
                float r11 = r8.top
                float r13 = r8.bottom
                float[] r15 = Af.a.f476j
                android.graphics.Shader$TileMode r16 = android.graphics.Shader.TileMode.CLAMP
                r12 = r10
                r9.<init>(r10, r11, r12, r13, r14, r15, r16)
                r0.setShader(r9)
                r3.save()
                r3.concat(r4)
                r3.drawRect(r8, r0)
                r3.restore()
                return
        }

        public final float b() {
                r3 = this;
                Bf.m$e r0 = r3.f1393c
                float r1 = r0.f1410c
                float r2 = r3.f1395e
                float r1 = r1 - r2
                float r0 = r0.f1409b
                float r3 = r3.f1394d
                float r0 = r0 - r3
                float r1 = r1 / r0
                double r0 = (double) r1
                double r0 = java.lang.Math.atan(r0)
                double r0 = java.lang.Math.toDegrees(r0)
                float r3 = (float) r0
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Bf.m.f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final android.graphics.RectF f1396h = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @java.lang.Deprecated
        public final float f1397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @java.lang.Deprecated
        public final float f1398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @java.lang.Deprecated
        public final float f1399d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @java.lang.Deprecated
        public final float f1400e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @java.lang.Deprecated
        public float f1401f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @java.lang.Deprecated
        public float f1402g;

        static {
                android.graphics.RectF r0 = new android.graphics.RectF
                r0.<init>()
                Bf.m.c.f1396h = r0
                return
        }

        public c(float r1, float r2, float r3, float r4) {
                r0 = this;
                r0.<init>()
                r0.f1397b = r1
                r0.f1398c = r2
                r0.f1399d = r3
                r0.f1400e = r4
                return
        }

        @Override // Bf.m.f
        public final void a(android.graphics.Matrix r6, android.graphics.Path r7) {
                r5 = this;
                android.graphics.Matrix r0 = r5.f1411a
                r6.invert(r0)
                r7.transform(r0)
                android.graphics.RectF r0 = Bf.m.c.f1396h
                float r1 = r5.f1397b
                float r2 = r5.f1398c
                float r3 = r5.f1399d
                float r4 = r5.f1400e
                r0.set(r1, r2, r3, r4)
                float r1 = r5.f1401f
                float r5 = r5.f1402g
                r2 = 0
                r7.arcTo(r0, r1, r5, r2)
                r7.transform(r6)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Bf.m.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f1405d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f1406e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f1407f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f1408g;

        @Override // Bf.m.f
        public final void a(android.graphics.Matrix r9, android.graphics.Path r10) {
                r8 = this;
                android.graphics.Matrix r0 = r8.f1411a
                r9.invert(r0)
                r10.transform(r0)
                float r2 = r8.f1403b
                float r3 = r8.f1404c
                float r4 = r8.f1405d
                float r5 = r8.f1406e
                float r6 = r8.f1407f
                float r7 = r8.f1408g
                r1 = r10
                r1.cubicTo(r2, r3, r4, r5, r6, r7)
                r1.transform(r9)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends Bf.m.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1410c;

        @Override // Bf.m.f
        public final void a(android.graphics.Matrix r2, android.graphics.Path r3) {
                r1 = this;
                android.graphics.Matrix r0 = r1.f1411a
                r2.invert(r0)
                r3.transform(r0)
                float r0 = r1.f1409b
                float r1 = r1.f1410c
                r3.lineTo(r0, r1)
                r3.transform(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Matrix f1411a;

        public f() {
                r1 = this;
                r1.<init>()
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r1.f1411a = r0
                return
        }

        public abstract void a(android.graphics.Matrix r1, android.graphics.Path r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final android.graphics.Matrix f1412b = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Matrix f1413a;

        static {
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                Bf.m.g.f1412b = r0
                return
        }

        public g() {
                r1 = this;
                r1.<init>()
                android.graphics.Matrix r0 = new android.graphics.Matrix
                r0.<init>()
                r1.f1413a = r0
                return
        }

        public abstract void a(android.graphics.Matrix r1, Af.a r2, int r3, android.graphics.Canvas r4);
    }

    public m() {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f1389f = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f1390g = r0
            r0 = 0
            r1 = 1132920832(0x43870000, float:270.0)
            r2.f(r0, r1, r0)
            return
    }

    public final void a(float r5, float r6, float r7, float r8, float r9, float r10) {
            r4 = this;
            Bf.m$c r0 = new Bf.m$c
            r0.<init>(r5, r6, r7, r8)
            r0.f1401f = r9
            r0.f1402g = r10
            java.util.ArrayList r1 = r4.f1389f
            r1.add(r0)
            Bf.m$a r1 = new Bf.m$a
            r1.<init>(r0)
            float r0 = r9 + r10
            r2 = 0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 >= 0) goto L1c
            r10 = 1
            goto L1d
        L1c:
            r10 = 0
        L1d:
            r2 = 1135869952(0x43b40000, float:360.0)
            r3 = 1127481344(0x43340000, float:180.0)
            if (r10 == 0) goto L25
            float r9 = r9 + r3
            float r9 = r9 % r2
        L25:
            if (r10 == 0) goto L2a
            float r3 = r3 + r0
            float r3 = r3 % r2
            goto L2b
        L2a:
            r3 = r0
        L2b:
            r4.b(r9)
            java.util.ArrayList r9 = r4.f1390g
            r9.add(r1)
            r4.f1387d = r3
            float r9 = r5 + r7
            r10 = 1056964608(0x3f000000, float:0.5)
            float r9 = r9 * r10
            float r7 = r7 - r5
            r5 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r5
            double r0 = (double) r0
            double r2 = java.lang.Math.toRadians(r0)
            double r2 = java.lang.Math.cos(r2)
            float r2 = (float) r2
            float r7 = r7 * r2
            float r7 = r7 + r9
            r4.f1385b = r7
            float r7 = r6 + r8
            float r7 = r7 * r10
            float r8 = r8 - r6
            float r8 = r8 / r5
            double r5 = java.lang.Math.toRadians(r0)
            double r5 = java.lang.Math.sin(r5)
            float r5 = (float) r5
            float r8 = r8 * r5
            float r8 = r8 + r7
            r4.f1386c = r8
            return
    }

    public final void b(float r5) {
            r4 = this;
            float r0 = r4.f1387d
            int r1 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r1 != 0) goto L7
            goto L13
        L7:
            float r0 = r5 - r0
            r1 = 1135869952(0x43b40000, float:360.0)
            float r0 = r0 + r1
            float r0 = r0 % r1
            r1 = 1127481344(0x43340000, float:180.0)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto L14
        L13:
            return
        L14:
            Bf.m$c r1 = new Bf.m$c
            float r2 = r4.f1385b
            float r3 = r4.f1386c
            r1.<init>(r2, r3, r2, r3)
            float r2 = r4.f1387d
            r1.f1401f = r2
            r1.f1402g = r0
            java.util.ArrayList r0 = r4.f1390g
            Bf.m$a r2 = new Bf.m$a
            r2.<init>(r1)
            r0.add(r2)
            r4.f1387d = r5
            return
    }

    public final void c(android.graphics.Matrix r4, android.graphics.Path r5) {
            r3 = this;
            java.util.ArrayList r3 = r3.f1389f
            int r0 = r3.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L15
            java.lang.Object r2 = r3.get(r1)
            Bf.m$f r2 = (Bf.m.f) r2
            r2.a(r4, r5)
            int r1 = r1 + 1
            goto L7
        L15:
            return
    }

    public final void d(float r2, float r3, float r4, float r5, float r6, float r7) {
            r1 = this;
            Bf.m$d r0 = new Bf.m$d
            r0.<init>()
            r0.f1403b = r2
            r0.f1404c = r3
            r0.f1405d = r4
            r0.f1406e = r5
            r0.f1407f = r6
            r0.f1408g = r7
            java.util.ArrayList r2 = r1.f1389f
            r2.add(r0)
            r2 = 1
            r1.f1391h = r2
            r1.f1385b = r6
            r1.f1386c = r7
            return
    }

    public final void e(float r5, float r6) {
            r4 = this;
            Bf.m$e r0 = new Bf.m$e
            r0.<init>()
            r0.f1409b = r5
            r0.f1410c = r6
            java.util.ArrayList r1 = r4.f1389f
            r1.add(r0)
            Bf.m$b r1 = new Bf.m$b
            float r2 = r4.f1385b
            float r3 = r4.f1386c
            r1.<init>(r0, r2, r3)
            float r0 = r1.b()
            r2 = 1132920832(0x43870000, float:270.0)
            float r0 = r0 + r2
            float r3 = r1.b()
            float r3 = r3 + r2
            r4.b(r0)
            java.util.ArrayList r0 = r4.f1390g
            r0.add(r1)
            r4.f1387d = r3
            r4.f1385b = r5
            r4.f1386c = r6
            return
    }

    public final void f(float r2, float r3, float r4) {
            r1 = this;
            r1.f1384a = r2
            r0 = 0
            r1.f1385b = r0
            r1.f1386c = r2
            r1.f1387d = r3
            float r3 = r3 + r4
            r2 = 1135869952(0x43b40000, float:360.0)
            float r3 = r3 % r2
            r1.f1388e = r3
            java.util.ArrayList r2 = r1.f1389f
            r2.clear()
            java.util.ArrayList r2 = r1.f1390g
            r2.clear()
            r2 = 0
            r1.f1391h = r2
            return
    }
}
