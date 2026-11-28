package p829q8;

import ai.C8544u;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.util.List;

/* JADX INFO: renamed from: q8.ac */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22323ac extends AbstractC22305Zb {

    /* JADX INFO: renamed from: w0 */
    public static final ViewDataBinding.C8869f f73559w0;

    /* JADX INFO: renamed from: u0 */
    public final AbstractC22115O7 f73560u0;

    /* JADX INFO: renamed from: v0 */
    public long f73561v0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f73559w0 = c8869f;
        c8869f.m11700a(0, new String[]{"large_list_d2_station_param_basic_types"}, new int[]{1}, new int[]{R.layout.large_list_d2_station_param_basic_types});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22323ac(InterfaceC8877f interfaceC8877f, View view) {
        super(view, null, interfaceC8877f, null, null, null, null, null);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, f73559w0, null);
        this.f73561v0 = -1L;
        AbstractC22115O7 abstractC22115O7 = (AbstractC22115O7) objArrM11671C[1];
        this.f73560u0 = abstractC22115O7;
        if (abstractC22115O7 != null) {
            abstractC22115O7.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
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
            this.f73561v0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73456d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73561v0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (223 == i10) {
            this.f73471s0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73561v0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isExplicit);
            m11684b0();
            return true;
        }
        if (80 == i10) {
            this.f73458f0 = (String) obj;
            synchronized (this) {
                this.f73561v0 |= 8;
            }
            notifyPropertyChanged(80);
            m11684b0();
            return true;
        }
        if (209 == i10) {
            this.f73459g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73561v0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isCloudIdUniversal);
            m11684b0();
            return true;
        }
        if (41 == i10) {
            this.f73472t0 = (List) obj;
            synchronized (this) {
                this.f73561v0 |= 32;
            }
            notifyPropertyChanged(41);
            m11684b0();
            return true;
        }
        if (424 == i10) {
            this.f73466n0 = (String) obj;
            synchronized (this) {
                this.f73561v0 |= 64;
            }
            notifyPropertyChanged(C13449BR.subtitle);
            m11684b0();
            return true;
        }
        if (68 == i10) {
            this.f73463k0 = (String) obj;
            synchronized (this) {
                this.f73561v0 |= 128;
            }
            notifyPropertyChanged(68);
            m11684b0();
            return true;
        }
        if (323 == i10) {
            this.f73461i0 = (Integer) obj;
            synchronized (this) {
                this.f73561v0 |= 256;
            }
            notifyPropertyChanged(323);
            m11684b0();
            return true;
        }
        if (26 == i10) {
            this.f73460h0 = (String) obj;
            synchronized (this) {
                this.f73561v0 |= 512;
            }
            notifyPropertyChanged(26);
            m11684b0();
            return true;
        }
        if (28 == i10) {
            this.f73462j0 = (EnumC12444i0) obj;
            synchronized (this) {
                this.f73561v0 |= 1024;
            }
            notifyPropertyChanged(28);
            m11684b0();
            return true;
        }
        if (392 == i10) {
            this.f73469q0 = (Integer) obj;
            synchronized (this) {
                this.f73561v0 |= 2048;
            }
            notifyPropertyChanged(C13449BR.showProviderVisibility);
            m11684b0();
            return true;
        }
        if (71 == i10) {
            this.f73464l0 = (Integer) obj;
            synchronized (this) {
                this.f73561v0 |= 4096;
            }
            notifyPropertyChanged(71);
            m11684b0();
            return true;
        }
        if (131 == i10) {
            this.f73470r0 = (Integer) obj;
            synchronized (this) {
                this.f73561v0 |= 8192;
            }
            notifyPropertyChanged(131);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73465m0 = (String) obj;
            synchronized (this) {
                this.f73561v0 |= 16384;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (191 == i10) {
            AbstractC9138H<String[]> abstractC9138H = (AbstractC9138H) obj;
            m11693m0(0, abstractC9138H);
            this.f73457e0 = abstractC9138H;
            synchronized (this) {
                this.f73561v0 |= 1;
            }
            notifyPropertyChanged(C13449BR.imageUrls);
            m11684b0();
            return true;
        }
        if (427 == i10) {
            this.f73467o0 = (Integer) obj;
            synchronized (this) {
                this.f73561v0 |= 32768;
            }
            notifyPropertyChanged(C13449BR.subtitleVisibility);
            m11684b0();
            return true;
        }
        if (391 != i10) {
            return false;
        }
        this.f73468p0 = (String) obj;
        synchronized (this) {
            this.f73561v0 |= 65536;
        }
        notifyPropertyChanged(391);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73561v0;
            this.f73561v0 = 0L;
        }
        int i10 = this.f73456d0;
        boolean z10 = this.f73471s0;
        String str = this.f73458f0;
        boolean z11 = this.f73459g0;
        List<C8544u<String, String, String>> list = this.f73472t0;
        String str2 = this.f73466n0;
        String str3 = this.f73463k0;
        Integer num = this.f73461i0;
        String str4 = this.f73460h0;
        EnumC12444i0 enumC12444i0 = this.f73462j0;
        Integer num2 = this.f73469q0;
        Integer num3 = this.f73464l0;
        Integer num4 = this.f73470r0;
        String str5 = this.f73465m0;
        AbstractC9138H<String[]> abstractC9138H = this.f73457e0;
        Integer num5 = this.f73467o0;
        String str6 = this.f73468p0;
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
        if (j25 != 0 && abstractC9138H != null) {
            abstractC9138H.getValue();
        }
        long j26 = j10 & 163840;
        long j27 = j10 & 196608;
        if (j11 != 0) {
            this.f73560u0.setPosition(i10);
        }
        if (j25 != 0) {
            this.f73560u0.mo28701t0(abstractC9138H);
        }
        if (j13 != 0) {
            this.f73560u0.mo28699r0(str);
        }
        if (j14 != 0) {
            this.f73560u0.mo28702u0(z11);
        }
        if (j19 != 0) {
            this.f73560u0.setArtworkBGColor(str4);
        }
        if (j18 != 0) {
            this.f73560u0.mo28704w0(num);
        }
        if (j20 != 0) {
            this.f73560u0.mo28696o0(enumC12444i0);
        }
        if (j17 != 0) {
            this.f73560u0.setCaption(str3);
        }
        if (j22 != 0) {
            this.f73560u0.mo28698q0(num3);
        }
        if (j24 != 0) {
            this.f73560u0.setTitle(str5);
        }
        if (j16 != 0) {
            this.f73560u0.mo28694A0(str2);
        }
        if (j26 != 0) {
            this.f73560u0.mo28695B0(num5);
        }
        if (j27 != 0) {
            this.f73560u0.mo28705x0(str6);
        }
        if (j21 != 0) {
            this.f73560u0.mo28706y0(num2);
        }
        if (j23 != 0) {
            this.f73560u0.mo28700s0(num4);
        }
        if (j12 != 0) {
            this.f73560u0.mo28703v0(z10);
        }
        if (j15 != 0) {
            this.f73560u0.mo28697p0(list);
        }
        this.f73560u0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73561v0 != 0) {
                    return true;
                }
                return this.f73560u0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73561v0 = 131072L;
        }
        this.f73560u0.mo11697x();
        m11684b0();
    }
}
