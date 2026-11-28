package p338q8;

import android.util.SparseIntArray;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class bg extends AbstractC5816b0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final SparseIntArray f71948a0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f71949Z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71948a0 = sparseIntArray;
        sparseIntArray.put(R.id.btn_close, 3);
        sparseIntArray.put(R.id.recently_searched_widget_subtitle, 4);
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
            j10 = this.f71949Z;
            this.f71949Z = 0L;
        }
        if ((j10 & 1) != 0) {
            CustomTextView customTextView = (CustomTextView) this.f71882X;
            customTextView.setTextColor(ViewDataBinding.p(customTextView, R.color.color_primary));
            W2 w2P = this.f30570k.p();
            FrameLayout frameLayout = (FrameLayout) this.f71883Y;
            w2P.u(frameLayout, frameLayout.getResources().getDimension(R.dimen.endMargin), ((FrameLayout) this.f71883Y).getResources().getDimension(R.dimen.endMargin), null, 0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71949Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71949Z = 1L;
        }
        b0();
    }
}
