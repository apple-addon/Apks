package p829q8;

import android.text.TextUtils;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.d9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22374d9 extends AbstractC22356c9 {

    /* JADX INFO: renamed from: d0 */
    public long f73867d0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (278 == i10) {
            this.f73716a0 = (CharSequence) obj;
            synchronized (this) {
                this.f73867d0 |= 1;
            }
            notifyPropertyChanged(C13449BR.lyrics);
            m11684b0();
            return true;
        }
        if (452 != i10) {
            return false;
        }
        this.f73717b0 = (CharSequence) obj;
        synchronized (this) {
            this.f73867d0 |= 2;
        }
        notifyPropertyChanged(C13449BR.translation);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73867d0;
            this.f73867d0 = 0L;
        }
        CharSequence charSequence = this.f73716a0;
        CharSequence charSequence2 = this.f73717b0;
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
            C2177e.m3548a(this.f73713X, charSequence);
        }
        if ((j10 & 6) != 0) {
            C2177e.m3548a(this.f73714Y, charSequence2);
            this.f73714Y.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73867d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73867d0 = 4L;
        }
        m11684b0();
    }
}
