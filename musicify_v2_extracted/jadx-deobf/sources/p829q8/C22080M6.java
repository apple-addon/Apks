package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.M6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22080M6 extends AbstractC22063L6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f72232h0;

    /* JADX INFO: renamed from: i0 */
    public long f72233i0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22080M6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[4], (RelativeLayout) objArrM11671C[0], (LinearLayout) objArrM11671C[2]);
        this.f72233i0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72131X.setTag(null);
        this.f72132Y.setTag(null);
        this.f72133Z.setTag(null);
        this.f72134a0.setTag(null);
        this.f72135b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72232h0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72233i0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72233i0 |= 32;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f72233i0 |= 64;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72139f0;
        CollectionItemView collectionItemView = this.f72136c0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2734x(view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72138e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72233i0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f72136c0 = collectionItemView;
            synchronized (this) {
                this.f72233i0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (250 == i10) {
            this.f72137d0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72233i0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isSeeAllInvisible);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f72139f0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f72233i0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f72140g0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f72233i0 |= 16;
        }
        notifyPropertyChanged(C13449BR.hideSeparatorItemAtPosition);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032 A[PHI: r2
      0x0032: PHI (r2v1 long) = (r2v0 long), (r2v15 long) binds: [B:7:0x001c, B:16:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        int i11;
        boolean zM28619j;
        String string;
        boolean z10;
        long j12;
        int i12;
        int i13;
        synchronized (this) {
            j10 = this.f72233i0;
            this.f72233i0 = 0L;
        }
        int i14 = this.f72138e0;
        CollectionItemView collectionItemView = this.f72136c0;
        boolean z11 = this.f72137d0;
        int i15 = this.f72140g0;
        long j13 = j10 & 146;
        int i16 = 0;
        if (j13 == 0) {
            i10 = 0;
        } else {
            boolean z12 = i14 == i15;
            if (j13 != 0) {
                j10 |= z12 ? 512L : 256L;
            }
            if (z12) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        long j14 = j10 & 161;
        if (j14 != 0) {
            zM28619j = (j10 & 129) != 0 ? C21972G0.m28619j(collectionItemView) : false;
            String title = collectionItemView != null ? collectionItemView.getTitle() : null;
            j11 = 0;
            string = this.f72132Y.getResources().getString(R.string.ax_section_title_heading, title);
            boolean z13 = title == null;
            if (j14 != 0) {
                j10 |= z13 ? 8192L : 4096L;
            }
            i11 = z13 ? 8 : 0;
        } else {
            j11 = 0;
            i11 = 0;
            zM28619j = false;
            string = null;
        }
        long j15 = j10 & 197;
        if (j15 != j11 && j15 != j11) {
            j10 = z11 ? j10 | 32768 : j10 | 16384;
        }
        if ((j10 & 16384) == j11) {
            z10 = false;
        } else {
            if ((collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        long j16 = j10 & 197;
        if (j16 != j11) {
            boolean z14 = z11 ? true : z10;
            if (j16 != j11) {
                j10 |= z14 ? 2048L : 1024L;
            }
            i16 = z14 ? 8 : 0;
        }
        if ((j10 & 146) != j11) {
            this.f72131X.setVisibility(i10);
        }
        if ((j10 & 129) != j11) {
            InterfaceC22696w0 interfaceC22696w0 = (InterfaceC22696w0) this.f31023k;
            View view = this.f72131X;
            boolean z15 = zM28619j;
            long j17 = j10;
            i12 = R.dimen.endMargin;
            i13 = i16;
            j12 = j17;
            C21972G0.m28622m(interfaceC22696w0, view, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            this.f31023k.mo11711p().m28828G(this.f72132Y, collectionItemView, z15);
            C2178f.m3550b(this.f72132Y, this.f72232h0, z15);
            this.f31023k.mo11711p().m28832L(this.f72133Z, collectionItemView);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            RelativeLayout relativeLayout = this.f72134a0;
            c22245w2Mo11711p.mo17205u(relativeLayout, relativeLayout.getResources().getDimension(i12), 0.0f, collectionItemView, 0);
        } else {
            j12 = j10;
            i12 = R.dimen.endMargin;
            i13 = i16;
        }
        if ((j12 & 161) != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f72132Y.setContentDescription(string);
            }
            this.f72134a0.setVisibility(i11);
            this.f72135b0.setVisibility(i11);
        }
        if ((j12 & 197) != j11) {
            this.f72133Z.setVisibility(i13);
        }
        if ((j12 & 128) != j11) {
            C22245W2 c22245w2Mo11711p2 = this.f31023k.mo11711p();
            LinearLayout linearLayout = this.f72135b0;
            c22245w2Mo11711p2.mo17205u(linearLayout, 0.0f, linearLayout.getResources().getDimension(i12), null, 0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72233i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72233i0 = 128L;
        }
        m11684b0();
    }
}
