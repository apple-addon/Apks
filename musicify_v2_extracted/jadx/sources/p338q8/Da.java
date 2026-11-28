package p338q8;

import I2.e;
import android.text.TextUtils;
import androidx.lifecycle.H;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Da extends Ca {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f69776Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f69776Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (213 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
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
            j10 = this.f69776Z;
            this.f69776Z = 0L;
        }
        H<String> h3 = this.f69720Y;
        long j11 = j10 & 5;
        int i10 = 0;
        String value = null;
        if (j11 != 0) {
            value = h3 != null ? h3.getValue() : null;
            boolean zIsEmpty = TextUtils.isEmpty(value);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 16L : 8L;
            }
            if (zIsEmpty) {
                i10 = 8;
            }
        }
        if ((j10 & 5) != 0) {
            e.a(this.f69719X, value);
            this.f69719X.setVisibility(i10);
        }
    }

    @Override // p338q8.Ca
    public final void o0(H<String> h3) {
        m0(0, h3);
        this.f69720Y = h3;
        synchronized (this) {
            this.f69776Z |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69776Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69776Z = 4L;
        }
        b0();
    }
}
