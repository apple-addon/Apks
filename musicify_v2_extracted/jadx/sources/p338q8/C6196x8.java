package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.google.android.material.tabs.TabLayout;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.x8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6196x8 extends AbstractC5935i0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f73848b0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73849a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73848b0 = sparseIntArray;
        sparseIntArray.put(R.id.layout_library_base_layout, 2);
        sparseIntArray.put(R.id.library_main_recyclerview, 3);
        sparseIntArray.put(R.id.library_main_viewpager, 4);
        sparseIntArray.put(R.id.fragment_container, 5);
        sparseIntArray.put(R.id.progress_loader, 6);
        sparseIntArray.put(R.id.library_loader, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73849a0;
            this.f73849a0 = 0L;
        }
        if ((j10 & 1) != 0) {
            TabLayout tabLayout = (TabLayout) this.f72576Z;
            float dimension = tabLayout.getResources().getDimension(R.dimen.endMargin);
            DateFormat dateFormat = G0.f69971a;
            if (dimension != 0.0f) {
                tabLayout.setPaddingRelative((int) dimension, 0, 0, 0);
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73849a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73849a0 = 1L;
        }
        b0();
    }
}
