package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f75034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.drawable.Drawable f75035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f75036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f75037d;

    public e(android.graphics.drawable.Drawable r1, android.graphics.drawable.Drawable r2) {
            r0 = this;
            r0.<init>()
            android.graphics.drawable.Drawable$ConstantState r1 = r1.getConstantState()
            android.graphics.drawable.Drawable r1 = r1.newDrawable()
            android.graphics.drawable.Drawable r1 = r1.mutate()
            r0.f75034a = r1
            android.graphics.drawable.Drawable$ConstantState r1 = r2.getConstantState()
            android.graphics.drawable.Drawable r1 = r1.newDrawable()
            android.graphics.drawable.Drawable r1 = r1.mutate()
            r0.f75035b = r1
            r2 = 0
            r1.setAlpha(r2)
            r1 = 2
            float[] r1 = new float[r1]
            r0.f75036c = r1
            return
    }

    public final void a(float r4) {
            r3 = this;
            float r0 = r3.f75037d
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L26
            r3.f75037d = r4
            float[] r0 = r3.f75036c
            H1.a.g(r4, r0)
            r4 = 0
            r4 = r0[r4]
            r1 = 1132396544(0x437f0000, float:255.0)
            float r4 = r4 * r1
            int r4 = (int) r4
            android.graphics.drawable.Drawable r2 = r3.f75034a
            r2.setAlpha(r4)
            r4 = 1
            r4 = r0[r4]
            float r4 = r4 * r1
            int r4 = (int) r4
            android.graphics.drawable.Drawable r0 = r3.f75035b
            r0.setAlpha(r4)
            r3.invalidateSelf()
        L26:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f75034a
            r0.draw(r2)
            android.graphics.drawable.Drawable r1 = r1.f75035b
            r1.draw(r2)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f75034a
            int r0 = r0.getIntrinsicHeight()
            android.graphics.drawable.Drawable r1 = r1.f75035b
            int r1 = r1.getIntrinsicHeight()
            int r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f75034a
            int r0 = r0.getIntrinsicWidth()
            android.graphics.drawable.Drawable r1 = r1.f75035b
            int r1 = r1.getIntrinsicWidth()
            int r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f75034a
            int r0 = r0.getMinimumHeight()
            android.graphics.drawable.Drawable r1 = r1.f75035b
            int r1 = r1.getMinimumHeight()
            int r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f75034a
            int r0 = r0.getMinimumWidth()
            android.graphics.drawable.Drawable r1 = r1.f75035b
            int r1 = r1.getMinimumWidth()
            int r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f75034a
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L13
            android.graphics.drawable.Drawable r1 = r1.f75035b
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r5) {
            r4 = this;
            float r0 = r4.f75037d
            r1 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 0
            android.graphics.drawable.Drawable r2 = r4.f75035b
            android.graphics.drawable.Drawable r3 = r4.f75034a
            if (r0 > 0) goto L14
            r3.setAlpha(r5)
            r2.setAlpha(r1)
            goto L1a
        L14:
            r3.setAlpha(r1)
            r2.setAlpha(r5)
        L1a:
            r4.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int r2, int r3, int r4, int r5) {
            r1 = this;
            super.setBounds(r2, r3, r4, r5)
            android.graphics.drawable.Drawable r0 = r1.f75034a
            r0.setBounds(r2, r3, r4, r5)
            android.graphics.drawable.Drawable r1 = r1.f75035b
            r1.setBounds(r2, r3, r4, r5)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f75034a
            r0.setColorFilter(r2)
            android.graphics.drawable.Drawable r0 = r1.f75035b
            r0.setColorFilter(r2)
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.f75034a
            boolean r0 = r0.setState(r2)
            android.graphics.drawable.Drawable r1 = r1.f75035b
            boolean r1 = r1.setState(r2)
            if (r0 != 0) goto L13
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }
}
