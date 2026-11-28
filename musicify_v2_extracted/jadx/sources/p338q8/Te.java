package p338q8;

import I2.e;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Te extends Se {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final ViewDataBinding.f f71199r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final SparseIntArray f71200s0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f71201q0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(7);
        f71199r0 = fVar;
        fVar.a(0, new String[]{"calendar_badge_extra_small"}, new int[]{5}, new int[]{R.layout.calendar_badge_extra_small});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71200s0 = sparseIntArray;
        sparseIntArray.put(R.id.image_alignment_container, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71201q0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            this.f71134l0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71201q0 |= 2;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f71136n0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71201q0 |= 4;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f71135m0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71201q0 |= 8;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f71127e0 = (String) obj;
            synchronized (this) {
                this.f71201q0 |= 16;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (295 == i10) {
            this.f71137o0 = (String) obj;
            synchronized (this) {
                this.f71201q0 |= 32;
            }
            notifyPropertyChanged(BR.month);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f71126d0 = (String) obj;
            synchronized (this) {
                this.f71201q0 |= 64;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (108 == i10) {
            this.f71132j0 = (String) obj;
            synchronized (this) {
                this.f71201q0 |= 128;
            }
            notifyPropertyChanged(108);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f71131i0 = (String) obj;
            synchronized (this) {
                this.f71201q0 |= 256;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f71128f0 = (Integer) obj;
            synchronized (this) {
                this.f71201q0 |= 512;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f71129g0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f71201q0 |= 1024;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f71133k0 = (Integer) obj;
            synchronized (this) {
                this.f71201q0 |= 2048;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (103 == i10) {
            this.f71138p0 = (String) obj;
            synchronized (this) {
                this.f71201q0 |= 4096;
            }
            notifyPropertyChanged(103);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71130h0 = (String) obj;
        synchronized (this) {
            this.f71201q0 |= 8192;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f71201q0;
            this.f71201q0 = 0L;
        }
        float f10 = this.f71134l0;
        boolean z15 = this.f71136n0;
        boolean z16 = this.f71135m0;
        String str = this.f71127e0;
        String str2 = this.f71137o0;
        String str3 = this.f71126d0;
        String str4 = this.f71132j0;
        String str5 = this.f71131i0;
        Integer num = this.f71128f0;
        EnumC3607i0 enumC3607i0 = this.f71129g0;
        Integer num2 = this.f71133k0;
        String str6 = this.f71138p0;
        String str7 = this.f71130h0;
        int i15 = 0;
        int iE0 = (j10 & 19008) != 0 ? ViewDataBinding.e0(num2) : 0;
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
            z12 = enumC3607i0 == EnumC3607i0.CIRCLE;
            z14 = enumC3607i0 != null;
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
            this.f71120X.f30564d.setVisibility(i17);
        }
        if ((j11 & 20480) != 0) {
            this.f71120X.p0(str6);
        }
        if ((j11 & 16384) != 0) {
            this.f71120X.o0(ViewDataBinding.p(this.f30564d, R.color.secondary_background_color));
            this.f71120X.q0(ViewDataBinding.p(this.f30564d, R.color.label_color));
            this.f71120X.s0(ViewDataBinding.p(this.f30564d, R.color.system_red));
        }
        if ((j11 & 16416) != 0) {
            this.f71120X.r0(str2);
        }
        if ((j11 & 16512) != 0) {
            e.a(this.f71121Y, spanned2);
            this.f71121Y.setVisibility(i10);
        }
        if ((j11 & 16386) != 0) {
            this.f71122Z.setAspectRatio(f10);
        }
        if ((j11 & 16400) != 0) {
            this.f71122Z.setBackgroundColor(str);
        }
        if ((j11 & 17408) != 0) {
            this.f71122Z.setCircularImage(z13);
            this.f71123a0.setGravity(i13);
            this.f71125c0.setGravity(i13);
            if (ViewDataBinding.f30553L >= 17) {
                this.f71123a0.setTextAlignment(i14);
            }
        }
        if ((j11 & 19008) != 0) {
            G0.n((InterfaceC6171w0) this.f30570k, this.f71122Z, str3, null, null, false, null, null, num, iE0, false);
        }
        if ((j11 & 16640) != 0) {
            e.a(this.f71123a0, spanned);
            this.f71123a0.setVisibility(i12);
            this.f71125c0.setMaxLines(i11);
        }
        if ((j11 & 24576) != 0) {
            e.a(this.f71125c0, str7);
        }
        if ((j11 & 24588) != 0) {
            T1.a(this.f71125c0, z16, z15, str7);
        }
        this.f71120X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71201q0 != 0) {
                    return true;
                }
                return this.f71120X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71201q0 = 16384L;
        }
        this.f71120X.x();
        b0();
    }
}
