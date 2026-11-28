package p338q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.rd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6099rd extends AbstractC6083qd {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final ViewDataBinding.f f73388i0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final AbstractC5897fd f73389g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73390h0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(2);
        f73388i0 = fVar;
        fVar.a(0, new String[]{"small_list_d_item"}, new int[]{1}, new int[]{R.layout.small_list_d_item});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6099rd(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, f73388i0, null);
        this.f73390h0 = -1L;
        AbstractC5897fd abstractC5897fd = (AbstractC5897fd) objArrC[1];
        this.f73389g0 = abstractC5897fd;
        if (abstractC5897fd != null) {
            abstractC5897fd.l = this;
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
            this.f73390h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f73309b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73390h0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (254 == i10) {
            this.f73312e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73390h0 |= 4;
            }
            notifyPropertyChanged(BR.isShowOffYourPlaylistMode);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f73310c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73390h0 |= 8;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f73307Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73390h0 |= 16;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (37 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 == i10) {
            this.f73306Y = (R0) obj;
            synchronized (this) {
                this.f73390h0 |= 64;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f73311d0 = (InterfaceC6171w0) obj;
            synchronized (this) {
                this.f73390h0 |= 128;
            }
            notifyPropertyChanged(45);
            b0();
            return true;
        }
        if (233 == i10) {
            this.f73308a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73390h0 |= 256;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f73305X = collectionItemView;
            synchronized (this) {
                this.f73390h0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (206 != i10) {
            return false;
        }
        this.f73313f0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f73390h0 |= 512;
        }
        notifyPropertyChanged(BR.isAvailable);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73390h0;
            this.f73390h0 = 0L;
        }
        boolean z10 = this.f73309b0;
        boolean z11 = this.f73312e0;
        boolean z12 = this.f73310c0;
        int i10 = this.f73307Z;
        R0 r10 = this.f73306Y;
        InterfaceC6171w0 interfaceC6171w0 = this.f73311d0;
        boolean z13 = this.f73308a0;
        CollectionItemView collectionItemView = this.f73305X;
        boolean z14 = this.f73313f0;
        long j11 = 1026 & j10;
        long j12 = 1028 & j10;
        long j13 = j10 & 1040;
        long j14 = j10 & 1088;
        long j15 = j10 & 1152;
        long j16 = j10 & 1280;
        long j17 = j10 & 1025;
        long j18 = j10 & 1536;
        if ((j10 & 1032) != 0) {
            this.f73389g0.o0(z12);
        }
        if ((j10 & 1024) != 0) {
            this.f73389g0.p0(ViewDataBinding.p(this.f30564d, R.color.background_color_layer1));
            this.f73389g0.t0(this.f30564d.getResources().getDimension(R.dimen.margin_24));
        }
        if (j15 != 0) {
            this.f73389g0.q0(interfaceC6171w0);
        }
        if (j17 != 0) {
            this.f73389g0.r0(collectionItemView);
        }
        if (j14 != 0) {
            this.f73389g0.s0(r10);
        }
        if (j11 != 0) {
            this.f73389g0.v0(z10);
        }
        if (j16 != 0) {
            this.f73389g0.w0(z13);
        }
        if (j18 != 0) {
            this.f73389g0.u0(z14);
        }
        if (j12 != 0) {
            this.f73389g0.x0(z11);
        }
        if (j13 != 0) {
            this.f73389g0.setPosition(i10);
        }
        this.f73389g0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73390h0 != 0) {
                    return true;
                }
                return this.f73389g0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73390h0 = 1024L;
        }
        this.f73389g0.x();
        b0();
    }
}
