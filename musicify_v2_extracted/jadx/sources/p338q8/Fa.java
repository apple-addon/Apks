package p338q8;

import I2.e;
import android.text.SpannableString;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Fa extends Ea {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f69940d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 == i10) {
            this.f69874b0 = (SpannableString) obj;
            synchronized (this) {
                this.f69940d0 |= 1;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f69875c0 = (String) obj;
            synchronized (this) {
                this.f69940d0 |= 2;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (127 != i10) {
            return false;
        }
        this.f69873a0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f69940d0 |= 4;
        }
        notifyPropertyChanged(127);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69940d0;
            this.f69940d0 = 0L;
        }
        SpannableString spannableString = this.f69874b0;
        String str = this.f69875c0;
        boolean z10 = this.f69873a0;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        if ((j10 & 12) != 0) {
            this.f69870X.setEnabled(z10);
            this.f69871Y.setEnabled(z10);
        }
        if (j12 != 0) {
            e.a(this.f69870X, str);
        }
        if (j11 != 0) {
            e.a(this.f69871Y, spannableString);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69940d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69940d0 = 8L;
        }
        b0();
    }
}
