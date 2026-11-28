package p338q8;

import U8.b;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.od, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6049od extends AbstractC6032nd implements b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f73152l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f73153m0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6049od(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomTextView) objArrC[1], (TintableImageView) objArrC[3], null, (TrackActionButton) objArrC[2]);
        this.f73153m0 = -1L;
        k(InterfaceC6171w0.class);
        this.f73072X.setTag(null);
        this.f73073Y.setTag(null);
        this.f73075a0.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73152l0 = new b(this, 1);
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
            this.f73153m0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f73077c0;
        int i11 = this.f73078d0;
        CollectionItemView collectionItemView = this.f73076b0;
        if (r10 != null) {
            r10.s(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (254 == i10) {
            v0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (45 == i10) {
            p0((InterfaceC6171w0) obj);
            return true;
        }
        if (233 == i10) {
            u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (92 == i10) {
            q0((CollectionItemView) obj);
            return true;
        }
        if (206 == i10) {
            s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (259 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (196 != i10) {
            if (95 != i10) {
                return false;
            }
            r0((R0) obj);
            return true;
        }
        this.f73083i0 = ((Float) obj).floatValue();
        synchronized (this) {
            this.f73153m0 |= 512;
        }
        notifyPropertyChanged(BR.includedLayoutMargins);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:45:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        long j11;
        int i12;
        int i13;
        long j12;
        synchronized (this) {
            j10 = this.f73153m0;
            this.f73153m0 = 0L;
        }
        boolean z10 = this.f73080f0;
        boolean z11 = this.f73084j0;
        boolean z12 = this.f73081g0;
        int i14 = this.f73078d0;
        InterfaceC6171w0 interfaceC6171w0 = this.f73082h0;
        boolean z13 = this.f73079e0;
        CollectionItemView collectionItemView = this.f73076b0;
        boolean z14 = this.f73085k0;
        float f10 = this.f73083i0;
        R0 r10 = this.f73077c0;
        long j13 = 3327;
        if ((j10 & 3327) != 0) {
            if ((j10 & 2056) != 0) {
                j10 |= z12 ? 8192L : 4096L;
            }
            int i15 = ((j10 & 2056) == 0 || !z12) ? 0 : 8;
            long j14 = j10 & 2049;
            if (j14 != 0) {
                boolean z15 = (collectionItemView != null ? collectionItemView.getContentType() : 0) == 1;
                if (j14 != 0) {
                    j10 |= z15 ? 131072L : 65536L;
                }
                i11 = z15 ? 0 : 8;
                j13 = 3327;
                i10 = i15;
            } else {
                i10 = i15;
            }
            j11 = j10 & 2560;
            if (j11 != 0) {
                if (f10 == 0.0f) {
                    i13 = 1;
                } else {
                    i13 = 0;
                }
                if (j11 != 0) {
                    if (i13 != 0) {
                        j12 = 32768;
                    } else {
                        j12 = 16384;
                    }
                    j10 |= j12;
                }
                i12 = i13 ^ 1;
            } else {
                i12 = 0;
            }
            if ((j10 & 2049) != 0) {
                this.f73072X.setVisibility(i11);
                this.f73082h0.p().i(this.f73072X, collectionItemView, true);
            }
            if ((j10 & 2048) != 0) {
                this.f73073Y.setOnClickListener(this.f73152l0);
            }
            if ((j10 & 2056) != 0) {
                this.f73073Y.setVisibility(i10);
            }
            if ((j10 & 2560) != 0) {
                G0.y(this.f73075a0, i12);
            }
            if ((j10 & j13) != 0) {
                AbstractC3407a.a(this.f73075a0, collectionItemView, interfaceC6171w0, r10, z10, z12, z13, i14, z11, true, z14);
            }
        }
        i10 = 0;
        i11 = 0;
        j11 = j10 & 2560;
        if (j11 != 0) {
            if (f10 == 0.0f) {
                i13 = 1;
            } else {
                i13 = 0;
            }
            if (j11 != 0) {
                if (i13 != 0) {
                    j12 = 32768;
                } else {
                    j12 = 16384;
                }
                j10 |= j12;
            }
            i12 = i13 ^ 1;
        } else {
            i12 = 0;
        }
        if ((j10 & 2049) != 0) {
            this.f73072X.setVisibility(i11);
            this.f73082h0.p().i(this.f73072X, collectionItemView, true);
        }
        if ((j10 & 2048) != 0) {
            this.f73073Y.setOnClickListener(this.f73152l0);
        }
        if ((j10 & 2056) != 0) {
            this.f73073Y.setVisibility(i10);
        }
        if ((j10 & 2560) != 0) {
            G0.y(this.f73075a0, i12);
        }
        if ((j10 & j13) != 0) {
            AbstractC3407a.a(this.f73075a0, collectionItemView, interfaceC6171w0, r10, z10, z12, z13, i14, z11, true, z14);
        }
    }

    @Override // p338q8.AbstractC6032nd
    public final void o0(boolean z10) {
        this.f73081g0 = z10;
        synchronized (this) {
            this.f73153m0 |= 8;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void p0(InterfaceC6171w0 interfaceC6171w0) {
        this.f73082h0 = interfaceC6171w0;
        synchronized (this) {
            this.f73153m0 |= 32;
        }
        notifyPropertyChanged(45);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void q0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f73076b0 = collectionItemView;
        synchronized (this) {
            this.f73153m0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void r0(R0 r10) {
        this.f73077c0 = r10;
        synchronized (this) {
            this.f73153m0 |= 1024;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void s0(boolean z10) {
        this.f73085k0 = z10;
        synchronized (this) {
            this.f73153m0 |= 128;
        }
        notifyPropertyChanged(BR.isAvailable);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void setPosition(int i10) {
        this.f73078d0 = i10;
        synchronized (this) {
            this.f73153m0 |= 16;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void t0(boolean z10) {
        this.f73080f0 = z10;
        synchronized (this) {
            this.f73153m0 |= 2;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void u0(boolean z10) {
        this.f73079e0 = z10;
        synchronized (this) {
            this.f73153m0 |= 64;
        }
        notifyPropertyChanged(BR.isItemSelected);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73153m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.AbstractC6032nd
    public final void v0(boolean z10) {
        this.f73084j0 = z10;
        synchronized (this) {
            this.f73153m0 |= 4;
        }
        notifyPropertyChanged(BR.isShowOffYourPlaylistMode);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73153m0 = 2048L;
        }
        b0();
    }
}
