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

/* JADX INFO: renamed from: q8.pd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6066pd extends AbstractC6032nd implements b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f73217l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f73218m0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6066pd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomTextView) objArrC[1], null, (TintableImageView) objArrC[3], (TrackActionButton) objArrC[2]);
        this.f73218m0 = -1L;
        k(InterfaceC6171w0.class);
        this.f73072X.setTag(null);
        this.f73074Z.setTag(null);
        this.f73075a0.setTag(null);
        ((LinearLayout) objArrC[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73217l0 = new b(this, 1);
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
            this.f73218m0 |= 1;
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
            this.f73218m0 |= 512;
        }
        notifyPropertyChanged(BR.includedLayoutMargins);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046 A[PHI: r2
      0x0046: PHI (r2v1 long) = (r2v0 long), (r2v7 long), (r2v7 long) binds: [B:7:0x0029, B:15:0x003f, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f73218m0;
            this.f73218m0 = 0L;
        }
        boolean z10 = this.f73080f0;
        boolean z11 = this.f73084j0;
        boolean z12 = this.f73081g0;
        int i12 = this.f73078d0;
        InterfaceC6171w0 interfaceC6171w0 = this.f73082h0;
        boolean z13 = this.f73079e0;
        CollectionItemView collectionItemView = this.f73076b0;
        boolean z14 = this.f73085k0;
        float f10 = this.f73083i0;
        R0 r10 = this.f73077c0;
        if ((j10 & 3327) == 0) {
            i10 = 0;
        } else {
            if ((j10 & 2056) != 0) {
                j10 |= z12 ? 8192L : 4096L;
            }
            if ((j10 & 2056) == 0 || !z12) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j11 = j10 & 2560;
        if (j11 != 0) {
            int i13 = f10 == 0.0f ? 1 : 0;
            if (j11 != 0) {
                j10 |= i13 != 0 ? 32768L : 16384L;
            }
            i11 = i13 ^ 1;
        } else {
            i11 = 0;
        }
        if ((j10 & 2049) != 0) {
            interfaceC6171w0.p().i(this.f73072X, collectionItemView, false);
        }
        if ((j10 & 2048) != 0) {
            this.f73074Z.setOnClickListener(this.f73217l0);
        }
        if ((j10 & 2056) != 0) {
            this.f73074Z.setVisibility(i10);
        }
        if ((j10 & 2560) != 0) {
            G0.y(this.f73075a0, i11);
        }
        if ((j10 & 3327) != 0) {
            AbstractC3407a.a(this.f73075a0, collectionItemView, interfaceC6171w0, r10, z10, z12, z13, i12, z11, true, z14);
        }
    }

    @Override // p338q8.AbstractC6032nd
    public final void o0(boolean z10) {
        this.f73081g0 = z10;
        synchronized (this) {
            this.f73218m0 |= 8;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void p0(InterfaceC6171w0 interfaceC6171w0) {
        this.f73082h0 = interfaceC6171w0;
        synchronized (this) {
            this.f73218m0 |= 32;
        }
        notifyPropertyChanged(45);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void q0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f73076b0 = collectionItemView;
        synchronized (this) {
            this.f73218m0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void r0(R0 r10) {
        this.f73077c0 = r10;
        synchronized (this) {
            this.f73218m0 |= 1024;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void s0(boolean z10) {
        this.f73085k0 = z10;
        synchronized (this) {
            this.f73218m0 |= 128;
        }
        notifyPropertyChanged(BR.isAvailable);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void setPosition(int i10) {
        this.f73078d0 = i10;
        synchronized (this) {
            this.f73218m0 |= 16;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void t0(boolean z10) {
        this.f73080f0 = z10;
        synchronized (this) {
            this.f73218m0 |= 2;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.AbstractC6032nd
    public final void u0(boolean z10) {
        this.f73079e0 = z10;
        synchronized (this) {
            this.f73218m0 |= 64;
        }
        notifyPropertyChanged(BR.isItemSelected);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73218m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.AbstractC6032nd
    public final void v0(boolean z10) {
        this.f73084j0 = z10;
        synchronized (this) {
            this.f73218m0 |= 4;
        }
        notifyPropertyChanged(BR.isShowOffYourPlaylistMode);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73218m0 = 2048L;
        }
        b0();
    }
}
