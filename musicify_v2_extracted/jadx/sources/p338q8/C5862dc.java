package p338q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.dc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5862dc extends AbstractC5845cc {

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final ViewDataBinding.f f72166E0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public long f72167D0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f72166E0 = fVar;
        fVar.a(0, new String[]{"swiping_chart_list_a2"}, new int[]{1}, new int[]{R.layout.swiping_chart_list_a2});
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72167D0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72167D0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).floatValue();
            synchronized (this) {
                this.f72167D0 |= 4;
            }
            notifyPropertyChanged(BR.imageAspectRatio);
            b0();
            return true;
        }
        if (253 == i10) {
            this.f72050z0 = (Boolean) obj;
            synchronized (this) {
                this.f72167D0 |= 8;
            }
            notifyPropertyChanged(BR.isSelected);
            b0();
            return true;
        }
        if (224 == i10) {
            this.f72020B0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72167D0 |= 16;
            }
            notifyPropertyChanged(224);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72042r0 = (Integer) obj;
            synchronized (this) {
                this.f72167D0 |= 32;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (146 == i10) {
            this.f72044t0 = (String) obj;
            synchronized (this) {
                this.f72167D0 |= 64;
            }
            notifyPropertyChanged(BR.footnote);
            b0();
            return true;
        }
        if (320 == i10) {
            this.f72047w0 = ((Long) obj).longValue();
            synchronized (this) {
                this.f72167D0 |= 128;
            }
            notifyPropertyChanged(320);
            b0();
            return true;
        }
        if (190 == i10) {
            this.f72036l0 = (String) obj;
            synchronized (this) {
                this.f72167D0 |= 256;
            }
            notifyPropertyChanged(BR.imageUrl);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f72019A0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72167D0 |= 512;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (240 == i10) {
            this.f72021C0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72167D0 |= 1024;
            }
            notifyPropertyChanged(240);
            b0();
            return true;
        }
        if (205 == i10) {
            this.f72049y0 = (Boolean) obj;
            synchronized (this) {
                this.f72167D0 |= 2048;
            }
            notifyPropertyChanged(BR.isAddMusicMode);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f72043s0 = (String) obj;
            synchronized (this) {
                this.f72167D0 |= 4096;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (68 == i10) {
            this.f72040p0 = (String) obj;
            synchronized (this) {
                this.f72167D0 |= 8192;
            }
            notifyPropertyChanged(68);
            b0();
            return true;
        }
        if (407 == i10) {
            this.f72048x0 = (String) obj;
            return true;
        }
        if (323 == i10) {
            this.f72038n0 = (Integer) obj;
            synchronized (this) {
                this.f72167D0 |= 32768;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f72037m0 = (String) obj;
            synchronized (this) {
                this.f72167D0 |= 65536;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f72039o0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f72167D0 |= 131072;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f72045u0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72167D0 |= 262144;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f72041q0 = (String) obj;
            synchronized (this) {
                this.f72167D0 |= 524288;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (56 != i10) {
            return false;
        }
        this.f72046v0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f72167D0 |= 1048576;
        }
        notifyPropertyChanged(56);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72167D0;
            this.f72167D0 = 0L;
        }
        Boolean bool = this.f72050z0;
        boolean z10 = this.f72020B0;
        Integer num = this.f72042r0;
        String str = this.f72044t0;
        long j11 = this.f72047w0;
        String str2 = this.f72036l0;
        boolean z11 = this.f72019A0;
        boolean z12 = this.f72021C0;
        Boolean bool2 = this.f72049y0;
        String str3 = this.f72043s0;
        String str4 = this.f72040p0;
        Integer num2 = this.f72038n0;
        String str5 = this.f72037m0;
        EnumC3607i0 enumC3607i0 = this.f72039o0;
        int i10 = this.f72045u0;
        String str6 = this.f72041q0;
        int i11 = this.f72046v0;
        long j12 = j10 & 2097156;
        long j13 = j10 & 2097160;
        long j14 = j10 & 2097168;
        long j15 = j10 & 2097184;
        long j16 = j10 & 2097216;
        long j17 = j10 & 2097280;
        long j18 = j10 & 2097408;
        long j19 = j10 & 2097664;
        long j20 = j10 & 2098176;
        long j21 = j10 & 2099200;
        boolean zF0 = j21 != 0 ? ViewDataBinding.f0(bool2) : false;
        long j22 = j10 & 2101248;
        long j23 = j10 & 2105344;
        long j24 = j10 & 2129920;
        long j25 = j10 & 2162688;
        long j26 = j10 & 2228224;
        long j27 = j10 & 2359296;
        long j28 = j10 & 2621440;
        long j29 = j10 & 3145728;
        if (j18 != 0) {
            this.f72022X.setImageUrl(str2);
        }
        if (j25 != 0) {
            this.f72022X.setArtworkBGColor(str5);
        }
        if (j24 != 0) {
            this.f72022X.y0(num2);
        }
        if (j26 != 0) {
            this.f72022X.o0(enumC3607i0);
        }
        if (j23 != 0) {
            this.f72022X.setCaption(str4);
        }
        if (j28 != 0) {
            this.f72022X.setTitle(str6);
        }
        if (j15 != 0) {
            this.f72022X.A0(num);
        }
        if (j22 != 0) {
            this.f72022X.B0(str3);
        }
        if (j16 != 0) {
            this.f72022X.r0(str);
        }
        if (j27 != 0) {
            this.f72022X.q0(i10);
        }
        if (j21 != 0) {
            this.f72022X.t0(zF0);
        }
        if (j12 != 0) {
            this.f72022X.getClass();
        }
        if (j29 != 0) {
            this.f72022X.p0(i11);
        }
        if (j17 != 0) {
            this.f72022X.setPersistentId(j11);
        }
        if ((j10 & 2097152) != 0) {
            this.f72022X.s0(true);
        }
        if (j13 != 0) {
            this.f72022X.x0(bool);
        }
        if (j19 != 0) {
            this.f72022X.u0(z11);
        }
        if (j14 != 0) {
            this.f72022X.v0(z10);
        }
        if (j20 != 0) {
            this.f72022X.w0(z12);
        }
        this.f72022X.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72167D0 != 0) {
                    return true;
                }
                return this.f72022X.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72167D0 = 2097152L;
        }
        this.f72022X.x();
        b0();
    }
}
