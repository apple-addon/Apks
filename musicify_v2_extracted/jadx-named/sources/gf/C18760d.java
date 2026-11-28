package gf;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: renamed from: gf.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18760d extends AbstractC18762f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CarouselLayoutManager f60400b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18760d(CarouselLayoutManager carouselLayoutManager) {
        super(1);
        this.f60400b = carouselLayoutManager;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: a */
    public final void mo24882a(RectF rectF, RectF rectF2, RectF rectF3) {
        float f10 = rectF2.top;
        float f11 = rectF3.top;
        if (f10 < f11 && rectF2.bottom > f11) {
            float f12 = f11 - f10;
            rectF.top += f12;
            rectF3.top += f12;
        }
        float f13 = rectF2.bottom;
        float f14 = rectF3.bottom;
        if (f13 <= f14 || rectF2.top >= f14) {
            return;
        }
        float f15 = f13 - f14;
        rectF.bottom = Math.max(rectF.bottom - f15, rectF.top);
        rectF2.bottom = Math.max(rectF2.bottom - f15, rectF2.top);
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: b */
    public final float mo24883b(RecyclerView.C9414o c9414o) {
        return ((ViewGroup.MarginLayoutParams) c9414o).topMargin + ((ViewGroup.MarginLayoutParams) c9414o).bottomMargin;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: c */
    public final RectF mo24884c(float f10, float f11, float f12, float f13) {
        return new RectF(0.0f, f12, f11, f10 - f12);
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: d */
    public final int mo24885d() {
        return this.f60400b.f33754L;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: e */
    public final int mo24886e() {
        return this.f60400b.f33754L;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: f */
    public final int mo24887f() {
        return this.f60400b.getPaddingLeft();
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: g */
    public final int mo24888g() {
        CarouselLayoutManager carouselLayoutManager = this.f60400b;
        return carouselLayoutManager.f33753H - carouselLayoutManager.getPaddingRight();
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: h */
    public final int mo24889h() {
        return 0;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: i */
    public final int mo24890i() {
        return 0;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: j */
    public final void mo24891j(View view, int i10, int i11) {
        CarouselLayoutManager carouselLayoutManager = this.f60400b;
        int paddingLeft = carouselLayoutManager.getPaddingLeft();
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        int iM13563Q = RecyclerView.AbstractC9413n.m13563Q(view) + ((ViewGroup.MarginLayoutParams) c9414o).leftMargin + ((ViewGroup.MarginLayoutParams) c9414o).rightMargin + paddingLeft;
        carouselLayoutManager.getClass();
        RecyclerView.AbstractC9413n.m13569b0(view, paddingLeft, i10, iM13563Q, i11);
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: k */
    public final void mo24892k(RectF rectF, RectF rectF2, RectF rectF3) {
        if (rectF2.bottom <= rectF3.top) {
            float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
            rectF.bottom = fFloor;
            rectF.top = Math.min(rectF.top, fFloor);
        }
        if (rectF2.top >= rectF3.bottom) {
            float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
            rectF.top = fCeil;
            rectF.bottom = Math.max(fCeil, rectF.bottom);
        }
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: l */
    public final void mo24893l(View view, Rect rect, float f10, float f11) {
        view.offsetTopAndBottom((int) (f11 - (rect.top + f10)));
    }
}
