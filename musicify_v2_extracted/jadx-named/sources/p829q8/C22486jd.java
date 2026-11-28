package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.jd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22486jd extends AbstractC22468id {

    /* JADX INFO: renamed from: l0 */
    public static final ViewDataBinding.C8869f f74445l0;

    /* JADX INFO: renamed from: j0 */
    public final AbstractC22414fd f74446j0;

    /* JADX INFO: renamed from: k0 */
    public long f74447k0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f74445l0 = c8869f;
        c8869f.m11700a(0, new String[]{"small_list_d_item"}, new int[]{1}, new int[]{R.layout.small_list_d_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22486jd(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, null, null, null, null);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, f74445l0, null);
        this.f74447k0 = -1L;
        AbstractC22414fd abstractC22414fd = (AbstractC22414fd) objArrM11671C[1];
        this.f74446j0 = abstractC22414fd;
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
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74447k0 |= 1;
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
            this.f74447k0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f74356f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74447k0 |= 4;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (196 == i10) {
            this.f74359i0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f74447k0 |= 8;
            }
            notifyPropertyChanged(C13449BR.includedLayoutMargins);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f74357g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74447k0 |= 16;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74354d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74447k0 |= 32;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74353c0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74447k0 |= 64;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f74358h0 = (InterfaceC22696w0) obj;
            synchronized (this) {
                this.f74447k0 |= 128;
            }
            notifyPropertyChanged(45);
            m11684b0();
            return true;
        }
        if (233 == i10) {
            this.f74355e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f74447k0 |= 256;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(1, collectionItemView);
        this.f74352b0 = collectionItemView;
        synchronized (this) {
            this.f74447k0 |= 2;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74447k0;
            this.f74447k0 = 0L;
        }
        boolean z10 = this.f74356f0;
        float f10 = this.f74359i0;
        boolean z11 = this.f74357g0;
        int i10 = this.f74354d0;
        InterfaceC11571R0 interfaceC11571R0 = this.f74353c0;
        InterfaceC22696w0 interfaceC22696w0 = this.f74358h0;
        boolean z12 = this.f74355e0;
        CollectionItemView collectionItemView = this.f74352b0;
        long j11 = 516 & j10;
        long j12 = 520 & j10;
        long j13 = 528 & j10;
        long j14 = j10 & 544;
        long j15 = j10 & 576;
        long j16 = j10 & 640;
        long j17 = j10 & 768;
        long j18 = j10 & 514;
        if (j13 != 0) {
            this.f74446j0.mo28901o0(z11);
        }
        if (j16 != 0) {
            this.f74446j0.mo28903q0(interfaceC22696w0);
        }
        if (j18 != 0) {
            this.f74446j0.mo28904r0(collectionItemView);
        }
        if (j15 != 0) {
            this.f74446j0.mo28905s0(interfaceC11571R0);
        }
        if (j12 != 0) {
            this.f74446j0.mo28906t0(f10);
        }
        if (j11 != 0) {
            this.f74446j0.mo28908v0(z10);
        }
        if (j17 != 0) {
            this.f74446j0.mo28909w0(z12);
        }
        if (j14 != 0) {
            this.f74446j0.setPosition(i10);
        }
        this.f74446j0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74447k0 != 0) {
                    return true;
                }
                return this.f74446j0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74447k0 = 512L;
        }
        this.f74446j0.mo11697x();
        m11684b0();
    }
}
