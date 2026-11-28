package com.google.android.gms.cast.framework.media.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CastSeekBar extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p125fe.b f52808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f52809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f52810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f52811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f52812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f52813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.graphics.Paint f52814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f52815h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f52816j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f52817k;

    public CastSeekBar(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public CastSeekBar(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public CastSeekBar(android.content.Context r5, android.util.AttributeSet r6, int r7) {
            r4 = this;
            r4.<init>(r5, r6, r7)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r4.f52809b = r6
            fe.c r6 = new fe.c
            r6.<init>(r4)
            r4.setAccessibilityDelegate(r6)
            android.graphics.Paint r6 = new android.graphics.Paint
            r7 = 1
            r6.<init>(r7)
            r4.f52814g = r6
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r6.setStyle(r0)
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2131165357(0x7f0700ad, float:1.7944929E38)
            float r6 = r6.getDimension(r0)
            r4.f52810c = r6
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2131165356(0x7f0700ac, float:1.7944927E38)
            float r6 = r6.getDimension(r0)
            r4.f52811d = r6
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2131165358(0x7f0700ae, float:1.794493E38)
            float r6 = r6.getDimension(r0)
            r0 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 / r0
            r4.f52812e = r6
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2131165359(0x7f0700af, float:1.7944933E38)
            r6.getDimension(r0)
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2131165355(0x7f0700ab, float:1.7944925E38)
            float r6 = r6.getDimension(r0)
            r4.f52813f = r6
            fe.b r6 = new fe.b
            r6.<init>()
            r4.f52808a = r6
            r6.f58117a = r7
            int[] r6 = p060ce.C3208h.f37268a
            r7 = 2130968805(0x7f0400e5, float:1.7546274E38)
            r0 = 2132083090(0x7f150192, float:1.9806312E38)
            r1 = 0
            android.content.res.TypedArray r6 = r5.obtainStyledAttributes(r1, r6, r7, r0)
            r7 = 18
            r0 = 0
            int r7 = r6.getResourceId(r7, r0)
            r1 = 20
            int r1 = r6.getResourceId(r1, r0)
            r2 = 23
            int r2 = r6.getResourceId(r2, r0)
            int r0 = r6.getResourceId(r0, r0)
            android.content.res.Resources r3 = r5.getResources()
            int r7 = r3.getColor(r7)
            r4.f52815h = r7
            android.content.res.Resources r7 = r5.getResources()
            r7.getColor(r1)
            android.content.res.Resources r7 = r5.getResources()
            int r7 = r7.getColor(r2)
            r4.f52816j = r7
            android.content.res.Resources r5 = r5.getResources()
            int r5 = r5.getColor(r0)
            r4.f52817k = r5
            r6.recycle()
            return
    }

    public final void a(android.graphics.Canvas r2, int r3, int r4, int r5, int r6, int r7) {
            r1 = this;
            r0 = r6
            android.graphics.Paint r6 = r1.f52814g
            r6.setColor(r7)
            float r4 = (float) r4
            float r3 = (float) r3
            float r5 = (float) r5
            float r4 = r4 / r5
            float r3 = r3 / r5
            float r5 = (float) r0
            float r4 = r4 * r5
            float r3 = r3 * r5
            float r5 = r1.f52812e
            r1 = r2
            r2 = r3
            float r3 = -r5
            r1.drawRect(r2, r3, r4, r5, r6)
            return
    }

    public int getMaxProgress() {
            r0 = this;
            fe.b r0 = r0.f52808a
            int r0 = r0.f58117a
            return r0
    }

    public int getProgress() {
            r0 = this;
            fe.b r0 = r0.f52808a
            r0.getClass()
            r0 = 0
            return r0
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
            r0 = this;
            super.onDetachedFromWindow()
            return
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r15) {
            r14 = this;
            int r0 = r15.save()
            int r1 = r14.getPaddingLeft()
            float r1 = (float) r1
            int r2 = r14.getPaddingTop()
            float r2 = (float) r2
            r15.translate(r1, r2)
            int r1 = r14.getMeasuredWidth()
            int r2 = r14.getPaddingLeft()
            int r1 = r1 - r2
            int r2 = r14.getPaddingRight()
            int r8 = r1 - r2
            int r1 = r14.getMeasuredHeight()
            int r2 = r14.getPaddingTop()
            int r1 = r1 - r2
            int r2 = r14.getPaddingBottom()
            int r1 = r1 - r2
            int r2 = r14.getProgress()
            int r10 = r15.save()
            int r1 = r1 / 2
            float r1 = (float) r1
            r11 = 0
            r15.translate(r11, r1)
            fe.b r1 = r14.f52808a
            r1.getClass()
            r12 = 0
            int r5 = java.lang.Math.max(r12, r12)
            if (r5 <= 0) goto L55
            int r7 = r1.f58117a
            int r9 = r14.f52816j
            r6 = r5
            r5 = 0
            r3 = r14
            r4 = r15
            r3.a(r4, r5, r6, r7, r8, r9)
            goto L58
        L55:
            r3 = r14
            r4 = r15
            r6 = r5
        L58:
            if (r2 <= r6) goto L65
            int r7 = r1.f58117a
            int r9 = r3.f52815h
            r5 = r6
            r6 = r2
            r3.a(r4, r5, r6, r7, r8, r9)
            r5 = r6
            goto L66
        L65:
            r5 = r2
        L66:
            int r6 = r1.f58117a
            if (r6 <= r5) goto L70
            int r9 = r3.f52816j
            r7 = r6
            r3.a(r4, r5, r6, r7, r8, r9)
        L70:
            r14 = r3
            r4.restoreToCount(r10)
            java.util.ArrayList r15 = r14.f52809b
            if (r15 == 0) goto Lf7
            boolean r2 = r15.isEmpty()
            if (r2 == 0) goto L80
            goto Lf7
        L80:
            android.graphics.Paint r8 = r14.f52814g
            int r2 = r14.f52817k
            r8.setColor(r2)
            int r2 = r14.getMeasuredWidth()
            int r3 = r14.getPaddingLeft()
            int r2 = r2 - r3
            int r3 = r14.getPaddingRight()
            int r2 = r2 - r3
            int r3 = r14.getMeasuredHeight()
            int r5 = r14.getPaddingTop()
            int r3 = r3 - r5
            int r5 = r14.getPaddingBottom()
            int r3 = r3 - r5
            int r9 = r4.save()
            int r3 = r3 / 2
            float r3 = (float) r3
            r4.translate(r11, r3)
            java.util.Iterator r15 = r15.iterator()
        Lb1:
            boolean r3 = r15.hasNext()
            if (r3 == 0) goto Lf4
            java.lang.Object r3 = r15.next()
            fe.a r3 = (p125fe.a) r3
            if (r3 == 0) goto Lb1
            int r3 = r1.f58117a
            int r3 = java.lang.Math.min(r12, r3)
            int r5 = r3 + 1
            float r3 = (float) r3
            float r6 = (float) r2
            int r7 = r1.f58117a
            float r7 = (float) r7
            float r5 = (float) r5
            float r5 = r5 * r6
            float r5 = r5 / r7
            float r3 = r3 * r6
            float r3 = r3 / r7
            float r7 = r5 - r3
            float r10 = r14.f52813f
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 >= 0) goto Ldb
            float r5 = r3 + r10
        Ldb:
            int r7 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r7 <= 0) goto Le0
            goto Le1
        Le0:
            r6 = r5
        Le1:
            float r5 = r6 - r3
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 >= 0) goto Le9
            float r3 = r6 - r10
        Le9:
            float r7 = r14.f52812e
            float r5 = -r7
            r13 = r4
            r4 = r3
            r3 = r13
            r3.drawRect(r4, r5, r6, r7, r8)
            r4 = r3
            goto Lb1
        Lf4:
            r4.restoreToCount(r9)
        Lf7:
            r14.isEnabled()
            r4.restoreToCount(r0)
            return
    }

    @Override // android.view.View
    public final synchronized void onMeasure(int r6, int r7) {
            r5 = this;
            monitor-enter(r5)
            int r0 = r5.getPaddingLeft()     // Catch: java.lang.Throwable -> L2d
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L2d
            int r1 = r5.getPaddingRight()     // Catch: java.lang.Throwable -> L2d
            float r1 = (float) r1     // Catch: java.lang.Throwable -> L2d
            int r2 = r5.getPaddingTop()     // Catch: java.lang.Throwable -> L2d
            float r2 = (float) r2     // Catch: java.lang.Throwable -> L2d
            int r3 = r5.getPaddingBottom()     // Catch: java.lang.Throwable -> L2d
            float r3 = (float) r3     // Catch: java.lang.Throwable -> L2d
            float r4 = r5.f52810c     // Catch: java.lang.Throwable -> L2d
            float r4 = r4 + r0
            float r4 = r4 + r1
            int r0 = (int) r4     // Catch: java.lang.Throwable -> L2d
            r1 = 0
            int r6 = android.view.View.resolveSizeAndState(r0, r6, r1)     // Catch: java.lang.Throwable -> L2d
            float r0 = r5.f52811d     // Catch: java.lang.Throwable -> L2d
            float r0 = r0 + r2
            float r0 = r0 + r3
            int r0 = (int) r0     // Catch: java.lang.Throwable -> L2d
            int r7 = android.view.View.resolveSizeAndState(r0, r7, r1)     // Catch: java.lang.Throwable -> L2d
            r5.setMeasuredDimension(r6, r7)     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r5)
            return
        L2d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2d
            throw r6
    }

    @Override // android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r1) {
            r0 = this;
            boolean r1 = r0.isEnabled()
            if (r1 == 0) goto Lb
            fe.b r0 = r0.f52808a
            r0.getClass()
        Lb:
            r0 = 0
            return r0
    }
}
