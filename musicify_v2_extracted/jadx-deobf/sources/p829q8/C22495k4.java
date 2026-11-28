package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.k4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22495k4 extends AbstractC22477j4 {

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f74482e0;

    /* JADX INFO: renamed from: c0 */
    public final ConstraintLayout f74483c0;

    /* JADX INFO: renamed from: d0 */
    public long f74484d0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74482e0 = sparseIntArray;
        sparseIntArray.put(R.id.close_button, 1);
        sparseIntArray.put(R.id.amplify_code_loading_title_container, 2);
        sparseIntArray.put(R.id.amplify_error_title, 3);
        sparseIntArray.put(R.id.amplify_error_description, 4);
        sparseIntArray.put(R.id.continue_button, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22495k4(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, f74482e0);
        super(view, (ImageView) objArrM11671C[1], interfaceC8877f, (CustomTextButton) objArrM11671C[5], (CustomTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[3]);
        this.f74484d0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f74483c0 = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (133 != i10) {
            return false;
        }
        mo28947o0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74484d0;
            this.f74484d0 = 0L;
        }
        boolean z10 = this.f74412b0;
        long j11 = j10 & 3;
        int i10 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((j10 & 3) != 0) {
            this.f74483c0.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22477j4
    /* JADX INFO: renamed from: o0 */
    public final void mo28947o0(boolean z10) {
        this.f74412b0 = z10;
        synchronized (this) {
            this.f74484d0 |= 1;
        }
        notifyPropertyChanged(C13449BR.errorMode);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74484d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74484d0 = 2L;
        }
        m11684b0();
    }
}
