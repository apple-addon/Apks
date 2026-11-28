package p338q8;

import android.view.View;
import android.widget.Space;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z8 extends L {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Space f71719Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f71720Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z8(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f71720Z = -1L;
        Space space = (Space) objArrC[0];
        this.f71719Y = space;
        space.setTag(null);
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
            this.f71720Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (161 != i10) {
            return false;
        }
        H h3 = (H) obj;
        m0(0, h3);
        this.f70402X = h3;
        synchronized (this) {
            this.f71720Z |= 1;
        }
        notifyPropertyChanged(BR.height);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iE0;
        synchronized (this) {
            j10 = this.f71720Z;
            this.f71720Z = 0L;
        }
        H h3 = (H) this.f70402X;
        long j11 = j10 & 3;
        if (j11 != 0) {
            iE0 = ViewDataBinding.e0(h3 != null ? (Integer) h3.getValue() : null);
        } else {
            iE0 = 0;
        }
        if (j11 != 0) {
            G0.v(this.f71719Y, iE0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71720Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71720Z = 2L;
        }
        b0();
    }
}
