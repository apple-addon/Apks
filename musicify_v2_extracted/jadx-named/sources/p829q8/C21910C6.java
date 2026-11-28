package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.C6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21910C6 extends AbstractC21893B6 {

    /* JADX INFO: renamed from: a0 */
    public static final SparseIntArray f71414a0;

    /* JADX INFO: renamed from: Z */
    public long f71415Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71414a0 = sparseIntArray;
        sparseIntArray.put(R.id.autoplay_icon, 2);
        sparseIntArray.put(R.id.autoplay_header_subtitle, 3);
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
            j10 = this.f71415Z;
            this.f71415Z = 0L;
        }
        if ((j10 & 1) == 0 || ViewDataBinding.f31006L < 4) {
            return;
        }
        CustomTextView customTextView = this.f71319X;
        customTextView.setContentDescription(customTextView.getResources().getString(R.string.ax_section_title_heading, this.f71319X.getResources().getString(R.string.autoplay)));
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71415Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71415Z = 1L;
        }
        m11684b0();
    }
}
