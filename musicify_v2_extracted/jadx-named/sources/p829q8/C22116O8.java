package p829q8;

import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.O8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22116O8 extends AbstractC22593q {

    /* JADX INFO: renamed from: e0 */
    public long f72461e0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (190 == i10) {
            this.f74936Z = (String) obj;
            synchronized (this) {
                this.f72461e0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f74940d0 = (String) obj;
            synchronized (this) {
                this.f72461e0 |= 2;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (424 != i10) {
            return false;
        }
        this.f74935Y = (String) obj;
        synchronized (this) {
            this.f72461e0 |= 4;
        }
        notifyPropertyChanged(C13449BR.subtitle);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.f72461e0;
            this.f72461e0 = 0L;
        }
        String str2 = (String) this.f74936Z;
        String str3 = (String) this.f74940d0;
        String str4 = (String) this.f74935Y;
        long j11 = j10 & 9;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = str2 != null;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        long j12 = 12 & j10;
        if ((10 & j10) != 0) {
            ((Monogram) this.f74937a0).setUserName(str3);
            C2177e.m3548a((AutosizeTextView) this.f74939c0, str3);
        }
        if ((j10 & 9) != 0) {
            ((CustomImageView) this.f74938b0).setVisibility(i10);
            str = str4;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f74938b0, str2, null, null, null, null, null, null, 0.0f, null);
        } else {
            str = str4;
        }
        if (j12 != 0) {
            C2177e.m3548a((AutosizeTextView) this.f74934X, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72461e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72461e0 = 8L;
        }
        m11684b0();
    }
}
