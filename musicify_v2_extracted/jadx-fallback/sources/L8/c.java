package L8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f11648a;

    public c(android.content.res.Resources r11) {
            r10 = this;
            r10.<init>()
            r0 = 2131166599(0x7f070587, float:1.7947448E38)
            int r0 = r11.getDimensionPixelSize(r0)
            r1 = 2131100693(0x7f060415, float:1.7813775E38)
            int r1 = r11.getColor(r1)
            r2 = 2131100692(0x7f060414, float:1.7813773E38)
            int r11 = r11.getColor(r2)
            android.graphics.LinearGradient r2 = new android.graphics.LinearGradient
            float r4 = (float) r0
            int[] r7 = new int[]{r1, r11}
            r11 = 2
            float[] r8 = new float[r11]
            r8 = {x0044: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.graphics.Shader$TileMode r9 = android.graphics.Shader.TileMode.CLAMP
            r5 = 0
            r6 = 0
            r3 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            android.graphics.Paint r11 = new android.graphics.Paint
            r0 = 4
            r11.<init>(r0)
            r10.f11648a = r11
            r11.setShader(r2)
            android.graphics.Paint$Style r10 = android.graphics.Paint.Style.FILL
            r11.setStyle(r10)
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r2) {
            r1 = this;
            android.graphics.Rect r0 = r1.getBounds()
            android.graphics.Paint r1 = r1.f11648a
            r2.drawRect(r0, r1)
            return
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
            r0 = 0
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.drawable.Drawable mutate() {
            r0 = this;
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(android.graphics.Rect r1) {
            r0 = this;
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f11648a
            r0.setAlpha(r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f11648a
            r0.setColorFilter(r1)
            return
    }
}
