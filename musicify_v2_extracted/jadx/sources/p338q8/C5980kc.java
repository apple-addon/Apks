package p338q8;

import I2.e;
import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import p199j7.a;

/* JADX INFO: renamed from: q8.kc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5980kc extends AbstractC5963jc {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72808g0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (436 == i10) {
            p0((String) obj);
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (439 == i10) {
            s0(((Integer) obj).intValue());
            return true;
        }
        if (438 == i10) {
            r0((String) obj);
            return true;
        }
        if (437 == i10) {
            q0((String) obj);
            return true;
        }
        if (435 != i10) {
            return false;
        }
        o0((String) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0060 A[PHI: r2
      0x0060: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:20:0x004a, B:27:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f72808g0;
            this.f72808g0 = 0L;
        }
        String str = this.f72734d0;
        int i11 = this.f72735e0;
        int i12 = this.f72736f0;
        String str2 = this.f72731a0;
        String str3 = this.f72733c0;
        String str4 = this.f72732b0;
        long j11 = j10 & 70;
        float dimension = 0.0f;
        if (j11 != 0) {
            boolean z10 = i11 == i12;
            if (j11 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (!z10) {
                dimension = this.f72728X.getResources().getDimension(R.dimen.dynamic_grid_item_spacing_gutter);
            }
        }
        long j12 = j10 & 80;
        if (j12 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            if (j12 != 0) {
                j10 |= zIsEmpty ? 1024L : 512L;
            }
            if (zIsEmpty) {
                i10 = 4;
            } else {
                i10 = 0;
            }
        } else {
            i10 = 0;
        }
        long j13 = j10 & 96;
        if ((80 & j10) != 0) {
            this.f72728X.setVisibility(i10);
            e.a(this.f72730Z, str3);
        }
        if ((j10 & 70) != 0) {
            I8.y(this.f72728X, dimension);
        }
        if ((65 & j10) != 0 && ViewDataBinding.f30553L >= 4) {
            this.f72729Y.setContentDescription(str);
        }
        if (j13 != 0) {
            this.f72729Y.setBackgroundColor(str4);
        }
        if ((j10 & 72) != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f72729Y, str2, null, null, false, a.SPECIFIC_RECTANGLE, null, 0, 0, false);
        }
    }

    @Override // p338q8.AbstractC5963jc
    public final void o0(String str) {
        this.f72732b0 = str;
        synchronized (this) {
            this.f72808g0 |= 32;
        }
        notifyPropertyChanged(BR.tileBG);
        b0();
    }

    @Override // p338q8.AbstractC5963jc
    public final void p0(String str) {
        this.f72734d0 = str;
        synchronized (this) {
            this.f72808g0 |= 1;
        }
        notifyPropertyChanged(BR.tileDescription);
        b0();
    }

    @Override // p338q8.AbstractC5963jc
    public final void q0(String str) {
        this.f72733c0 = str;
        synchronized (this) {
            this.f72808g0 |= 16;
        }
        notifyPropertyChanged(BR.tileTitle);
        b0();
    }

    @Override // p338q8.AbstractC5963jc
    public final void r0(String str) {
        this.f72731a0 = str;
        synchronized (this) {
            this.f72808g0 |= 8;
        }
        notifyPropertyChanged(BR.tileUrl);
        b0();
    }

    @Override // p338q8.AbstractC5963jc
    public final void s0(int i10) {
        this.f72736f0 = i10;
        synchronized (this) {
            this.f72808g0 |= 4;
        }
        notifyPropertyChanged(BR.tilesPerRow);
        b0();
    }

    @Override // p338q8.AbstractC5963jc
    public final void setPosition(int i10) {
        this.f72735e0 = i10;
        synchronized (this) {
            this.f72808g0 |= 2;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72808g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72808g0 = 64L;
        }
        b0();
    }
}
