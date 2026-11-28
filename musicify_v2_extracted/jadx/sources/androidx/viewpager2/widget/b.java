package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewPager2.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33992a;

    public b(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Margin must be non-negative");
        }
        this.f33992a = i10;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public final void a(View view, float f10) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if (!(parent instanceof RecyclerView) || !(parent2 instanceof ViewPager2)) {
            throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
        }
        ViewPager2 viewPager2 = (ViewPager2) parent2;
        float f11 = this.f33992a * f10;
        if (viewPager2.getOrientation() != 0) {
            view.setTranslationY(f11);
            return;
        }
        if (viewPager2.f33968g.U() == 1) {
            f11 = -f11;
        }
        view.setTranslationX(f11);
    }
}
