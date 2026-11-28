package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: androidx.viewpager2.widget.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9541b implements ViewPager2.InterfaceC9535i {

    /* JADX INFO: renamed from: a */
    public final int f34511a;

    public C9541b(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Margin must be non-negative");
        }
        this.f34511a = i10;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.InterfaceC9535i
    /* JADX INFO: renamed from: a */
    public final void mo13911a(View view, float f10) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if (!(parent instanceof RecyclerView) || !(parent2 instanceof ViewPager2)) {
            throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
        }
        ViewPager2 viewPager2 = (ViewPager2) parent2;
        float f11 = this.f34511a * f10;
        if (viewPager2.getOrientation() != 0) {
            view.setTranslationY(f11);
            return;
        }
        if (viewPager2.f34486g.m13589U() == 1) {
            f11 = -f11;
        }
        view.setTranslationX(f11);
    }
}
