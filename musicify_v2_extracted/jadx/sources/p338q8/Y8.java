package p338q8;

import android.graphics.drawable.ColorDrawable;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.F;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y8 extends X8 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f71635c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 == i10) {
            this.f71544b0 = (String) obj;
            synchronized (this) {
                this.f71635c0 |= 1;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f71543a0 = (String) obj;
            synchronized (this) {
                this.f71635c0 |= 2;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (417 != i10) {
            return false;
        }
        this.f71542Z = (String) obj;
        synchronized (this) {
            this.f71635c0 |= 4;
        }
        notifyPropertyChanged(BR.stationTitle);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iP;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.f71635c0;
            this.f71635c0 = 0L;
        }
        String str2 = this.f71544b0;
        String str3 = this.f71543a0;
        String str4 = this.f71542Z;
        long j11 = j10 & 10;
        if (j11 != 0) {
            iP = F.o(str3);
            z10 = iP != -1;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
        } else {
            iP = 0;
            z10 = false;
        }
        long j12 = 12 & j10;
        long j13 = 10 & j10;
        if (j13 == 0) {
            iP = 0;
        } else if (!z10) {
            iP = ViewDataBinding.p(this.f71540X, R.color.artwork_background_color);
        }
        if (j13 != 0) {
            this.f71540X.setBackground(new ColorDrawable(iP));
        }
        if ((8 & j10) != 0) {
            this.f71540X.setDefaultBackgroundVisible(false);
        }
        if ((j10 & 9) != 0) {
            str = str4;
            G0.m((InterfaceC6171w0) this.f30570k, this.f71540X, str2, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            str = str4;
        }
        if (j12 == 0 || ViewDataBinding.f30553L < 4) {
            return;
        }
        this.f71541Y.setContentDescription(str);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71635c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71635c0 = 8L;
        }
        b0();
    }
}
