package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.rf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22626rf extends AbstractC22609qf {

    /* JADX INFO: renamed from: n0 */
    public static final SparseIntArray f75116n0;

    /* JADX INFO: renamed from: m0 */
    public long f75117m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75116n0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 7);
        sparseIntArray.put(R.id.bottom_guideline, 8);
        sparseIntArray.put(R.id.height_calculation, 9);
        sparseIntArray.put(R.id.image_text_horizontal_space, 10);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f75035i0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75117m0 |= 1;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (138 == i10) {
            this.f75036j0 = (String) obj;
            synchronized (this) {
                this.f75117m0 |= 2;
            }
            notifyPropertyChanged(138);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f75037k0 = (String) obj;
            synchronized (this) {
                this.f75117m0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f75034h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75117m0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (370 == i10) {
            this.f75030d0 = (String) obj;
            synchronized (this) {
                this.f75117m0 |= 16;
            }
            notifyPropertyChanged(C13449BR.secondarySubTitle);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f75032f0 = (String) obj;
            synchronized (this) {
                this.f75117m0 |= 32;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f75038l0 = (String) obj;
            synchronized (this) {
                this.f75117m0 |= 64;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f75031e0 = (String) obj;
            synchronized (this) {
                this.f75117m0 |= 128;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (391 != i10) {
            return false;
        }
        this.f75033g0 = (String) obj;
        synchronized (this) {
            this.f75117m0 |= 256;
        }
        notifyPropertyChanged(391);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044 A[PHI: r2
      0x0044: PHI (r2v1 long) = (r2v0 long), (r2v18 long) binds: [B:7:0x0028, B:16:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        int i13;
        Spanned spannedFromHtml;
        boolean z11;
        synchronized (this) {
            j10 = this.f75117m0;
            this.f75117m0 = 0L;
        }
        int i14 = this.f75035i0;
        String str = this.f75036j0;
        String str2 = this.f75037k0;
        boolean z12 = this.f75034h0;
        String str3 = this.f75030d0;
        String str4 = this.f75032f0;
        String str5 = this.f75038l0;
        String str6 = this.f75031e0;
        String str7 = this.f75033g0;
        long j11 = j10 & 513;
        boolean z13 = false;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z14 = i14 == 0;
            if (j11 != 0) {
                j10 |= z14 ? 524288L : 262144L;
            }
            if (z14) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j12 = j10 & 528;
        if (j12 != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            if (j12 != 0) {
                j10 |= zIsEmpty ? 8192L : 4096L;
            }
            i11 = zIsEmpty ? 8 : 0;
        } else {
            i11 = 0;
        }
        long j13 = j10 & 544;
        if (j13 != r4) {
            z10 = str4 == null;
            boolean zIsEmpty2 = TextUtils.isEmpty(str4);
            if (j13 != r4) {
                j10 |= z10 ? 32768L : 16384L;
            }
            if ((j10 & 544) != 0) {
                j10 |= zIsEmpty2 ? 2048L : 1024L;
            }
            i12 = zIsEmpty2 ? 8 : 0;
        } else {
            i12 = 0;
            z10 = false;
        }
        long j14 = j10 & 768;
        if (j14 != r4) {
            boolean zIsEmpty3 = TextUtils.isEmpty(str7);
            boolean z15 = str7 == null;
            if (j14 != r4) {
                j10 |= zIsEmpty3 ? 2097152L : 1048576L;
            }
            if ((j10 & 768) != r4) {
                j10 |= z15 ? 131072L : 65536L;
            }
            z13 = z15;
            i13 = zIsEmpty3 ? 8 : 0;
        } else {
            i13 = 0;
        }
        long j15 = j10 & 544;
        Spanned spannedFromHtml2 = null;
        if (j15 != r4) {
            if (z10) {
                str4 = "";
            }
            spannedFromHtml = Html.fromHtml(str4);
        } else {
            spannedFromHtml = null;
        }
        long j16 = j10 & 768;
        if (j16 != r4) {
            if (z13) {
                str7 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str7);
        }
        if ((j10 & 528) != r4) {
            C2177e.m3548a(this.f75024X, str3);
            this.f75024X.setVisibility(i11);
        }
        if (j15 != r4) {
            C2177e.m3548a(this.f75025Y, spannedFromHtml);
            this.f75025Y.setVisibility(i12);
        }
        if ((j10 & 513) != r4) {
            this.f75026Z.setVisibility(i10);
        }
        if ((576 & j10) != r4) {
            this.f75027a0.setBackgroundColor(str5);
        }
        if ((516 & j10) != r4) {
            z11 = z12;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f75027a0, str2, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            z11 = z12;
        }
        if (j16 != r4) {
            C2177e.m3548a(this.f75028b0, spannedFromHtml2);
            this.f75028b0.setVisibility(i13);
        }
        if ((640 & j10) != r4) {
            C2177e.m3548a(this.f75029c0, str6);
        }
        if ((514 & j10) != r4 && ViewDataBinding.f31006L >= 4) {
            this.f75029c0.setContentDescription(str);
        }
        if ((j10 & 648) != r4) {
            C22193T1.m28764b(this.f75029c0, z11, str6);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75117m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75117m0 = 512L;
        }
        m11684b0();
    }
}
