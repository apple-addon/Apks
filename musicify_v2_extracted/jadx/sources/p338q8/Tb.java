package p338q8;

import I2.e;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Tb extends Sb {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final CustomTextView f71192Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f71193a0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Tb(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        super(fVar, view, (FrameLayout) objArrC[0]);
        this.f71193a0 = -1L;
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        this.f71192Z = customTextView;
        customTextView.setTag(null);
        this.f71112X.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71193a0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 != i10) {
            return false;
        }
        o0((H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71193a0;
            this.f71193a0 = 0L;
        }
        H<String> h3 = this.f71113Y;
        long j11 = j10 & 3;
        String value = (j11 == 0 || h3 == null) ? null : h3.getValue();
        if (j11 != 0) {
            e.a(this.f71192Z, value);
        }
    }

    @Override // p338q8.Sb
    public final void o0(H<String> h3) {
        m0(0, h3);
        this.f71113Y = h3;
        synchronized (this) {
            this.f71193a0 |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71193a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71193a0 = 2L;
        }
        b0();
    }
}
