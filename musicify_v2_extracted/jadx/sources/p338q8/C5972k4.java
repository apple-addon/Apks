package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5972k4 extends AbstractC5955j4 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f72774e0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final ConstraintLayout f72775c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72776d0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72774e0 = sparseIntArray;
        sparseIntArray.put(R.id.close_button, 1);
        sparseIntArray.put(R.id.amplify_code_loading_title_container, 2);
        sparseIntArray.put(R.id.amplify_error_title, 3);
        sparseIntArray.put(R.id.amplify_error_description, 4);
        sparseIntArray.put(R.id.continue_button, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5972k4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, f72774e0);
        super(view, (ImageView) objArrC[1], fVar, (CustomTextButton) objArrC[5], (CustomTextView) objArrC[4], (CustomTextView) objArrC[3]);
        this.f72776d0 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f72775c0 = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (133 != i10) {
            return false;
        }
        o0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72776d0;
            this.f72776d0 = 0L;
        }
        boolean z10 = this.f72704b0;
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
            this.f72775c0.setVisibility(i10);
        }
    }

    @Override // p338q8.AbstractC5955j4
    public final void o0(boolean z10) {
        this.f72704b0 = z10;
        synchronized (this) {
            this.f72776d0 |= 1;
        }
        notifyPropertyChanged(BR.errorMode);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72776d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72776d0 = 2L;
        }
        b0();
    }
}
