package p338q8;

import I2.e;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6089r3 extends AbstractC6035o {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73353b0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (253 == i10) {
            p0((Boolean) obj);
            return true;
        }
        if (126 != i10) {
            return false;
        }
        o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73353b0;
            this.f73353b0 = 0L;
        }
        Boolean bool = (Boolean) this.f73095a0;
        String str = (String) this.f73094Z;
        long j11 = j10 & 5;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = ViewDataBinding.f0(bool);
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((6 & j10) != 0) {
            e.a((CustomTextView) this.f73092X, str);
        }
        if ((j10 & 5) != 0) {
            ((ImageView) this.f73093Y).setVisibility(i10);
        }
    }

    public final void o0(String str) {
        this.f73094Z = str;
        synchronized (this) {
            this.f73353b0 |= 2;
        }
        notifyPropertyChanged(126);
        b0();
    }

    public final void p0(Boolean bool) {
        this.f73095a0 = bool;
        synchronized (this) {
            this.f73353b0 |= 1;
        }
        notifyPropertyChanged(BR.isSelected);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73353b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73353b0 = 4L;
        }
        b0();
    }
}
