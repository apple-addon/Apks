package p147gf;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f58840b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(CarouselLayoutManager carouselLayoutManager) {
        super(1);
        this.f58840b = carouselLayoutManager;
    }

    @Override // p147gf.f
    public final void a(RectF rectF, RectF rectF2, RectF rectF3) {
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

    @Override // p147gf.f
    public final float b(RecyclerView.o oVar) {
        return ((ViewGroup.MarginLayoutParams) oVar).topMargin + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin;
    }

    @Override // p147gf.f
    public final RectF c(float f10, float f11, float f12, float f13) {
        return new RectF(0.0f, f12, f11, f10 - f12);
    }

    @Override // p147gf.f
    public final int d() {
        return this.f58840b.f33250L;
    }

    @Override // p147gf.f
    public final int e() {
        return this.f58840b.f33250L;
    }

    @Override // p147gf.f
    public final int f() {
        return this.f58840b.getPaddingLeft();
    }

    @Override // p147gf.f
    public final int g() {
        CarouselLayoutManager carouselLayoutManager = this.f58840b;
        return carouselLayoutManager.f33249H - carouselLayoutManager.getPaddingRight();
    }

    @Override // p147gf.f
    public final int h() {
        return 0;
    }

    @Override // p147gf.f
    public final int i() {
        return 0;
    }

    @Override // p147gf.f
    public final void j(View view, int i10, int i11) {
        CarouselLayoutManager carouselLayoutManager = this.f58840b;
        int paddingLeft = carouselLayoutManager.getPaddingLeft();
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        int iQ = RecyclerView.n.Q(view) + ((ViewGroup.MarginLayoutParams) oVar).leftMargin + ((ViewGroup.MarginLayoutParams) oVar).rightMargin + paddingLeft;
        carouselLayoutManager.getClass();
        RecyclerView.n.b0(view, paddingLeft, i10, iQ, i11);
    }

    @Override // p147gf.f
    public final void k(RectF rectF, RectF rectF2, RectF rectF3) {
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

    @Override // p147gf.f
    public final void l(View view, Rect rect, float f10, float f11) {
        view.offsetTopAndBottom((int) (f11 - (rect.top + f10)));
    }
}
