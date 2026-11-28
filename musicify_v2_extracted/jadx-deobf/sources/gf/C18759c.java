package gf;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.C9451t;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: renamed from: gf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18759c extends C9451t {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ CarouselLayoutManager f60399p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18759c(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
        this.f60399p = carouselLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9424y
    /* JADX INFO: renamed from: a */
    public final PointF mo13630a(int i10) {
        return this.f60399p.mo13393a(i10);
    }

    @Override // androidx.recyclerview.widget.C9451t
    /* JADX INFO: renamed from: h */
    public final int mo13779h(View view, int i10) {
        CarouselLayoutManager carouselLayoutManager = this.f60399p;
        if (carouselLayoutManager.f55952W == null || !carouselLayoutManager.m22285h1()) {
            return 0;
        }
        int iM13566V = RecyclerView.AbstractC9413n.m13566V(view);
        return (int) (carouselLayoutManager.f55947M - carouselLayoutManager.m22283e1(iM13566V, carouselLayoutManager.m22282d1(iM13566V)));
    }

    @Override // androidx.recyclerview.widget.C9451t
    /* JADX INFO: renamed from: i */
    public final int mo13780i(View view, int i10) {
        CarouselLayoutManager carouselLayoutManager = this.f60399p;
        if (carouselLayoutManager.f55952W == null || carouselLayoutManager.m22285h1()) {
            return 0;
        }
        int iM13566V = RecyclerView.AbstractC9413n.m13566V(view);
        return (int) (carouselLayoutManager.f55947M - carouselLayoutManager.m22283e1(iM13566V, carouselLayoutManager.m22282d1(iM13566V)));
    }
}
