package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K5 extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f70337a;

    public K5(android.graphics.RadialGradient r3) {
            r2 = this;
            r2.<init>()
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 5
            r0.<init>(r1)
            r1 = 1
            r0.setDither(r1)
            r0.setShader(r3)
            r2.f70337a = r0
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r2) {
            r1 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.l.g(r2, r0)
            android.graphics.Rect r0 = r1.getBounds()
            android.graphics.Paint r1 = r1.f70337a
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
    public final void setAlpha(int r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f70337a
            r0.setAlpha(r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f70337a
            r0.setColorFilter(r1)
            return
    }
}
