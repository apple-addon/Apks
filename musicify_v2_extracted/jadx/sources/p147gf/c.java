package p147gf;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f58839p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
        this.f58839p = carouselLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    public final PointF a(int i10) {
        return this.f58839p.a(i10);
    }

    @Override // androidx.recyclerview.widget.t
    public final int h(View view, int i10) {
        CarouselLayoutManager carouselLayoutManager = this.f58839p;
        if (carouselLayoutManager.f54498W == null || !carouselLayoutManager.h1()) {
            return 0;
        }
        int iV = RecyclerView.n.V(view);
        return (int) (carouselLayoutManager.f54493M - carouselLayoutManager.e1(iV, carouselLayoutManager.d1(iV)));
    }

    @Override // androidx.recyclerview.widget.t
    public final int i(View view, int i10) {
        CarouselLayoutManager carouselLayoutManager = this.f58839p;
        if (carouselLayoutManager.f54498W == null || carouselLayoutManager.h1()) {
            return 0;
        }
        int iV = RecyclerView.n.V(view);
        return (int) (carouselLayoutManager.f54493M - carouselLayoutManager.e1(iV, carouselLayoutManager.d1(iV)));
    }
}
