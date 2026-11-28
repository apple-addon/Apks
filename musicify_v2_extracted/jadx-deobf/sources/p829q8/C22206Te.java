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

/* JADX INFO: renamed from: q8.Te */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22206Te extends AbstractC22189Se {

    /* JADX INFO: renamed from: r0 */
    public static final ViewDataBinding.C8869f f72907r0;

    /* JADX INFO: renamed from: s0 */
    public static final SparseIntArray f72908s0;

    /* JADX INFO: renamed from: q0 */
    public long f72909q0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(7);
        f72907r0 = c8869f;
        c8869f.m11700a(0, new String[]{"calendar_badge_extra_small"}, new int[]{5}, new int[]{R.layout.calendar_badge_extra_small});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72908s0 = sparseIntArray;
        sparseIntArray.put(R.id.image_alignment_container, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72909q0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            this.f72842l0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72909q0 |= 2;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f72844n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72909q0 |= 4;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f72843m0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72909q0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f72835e0 = (String) obj;
            synchronized (this) {
                this.f72909q0 |= 16;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (295 == i10) {
            this.f72845o0 = (String) obj;
            synchronized (this) {
                this.f72909q0 |= 32;
            }
            notifyPropertyChanged(C13449BR.month);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f72834d0 = (String) obj;
            synchronized (this) {
                this.f72909q0 |= 64;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (108 == i10) {
            this.f72840j0 = (String) obj;
            synchronized (this) {
                this.f72909q0 |= 128;
            }
            notifyPropertyChanged(108);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f72839i0 = (String) obj;
            synchronized (this) {
                this.f72909q0 |= 256;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f72836f0 = (Integer) obj;
            synchronized (this) {
                this.f72909q0 |= 512;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f72837g0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f72909q0 |= 1024;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f72841k0 = (Integer) obj;
            synchronized (this) {
                this.f72909q0 |= 2048;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (103 == i10) {
            this.f72846p0 = (String) obj;
            synchronized (this) {
                this.f72909q0 |= 4096;
            }
            notifyPropertyChanged(103);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f72838h0 = (String) obj;
        synchronized (this) {
            this.f72909q0 |= 8192;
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
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean zIsEmpty;
        Spanned spannedFromHtml;
        int i13;
        int i14;
        synchronized (this) {
            j10 = this.f72909q0;
            this.f72909q0 = 0L;
        }
        float f10 = this.f72842l0;
        boolean z15 = this.f72844n0;
        boolean z16 = this.f72843m0;
        String str = this.f72835e0;
        String str2 = this.f72845o0;
        String str3 = this.f72834d0;
        String str4 = this.f72840j0;
        String str5 = this.f72839i0;
        Integer num = this.f72836f0;
        EnumC12444i0 enumC12444i0 = this.f72837g0;
        Integer num2 = this.f72841k0;
        String str6 = this.f72846p0;
        String str7 = this.f72838h0;
        int i15 = 0;
        int iM11674e0 = (j10 & 19008) != 0 ? ViewDataBinding.m11674e0(num2) : 0;
        long j12 = j10 & 16512;
        if (j12 != 0) {
            boolean z17 = str4 == null;
            boolean zIsEmpty2 = TextUtils.isEmpty(str4);
            if (j12 != 0) {
                j10 |= z17 ? 68719476736L : 34359738368L;
            }
            if ((j10 & 16512) != 0) {
                j10 |= zIsEmpty2 ? 1048576L : 524288L;
            }
            z10 = z17;
            j11 = j10;
            i10 = zIsEmpty2 ? 8 : 0;
        } else {
            j11 = j10;
            i10 = 0;
            z10 = false;
        }
        long j13 = j11 & 16640;
        if (j13 != 0) {
            z11 = str5 == null;
            boolean zIsEmpty3 = TextUtils.isEmpty(str5);
            if (j13 != 0) {
                j11 |= z11 ? 4194304L : 2097152L;
            }
            if ((j11 & 16640) != 0) {
                j11 |= zIsEmpty3 ? 67371008L : 33685504L;
            }
            i11 = zIsEmpty3 ? 2 : 1;
            i12 = zIsEmpty3 ? 8 : 0;
        } else {
            z11 = false;
            i11 = 0;
            i12 = 0;
        }
        long j14 = j11 & 17408;
        boolean z18 = z10;
        if (j14 != 0) {
            z12 = enumC12444i0 == EnumC12444i0.CIRCLE;
            z14 = enumC12444i0 != null;
            if (j14 != 0) {
                j11 |= z12 ? 268435456L : 134217728L;
            }
            if ((j11 & 17408) != 0) {
                j11 |= z14 ? 4294967296L : 2147483648L;
            }
            z13 = z12;
        } else {
            z12 = false;
            z13 = false;
            z14 = false;
        }
        long j15 = j11 & 20512;
        if (j15 != 0) {
            zIsEmpty = TextUtils.isEmpty(str6);
            if (j15 != 0) {
                j11 = zIsEmpty ? j11 | 65536 : j11 | 32768;
            }
        } else {
            zIsEmpty = false;
        }
        Spanned spannedFromHtml2 = null;
        if ((j11 & 16640) != 0) {
            if (z11) {
                str5 = "";
            }
            spannedFromHtml = Html.fromHtml(str5);
        } else {
            spannedFromHtml = null;
        }
        boolean zIsEmpty4 = (j11 & 65536) != 0 ? TextUtils.isEmpty(str2) : false;
        long j16 = j11 & 17408;
        boolean z19 = z12;
        if (j16 != 0) {
            if (!z14) {
                z19 = false;
            }
            if (j16 != 0) {
                j11 |= z19 ? 1090519040L : 545259520L;
            }
            int i16 = z19 ? 17 : 8388611;
            i14 = z19 ? 4 : 5;
            i13 = i16;
        } else {
            i13 = 0;
            i14 = 0;
        }
        if ((j11 & 16512) != 0) {
            if (z18) {
                str4 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str4);
        }
        Spanned spanned = spannedFromHtml;
        Spanned spanned2 = spannedFromHtml2;
        long j17 = j11 & 20512;
        if (j17 != 0) {
            if (!zIsEmpty) {
                zIsEmpty4 = false;
            }
            if (j17 != 0) {
                j11 |= zIsEmpty4 ? 17179869184L : 8589934592L;
            }
            if (zIsEmpty4) {
                i15 = 8;
            }
        }
        int i17 = i15;
        if ((j11 & 20512) != 0) {
            this.f72828X.f31017d.setVisibility(i17);
        }
        if ((j11 & 20480) != 0) {
            this.f72828X.mo29078p0(str6);
        }
        if ((j11 & 16384) != 0) {
            this.f72828X.mo29077o0(ViewDataBinding.m11677p(this.f31017d, R.color.secondary_background_color));
            this.f72828X.mo29079q0(ViewDataBinding.m11677p(this.f31017d, R.color.label_color));
            this.f72828X.mo29081s0(ViewDataBinding.m11677p(this.f31017d, R.color.system_red));
        }
        if ((j11 & 16416) != 0) {
            this.f72828X.mo29080r0(str2);
        }
        if ((j11 & 16512) != 0) {
            C2177e.m3548a(this.f72829Y, spanned2);
            this.f72829Y.setVisibility(i10);
        }
        if ((j11 & 16386) != 0) {
            this.f72830Z.setAspectRatio(f10);
        }
        if ((j11 & 16400) != 0) {
            this.f72830Z.setBackgroundColor(str);
        }
        if ((j11 & 17408) != 0) {
            this.f72830Z.setCircularImage(z13);
            this.f72831a0.setGravity(i13);
            this.f72833c0.setGravity(i13);
            if (ViewDataBinding.f31006L >= 17) {
                this.f72831a0.setTextAlignment(i14);
            }
        }
        if ((j11 & 19008) != 0) {
            C21972G0.m28623n((InterfaceC22696w0) this.f31023k, this.f72830Z, str3, null, null, false, null, null, num, iM11674e0, false);
        }
        if ((j11 & 16640) != 0) {
            C2177e.m3548a(this.f72831a0, spanned);
            this.f72831a0.setVisibility(i12);
            this.f72833c0.setMaxLines(i11);
        }
        if ((j11 & 24576) != 0) {
            C2177e.m3548a(this.f72833c0, str7);
        }
        if ((j11 & 24588) != 0) {
            C22193T1.m28763a(this.f72833c0, z16, z15, str7);
        }
        this.f72828X.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72909q0 != 0) {
                    return true;
                }
                return this.f72828X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72909q0 = 16384L;
        }
        this.f72828X.mo11697x();
        m11684b0();
    }
}
