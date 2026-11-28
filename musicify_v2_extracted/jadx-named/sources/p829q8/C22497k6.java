package p829q8;

import android.text.Html;
import android.text.Spanned;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.k6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22497k6 extends AbstractC22479j6 {

    /* JADX INFO: renamed from: f0 */
    public long f74499f0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (359 == i10) {
            mo28948o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (108 == i10) {
            setDescription((String) obj);
            return true;
        }
        if (384 != i10) {
            return false;
        }
        mo28949p0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c A[PHI: r2
      0x002c: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x001b, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        boolean z10;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f74499f0;
            this.f74499f0 = 0L;
        }
        String str = this.f74422e0;
        boolean z11 = this.f74419b0;
        String str2 = this.f74421d0;
        boolean z12 = this.f74420c0;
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
            C2177e.m3548a(this.f74415X, spannedFromHtml);
        }
        if ((j10 & 24) != 0) {
            this.f74415X.setVisibility(i11);
        }
        if ((j10 & 18) != 0) {
            this.f74416Y.setVisibility(i10);
        }
        if ((j10 & 17) != 0) {
            C2177e.m3548a(this.f74418a0, str);
        }
    }

    @Override // p829q8.AbstractC22479j6
    /* JADX INFO: renamed from: o0 */
    public final void mo28948o0(boolean z10) {
        this.f74419b0 = z10;
        synchronized (this) {
            this.f74499f0 |= 2;
        }
        notifyPropertyChanged(C13449BR.removeThreeDotsIcon);
        m11684b0();
    }

    @Override // p829q8.AbstractC22479j6
    /* JADX INFO: renamed from: p0 */
    public final void mo28949p0(boolean z10) {
        this.f74420c0 = z10;
        synchronized (this) {
            this.f74499f0 |= 8;
        }
        notifyPropertyChanged(C13449BR.showDescription);
        m11684b0();
    }

    @Override // p829q8.AbstractC22479j6
    public final void setDescription(String str) {
        this.f74421d0 = str;
        synchronized (this) {
            this.f74499f0 |= 4;
        }
        notifyPropertyChanged(108);
        m11684b0();
    }

    @Override // p829q8.AbstractC22479j6
    public final void setTitle(String str) {
        this.f74422e0 = str;
        synchronized (this) {
            this.f74499f0 |= 1;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74499f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74499f0 = 16L;
        }
        m11684b0();
    }
}
