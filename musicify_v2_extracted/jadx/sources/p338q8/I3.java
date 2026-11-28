package p338q8;

import I2.e;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I3 extends H3 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f70145h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public I3(f fVar, View[] viewArr) {
        Object[] objArrG = ViewDataBinding.G(fVar, viewArr, 4, null);
        super(fVar, viewArr[0], (CustomTextView) objArrG[3], (CustomTextView) objArrG[1], (CustomTextView) objArrG[2], (CustomTextView) objArrG[0]);
        this.f70145h0 = -1L;
        this.f70071X.setTag(null);
        this.f70072Y.setTag(null);
        this.f70073Z.setTag(null);
        this.f70074a0.setTag(null);
        i0(viewArr);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (216 == i10) {
            r0(((Boolean) obj).booleanValue());
            return true;
        }
        if (96 == i10) {
            setCopyright((String) obj);
            return true;
        }
        if (26 == i10) {
            o0((Integer) obj);
            return true;
        }
        if (119 == i10) {
            p0((String) obj);
            return true;
        }
        if (211 == i10) {
            q0((Boolean) obj);
            return true;
        }
        if (358 != i10) {
            return false;
        }
        s0((String) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[PHI: r2
      0x0032: PHI (r2v1 long) = (r2v0 long), (r2v12 long) binds: [B:7:0x001f, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f70145h0;
            this.f70145h0 = 0L;
        }
        boolean z10 = this.f70075b0;
        String str = this.f70080g0;
        Integer num = this.f70077d0;
        String str2 = this.f70078e0;
        Boolean bool = this.f70076c0;
        String str3 = this.f70079f0;
        long j11 = j10 & 65;
        int i12 = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = j10 & 66;
        if (j12 != 0) {
            boolean z11 = str == null;
            if (j12 != 0) {
                j10 |= z11 ? 4096L : 2048L;
            }
            i11 = z11 ? 8 : 0;
        } else {
            i11 = 0;
        }
        long j13 = j10 & 96;
        if (j13 != r4) {
            boolean z12 = str3 == null;
            if (j13 != r4) {
                j10 |= z12 ? 1024L : 512L;
            }
            i12 = z12 ? 8 : 0;
        }
        if ((j10 & 66) != r4) {
            e.a(this.f70071X, str);
            this.f70071X.setVisibility(i11);
        }
        if ((84 & j10) != r4) {
            T1.k(this.f70071X, bool, num);
            T1.k(this.f70072Y, bool, num);
            T1.k(this.f70073Z, bool, num);
            T1.k(this.f70074a0, bool, num);
            T1.h(this.f70074a0, bool, num);
        }
        if ((j10 & 96) != r4) {
            e.a(this.f70072Y, str3);
            this.f70072Y.setVisibility(i12);
        }
        if ((72 & j10) != r4) {
            e.a(this.f70073Z, str2);
        }
        if ((j10 & 65) != 0) {
            this.f70074a0.setVisibility(i10);
            this.f70074a0.setEnabled(z10);
        }
    }

    @Override // p338q8.H3
    public final void o0(Integer num) {
        this.f70077d0 = num;
        synchronized (this) {
            this.f70145h0 |= 4;
        }
        notifyPropertyChanged(26);
        b0();
    }

    @Override // p338q8.H3
    public final void p0(String str) {
        this.f70078e0 = str;
        synchronized (this) {
            this.f70145h0 |= 8;
        }
        notifyPropertyChanged(BR.duration);
        b0();
    }

    @Override // p338q8.H3
    public final void q0(Boolean bool) {
        this.f70076c0 = bool;
        synchronized (this) {
            this.f70145h0 |= 16;
        }
        notifyPropertyChanged(BR.isDarkArtwork);
        b0();
    }

    @Override // p338q8.H3
    public final void r0(boolean z10) {
        this.f70075b0 = z10;
        synchronized (this) {
            this.f70145h0 |= 1;
        }
        notifyPropertyChanged(BR.isDigitalMaster);
        b0();
    }

    @Override // p338q8.H3
    public final void s0(String str) {
        this.f70079f0 = str;
        synchronized (this) {
            this.f70145h0 |= 32;
        }
        notifyPropertyChanged(BR.releaseDate);
        b0();
    }

    @Override // p338q8.H3
    public final void setCopyright(String str) {
        this.f70080g0 = str;
        synchronized (this) {
            this.f70145h0 |= 2;
        }
        notifyPropertyChanged(96);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70145h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70145h0 = 64L;
        }
        b0();
    }
}
