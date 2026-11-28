package Gf;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class i extends Bf.g {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f5420b0 = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public a f5421a0;

    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(18)
    public static class b extends i {
        @Override // Bf.g
        public final void f(Canvas canvas) {
            if (this.f5421a0.f5422s.isEmpty()) {
                super.f(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.f5421a0.f5422s);
            super.f(canvas);
            canvas.restore();
        }
    }

    @Override // Bf.g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f5421a0 = new a(this.f5421a0);
        return this;
    }

    public final void v(float f10, float f11, float f12, float f13) {
        RectF rectF = this.f5421a0.f5422s;
        if (f10 == rectF.left && f11 == rectF.top && f12 == rectF.right && f13 == rectF.bottom) {
            return;
        }
        rectF.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Bf.g.b {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final RectF f5422s;

        public a(Bf.j jVar, RectF rectF) {
            super(jVar);
            this.f5422s = rectF;
        }

        @Override // Bf.g.b, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            b bVar = new b(this);
            bVar.f5421a0 = this;
            bVar.invalidateSelf();
            return bVar;
        }

        public a(a aVar) {
            super(aVar);
            this.f5422s = aVar.f5422s;
        }
    }
}
