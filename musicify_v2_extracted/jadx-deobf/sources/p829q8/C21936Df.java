package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Df */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21936Df extends AbstractC21919Cf {

    /* JADX INFO: renamed from: i0 */
    public static final SparseIntArray f71529i0;

    /* JADX INFO: renamed from: h0 */
    public long f71530h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71529i0 = sparseIntArray;
        sparseIntArray.put(R.id.legibility_gradient, 5);
        sparseIntArray.put(R.id.space, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (190 == i10) {
            this.f71450d0 = (String) obj;
            synchronized (this) {
                this.f71530h0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f71452f0 = (String) obj;
            synchronized (this) {
                this.f71530h0 |= 2;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (100 == i10) {
            this.f71453g0 = (String) obj;
            synchronized (this) {
                this.f71530h0 |= 4;
            }
            notifyPropertyChanged(100);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71451e0 = (String) obj;
        synchronized (this) {
            this.f71530h0 |= 8;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        boolean z10;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f71530h0;
            this.f71530h0 = 0L;
        }
        String str = this.f71450d0;
        String str2 = this.f71452f0;
        String str3 = this.f71453g0;
        String str4 = this.f71451e0;
        long j11 = j10 & 18;
        boolean z11 = false;
        if (j11 != 0) {
            z10 = str2 == null;
            if (j11 != 0) {
                j10 |= z10 ? 320L : 160L;
            }
            i10 = z10 ? 8 : 0;
        } else {
            i10 = 0;
            z10 = false;
        }
        long j12 = j10 & 20;
        if (j12 != 0) {
            boolean z12 = str3 == null;
            if (j12 != 0) {
                j10 |= z12 ? 1024L : 512L;
            }
            z11 = z12;
        }
        long j13 = j10 & 24;
        long j14 = 18 & j10;
        Spanned spannedFromHtml2 = null;
        if (j14 != 0) {
            if (z10) {
                str2 = "";
            }
            spannedFromHtml = Html.fromHtml(str2);
        } else {
            spannedFromHtml = null;
        }
        long j15 = j10 & 20;
        if (j15 != 0) {
            if (z11) {
                str3 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str3);
        }
        if (j15 != 0) {
            C2177e.m3548a(this.f71444X, spannedFromHtml2);
        }
        if (j14 != 0) {
            C2177e.m3548a(this.f71446Z, spannedFromHtml);
            this.f71446Z.setVisibility(i10);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f71448b0, str4);
        }
        if ((j10 & 17) != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f71449c0, str, null, null, false, EnumC19326a.SPECIFIC_RECTANGLE, null, null, 0, true);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71530h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71530h0 = 16L;
        }
        m11684b0();
    }
}
