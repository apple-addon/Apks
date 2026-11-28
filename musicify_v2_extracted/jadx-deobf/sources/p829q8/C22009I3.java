package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.I3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22009I3 extends AbstractC21992H3 {

    /* JADX INFO: renamed from: h0 */
    public long f71853h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22009I3(InterfaceC8877f interfaceC8877f, View[] viewArr) {
        Object[] objArrM11672G = ViewDataBinding.m11672G(interfaceC8877f, viewArr, 4, null);
        super(interfaceC8877f, viewArr[0], (CustomTextView) objArrM11672G[3], (CustomTextView) objArrM11672G[1], (CustomTextView) objArrM11672G[2], (CustomTextView) objArrM11672G[0]);
        this.f71853h0 = -1L;
        this.f71779X.setTag(null);
        this.f71780Y.setTag(null);
        this.f71781Z.setTag(null);
        this.f71782a0.setTag(null);
        m11687i0(viewArr);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (216 == i10) {
            mo28642r0(((Boolean) obj).booleanValue());
            return true;
        }
        if (96 == i10) {
            setCopyright((String) obj);
            return true;
        }
        if (26 == i10) {
            mo28639o0((Integer) obj);
            return true;
        }
        if (119 == i10) {
            mo28640p0((String) obj);
            return true;
        }
        if (211 == i10) {
            mo28641q0((Boolean) obj);
            return true;
        }
        if (358 != i10) {
            return false;
        }
        mo28643s0((String) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032 A[PHI: r2
      0x0032: PHI (r2v1 long) = (r2v0 long), (r2v12 long) binds: [B:7:0x001f, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f71853h0;
            this.f71853h0 = 0L;
        }
        boolean z10 = this.f71783b0;
        String str = this.f71788g0;
        Integer num = this.f71785d0;
        String str2 = this.f71786e0;
        Boolean bool = this.f71784c0;
        String str3 = this.f71787f0;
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
            C2177e.m3548a(this.f71779X, str);
            this.f71779X.setVisibility(i11);
        }
        if ((84 & j10) != r4) {
            C22193T1.m28773k(this.f71779X, bool, num);
            C22193T1.m28773k(this.f71780Y, bool, num);
            C22193T1.m28773k(this.f71781Z, bool, num);
            C22193T1.m28773k(this.f71782a0, bool, num);
            C22193T1.m28770h(this.f71782a0, bool, num);
        }
        if ((j10 & 96) != r4) {
            C2177e.m3548a(this.f71780Y, str3);
            this.f71780Y.setVisibility(i12);
        }
        if ((72 & j10) != r4) {
            C2177e.m3548a(this.f71781Z, str2);
        }
        if ((j10 & 65) != 0) {
            this.f71782a0.setVisibility(i10);
            this.f71782a0.setEnabled(z10);
        }
    }

    @Override // p829q8.AbstractC21992H3
    /* JADX INFO: renamed from: o0 */
    public final void mo28639o0(Integer num) {
        this.f71785d0 = num;
        synchronized (this) {
            this.f71853h0 |= 4;
        }
        notifyPropertyChanged(26);
        m11684b0();
    }

    @Override // p829q8.AbstractC21992H3
    /* JADX INFO: renamed from: p0 */
    public final void mo28640p0(String str) {
        this.f71786e0 = str;
        synchronized (this) {
            this.f71853h0 |= 8;
        }
        notifyPropertyChanged(C13449BR.duration);
        m11684b0();
    }

    @Override // p829q8.AbstractC21992H3
    /* JADX INFO: renamed from: q0 */
    public final void mo28641q0(Boolean bool) {
        this.f71784c0 = bool;
        synchronized (this) {
            this.f71853h0 |= 16;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
    }

    @Override // p829q8.AbstractC21992H3
    /* JADX INFO: renamed from: r0 */
    public final void mo28642r0(boolean z10) {
        this.f71783b0 = z10;
        synchronized (this) {
            this.f71853h0 |= 1;
        }
        notifyPropertyChanged(C13449BR.isDigitalMaster);
        m11684b0();
    }

    @Override // p829q8.AbstractC21992H3
    /* JADX INFO: renamed from: s0 */
    public final void mo28643s0(String str) {
        this.f71787f0 = str;
        synchronized (this) {
            this.f71853h0 |= 32;
        }
        notifyPropertyChanged(C13449BR.releaseDate);
        m11684b0();
    }

    @Override // p829q8.AbstractC21992H3
    public final void setCopyright(String str) {
        this.f71788g0 = str;
        synchronized (this) {
            this.f71853h0 |= 2;
        }
        notifyPropertyChanged(96);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71853h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71853h0 = 64L;
        }
        m11684b0();
    }
}
