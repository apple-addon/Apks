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

/* JADX INFO: renamed from: q8.od */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22573od extends AbstractC22556nd implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f74860l0;

    /* JADX INFO: renamed from: m0 */
    public long f74861m0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22573od(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[1], (TintableImageView) objArrM11671C[3], null, (TrackActionButton) objArrM11671C[2]);
        this.f74861m0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74780X.setTag(null);
        this.f74781Y.setTag(null);
        this.f74783a0.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74860l0 = new ViewOnClickListenerC6669b(this, 1);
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
            this.f74861m0 |= 1;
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
            this.f74861m0 |= 512;
        }
        notifyPropertyChanged(C13449BR.includedLayoutMargins);
        m11684b0();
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        int i11;
        long j11;
        int i12;
        int i13;
        long j12;
        synchronized (this) {
            j10 = this.f74861m0;
            this.f74861m0 = 0L;
        }
        boolean z10 = this.f74788f0;
        boolean z11 = this.f74792j0;
        boolean z12 = this.f74789g0;
        int i14 = this.f74786d0;
        InterfaceC22696w0 interfaceC22696w0 = this.f74790h0;
        boolean z13 = this.f74787e0;
        CollectionItemView collectionItemView = this.f74784b0;
        boolean z14 = this.f74793k0;
        float f10 = this.f74791i0;
        InterfaceC11571R0 interfaceC11571R0 = this.f74785c0;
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
                this.f74780X.setVisibility(i11);
                this.f74790h0.mo11711p().mo24259i(this.f74780X, collectionItemView, true);
            }
            if ((j10 & 2048) != 0) {
                this.f74781Y.setOnClickListener(this.f74860l0);
            }
            if ((j10 & 2056) != 0) {
                this.f74781Y.setVisibility(i10);
            }
            if ((j10 & 2560) != 0) {
                C21972G0.m28634y(this.f74783a0, i12);
            }
            if ((j10 & j13) != 0) {
                AbstractC11598a.m15881a(this.f74783a0, collectionItemView, interfaceC22696w0, interfaceC11571R0, z10, z12, z13, i14, z11, true, z14);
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
            this.f74780X.setVisibility(i11);
            this.f74790h0.mo11711p().mo24259i(this.f74780X, collectionItemView, true);
        }
        if ((j10 & 2048) != 0) {
            this.f74781Y.setOnClickListener(this.f74860l0);
        }
        if ((j10 & 2056) != 0) {
            this.f74781Y.setVisibility(i10);
        }
        if ((j10 & 2560) != 0) {
            C21972G0.m28634y(this.f74783a0, i12);
        }
        if ((j10 & j13) != 0) {
            AbstractC11598a.m15881a(this.f74783a0, collectionItemView, interfaceC22696w0, interfaceC11571R0, z10, z12, z13, i14, z11, true, z14);
        }
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: o0 */
    public final void mo28999o0(boolean z10) {
        this.f74789g0 = z10;
        synchronized (this) {
            this.f74861m0 |= 8;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: p0 */
    public final void mo29000p0(InterfaceC22696w0 interfaceC22696w0) {
        this.f74790h0 = interfaceC22696w0;
        synchronized (this) {
            this.f74861m0 |= 32;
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
            this.f74861m0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: r0 */
    public final void mo29002r0(InterfaceC11571R0 interfaceC11571R0) {
        this.f74785c0 = interfaceC11571R0;
        synchronized (this) {
            this.f74861m0 |= 1024;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: s0 */
    public final void mo29003s0(boolean z10) {
        this.f74793k0 = z10;
        synchronized (this) {
            this.f74861m0 |= 128;
        }
        notifyPropertyChanged(C13449BR.isAvailable);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    public final void setPosition(int i10) {
        this.f74786d0 = i10;
        synchronized (this) {
            this.f74861m0 |= 16;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: t0 */
    public final void mo29004t0(boolean z10) {
        this.f74788f0 = z10;
        synchronized (this) {
            this.f74861m0 |= 2;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22556nd
    /* JADX INFO: renamed from: u0 */
    public final void mo29005u0(boolean z10) {
        this.f74787e0 = z10;
        synchronized (this) {
            this.f74861m0 |= 64;
        }
        notifyPropertyChanged(C13449BR.isItemSelected);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74861m0 != 0;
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
            this.f74861m0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isShowOffYourPlaylistMode);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74861m0 = 2048L;
        }
        m11684b0();
    }
}
