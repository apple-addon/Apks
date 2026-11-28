package p829q8;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.dc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22377dc extends AbstractC22359cc {

    /* JADX INFO: renamed from: E0 */
    public static final ViewDataBinding.C8869f f73874E0;

    /* JADX INFO: renamed from: D0 */
    public long f73875D0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f73874E0 = c8869f;
        c8869f.m11700a(0, new String[]{"swiping_chart_list_a2"}, new int[]{1}, new int[]{R.layout.swiping_chart_list_a2});
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73875D0 |= 1;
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
            this.f73875D0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (186 == i10) {
            ((Float) obj).floatValue();
            synchronized (this) {
                this.f73875D0 |= 4;
            }
            notifyPropertyChanged(C13449BR.imageAspectRatio);
            m11684b0();
            return true;
        }
        if (253 == i10) {
            this.f73758z0 = (Boolean) obj;
            synchronized (this) {
                this.f73875D0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isSelected);
            m11684b0();
            return true;
        }
        if (224 == i10) {
            this.f73728B0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73875D0 |= 16;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73750r0 = (Integer) obj;
            synchronized (this) {
                this.f73875D0 |= 32;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (146 == i10) {
            this.f73752t0 = (String) obj;
            synchronized (this) {
                this.f73875D0 |= 64;
            }
            notifyPropertyChanged(C13449BR.footnote);
            m11684b0();
            return true;
        }
        if (320 == i10) {
            this.f73755w0 = ((Long) obj).longValue();
            synchronized (this) {
                this.f73875D0 |= 128;
            }
            notifyPropertyChanged(320);
            m11684b0();
            return true;
        }
        if (190 == i10) {
            this.f73744l0 = (String) obj;
            synchronized (this) {
                this.f73875D0 |= 256;
            }
            notifyPropertyChanged(C13449BR.imageUrl);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f73727A0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73875D0 |= 512;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (240 == i10) {
            this.f73729C0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73875D0 |= 1024;
            }
            notifyPropertyChanged(240);
            m11684b0();
            return true;
        }
        if (205 == i10) {
            this.f73757y0 = (Boolean) obj;
            synchronized (this) {
                this.f73875D0 |= 2048;
            }
            notifyPropertyChanged(C13449BR.isAddMusicMode);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73751s0 = (String) obj;
            synchronized (this) {
                this.f73875D0 |= 4096;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (68 == i10) {
            this.f73748p0 = (String) obj;
            synchronized (this) {
                this.f73875D0 |= 8192;
            }
            notifyPropertyChanged(68);
            m11684b0();
            return true;
        }
        if (407 == i10) {
            this.f73756x0 = (String) obj;
            return true;
        }
        if (323 == i10) {
            this.f73746n0 = (Integer) obj;
            synchronized (this) {
                this.f73875D0 |= 32768;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f73745m0 = (String) obj;
            synchronized (this) {
                this.f73875D0 |= 65536;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f73747o0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f73875D0 |= 131072;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f73753u0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73875D0 |= 262144;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73749q0 = (String) obj;
            synchronized (this) {
                this.f73875D0 |= 524288;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (56 != i10) {
            return false;
        }
        this.f73754v0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f73875D0 |= 1048576;
        }
        notifyPropertyChanged(56);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73875D0;
            this.f73875D0 = 0L;
        }
        Boolean bool = this.f73758z0;
        boolean z10 = this.f73728B0;
        Integer num = this.f73750r0;
        String str = this.f73752t0;
        long j11 = this.f73755w0;
        String str2 = this.f73744l0;
        boolean z11 = this.f73727A0;
        boolean z12 = this.f73729C0;
        Boolean bool2 = this.f73757y0;
        String str3 = this.f73751s0;
        String str4 = this.f73748p0;
        Integer num2 = this.f73746n0;
        String str5 = this.f73745m0;
        EnumC12444i0 enumC12444i0 = this.f73747o0;
        int i10 = this.f73753u0;
        String str6 = this.f73749q0;
        int i11 = this.f73754v0;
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
        boolean zM11675f0 = j21 != 0 ? ViewDataBinding.m11675f0(bool2) : false;
        long j22 = j10 & 2101248;
        long j23 = j10 & 2105344;
        long j24 = j10 & 2129920;
        long j25 = j10 & 2162688;
        long j26 = j10 & 2228224;
        long j27 = j10 & 2359296;
        long j28 = j10 & 2621440;
        long j29 = j10 & 3145728;
        if (j18 != 0) {
            this.f73730X.setImageUrl(str2);
        }
        if (j25 != 0) {
            this.f73730X.setArtworkBGColor(str5);
        }
        if (j24 != 0) {
            this.f73730X.mo29102y0(num2);
        }
        if (j26 != 0) {
            this.f73730X.mo29092o0(enumC12444i0);
        }
        if (j23 != 0) {
            this.f73730X.setCaption(str4);
        }
        if (j28 != 0) {
            this.f73730X.setTitle(str6);
        }
        if (j15 != 0) {
            this.f73730X.mo29090A0(num);
        }
        if (j22 != 0) {
            this.f73730X.mo29091B0(str3);
        }
        if (j16 != 0) {
            this.f73730X.mo29095r0(str);
        }
        if (j27 != 0) {
            this.f73730X.mo29094q0(i10);
        }
        if (j21 != 0) {
            this.f73730X.mo29097t0(zM11675f0);
        }
        if (j12 != 0) {
            this.f73730X.getClass();
        }
        if (j29 != 0) {
            this.f73730X.mo29093p0(i11);
        }
        if (j17 != 0) {
            this.f73730X.setPersistentId(j11);
        }
        if ((j10 & 2097152) != 0) {
            this.f73730X.mo29096s0(true);
        }
        if (j13 != 0) {
            this.f73730X.mo29101x0(bool);
        }
        if (j19 != 0) {
            this.f73730X.mo29098u0(z11);
        }
        if (j14 != 0) {
            this.f73730X.mo29099v0(z10);
        }
        if (j20 != 0) {
            this.f73730X.mo29100w0(z12);
        }
        this.f73730X.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73875D0 != 0) {
                    return true;
                }
                return this.f73730X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73875D0 = 2097152L;
        }
        this.f73730X.mo11697x();
        m11684b0();
    }
}
