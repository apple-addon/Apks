package gf;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: renamed from: gf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18761e extends AbstractC18762f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CarouselLayoutManager f60401b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18761e(CarouselLayoutManager carouselLayoutManager) {
        super(0);
        this.f60401b = carouselLayoutManager;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: a */
    public final void mo24882a(RectF rectF, RectF rectF2, RectF rectF3) {
        float f10 = rectF2.left;
        float f11 = rectF3.left;
        if (f10 < f11 && rectF2.right > f11) {
            float f12 = f11 - f10;
            rectF.left += f12;
            rectF2.left += f12;
        }
        float f13 = rectF2.right;
        float f14 = rectF3.right;
        if (f13 <= f14 || rectF2.left >= f14) {
            return;
        }
        float f15 = f13 - f14;
        rectF.right = Math.max(rectF.right - f15, rectF.left);
        rectF2.right = Math.max(rectF2.right - f15, rectF2.left);
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: b */
    public final float mo24883b(RecyclerView.C9414o c9414o) {
        return ((ViewGroup.MarginLayoutParams) c9414o).rightMargin + ((ViewGroup.MarginLayoutParams) c9414o).leftMargin;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: c */
    public final RectF mo24884c(float f10, float f11, float f12, float f13) {
        return new RectF(f13, 0.0f, f11 - f13, f10);
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: d */
    public final int mo24885d() {
        CarouselLayoutManager carouselLayoutManager = this.f60401b;
        return carouselLayoutManager.f33754L - carouselLayoutManager.getPaddingBottom();
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: e */
    public final int mo24886e() {
        CarouselLayoutManager carouselLayoutManager = this.f60401b;
        if (carouselLayoutManager.m22286i1()) {
            return 0;
        }
        return carouselLayoutManager.f33753H;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: f */
    public final int mo24887f() {
        return 0;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: g */
    public final int mo24888g() {
        return this.f60401b.f33753H;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: h */
    public final int mo24889h() {
        CarouselLayoutManager carouselLayoutManager = this.f60401b;
        if (carouselLayoutManager.m22286i1()) {
            return carouselLayoutManager.f33753H;
        }
        return 0;
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: i */
    public final int mo24890i() {
        return this.f60401b.getPaddingTop();
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: j */
    public final void mo24891j(View view, int i10, int i11) {
        CarouselLayoutManager carouselLayoutManager = this.f60401b;
        int paddingTop = carouselLayoutManager.getPaddingTop();
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        int iM13562P = RecyclerView.AbstractC9413n.m13562P(view) + ((ViewGroup.MarginLayoutParams) c9414o).topMargin + ((ViewGroup.MarginLayoutParams) c9414o).bottomMargin + paddingTop;
        carouselLayoutManager.getClass();
        RecyclerView.AbstractC9413n.m13569b0(view, i10, paddingTop, i11, iM13562P);
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: k */
    public final void mo24892k(RectF rectF, RectF rectF2, RectF rectF3) {
        if (rectF2.right <= rectF3.left) {
            float fFloor = ((float) Math.floor(rectF.right)) - 1.0f;
            rectF.right = fFloor;
            rectF.left = Math.min(rectF.left, fFloor);
        }
        if (rectF2.left >= rectF3.right) {
            float fCeil = ((float) Math.ceil(rectF.left)) + 1.0f;
            rectF.left = fCeil;
            rectF.right = Math.max(fCeil, rectF.right);
        }
    }

    @Override // gf.AbstractC18762f
    /* JADX INFO: renamed from: l */
    public final void mo24893l(View view, Rect rect, float f10, float f11) {
        view.offsetLeftAndRight((int) (f11 - (rect.left + f10)));
    }
}
