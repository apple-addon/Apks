package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.List;
import p020ai.u;

/* JADX INFO: renamed from: q8.ac, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5811ac extends Zb {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final ViewDataBinding.f f71851w0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final O7 f71852u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f71853v0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f71851w0 = fVar;
        fVar.a(0, new String[]{"large_list_d2_station_param_basic_types"}, new int[]{1}, new int[]{R.layout.large_list_d2_station_param_basic_types});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5811ac(f fVar, View view) {
        super(view, null, fVar, null, null, null, null, null);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, f71851w0, null);
        this.f71853v0 = -1L;
        O7 o10 = (O7) objArrC[1];
        this.f71852u0 = o10;
        if (o10 != null) {
            o10.l = this;
        }
        ((FrameLayout) objArrC[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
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
            this.f71853v0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71748d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71853v0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (223 == i10) {
            this.f71763s0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71853v0 |= 4;
            }
            notifyPropertyChanged(BR.isExplicit);
            b0();
            return true;
        }
        if (80 == i10) {
            this.f71750f0 = (String) obj;
            synchronized (this) {
                this.f71853v0 |= 8;
            }
            notifyPropertyChanged(80);
            b0();
            return true;
        }
        if (209 == i10) {
            this.f71751g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71853v0 |= 16;
            }
            notifyPropertyChanged(BR.isCloudIdUniversal);
            b0();
            return true;
        }
        if (41 == i10) {
            this.f71764t0 = (List) obj;
            synchronized (this) {
                this.f71853v0 |= 32;
            }
            notifyPropertyChanged(41);
            b0();
            return true;
        }
        if (424 == i10) {
            this.f71758n0 = (String) obj;
            synchronized (this) {
                this.f71853v0 |= 64;
            }
            notifyPropertyChanged(BR.subtitle);
            b0();
            return true;
        }
        if (68 == i10) {
            this.f71755k0 = (String) obj;
            synchronized (this) {
                this.f71853v0 |= 128;
            }
            notifyPropertyChanged(68);
            b0();
            return true;
        }
        if (323 == i10) {
            this.f71753i0 = (Integer) obj;
            synchronized (this) {
                this.f71853v0 |= 256;
            }
            notifyPropertyChanged(323);
            b0();
            return true;
        }
        if (26 == i10) {
            this.f71752h0 = (String) obj;
            synchronized (this) {
                this.f71853v0 |= 512;
            }
            notifyPropertyChanged(26);
            b0();
            return true;
        }
        if (28 == i10) {
            this.f71754j0 = (EnumC3607i0) obj;
            synchronized (this) {
                this.f71853v0 |= 1024;
            }
            notifyPropertyChanged(28);
            b0();
            return true;
        }
        if (392 == i10) {
            this.f71761q0 = (Integer) obj;
            synchronized (this) {
                this.f71853v0 |= 2048;
            }
            notifyPropertyChanged(BR.showProviderVisibility);
            b0();
            return true;
        }
        if (71 == i10) {
            this.f71756l0 = (Integer) obj;
            synchronized (this) {
                this.f71853v0 |= 4096;
            }
            notifyPropertyChanged(71);
            b0();
            return true;
        }
        if (131 == i10) {
            this.f71762r0 = (Integer) obj;
            synchronized (this) {
                this.f71853v0 |= 8192;
            }
            notifyPropertyChanged(131);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71757m0 = (String) obj;
            synchronized (this) {
                this.f71853v0 |= 16384;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (191 == i10) {
            H<String[]> h3 = (H) obj;
            m0(0, h3);
            this.f71749e0 = h3;
            synchronized (this) {
                this.f71853v0 |= 1;
            }
            notifyPropertyChanged(BR.imageUrls);
            b0();
            return true;
        }
        if (427 == i10) {
            this.f71759o0 = (Integer) obj;
            synchronized (this) {
                this.f71853v0 |= 32768;
            }
            notifyPropertyChanged(BR.subtitleVisibility);
            b0();
            return true;
        }
        if (391 != i10) {
            return false;
        }
        this.f71760p0 = (String) obj;
        synchronized (this) {
            this.f71853v0 |= 65536;
        }
        notifyPropertyChanged(391);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71853v0;
            this.f71853v0 = 0L;
        }
        int i10 = this.f71748d0;
        boolean z10 = this.f71763s0;
        String str = this.f71750f0;
        boolean z11 = this.f71751g0;
        List<u<String, String, String>> list = this.f71764t0;
        String str2 = this.f71758n0;
        String str3 = this.f71755k0;
        Integer num = this.f71753i0;
        String str4 = this.f71752h0;
        EnumC3607i0 enumC3607i0 = this.f71754j0;
        Integer num2 = this.f71761q0;
        Integer num3 = this.f71756l0;
        Integer num4 = this.f71762r0;
        String str5 = this.f71757m0;
        H<String[]> h3 = this.f71749e0;
        Integer num5 = this.f71759o0;
        String str6 = this.f71760p0;
        long j11 = j10 & 131074;
        long j12 = j10 & 131076;
        long j13 = j10 & 131080;
        long j14 = j10 & 131088;
        long j15 = j10 & 131104;
        long j16 = j10 & 131136;
        long j17 = j10 & 131200;
        long j18 = j10 & 131328;
        long j19 = j10 & 131584;
        long j20 = j10 & 132096;
        long j21 = j10 & 133120;
        long j22 = j10 & 135168;
        long j23 = j10 & 139264;
        long j24 = j10 & 147456;
        long j25 = j10 & 131073;
        if (j25 != 0 && h3 != null) {
            h3.getValue();
        }
        long j26 = j10 & 163840;
        long j27 = j10 & 196608;
        if (j11 != 0) {
            this.f71852u0.setPosition(i10);
        }
        if (j25 != 0) {
            this.f71852u0.t0(h3);
        }
        if (j13 != 0) {
            this.f71852u0.r0(str);
        }
        if (j14 != 0) {
            this.f71852u0.u0(z11);
        }
        if (j19 != 0) {
            this.f71852u0.setArtworkBGColor(str4);
        }
        if (j18 != 0) {
            this.f71852u0.w0(num);
        }
        if (j20 != 0) {
            this.f71852u0.o0(enumC3607i0);
        }
        if (j17 != 0) {
            this.f71852u0.setCaption(str3);
        }
        if (j22 != 0) {
            this.f71852u0.q0(num3);
        }
        if (j24 != 0) {
            this.f71852u0.setTitle(str5);
        }
        if (j16 != 0) {
            this.f71852u0.A0(str2);
        }
        if (j26 != 0) {
            this.f71852u0.B0(num5);
        }
        if (j27 != 0) {
            this.f71852u0.x0(str6);
        }
        if (j21 != 0) {
            this.f71852u0.y0(num2);
        }
        if (j23 != 0) {
            this.f71852u0.s0(num4);
        }
        if (j12 != 0) {
            this.f71852u0.v0(z10);
        }
        if (j15 != 0) {
            this.f71852u0.p0(list);
        }
        this.f71852u0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71853v0 != 0) {
                    return true;
                }
                return this.f71852u0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71853v0 = 131072L;
        }
        this.f71852u0.x();
        b0();
    }
}
