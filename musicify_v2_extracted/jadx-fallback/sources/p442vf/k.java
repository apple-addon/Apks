package p442vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends p442vf.h<p442vf.q> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f77714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f77715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f77716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f77717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f77718f;

    public final void b(android.graphics.Canvas r13, android.graphics.Paint r14, float r15, float r16, int r17, int r18, int r19) {
            r12 = this;
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r15 = Bd.c.e(r15, r0, r1)
            r2 = r16
            float r2 = Bd.c.e(r2, r0, r1)
            float r3 = r12.f77718f
            float r3 = r1 - r3
            float r15 = p242la.C5335f0.D(r3, r1, r15)
            float r3 = r12.f77718f
            float r3 = r1 - r3
            float r2 = p242la.C5335f0.D(r3, r1, r2)
            r3 = r18
            float r3 = (float) r3
            r4 = 1008981770(0x3c23d70a, float:0.01)
            float r5 = Bd.c.e(r15, r0, r4)
            float r5 = r5 * r3
            float r5 = r5 / r4
            int r3 = (int) r5
            r5 = r19
            float r5 = (float) r5
            r6 = 1065185444(0x3f7d70a4, float:0.99)
            float r6 = Bd.c.e(r2, r6, r1)
            float r1 = r1 - r6
            float r1 = r1 * r5
            float r1 = r1 / r4
            int r1 = (int) r1
            float r4 = r12.f77714b
            float r15 = r15 * r4
            float r3 = (float) r3
            float r15 = r15 + r3
            int r15 = (int) r15
            float r2 = r2 * r4
            float r1 = (float) r1
            float r2 = r2 - r1
            int r1 = (int) r2
            float r2 = -r4
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            if (r15 > r1) goto Lce
            float r15 = (float) r15
            float r4 = r12.f77716d
            float r15 = r15 + r4
            float r1 = (float) r1
            float r1 = r1 - r4
            float r10 = r4 * r3
            r3 = r17
            r14.setColor(r3)
            r3 = 1
            r14.setAntiAlias(r3)
            float r3 = r12.f77715c
            r14.setStrokeWidth(r3)
            int r3 = (r15 > r1 ? 1 : (r15 == r1 ? 0 : -1))
            if (r3 < 0) goto L77
            android.graphics.PointF r8 = new android.graphics.PointF
            float r15 = r15 + r2
            r8.<init>(r15, r0)
            android.graphics.PointF r9 = new android.graphics.PointF
            float r1 = r1 + r2
            r9.<init>(r1, r0)
            float r11 = r12.f77715c
            r5 = r12
            r6 = r13
            r7 = r14
            r5.c(r6, r7, r8, r9, r10, r11)
            return
        L77:
            r4 = r10
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.STROKE
            r14.setStyle(r3)
            boolean r3 = r12.f77717e
            if (r3 == 0) goto L84
            android.graphics.Paint$Cap r3 = android.graphics.Paint.Cap.ROUND
            goto L86
        L84:
            android.graphics.Paint$Cap r3 = android.graphics.Paint.Cap.BUTT
        L86:
            r14.setStrokeCap(r3)
            float r7 = r15 + r2
            float r9 = r1 + r2
            r10 = 0
            r8 = 0
            r6 = r13
            r11 = r14
            r6.drawLine(r7, r8, r9, r10, r11)
            r2 = r7
            r3 = r9
            boolean r6 = r12.f77717e
            if (r6 != 0) goto Lce
            float r6 = r12.f77716d
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 <= 0) goto Lce
            android.graphics.Paint$Style r6 = android.graphics.Paint.Style.FILL
            r14.setStyle(r6)
            int r15 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r15 <= 0) goto Lb9
            android.graphics.PointF r8 = new android.graphics.PointF
            r8.<init>(r2, r0)
            float r11 = r12.f77715c
            r9 = 0
            r5 = r12
            r6 = r13
            r7 = r14
            r10 = r4
            r5.c(r6, r7, r8, r9, r10, r11)
            goto Lba
        Lb9:
            r10 = r4
        Lba:
            float r15 = r12.f77714b
            int r15 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r15 >= 0) goto Lce
            android.graphics.PointF r8 = new android.graphics.PointF
            r8.<init>(r3, r0)
            float r11 = r12.f77715c
            r9 = 0
            r5 = r12
            r6 = r13
            r7 = r14
            r5.c(r6, r7, r8, r9, r10, r11)
        Lce:
            return
    }

    public final void c(android.graphics.Canvas r5, android.graphics.Paint r6, android.graphics.PointF r7, android.graphics.PointF r8, float r9, float r10) {
            r4 = this;
            float r0 = r4.f77715c
            float r10 = java.lang.Math.min(r10, r0)
            float r0 = r4.f77716d
            float r0 = r0 * r10
            float r4 = r4.f77715c
            float r0 = r0 / r4
            r4 = 1073741824(0x40000000, float:2.0)
            float r1 = r9 / r4
            float r0 = java.lang.Math.min(r1, r0)
            android.graphics.RectF r2 = new android.graphics.RectF
            float r9 = -r9
            float r9 = r9 / r4
            float r3 = -r10
            float r3 = r3 / r4
            float r10 = r10 / r4
            r2.<init>(r9, r3, r1, r10)
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL
            r6.setStyle(r4)
            r5.save()
            if (r8 == 0) goto L45
            float r4 = r8.x
            float r9 = r8.y
            r5.translate(r4, r9)
            android.graphics.Path r4 = new android.graphics.Path
            r4.<init>()
            android.graphics.Path$Direction r9 = android.graphics.Path.Direction.CCW
            r4.addRoundRect(r2, r0, r0, r9)
            r5.clipPath(r4)
            float r4 = r8.x
            float r4 = -r4
            float r8 = r8.y
            float r8 = -r8
            r5.translate(r4, r8)
        L45:
            float r4 = r7.x
            float r7 = r7.y
            r5.translate(r4, r7)
            r5.drawRoundRect(r2, r0, r0, r6)
            r5.restore()
            return
    }

    public final void d(android.graphics.Canvas r1, android.graphics.Paint r2, float r3, float r4, int r5, int r6, int r7) {
            r0 = this;
            int r5 = F2.a.d(r5, r6)
            r6 = r7
            r0.b(r1, r2, r3, r4, r5, r6, r7)
            return
    }
}
