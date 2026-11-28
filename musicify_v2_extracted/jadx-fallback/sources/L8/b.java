package L8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f11642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Paint f11643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.RectF f11644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.RectF f11645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f11646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11647f;

    public b(android.content.res.Resources r3, int r4) {
            r2 = this;
            r2.<init>()
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 1
            r0.<init>(r1)
            r2.f11642a = r0
            r0.setColor(r4)
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>(r1)
            r2.f11643b = r4
            r0 = -1
            r4.setColor(r0)
            r4 = 2131166595(0x7f070583, float:1.794744E38)
            float r4 = r3.getDimension(r4)
            r0 = 2131166594(0x7f070582, float:1.7947438E38)
            float r3 = r3.getDimension(r0)
            float r0 = r4 - r3
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            r2.f11646e = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r1 = 0
            r0.<init>(r1, r1, r4, r4)
            r2.f11644c = r0
            android.graphics.RectF r4 = new android.graphics.RectF
            r4.<init>(r1, r1, r3, r3)
            r2.f11645d = r4
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r4) {
            r3 = this;
            boolean r0 = r3.isVisible()
            if (r0 == 0) goto L32
            android.graphics.Rect r0 = r3.getBounds()
            int r1 = r4.save()
            int r2 = r0.left
            float r2 = (float) r2
            int r0 = r0.top
            float r0 = (float) r0
            r4.translate(r2, r0)
            boolean r0 = r3.f11647f
            if (r0 == 0) goto L28
            float r0 = r3.f11646e
            r4.translate(r0, r0)
            android.graphics.RectF r0 = r3.f11645d
            android.graphics.Paint r3 = r3.f11643b
            r4.drawOval(r0, r3)
            goto L2f
        L28:
            android.graphics.RectF r0 = r3.f11644c
            android.graphics.Paint r3 = r3.f11642a
            r4.drawOval(r0, r3)
        L2f:
            r4.restoreToCount(r1)
        L32:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r0 = this;
            android.graphics.RectF r0 = r0.f11644c
            float r0 = r0.height()
            int r0 = (int) r0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r0 = this;
            android.graphics.RectF r0 = r0.f11644c
            float r0 = r0.width()
            int r0 = (int) r0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r7) {
            r6 = this;
            int r0 = r7.length
            r1 = 0
            r2 = r1
        L3:
            r3 = 1
            if (r2 >= r0) goto L1c
            r4 = r7[r2]
            r5 = 16842919(0x10100a7, float:2.3694026E-38)
            if (r4 == r5) goto L16
            r5 = 16842908(0x101009c, float:2.3693995E-38)
            if (r4 != r5) goto L13
            goto L16
        L13:
            int r2 = r2 + 1
            goto L3
        L16:
            r6.f11647f = r3
            r6.invalidateSelf()
            return r3
        L1c:
            boolean r7 = r6.f11647f
            if (r7 == 0) goto L26
            r6.f11647f = r1
            r6.invalidateSelf()
            return r3
        L26:
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f11642a
            r0.setAlpha(r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f11642a
            r0.setColorFilter(r1)
            return
    }
}
