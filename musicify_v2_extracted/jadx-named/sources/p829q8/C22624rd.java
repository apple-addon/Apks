package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.rd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22624rd extends AbstractC22607qd {

    /* JADX INFO: renamed from: i0 */
    public static final ViewDataBinding.C8869f f75096i0;

    /* JADX INFO: renamed from: g0 */
    public final AbstractC22414fd f75097g0;

    /* JADX INFO: renamed from: h0 */
    public long f75098h0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f75096i0 = c8869f;
        c8869f.m11700a(0, new String[]{"small_list_d_item"}, new int[]{1}, new int[]{R.layout.small_list_d_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22624rd(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, f75096i0, null);
        this.f75098h0 = -1L;
        AbstractC22414fd abstractC22414fd = (AbstractC22414fd) objArrM11671C[1];
        this.f75097g0 = abstractC22414fd;
        if (abstractC22414fd != null) {
            abstractC22414fd.f31024l = this;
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
            this.f75098h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f75017b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75098h0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (254 == i10) {
            this.f75020e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75098h0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isShowOffYourPlaylistMode);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f75018c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75098h0 |= 8;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f75015Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f75098h0 |= 16;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (37 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f75014Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f75098h0 |= 64;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f75019d0 = (InterfaceC22696w0) obj;
            synchronized (this) {
                this.f75098h0 |= 128;
            }
            notifyPropertyChanged(45);
            m11684b0();
            return true;
        }
        if (233 == i10) {
            this.f75016a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f75098h0 |= 256;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f75013X = collectionItemView;
            synchronized (this) {
                this.f75098h0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (206 != i10) {
            return false;
        }
        this.f75021f0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f75098h0 |= 512;
        }
        notifyPropertyChanged(C13449BR.isAvailable);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75098h0;
            this.f75098h0 = 0L;
        }
        boolean z10 = this.f75017b0;
        boolean z11 = this.f75020e0;
        boolean z12 = this.f75018c0;
        int i10 = this.f75015Z;
        InterfaceC11571R0 interfaceC11571R0 = this.f75014Y;
        InterfaceC22696w0 interfaceC22696w0 = this.f75019d0;
        boolean z13 = this.f75016a0;
        CollectionItemView collectionItemView = this.f75013X;
        boolean z14 = this.f75021f0;
        long j11 = 1026 & j10;
        long j12 = 1028 & j10;
        long j13 = j10 & 1040;
        long j14 = j10 & 1088;
        long j15 = j10 & 1152;
        long j16 = j10 & 1280;
        long j17 = j10 & 1025;
        long j18 = j10 & 1536;
        if ((j10 & 1032) != 0) {
            this.f75097g0.mo28901o0(z12);
        }
        if ((j10 & 1024) != 0) {
            this.f75097g0.mo28902p0(ViewDataBinding.m11677p(this.f31017d, R.color.background_color_layer1));
            this.f75097g0.mo28906t0(this.f31017d.getResources().getDimension(R.dimen.margin_24));
        }
        if (j15 != 0) {
            this.f75097g0.mo28903q0(interfaceC22696w0);
        }
        if (j17 != 0) {
            this.f75097g0.mo28904r0(collectionItemView);
        }
        if (j14 != 0) {
            this.f75097g0.mo28905s0(interfaceC11571R0);
        }
        if (j11 != 0) {
            this.f75097g0.mo28908v0(z10);
        }
        if (j16 != 0) {
            this.f75097g0.mo28909w0(z13);
        }
        if (j18 != 0) {
            this.f75097g0.mo28907u0(z14);
        }
        if (j12 != 0) {
            this.f75097g0.mo28910x0(z11);
        }
        if (j13 != 0) {
            this.f75097g0.setPosition(i10);
        }
        this.f75097g0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75098h0 != 0) {
                    return true;
                }
                return this.f75097g0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75098h0 = 1024L;
        }
        this.f75097g0.mo11697x();
        m11684b0();
    }
}
