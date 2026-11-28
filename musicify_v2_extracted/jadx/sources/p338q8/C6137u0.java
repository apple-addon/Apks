package p338q8;

import I2.e;
import android.text.SpannableStringBuilder;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6137u0 extends AbstractC6120t0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73592b0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 == i10) {
            q0((SpannableStringBuilder) obj);
            return true;
        }
        if (211 == i10) {
            p0((Boolean) obj);
            return true;
        }
        if (26 != i10) {
            return false;
        }
        o0((Integer) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73592b0;
            this.f73592b0 = 0L;
        }
        SpannableStringBuilder spannableStringBuilder = this.f73498Y;
        Boolean bool = this.f73499Z;
        Integer num = this.f73500a0;
        long j11 = 9 & j10;
        long j12 = j10 & 14;
        if (j11 != 0) {
            e.a(this.f73497X, spannableStringBuilder);
        }
        if (j12 != 0) {
            T1.k(this.f73497X, bool, num);
            T1.h(this.f73497X, bool, num);
        }
    }

    @Override // p338q8.AbstractC6120t0
    public final void o0(Integer num) {
        this.f73500a0 = num;
        synchronized (this) {
            this.f73592b0 |= 4;
        }
        notifyPropertyChanged(26);
        b0();
    }

    @Override // p338q8.AbstractC6120t0
    public final void p0(Boolean bool) {
        this.f73499Z = bool;
        synchronized (this) {
            this.f73592b0 |= 2;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
    }

    @Override // p338q8.AbstractC6120t0
    public final void q0(SpannableStringBuilder spannableStringBuilder) {
        this.f73498Y = spannableStringBuilder;
        synchronized (this) {
            this.f73592b0 |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73592b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73592b0 = 8L;
        }
        b0();
    }
}
