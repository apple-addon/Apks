package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CircleView extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.Paint f42223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.Paint f42224f;

    public CircleView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public CircleView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public CircleView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            int[] r0 = com.apple.android.music.P0.f38139c
            r1 = 0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r5, r1)
            android.content.res.Resources r4 = r2.getResources()
            r5 = 2131165409(0x7f0700e1, float:1.7945034E38)
            int r5 = r4.getDimensionPixelSize(r5)
            r0 = 2
            int r5 = r3.getDimensionPixelSize(r0, r5)
            r2.f42222d = r5
            r5 = 4
            int r5 = r3.getDimensionPixelSize(r5, r1)
            r2.f42219a = r5
            r5 = 2131099800(0x7f060098, float:1.7811963E38)
            int r5 = r4.getColor(r5)
            r0 = 1
            int r5 = r3.getColor(r0, r5)
            r2.f42220b = r5
            r5 = 17170445(0x106000d, float:2.461195E-38)
            int r4 = r4.getColor(r5)
            int r4 = r3.getColor(r1, r4)
            r2.f42221c = r4
            r3.recycle()
            r2.a()
            return
    }

    public final void a() {
            r3 = this;
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r3.f42223e = r0
            int r1 = r3.f42220b
            r0.setColor(r1)
            android.graphics.Paint r0 = r3.f42223e
            r1 = 1
            r0.setAntiAlias(r1)
            int r0 = r3.f42219a
            if (r0 <= 0) goto L3d
            android.graphics.Paint r0 = r3.f42223e
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
            r0.setStrokeCap(r2)
            android.graphics.Paint r0 = r3.f42223e
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            r0.setStyle(r2)
            android.graphics.Paint r0 = r3.f42223e
            int r2 = r3.f42219a
            float r2 = (float) r2
            r0.setStrokeWidth(r2)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r3.f42224f = r0
            int r2 = r3.f42221c
            r0.setColor(r2)
            android.graphics.Paint r3 = r3.f42224f
            r3.setAntiAlias(r1)
        L3d:
            return
    }

    public int getRadius() {
            r0 = this;
            int r0 = r0.f42222d
            return r0
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r5) {
            r4 = this;
            super.onDraw(r5)
            int r0 = r4.f42222d
            float r1 = (float) r0
            int r2 = r4.f42219a
            if (r2 <= 0) goto Le
            int r2 = r2 / 2
            float r2 = (float) r2
            float r1 = r1 - r2
        Le:
            android.graphics.Paint r2 = r4.f42224f
            if (r2 == 0) goto L17
            float r3 = (float) r0
            float r0 = (float) r0
            r5.drawCircle(r3, r0, r1, r2)
        L17:
            int r0 = r4.f42222d
            float r2 = (float) r0
            float r0 = (float) r0
            android.graphics.Paint r4 = r4.f42223e
            r5.drawCircle(r2, r0, r1, r4)
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            super.onMeasure(r1, r2)
            int r1 = r0.f42222d
            int r1 = r1 * 2
            r0.setMeasuredDimension(r1, r1)
            return
    }

    public void setColor(int r1) {
            r0 = this;
            r0.f42220b = r1
            r0.a()
            return
    }

    public void setRadius(int r1) {
            r0 = this;
            r0.f42222d = r1
            r0.invalidate()
            return
    }

    public void setStroke(int r1) {
            r0 = this;
            r0.f42219a = r1
            r0.a()
            r0.invalidate()
            return
    }
}
