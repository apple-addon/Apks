package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewPager2.f f33993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewPager2.i f33994b;

    public c(ViewPager2.f fVar) {
        this.f33993a = fVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void b(float f10, int i10, int i11) {
        if (this.f33994b == null) {
            return;
        }
        float f11 = -f10;
        int i12 = 0;
        while (true) {
            ViewPager2.f fVar = this.f33993a;
            if (i12 >= fVar.J()) {
                return;
            }
            View viewI = fVar.I(i12);
            if (viewI == null) {
                Locale locale = Locale.US;
                throw new IllegalStateException(B3.b.a("LayoutManager returned a null child at pos ", i12, "/", fVar.J(), " while transforming pages"));
            }
            this.f33994b.a(viewI, (RecyclerView.n.V(viewI) - i10) + f11);
            i12++;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void a(int i10) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int i10) {
    }
}
