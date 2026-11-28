package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5974k6 extends AbstractC5957j6 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72791f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (359 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (108 == i10) {
            setDescription((String) obj);
            return true;
        }
        if (384 != i10) {
            return false;
        }
        p0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c A[PHI: r2
      0x002c: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x001b, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        boolean z10;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f72791f0;
            this.f72791f0 = 0L;
        }
        String str = this.f72714e0;
        boolean z11 = this.f72711b0;
        String str2 = this.f72713d0;
        boolean z12 = this.f72712c0;
        long j11 = j10 & 18;
        int i11 = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z11 ? 1024L : 512L;
            }
            if (z11) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j12 = j10 & 20;
        if (j12 != 0) {
            z10 = str2 == null;
            if (j12 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
        } else {
            z10 = false;
        }
        long j13 = j10 & 24;
        if (j13 != 0) {
            if (j13 != 0) {
                j10 |= z12 ? 64L : 32L;
            }
            i11 = z12 ? 0 : 8;
        }
        long j14 = j10 & 20;
        if (j14 != 0) {
            if (z10) {
                str2 = "";
            }
            spannedFromHtml = Html.fromHtml(str2);
        } else {
            spannedFromHtml = null;
        }
        if (j14 != 0) {
            e.a(this.f72707X, spannedFromHtml);
        }
        if ((j10 & 24) != 0) {
            this.f72707X.setVisibility(i11);
        }
        if ((j10 & 18) != 0) {
            this.f72708Y.setVisibility(i10);
        }
        if ((j10 & 17) != 0) {
            e.a(this.f72710a0, str);
        }
    }

    @Override // p338q8.AbstractC5957j6
    public final void o0(boolean z10) {
        this.f72711b0 = z10;
        synchronized (this) {
            this.f72791f0 |= 2;
        }
        notifyPropertyChanged(BR.removeThreeDotsIcon);
        b0();
    }

    @Override // p338q8.AbstractC5957j6
    public final void p0(boolean z10) {
        this.f72712c0 = z10;
        synchronized (this) {
            this.f72791f0 |= 8;
        }
        notifyPropertyChanged(BR.showDescription);
        b0();
    }

    @Override // p338q8.AbstractC5957j6
    public final void setDescription(String str) {
        this.f72713d0 = str;
        synchronized (this) {
            this.f72791f0 |= 4;
        }
        notifyPropertyChanged(108);
        b0();
    }

    @Override // p338q8.AbstractC5957j6
    public final void setTitle(String str) {
        this.f72714e0 = str;
        synchronized (this) {
            this.f72791f0 |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72791f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72791f0 = 16L;
        }
        b0();
    }
}
