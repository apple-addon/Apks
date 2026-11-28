package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.R7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22165R7 extends AbstractC22149Q7 {

    /* JADX INFO: renamed from: q0 */
    public static final SparseIntArray f72711q0;

    /* JADX INFO: renamed from: p0 */
    public long f72712p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72711q0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 7);
        sparseIntArray.put(R.id.bottom_guideline, 8);
        sparseIntArray.put(R.id.mid_guideline, 9);
        sparseIntArray.put(R.id.height_calculation, 10);
        sparseIntArray.put(R.id.image_text_horizontal_space, 11);
        sparseIntArray.put(R.id.end_horizontal_space, 12);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).getClass();
            return true;
        }
        if (224 == i10) {
            this.f72617o0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72712p0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f72616n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72712p0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (68 == i10) {
            this.f72610h0 = (String) obj;
            synchronized (this) {
                this.f72712p0 |= 8;
            }
            notifyPropertyChanged(68);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f72607e0 = (String) obj;
            synchronized (this) {
                this.f72712p0 |= 16;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f72612j0 = (Integer) obj;
            synchronized (this) {
                this.f72712p0 |= 32;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (146 == i10) {
            this.f72614l0 = (String) obj;
            synchronized (this) {
                this.f72712p0 |= 64;
            }
            notifyPropertyChanged(C13449BR.footnote);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f72606d0 = (String) obj;
            synchronized (this) {
                this.f72712p0 |= 128;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f72613k0 = (String) obj;
            synchronized (this) {
                this.f72712p0 |= 256;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f72608f0 = (Integer) obj;
            synchronized (this) {
                this.f72712p0 |= 512;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f72609g0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f72712p0 |= 1024;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72615m0 = (Integer) obj;
            synchronized (this) {
                this.f72712p0 |= 2048;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f72611i0 = (String) obj;
        synchronized (this) {
            this.f72712p0 |= 4096;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c A[PHI: r2
      0x004c: PHI (r2v1 long) = (r2v0 long), (r2v47 long) binds: [B:7:0x0030, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0074 A[PHI: r2
      0x0074: PHI (r2v3 long) = (r2v2 long), (r2v45 long) binds: [B:20:0x0054, B:30:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f72712p0;
            this.f72712p0 = 0L;
        }
        boolean z12 = this.f72617o0;
        boolean z13 = this.f72616n0;
        String str = this.f72610h0;
        String str2 = this.f72607e0;
        Integer num = this.f72612j0;
        String str3 = this.f72614l0;
        String str4 = this.f72606d0;
        String str5 = this.f72613k0;
        Integer num2 = this.f72608f0;
        EnumC12444i0 enumC12444i0 = this.f72609g0;
        Integer num3 = this.f72615m0;
        String str6 = this.f72611i0;
        long j11 = j10 & 8200;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z14 = str == null;
            if (j11 != 0) {
                j10 |= z14 ? 524288L : 262144L;
            }
            if (z14) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j12 = j10 & 8224;
        if (j12 == 0) {
            i11 = 0;
        } else {
            boolean z15 = ViewDataBinding.m11674e0(num) == 0;
            if (j12 != 0) {
                j10 |= z15 ? 8388608L : 4194304L;
            }
            if (z15) {
                i11 = 8;
            } else {
                i11 = 0;
            }
        }
        long j13 = j10 & 8256;
        if (j13 != 0) {
            boolean z16 = str3 == null;
            if (j13 != 0) {
                j10 |= z16 ? 131072L : 65536L;
            }
            i12 = z16 ? 8 : 0;
        } else {
            i12 = 0;
        }
        int iM11674e0 = (j10 & 10880) != 0 ? ViewDataBinding.m11674e0(num3) : 0;
        long j14 = j10 & 8448;
        if (j14 != 0) {
            z10 = str5 == null;
            if (j14 != 0) {
                j10 |= z10 ? 32768L : 16384L;
            }
        } else {
            z10 = false;
        }
        long j15 = j10 & 9216;
        long j16 = j10;
        if (j15 != 0) {
            boolean z17 = enumC12444i0 == EnumC12444i0.CIRCLE;
            if (j15 != 0) {
                j10 = j16 | (z17 ? 2097152L : 1048576L);
            } else {
                j10 = j16;
            }
            z11 = z17;
        } else {
            z11 = false;
        }
        long j17 = j10 & 8448;
        if (j17 != 0) {
            if (z10) {
                str5 = "";
            }
            spannedFromHtml = Html.fromHtml(str5);
        } else {
            spannedFromHtml = null;
        }
        long j18 = j10;
        if ((j10 & 8200) != 0) {
            C2177e.m3548a(this.f72600X, str);
            this.f72600X.setVisibility(i10);
        }
        if (j17 != 0) {
            C2177e.m3548a(this.f72601Y, spannedFromHtml);
        }
        if ((j18 & 8224) != 0) {
            this.f72602Z.setVisibility(i11);
        }
        if ((j18 & 8208) != 0) {
            this.f72603a0.setBackgroundColor(str2);
        }
        if ((j18 & 9216) != 0) {
            this.f72603a0.setCircularImage(z11);
        }
        if ((j18 & 10880) != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72603a0, str4, null, null, false, EnumC19326a.SPECIFIC_RECTANGLE, null, num2, iM11674e0, false);
        }
        if ((j18 & 8256) != 0) {
            C2177e.m3548a(this.f72604b0, str3);
            this.f72604b0.setVisibility(i12);
        }
        if ((j18 & 12288) != 0) {
            C2177e.m3548a(this.f72605c0, str6);
        }
        if ((j18 & 12294) != 0) {
            C22193T1.m28763a(this.f72605c0, z13, z12, str6);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72712p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72712p0 = 8192L;
        }
        m11684b0();
    }
}
