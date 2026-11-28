package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.google.android.material.tabs.TabLayout;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.x8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22721x8 extends AbstractC22455i0 {

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f75556b0;

    /* JADX INFO: renamed from: a0 */
    public long f75557a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75556b0 = sparseIntArray;
        sparseIntArray.put(R.id.layout_library_base_layout, 2);
        sparseIntArray.put(R.id.library_main_recyclerview, 3);
        sparseIntArray.put(R.id.library_main_viewpager, 4);
        sparseIntArray.put(R.id.fragment_container, 5);
        sparseIntArray.put(R.id.progress_loader, 6);
        sparseIntArray.put(R.id.library_loader, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75557a0;
            this.f75557a0 = 0L;
        }
        if ((j10 & 1) != 0) {
            TabLayout tabLayout = (TabLayout) this.f74284Z;
            float dimension = tabLayout.getResources().getDimension(R.dimen.endMargin);
            DateFormat dateFormat = C21972G0.f71679a;
            if (dimension != 0.0f) {
                tabLayout.setPaddingRelative((int) dimension, 0, 0, 0);
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75557a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75557a0 = 1L;
        }
        m11684b0();
    }
}
