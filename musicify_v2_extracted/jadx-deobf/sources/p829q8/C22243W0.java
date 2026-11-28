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

/* JADX INFO: renamed from: q8.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22243W0 extends AbstractC22226V0 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: e0 */
    public final FrameLayout f73110e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f73111f0;

    /* JADX INFO: renamed from: g0 */
    public long f73112g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22243W0(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
        super(interfaceC8877f, view, (CustomTextButton) objArrM11671C[1]);
        this.f73112g0 = -1L;
        this.f73002X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f73110e0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73111f0 = new ViewOnClickListenerC6669b(this, 1);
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
            this.f73112g0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73004Z;
        int i11 = this.f73005a0;
        CollectionItemView collectionItemView = this.f73003Y;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (95 == i10) {
            mo28797p0((InterfaceC11571R0) obj);
            return true;
        }
        if (266 == i10) {
            setLabel((String) obj);
            return true;
        }
        if (63 == i10) {
            this.f73007c0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73112g0 |= 16;
            }
            notifyPropertyChanged(63);
            m11684b0();
            return true;
        }
        if (400 == i10) {
            mo28798q0(((Float) obj).floatValue());
            return true;
        }
        if (92 != i10) {
            return false;
        }
        mo28796o0((CollectionItemView) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73112g0;
            this.f73112g0 = 0L;
        }
        String str = this.f73008d0;
        float f10 = this.f73007c0;
        float f11 = this.f73006b0;
        CollectionItemView collectionItemView = this.f73003Y;
        long j11 = j10 & 73;
        boolean z10 = false;
        if (j11 != 0) {
            z10 = str != null;
            if (j11 != 0) {
                j10 = z10 ? j10 | 256 : j10 | 128;
            }
        }
        long j12 = 80 & j10;
        long j13 = 96 & j10;
        String str2 = null;
        String label = ((128 & j10) == 0 || collectionItemView == null) ? null : collectionItemView.getLabel();
        long j14 = 73 & j10;
        if (j14 != 0) {
            if (!z10) {
                str = label;
            }
            str2 = str;
        }
        if (j12 != 0) {
            C2178f.m3553e(this.f73002X, f10);
            C2178f.m3552d(this.f73002X, f10);
        }
        if ((j10 & 64) != 0) {
            this.f73002X.setOnClickListener(this.f73111f0);
        }
        if (j14 != 0) {
            C2177e.m3548a(this.f73002X, str2);
        }
        if (j13 != 0) {
            C2178f.m3553e(this.f73110e0, f11);
            C2178f.m3552d(this.f73110e0, f11);
        }
    }

    @Override // p829q8.AbstractC22226V0
    /* JADX INFO: renamed from: o0 */
    public final void mo28796o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f73003Y = collectionItemView;
        synchronized (this) {
            this.f73112g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22226V0
    /* JADX INFO: renamed from: p0 */
    public final void mo28797p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f73004Z = interfaceC11571R0;
        synchronized (this) {
            this.f73112g0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22226V0
    /* JADX INFO: renamed from: q0 */
    public final void mo28798q0(float f10) {
        this.f73006b0 = f10;
        synchronized (this) {
            this.f73112g0 |= 32;
        }
        notifyPropertyChanged(C13449BR.sidePadding);
        m11684b0();
    }

    @Override // p829q8.AbstractC22226V0
    public final void setLabel(String str) {
        this.f73008d0 = str;
        synchronized (this) {
            this.f73112g0 |= 8;
        }
        notifyPropertyChanged(C13449BR.label);
        m11684b0();
    }

    @Override // p829q8.AbstractC22226V0
    public final void setPosition(int i10) {
        this.f73005a0 = i10;
        synchronized (this) {
            this.f73112g0 |= 2;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73112g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73112g0 = 64L;
        }
        m11684b0();
    }
}
