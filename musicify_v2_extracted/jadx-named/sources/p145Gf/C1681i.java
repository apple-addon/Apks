package p145Gf;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p037Bf.C0385g;
import p037Bf.C0388j;

/* JADX INFO: renamed from: Gf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1681i extends C0385g {

    /* JADX INFO: renamed from: b0 */
    public static final /* synthetic */ int f5462b0 = 0;

    /* JADX INFO: renamed from: a0 */
    public a f5463a0;

    /* JADX INFO: renamed from: Gf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(18)
    public static class b extends C1681i {
        @Override // p037Bf.C0385g
        /* JADX INFO: renamed from: f */
        public final void mo660f(Canvas canvas) {
            if (this.f5463a0.f5464s.isEmpty()) {
                super.mo660f(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.f5463a0.f5464s);
            super.mo660f(canvas);
            canvas.restore();
        }
    }

    @Override // p037Bf.C0385g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f5463a0 = new a(this.f5463a0);
        return this;
    }

    /* JADX INFO: renamed from: v */
    public final void m2812v(float f10, float f11, float f12, float f13) {
        RectF rectF = this.f5463a0.f5464s;
        if (f10 == rectF.left && f11 == rectF.top && f12 == rectF.right && f13 == rectF.bottom) {
            return;
        }
        rectF.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: Gf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C0385g.b {

        /* JADX INFO: renamed from: s */
        public final RectF f5464s;

        public a(C0388j c0388j, RectF rectF) {
            super(c0388j);
            this.f5464s = rectF;
        }

        @Override // p037Bf.C0385g.b, android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            b bVar = new b(this);
            bVar.f5463a0 = this;
            bVar.invalidateSelf();
            return bVar;
        }

        public a(a aVar) {
            super(aVar);
            this.f5464s = aVar.f5464s;
        }
    }
}
