package p829q8;

import android.util.SparseIntArray;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.bg */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22345bg extends AbstractC22329b0 {

    /* JADX INFO: renamed from: a0 */
    public static final SparseIntArray f73656a0;

    /* JADX INFO: renamed from: Z */
    public long f73657Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73656a0 = sparseIntArray;
        sparseIntArray.put(R.id.btn_close, 3);
        sparseIntArray.put(R.id.recently_searched_widget_subtitle, 4);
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
            j10 = this.f73657Z;
            this.f73657Z = 0L;
        }
        if ((j10 & 1) != 0) {
            CustomTextView customTextView = (CustomTextView) this.f73590X;
            customTextView.setTextColor(ViewDataBinding.m11677p(customTextView, R.color.color_primary));
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            FrameLayout frameLayout = (FrameLayout) this.f73591Y;
            c22245w2Mo11711p.mo17205u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), ((FrameLayout) this.f73591Y).getResources().getDimension(R.dimen.endMargin), null, 0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73657Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73657Z = 1L;
        }
        m11684b0();
    }
}
