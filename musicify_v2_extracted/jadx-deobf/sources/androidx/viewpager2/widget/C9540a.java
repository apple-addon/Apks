package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.viewpager2.widget.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9540a extends ViewPager2.AbstractC9533g {

    /* JADX INFO: renamed from: a */
    public final ArrayList f34510a = new ArrayList(3);

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
    /* JADX INFO: renamed from: a */
    public final void mo215a(int i10) {
        try {
            Iterator it = this.f34510a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.AbstractC9533g) it.next()).mo215a(i10);
            }
        } catch (ConcurrentModificationException e10) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e10);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
    /* JADX INFO: renamed from: b */
    public final void mo13909b(float f10, int i10, int i11) {
        try {
            Iterator it = this.f34510a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.AbstractC9533g) it.next()).mo13909b(f10, i10, i11);
            }
        } catch (ConcurrentModificationException e10) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e10);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
    /* JADX INFO: renamed from: c */
    public final void mo216c(int i10) {
        try {
            Iterator it = this.f34510a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.AbstractC9533g) it.next()).mo216c(i10);
            }
        } catch (ConcurrentModificationException e10) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e10);
        }
    }
}
