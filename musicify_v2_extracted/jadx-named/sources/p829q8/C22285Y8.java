package p829q8;

import android.graphics.drawable.ColorDrawable;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Y8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22285Y8 extends AbstractC22268X8 {

    /* JADX INFO: renamed from: c0 */
    public long f73343c0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (190 == i10) {
            this.f73252b0 = (String) obj;
            synchronized (this) {
                this.f73343c0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f73251a0 = (String) obj;
            synchronized (this) {
                this.f73343c0 |= 2;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (417 != i10) {
            return false;
        }
        this.f73250Z = (String) obj;
        synchronized (this) {
            this.f73343c0 |= 4;
        }
        notifyPropertyChanged(C13449BR.stationTitle);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM11677p;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.f73343c0;
            this.f73343c0 = 0L;
        }
        String str2 = this.f73252b0;
        String str3 = this.f73251a0;
        String str4 = this.f73250Z;
        long j11 = j10 & 10;
        if (j11 != 0) {
            iM11677p = C15493F.m19335o(str3);
            z10 = iM11677p != -1;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
        } else {
            iM11677p = 0;
            z10 = false;
        }
        long j12 = 12 & j10;
        long j13 = 10 & j10;
        if (j13 == 0) {
            iM11677p = 0;
        } else if (!z10) {
            iM11677p = ViewDataBinding.m11677p(this.f73248X, R.color.artwork_background_color);
        }
        if (j13 != 0) {
            this.f73248X.setBackground(new ColorDrawable(iM11677p));
        }
        if ((8 & j10) != 0) {
            this.f73248X.setDefaultBackgroundVisible(false);
        }
        if ((j10 & 9) != 0) {
            str = str4;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73248X, str2, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            str = str4;
        }
        if (j12 == 0 || ViewDataBinding.f31006L < 4) {
            return;
        }
        this.f73249Y.setContentDescription(str);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73343c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73343c0 = 8L;
        }
        m11684b0();
    }
}
