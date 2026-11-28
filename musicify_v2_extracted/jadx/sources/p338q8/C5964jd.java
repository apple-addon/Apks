package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.jd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5964jd extends AbstractC5948id {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final ViewDataBinding.f f72737l0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final AbstractC5897fd f72738j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72739k0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f72737l0 = fVar;
        fVar.a(0, new String[]{"small_list_d_item"}, new int[]{1}, new int[]{R.layout.small_list_d_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5964jd(f fVar, View view) {
        super(fVar, view, null, null, null, null);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, f72737l0, null);
        this.f72739k0 = -1L;
        AbstractC5897fd abstractC5897fd = (AbstractC5897fd) objArrC[1];
        this.f72738j0 = abstractC5897fd;
        if (abstractC5897fd != null) {
            abstractC5897fd.l = this;
        }
        ((FrameLayout) objArrC[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72739k0 |= 1;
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
            this.f72739k0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72648f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72739k0 |= 4;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (196 == i10) {
            this.f72651i0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f72739k0 |= 8;
            }
            notifyPropertyChanged(BR.includedLayoutMargins);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f72649g0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72739k0 |= 16;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f72646d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72739k0 |= 32;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f72645c0 = (R0) obj;
            synchronized (this) {
                this.f72739k0 |= 64;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f72650h0 = (InterfaceC6171w0) obj;
            synchronized (this) {
                this.f72739k0 |= 128;
            }
            notifyPropertyChanged(45);
            b0();
            return true;
        }
        if (233 == i10) {
            this.f72647e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72739k0 |= 256;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(1, collectionItemView);
        this.f72644b0 = collectionItemView;
        synchronized (this) {
            this.f72739k0 |= 2;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72739k0;
            this.f72739k0 = 0L;
        }
        boolean z10 = this.f72648f0;
        float f10 = this.f72651i0;
        boolean z11 = this.f72649g0;
        int i10 = this.f72646d0;
        R0 r10 = this.f72645c0;
        InterfaceC6171w0 interfaceC6171w0 = this.f72650h0;
        boolean z12 = this.f72647e0;
        CollectionItemView collectionItemView = this.f72644b0;
        long j11 = 516 & j10;
        long j12 = 520 & j10;
        long j13 = 528 & j10;
        long j14 = j10 & 544;
        long j15 = j10 & 576;
        long j16 = j10 & 640;
        long j17 = j10 & 768;
        long j18 = j10 & 514;
        if (j13 != 0) {
            this.f72738j0.o0(z11);
        }
        if (j16 != 0) {
            this.f72738j0.q0(interfaceC6171w0);
        }
        if (j18 != 0) {
            this.f72738j0.r0(collectionItemView);
        }
        if (j15 != 0) {
            this.f72738j0.s0(r10);
        }
        if (j12 != 0) {
            this.f72738j0.t0(f10);
        }
        if (j11 != 0) {
            this.f72738j0.v0(z10);
        }
        if (j17 != 0) {
            this.f72738j0.w0(z12);
        }
        if (j14 != 0) {
            this.f72738j0.setPosition(i10);
        }
        this.f72738j0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72739k0 != 0) {
                    return true;
                }
                return this.f72738j0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72739k0 = 512L;
        }
        this.f72738j0.x();
        b0();
    }
}
