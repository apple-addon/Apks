package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22277Y0 extends AbstractC22260X0 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: f0 */
    public final FrameLayout f73305f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f73306g0;

    /* JADX INFO: renamed from: h0 */
    public long f73307h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22277Y0(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
        super(interfaceC8877f, view, (CustomTextButton) objArrM11671C[1]);
        this.f73307h0 = -1L;
        this.f73182X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f73305f0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73306g0 = new ViewOnClickListenerC6669b(this, 1);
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
            this.f73307h0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73184Z;
        int i11 = this.f73185a0;
        CollectionItemView collectionItemView = this.f73183Y;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (52 == i10) {
            this.f73188d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73307h0 |= 2;
            }
            notifyPropertyChanged(52);
            m11684b0();
            return true;
        }
        if (446 == i10) {
            this.f73189e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73307h0 |= 4;
            }
            notifyPropertyChanged(C13449BR.topPadding);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73185a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73307h0 |= 8;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f73184Z = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73307h0 |= 16;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (400 == i10) {
            this.f73187c0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73307h0 |= 32;
            }
            notifyPropertyChanged(C13449BR.sidePadding);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73186b0 = (String) obj;
            synchronized (this) {
                this.f73307h0 |= 64;
            }
            notifyPropertyChanged(C13449BR.title);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f73183Y = collectionItemView;
        synchronized (this) {
            this.f73307h0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean z10;
        float dimension;
        synchronized (this) {
            j10 = this.f73307h0;
            this.f73307h0 = 0L;
        }
        int i10 = this.f73188d0;
        int i11 = this.f73189e0;
        int i12 = this.f73187c0;
        String str = this.f73186b0;
        CollectionItemView collectionItemView = this.f73183Y;
        long j11 = j10 & 132;
        boolean z11 = false;
        if (j11 != 0) {
            z10 = i11 == 0;
            if (j11 != 0) {
                j10 |= z10 ? 512L : 256L;
            }
        } else {
            z10 = false;
        }
        long j12 = j10 & 193;
        if (j12 != 0) {
            boolean z12 = str != null;
            if (j12 != 0) {
                j10 = z12 ? j10 | 2048 : j10 | 1024;
            }
            z11 = z12;
        }
        long j13 = 132 & j10;
        if (j13 != 0) {
            dimension = z10 ? this.f73305f0.getResources().getDimension(R.dimen.smaller_margin_8) : i11;
        } else {
            dimension = 0.0f;
        }
        String str2 = null;
        String label = ((j10 & 1024) == 0 || collectionItemView == null) ? null : collectionItemView.getLabel();
        long j14 = j10 & 193;
        if (j14 != 0) {
            if (!z11) {
                str = label;
            }
            str2 = str;
        }
        if ((128 & j10) != 0) {
            this.f73182X.setOnClickListener(this.f73306g0);
            C21972G0.m28633x(this.f73182X);
        }
        if (j14 != 0) {
            C2177e.m3548a(this.f73182X, str2);
        }
        if ((160 & j10) != 0) {
            float f10 = i12;
            C2178f.m3553e(this.f73305f0, f10);
            C2178f.m3552d(this.f73305f0, f10);
        }
        if (j13 != 0) {
            C2178f.m3554f(this.f73305f0, dimension);
        }
        if ((j10 & 130) != 0) {
            C2178f.m3551c(this.f73305f0, i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73307h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73307h0 = 128L;
        }
        m11684b0();
    }
}
