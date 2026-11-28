package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6 extends B6 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f69706a0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f69707Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f69706a0 = sparseIntArray;
        sparseIntArray.put(R.id.autoplay_icon, 2);
        sparseIntArray.put(R.id.autoplay_header_subtitle, 3);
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
            j10 = this.f69707Z;
            this.f69707Z = 0L;
        }
        if ((j10 & 1) == 0 || ViewDataBinding.f30553L < 4) {
            return;
        }
        CustomTextView customTextView = this.f69611X;
        customTextView.setContentDescription(customTextView.getResources().getString(R.string.ax_section_title_heading, this.f69611X.getResources().getString(R.string.autoplay)));
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69707Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69707Z = 1L;
        }
        b0();
    }
}
