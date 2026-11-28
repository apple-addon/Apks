package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.pd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22590pd extends AbstractC22556nd implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f74925l0;

    /* JADX INFO: renamed from: m0 */
    public long f74926m0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22590pd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[1], null, (TintableImageView) objArrM11671C[3], (TrackActionButton) objArrM11671C[2]);
        this.f74926m0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74780X.setTag(null);
        this.f74782Z.setTag(null);
        this.f74783a0.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74925l0 = new ViewOnClickListenerC6669b(this, 1);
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
            this.f74926m0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74785c0;
        int i11 = this.f74786d0;
        CollectionItemView collectionItemView = this.f74784b0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo15846s(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            mo29004t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (254 == i10) {
            mo29006v0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo28999o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (45 == i10) {
            mo29000p0((InterfaceC22696w0) obj);
            return true;
        }
        if (233 == i10) {
            mo29005u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (92 == i10) {
            mo29001q0((CollectionItemView) obj);
            return true;
        }
        if (206 == i10) {
            mo29003s0(((Boolean) obj).booleanValue());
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
            mo29002r0((InterfaceC11571R0) obj);
            return true;
        }
        this.f74791i0 = ((Float) obj).floatValue();
        synchronized (this) {
            this.f74926m0 |= 512;
        }
        notifyPropertyChanged(C13449BR.includedLayoutMargins);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046 A[PHI: r2
      0x0046: PHI (r2v1 long) = (r2v0 long), (r2v7 long), (r2v7 long) binds: [B:7:0x0029, B:15:0x003f, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.f74926m0;
            this.f74926m0 = 0L;
        }
        boolean z10 = this.f74788f0;
        boolean z11 = this.f74792j0;
        boolean z12 = this.f74789g0;
        int i12 = this.f74786d0;
        InterfaceC22696w0 interfaceC22696w0 = this.f74790h0;
        boolean z13 = this.f74787e0;
        CollectionItemView collectionItemView = this.f74784b0;
        boolean z14 = this.f74793k0;
        float f10 = this.f74791i0;
        InterfaceC11571R0 interfaceC11571R0 = this.f74785c0;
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
            interfaceC22696w0.mo11711p().mo24259i(this.f74780X, collectionItemView, false);
        }
        if ((j10 & 2048) != 0) {
            this.f74782Z.setOnClickListener(this.f74925l0);
        }
        if ((j10 & 2056) != 0) {
            this.f74782Z.setVisibility(i10);
        }
        if ((j10 & 2560) != 0) {
            C21972G0.m28634y(this.f74783a0, i11);
        }
        if ((j10 & 3327) != 0) {
            AbstractC11598a.m15881a(this.f74783a0, collectionItemView, interfaceC22696w0, interfaceC11571R0, z10, z12, z13, i12, z11, true, z14);
        }
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: o0 */
    public final void mo28999o0(boolean z10) {
        this.f74789g0 = z10;
        synchronized (this) {
            this.f74926m0 |= 8;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: p0 */
    public final void mo29000p0(InterfaceC22696w0 interfaceC22696w0) {
        this.f74790h0 = interfaceC22696w0;
        synchronized (this) {
            this.f74926m0 |= 32;
        }
        notifyPropertyChanged(45);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: q0 */
    public final void mo29001q0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f74784b0 = collectionItemView;
        synchronized (this) {
            this.f74926m0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: r0 */
    public final void mo29002r0(InterfaceC11571R0 interfaceC11571R0) {
        this.f74785c0 = interfaceC11571R0;
        synchronized (this) {
            this.f74926m0 |= 1024;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: s0 */
    public final void mo29003s0(boolean z10) {
        this.f74793k0 = z10;
        synchronized (this) {
            this.f74926m0 |= 128;
        }
        notifyPropertyChanged(C13449BR.isAvailable);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    public final void setPosition(int i10) {
        this.f74786d0 = i10;
        synchronized (this) {
            this.f74926m0 |= 16;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: t0 */
    public final void mo29004t0(boolean z10) {
        this.f74788f0 = z10;
        synchronized (this) {
            this.f74926m0 |= 2;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: u0 */
    public final void mo29005u0(boolean z10) {
        this.f74787e0 = z10;
        synchronized (this) {
            this.f74926m0 |= 64;
        }
        notifyPropertyChanged(C13449BR.isItemSelected);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74926m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: v0 */
    public final void mo29006v0(boolean z10) {
        this.f74792j0 = z10;
        synchronized (this) {
            this.f74926m0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isShowOffYourPlaylistMode);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74926m0 = 2048L;
        }
        m11684b0();
    }
}
