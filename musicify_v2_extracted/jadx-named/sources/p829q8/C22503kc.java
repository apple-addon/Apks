package p829q8;

import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.kc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22503kc extends AbstractC22485jc {

    /* JADX INFO: renamed from: g0 */
    public long f74516g0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (436 == i10) {
            mo28951p0((String) obj);
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (439 == i10) {
            mo28954s0(((Integer) obj).intValue());
            return true;
        }
        if (438 == i10) {
            mo28953r0((String) obj);
            return true;
        }
        if (437 == i10) {
            mo28952q0((String) obj);
            return true;
        }
        if (435 != i10) {
            return false;
        }
        mo28950o0((String) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0060 A[PHI: r2
      0x0060: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:20:0x004a, B:27:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f74516g0;
            this.f74516g0 = 0L;
        }
        String str = this.f74442d0;
        int i11 = this.f74443e0;
        int i12 = this.f74444f0;
        String str2 = this.f74439a0;
        String str3 = this.f74441c0;
        String str4 = this.f74440b0;
        long j11 = j10 & 70;
        float dimension = 0.0f;
        if (j11 != 0) {
            boolean z10 = i11 == i12;
            if (j11 != 0) {
                j10 |= z10 ? 256L : 128L;
            }
            if (!z10) {
                dimension = this.f74436X.getResources().getDimension(R.dimen.dynamic_grid_item_spacing_gutter);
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
            this.f74436X.setVisibility(i10);
            C2177e.m3548a(this.f74438Z, str3);
        }
        if ((j10 & 70) != 0) {
            C22014I8.m28655y(this.f74436X, dimension);
        }
        if ((65 & j10) != 0 && ViewDataBinding.f31006L >= 4) {
            this.f74437Y.setContentDescription(str);
        }
        if (j13 != 0) {
            this.f74437Y.setBackgroundColor(str4);
        }
        if ((j10 & 72) != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f74437Y, str2, null, null, false, EnumC19326a.SPECIFIC_RECTANGLE, null, 0, 0, false);
        }
    }

    @Override // p829q8.AbstractC22485jc
    /* JADX INFO: renamed from: o0 */
    public final void mo28950o0(String str) {
        this.f74440b0 = str;
        synchronized (this) {
            this.f74516g0 |= 32;
        }
        notifyPropertyChanged(C13449BR.tileBG);
        m11684b0();
    }

    @Override // p829q8.AbstractC22485jc
    /* JADX INFO: renamed from: p0 */
    public final void mo28951p0(String str) {
        this.f74442d0 = str;
        synchronized (this) {
            this.f74516g0 |= 1;
        }
        notifyPropertyChanged(C13449BR.tileDescription);
        m11684b0();
    }

    @Override // p829q8.AbstractC22485jc
    /* JADX INFO: renamed from: q0 */
    public final void mo28952q0(String str) {
        this.f74441c0 = str;
        synchronized (this) {
            this.f74516g0 |= 16;
        }
        notifyPropertyChanged(C13449BR.tileTitle);
        m11684b0();
    }

    @Override // p829q8.AbstractC22485jc
    /* JADX INFO: renamed from: r0 */
    public final void mo28953r0(String str) {
        this.f74439a0 = str;
        synchronized (this) {
            this.f74516g0 |= 8;
        }
        notifyPropertyChanged(C13449BR.tileUrl);
        m11684b0();
    }

    @Override // p829q8.AbstractC22485jc
    /* JADX INFO: renamed from: s0 */
    public final void mo28954s0(int i10) {
        this.f74444f0 = i10;
        synchronized (this) {
            this.f74516g0 |= 4;
        }
        notifyPropertyChanged(C13449BR.tilesPerRow);
        m11684b0();
    }

    @Override // p829q8.AbstractC22485jc
    public final void setPosition(int i10) {
        this.f74443e0 = i10;
        synchronized (this) {
            this.f74516g0 |= 2;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74516g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74516g0 = 64L;
        }
        m11684b0();
    }
}
