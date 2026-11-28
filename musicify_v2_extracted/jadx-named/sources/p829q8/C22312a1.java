package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22312a1 extends AbstractC22294Z0 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: g0 */
    public final LinearLayout f73501g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f73502h0;

    /* JADX INFO: renamed from: i0 */
    public long f73503i0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22312a1(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (CustomTextButton) objArrM11671C[1], (CustomTextView) objArrM11671C[2]);
        this.f73503i0 = -1L;
        this.f73375X.setTag(null);
        this.f73376Y.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f73501g0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73502h0 = new ViewOnClickListenerC6669b(this, 1);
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
            this.f73503i0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73378a0;
        int i11 = this.f73379b0;
        CollectionItemView collectionItemView = this.f73377Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (52 == i10) {
            this.f73382e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73503i0 |= 2;
            }
            notifyPropertyChanged(52);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73379b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73503i0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f73378a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73503i0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (422 == i10) {
            this.f73383f0 = (String) obj;
            synchronized (this) {
                this.f73503i0 |= 16;
            }
            notifyPropertyChanged(C13449BR.subText);
            m11684b0();
            return true;
        }
        if (400 == i10) {
            this.f73381d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73503i0 |= 32;
            }
            notifyPropertyChanged(C13449BR.sidePadding);
            m11684b0();
            return true;
        }
        if (441 == i10) {
            this.f73380c0 = (String) obj;
            synchronized (this) {
                this.f73503i0 |= 64;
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
        this.f73377Z = collectionItemView;
        synchronized (this) {
            this.f73503i0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035 A[PHI: r2
      0x0035: PHI (r2v1 long) = (r2v0 long), (r2v9 long) binds: [B:7:0x001c, B:16:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f73503i0;
            this.f73503i0 = 0L;
        }
        int i11 = this.f73382e0;
        String str = this.f73383f0;
        int i12 = this.f73381d0;
        String str2 = this.f73380c0;
        CollectionItemView collectionItemView = this.f73377Z;
        long j11 = j10 & 144;
        boolean z10 = false;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z11 = str != null;
            if (j11 != 0) {
                j10 |= z11 ? 2048L : 1024L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = j10 & 193;
        if (j12 != 0) {
            boolean z12 = str2 != null;
            if (j12 != 0) {
                j10 = z12 ? j10 | 512 : j10 | 256;
            }
            z10 = z12;
        }
        String label = ((j10 & 256) == 0 || collectionItemView == null) ? null : collectionItemView.getLabel();
        long j13 = 193 & j10;
        if (j13 == 0) {
            str2 = null;
        } else if (!z10) {
            str2 = label;
        }
        if ((128 & j10) != 0) {
            C21972G0.m28633x(this.f73375X);
            this.f73375X.setOnClickListener(this.f73502h0);
            C21972G0.m28633x(this.f73376Y);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f73375X, str2);
        }
        if ((j10 & 144) != 0) {
            C2177e.m3548a(this.f73376Y, str);
            this.f73376Y.setVisibility(i10);
        }
        if ((160 & j10) != 0) {
            float f10 = i12;
            C2178f.m3553e(this.f73501g0, f10);
            C2178f.m3552d(this.f73501g0, f10);
        }
        if ((j10 & 130) != 0) {
            C2178f.m3551c(this.f73501g0, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73503i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73503i0 = 128L;
        }
        m11684b0();
    }
}
