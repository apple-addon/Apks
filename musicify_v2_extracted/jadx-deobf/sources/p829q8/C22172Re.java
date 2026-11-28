package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Re */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22172Re extends AbstractC22156Qe {

    /* JADX INFO: renamed from: o0 */
    public static final SparseIntArray f72745o0;

    /* JADX INFO: renamed from: n0 */
    public long f72746n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72745o0 = sparseIntArray;
        sparseIntArray.put(R.id.image_alignment_container, 5);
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
            this.f72671k0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72746n0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f72673m0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72746n0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f72672l0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72746n0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f72664d0 = (String) obj;
            synchronized (this) {
                this.f72746n0 |= 8;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f72663c0 = (String) obj;
            synchronized (this) {
                this.f72746n0 |= 16;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f72669i0 = (String) obj;
            synchronized (this) {
                this.f72746n0 |= 32;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f72668h0 = (String) obj;
            synchronized (this) {
                this.f72746n0 |= 64;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f72665e0 = (Integer) obj;
            synchronized (this) {
                this.f72746n0 |= 128;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f72666f0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f72746n0 |= 256;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72670j0 = (Integer) obj;
            synchronized (this) {
                this.f72746n0 |= 512;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f72667g0 = (String) obj;
        synchronized (this) {
            this.f72746n0 |= 1024;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Spanned spannedFromHtml;
        int i13;
        int i14;
        int i15;
        synchronized (this) {
            j10 = this.f72746n0;
            this.f72746n0 = 0L;
        }
        float f10 = this.f72671k0;
        boolean z15 = this.f72673m0;
        boolean z16 = this.f72672l0;
        String str = this.f72664d0;
        String str2 = this.f72663c0;
        String str3 = this.f72669i0;
        String str4 = this.f72668h0;
        Integer num = this.f72665e0;
        EnumC12444i0 enumC12444i0 = this.f72666f0;
        Integer num2 = this.f72670j0;
        String str5 = this.f72667g0;
        if ((j10 & 2704) != 0) {
            int iM11674e0 = ViewDataBinding.m11674e0(num2);
            long j12 = j10 & 2560;
            j11 = 0;
            if (j12 != 0) {
                boolean z17 = iM11674e0 == 6;
                if (j12 != 0) {
                    j10 |= z17 ? 524288L : 262144L;
                }
                i10 = z17 ? 2 : 0;
                i11 = iM11674e0;
            } else {
                i11 = iM11674e0;
                i10 = 0;
            }
        } else {
            j11 = 0;
            i10 = 0;
            i11 = 0;
        }
        long j13 = j10 & 2080;
        int i16 = 8;
        if (j13 != j11) {
            z10 = str3 == null;
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            if (j13 != j11) {
                j10 |= z10 ? 536870912L : 268435456L;
            }
            if ((j10 & 2080) != j11) {
                j10 |= zIsEmpty ? 8192L : 4096L;
            }
            i12 = zIsEmpty ? 8 : 0;
        } else {
            i12 = 0;
            z10 = false;
        }
        long j14 = j10 & 2112;
        if (j14 != j11) {
            z11 = str4 == null;
            boolean zIsEmpty2 = TextUtils.isEmpty(str4);
            if (j14 != j11) {
                j10 |= z11 ? 32768L : 16384L;
            }
            if ((j10 & 2112) != j11) {
                j10 |= zIsEmpty2 ? 2097152L : 1048576L;
            }
            if (!zIsEmpty2) {
                i16 = 0;
            }
        } else {
            i16 = 0;
            z11 = false;
        }
        long j15 = j10 & 2304;
        long j16 = j10;
        if (j15 != j11) {
            z12 = enumC12444i0 == EnumC12444i0.CIRCLE;
            z14 = enumC12444i0 != null;
            if (j15 != j11) {
                j16 |= z12 ? 8388608L : 4194304L;
            }
            if ((j16 & 2304) != j11) {
                j16 |= z14 ? 134217728L : 67108864L;
            }
            z13 = z12;
        } else {
            z12 = false;
            z13 = false;
            z14 = false;
        }
        Spanned spannedFromHtml2 = null;
        if ((j16 & 2112) != j11) {
            if (z11) {
                str4 = "";
            }
            spannedFromHtml = Html.fromHtml(str4);
        } else {
            spannedFromHtml = null;
        }
        long j17 = j16 & 2304;
        String str6 = str3;
        if (j17 != j11) {
            boolean z18 = z14 ? z13 : false;
            if (j17 != j11) {
                j16 |= z18 ? 33685504L : 16842752L;
            }
            i13 = z18 ? 17 : 8388611;
            i14 = z18 ? 4 : 5;
        } else {
            i13 = 0;
            i14 = 0;
        }
        long j18 = j16 & 2080;
        if (j18 != j11) {
            if (z10) {
                str6 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str6);
        }
        Spanned spanned = spannedFromHtml2;
        if (j18 != j11) {
            C2177e.m3548a(this.f72658X, spanned);
            this.f72658X.setVisibility(i12);
        }
        if ((j16 & 2304) != j11) {
            this.f72658X.setGravity(i13);
            this.f72659Y.setCircularImage(z12);
            this.f72660Z.setGravity(i13);
            this.f72662b0.setGravity(i13);
            if (ViewDataBinding.f31006L >= 17) {
                this.f72660Z.setTextAlignment(i14);
            }
        }
        if ((j16 & 2049) != j11) {
            this.f72659Y.setAspectRatio(f10);
        }
        if ((j16 & 2056) != j11) {
            this.f72659Y.setBackgroundColor(str);
        }
        if ((j16 & 2704) != j11) {
            i15 = i16;
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72659Y, str2, null, null, false, null, null, num, i11, false);
        } else {
            i15 = i16;
        }
        if ((j16 & 2560) != j11) {
            this.f72660Z.setMinLines(i10);
        }
        if ((j16 & 2112) != j11) {
            C2177e.m3548a(this.f72660Z, spannedFromHtml);
            this.f72660Z.setVisibility(i15);
        }
        if ((j16 & 3072) != j11) {
            C2177e.m3548a(this.f72662b0, str5);
        }
        if ((j16 & 3078) != j11) {
            C22193T1.m28763a(this.f72662b0, z16, z15, str5);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72746n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72746n0 = 2048L;
        }
        m11684b0();
    }
}
