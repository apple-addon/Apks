package p338q8;

import I2.f;
import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.Y0;

/* JADX INFO: renamed from: q8.ob, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6047ob extends AbstractC6030nb {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final SparseIntArray f73148b0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73149a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73148b0 = sparseIntArray;
        sparseIntArray.put(R.id.radio_icon, 1);
        sparseIntArray.put(R.id.live_radio_gradient_left, 2);
        sparseIntArray.put(R.id.live_radio_gradient_right, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73149a0 |= 1;
            }
            return true;
        }
        if (i11 != 275) {
            return false;
        }
        synchronized (this) {
            this.f73149a0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (330 == i10) {
            p0((Y0) obj);
            return true;
        }
        if (182 != i10) {
            return false;
        }
        o0((Float) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73149a0;
            this.f73149a0 = 0L;
        }
        Y0 y10 = this.f73067Y;
        Float f10 = this.f73068Z;
        long j11 = j10 & 13;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = y10 != null ? y10.f46304a : false;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        long j12 = 10 & j10;
        float fC0 = j12 != 0 ? ViewDataBinding.c0(f10) : 0.0f;
        if (j12 != 0) {
            ConstraintLayout constraintLayout = this.f73066X;
            constraintLayout.setPadding(f.a(fC0), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
            ConstraintLayout constraintLayout2 = this.f73066X;
            constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), f.a(fC0), constraintLayout2.getPaddingBottom());
        }
        if ((j10 & 13) != 0) {
            this.f73066X.setVisibility(i10);
        }
    }

    @Override // p338q8.AbstractC6030nb
    public final void o0(Float f10) {
        this.f73068Z = f10;
        synchronized (this) {
            this.f73149a0 |= 2;
        }
        notifyPropertyChanged(BR.horizontalPadding);
        b0();
    }

    @Override // p338q8.AbstractC6030nb
    public final void p0(Y0 y10) {
        n0(0, y10);
        this.f73067Y = y10;
        synchronized (this) {
            this.f73149a0 |= 1;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73149a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73149a0 = 8L;
        }
        b0();
    }
}
