package p338q8;

import I2.e;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.views.AutosizeTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O8 extends AbstractC6069q {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70753e0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (190 == i10) {
            this.f73228Z = (String) obj;
            synchronized (this) {
                this.f70753e0 |= 1;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f73232d0 = (String) obj;
            synchronized (this) {
                this.f70753e0 |= 2;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (424 != i10) {
            return false;
        }
        this.f73227Y = (String) obj;
        synchronized (this) {
            this.f70753e0 |= 4;
        }
        notifyPropertyChanged(BR.subtitle);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.f70753e0;
            this.f70753e0 = 0L;
        }
        String str2 = (String) this.f73228Z;
        String str3 = (String) this.f73232d0;
        String str4 = (String) this.f73227Y;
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
            ((Monogram) this.f73229a0).setUserName(str3);
            e.a((AutosizeTextView) this.f73231c0, str3);
        }
        if ((j10 & 9) != 0) {
            ((CustomImageView) this.f73230b0).setVisibility(i10);
            str = str4;
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f73230b0, str2, null, null, null, null, null, null, 0.0f, null);
        } else {
            str = str4;
        }
        if (j12 != 0) {
            e.a((AutosizeTextView) this.f73226X, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70753e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70753e0 = 8L;
        }
        b0();
    }
}
