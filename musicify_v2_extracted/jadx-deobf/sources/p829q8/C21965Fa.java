package p829q8;

import android.text.SpannableString;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Fa */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21965Fa extends AbstractC21948Ea {

    /* JADX INFO: renamed from: d0 */
    public long f71648d0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 == i10) {
            this.f71582b0 = (SpannableString) obj;
            synchronized (this) {
                this.f71648d0 |= 1;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f71583c0 = (String) obj;
            synchronized (this) {
                this.f71648d0 |= 2;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (127 != i10) {
            return false;
        }
        this.f71581a0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f71648d0 |= 4;
        }
        notifyPropertyChanged(127);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71648d0;
            this.f71648d0 = 0L;
        }
        SpannableString spannableString = this.f71582b0;
        String str = this.f71583c0;
        boolean z10 = this.f71581a0;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        if ((j10 & 12) != 0) {
            this.f71578X.setEnabled(z10);
            this.f71579Y.setEnabled(z10);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f71578X, str);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f71579Y, spannableString);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71648d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71648d0 = 8L;
        }
        m11684b0();
    }
}
