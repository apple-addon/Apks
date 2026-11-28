package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;
import p025B3.C0230b;

/* JADX INFO: renamed from: androidx.viewpager2.widget.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9542c extends ViewPager2.AbstractC9533g {

    /* JADX INFO: renamed from: a */
    public final ViewPager2.C9532f f34512a;

    /* JADX INFO: renamed from: b */
    public ViewPager2.InterfaceC9535i f34513b;

    public C9542c(ViewPager2.C9532f c9532f) {
        this.f34512a = c9532f;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
    /* JADX INFO: renamed from: b */
    public final void mo13909b(float f10, int i10, int i11) {
        if (this.f34513b == null) {
            return;
        }
        float f11 = -f10;
        int i12 = 0;
        while (true) {
            ViewPager2.C9532f c9532f = this.f34512a;
            if (i12 >= c9532f.m13579J()) {
                return;
            }
            View viewM13578I = c9532f.m13578I(i12);
            if (viewM13578I == null) {
                Locale locale = Locale.US;
                throw new IllegalStateException(C0230b.m479a("LayoutManager returned a null child at pos ", i12, "/", c9532f.m13579J(), " while transforming pages"));
            }
            this.f34513b.mo13911a(viewM13578I, (RecyclerView.AbstractC9413n.m13566V(viewM13578I) - i10) + f11);
            i12++;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
    /* JADX INFO: renamed from: a */
    public final void mo215a(int i10) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
    /* JADX INFO: renamed from: c */
    public final void mo216c(int i10) {
    }
}
