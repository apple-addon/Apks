package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U1 extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f71217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.RectF f71218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f71220d;

    public U1(float r2, float r3, float r4, float r5, int r6) {
            r1 = this;
            r1.f71220d = r5
            r1.<init>()
            android.graphics.Paint r5 = new android.graphics.Paint
            r0 = 1
            r5.<init>(r0)
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r5.setStyle(r0)
            r0 = 0
            r5.setColor(r0)
            r0 = 0
            r5.setShadowLayer(r3, r0, r4, r6)
            r1.f71217a = r5
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            r1.f71218b = r3
            r3 = 1098907648(0x41800000, float:16.0)
            float r2 = r2 * r3
            r1.f71219c = r2
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r3) {
            r2 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.l.g(r3, r0)
            android.graphics.RectF r0 = r2.f71218b
            android.graphics.Paint r1 = r2.f71217a
            float r2 = r2.f71220d
            r3.drawRoundRect(r0, r2, r2, r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    @p020ai.InterfaceC2824d
    public final int getOpacity() {
            r0 = this;
            r0 = -3
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(android.graphics.Rect r5) {
            r4 = this;
            java.lang.String r0 = "bounds"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onBoundsChange(r5)
            android.graphics.RectF r0 = r4.f71218b
            int r1 = r5.left
            float r1 = (float) r1
            float r4 = r4.f71219c
            float r1 = r1 + r4
            int r2 = r5.top
            float r2 = (float) r2
            float r2 = r2 + r4
            int r3 = r5.right
            float r3 = (float) r3
            float r3 = r3 - r4
            int r5 = r5.bottom
            float r5 = (float) r5
            float r5 = r5 - r4
            r0.set(r1, r2, r3, r5)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f71217a
            r0.setAlpha(r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f71217a
            r0.setColorFilter(r1)
            return
    }
}
