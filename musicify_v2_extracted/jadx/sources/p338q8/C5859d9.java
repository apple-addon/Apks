package p338q8;

import I2.e;
import android.text.TextUtils;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.d9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5859d9 extends AbstractC5842c9 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72159d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (278 == i10) {
            this.f72008a0 = (CharSequence) obj;
            synchronized (this) {
                this.f72159d0 |= 1;
            }
            notifyPropertyChanged(BR.lyrics);
            b0();
            return true;
        }
        if (452 != i10) {
            return false;
        }
        this.f72009b0 = (CharSequence) obj;
        synchronized (this) {
            this.f72159d0 |= 2;
        }
        notifyPropertyChanged(BR.translation);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72159d0;
            this.f72159d0 = 0L;
        }
        CharSequence charSequence = this.f72008a0;
        CharSequence charSequence2 = this.f72009b0;
        long j11 = j10 & 6;
        int i10 = 0;
        if (j11 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(charSequence2);
            if (j11 != 0) {
                j10 |= zIsEmpty ? 16L : 8L;
            }
            if (zIsEmpty) {
                i10 = 8;
            }
        }
        if ((5 & j10) != 0) {
            e.a(this.f72005X, charSequence);
        }
        if ((j10 & 6) != 0) {
            e.a(this.f72006Y, charSequence2);
            this.f72006Y.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72159d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72159d0 = 4L;
        }
        b0();
    }
}
