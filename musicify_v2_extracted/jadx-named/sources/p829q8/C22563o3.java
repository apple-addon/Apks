package p829q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.o3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22563o3 extends AbstractC22546n3 {

    /* JADX INFO: renamed from: c0 */
    public long f74813c0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (125 == i10) {
            mo28990o0((String) obj);
            return true;
        }
        if (160 != i10) {
            return false;
        }
        mo28991p0((Boolean) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74813c0;
            this.f74813c0 = 0L;
        }
        String str = this.f74741a0;
        Boolean bool = this.f74742b0;
        long j11 = j10 & 6;
        int i10 = 0;
        if (j11 != 0) {
            boolean zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j11 != 0) {
                j10 |= zM11675f0 ? 16L : 8L;
            }
            if (!zM11675f0) {
                i10 = 8;
            }
        }
        if ((5 & j10) != 0) {
            C2177e.m3548a(this.f74739Y, str);
        }
        if ((j10 & 6) != 0) {
            this.f74740Z.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22546n3
    /* JADX INFO: renamed from: o0 */
    public final void mo28990o0(String str) {
        this.f74741a0 = str;
        synchronized (this) {
            this.f74813c0 |= 1;
        }
        notifyPropertyChanged(125);
        m11684b0();
    }

    @Override // p829q8.AbstractC22546n3
    /* JADX INFO: renamed from: p0 */
    public final void mo28991p0(Boolean bool) {
        this.f74742b0 = bool;
        synchronized (this) {
            this.f74813c0 |= 2;
        }
        notifyPropertyChanged(C13449BR.hasVariation);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74813c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74813c0 = 4L;
        }
        m11684b0();
    }
}
