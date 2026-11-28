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

/* JADX INFO: renamed from: q8.K6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22046K6 extends AbstractC22029J6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f72046h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f72047i0;

    /* JADX INFO: renamed from: j0 */
    public long f72048j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22046K6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[4], (RelativeLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[5], (LinearLayout) objArrM11671C[2]);
        this.f72048j0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71962X.setTag(null);
        this.f71963Y.setTag(null);
        this.f71964Z.setTag(null);
        this.f71965a0.setTag(null);
        this.f71966b0.setTag(null);
        this.f71967c0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72046h0 = new ViewOnClickListenerC6669b(this, 2);
        this.f72047i0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f72048j0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72048j0 |= 16;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f72048j0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f71971g0;
            CollectionItemView collectionItemView = this.f71968d0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2734x(view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f71971g0;
        CollectionItemView collectionItemView2 = this.f71968d0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo2734x(view, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (92 == i10) {
            mo28660o0((CollectionItemView) obj);
            return true;
        }
        if (250 != i10) {
            if (95 != i10) {
                return false;
            }
            mo28661p0((InterfaceC11571R0) obj);
            return true;
        }
        this.f71969e0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f72048j0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isSeeAllInvisible);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        String string;
        int i10;
        boolean zM28619j;
        boolean z10;
        synchronized (this) {
            j10 = this.f72048j0;
            this.f72048j0 = 0L;
        }
        int i11 = this.f71970f0;
        CollectionItemView collectionItemView = this.f71968d0;
        boolean z11 = this.f71969e0;
        int i12 = 0;
        if ((83 & j10) != 0) {
            long j13 = j10 & 81;
            if (j13 != 0) {
                String title = collectionItemView != null ? collectionItemView.getTitle() : null;
                j11 = 0;
                j12 = 65;
                string = this.f71963Y.getResources().getString(R.string.ax_section_title_heading, title);
                boolean z12 = title == null;
                if (j13 != 0) {
                    j10 |= z12 ? 1024L : 512L;
                }
                if (z12) {
                    i10 = 8;
                }
                if ((j10 & j12) != j11) {
                    zM28619j = C21972G0.m28619j(collectionItemView);
                } else {
                    zM28619j = false;
                }
            } else {
                j11 = 0;
                j12 = 65;
                string = null;
            }
            i10 = 0;
            if ((j10 & j12) != j11) {
                zM28619j = C21972G0.m28619j(collectionItemView);
            } else {
                zM28619j = false;
            }
        } else {
            j11 = 0;
            j12 = 65;
            string = null;
            i10 = 0;
            zM28619j = false;
        }
        long j14 = j10 & 101;
        if (j14 != j11 && j14 != j11) {
            j10 = z11 ? j10 | 4096 : j10 | 2048;
        }
        if ((j10 & 2048) == j11) {
            z10 = false;
        } else {
            if ((collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        long j15 = j10 & 101;
        if (j15 != j11) {
            boolean z13 = z11 ? true : z10;
            if (j15 != j11) {
                j10 |= z13 ? 256L : 128L;
            }
            if (z13) {
                i12 = 8;
            }
        }
        int i13 = i12;
        if ((67 & j10) != j11) {
            this.f31023k.mo11711p().mo16523a(i11, this.f71962X, collectionItemView);
        }
        if ((j10 & 81) != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f71963Y.setContentDescription(string);
            }
            this.f71965a0.setVisibility(i10);
            this.f71967c0.setVisibility(i10);
        }
        if ((j10 & j12) != j11) {
            this.f31023k.mo11711p().m28828G(this.f71963Y, collectionItemView, zM28619j);
            C2178f.m3550b(this.f71963Y, this.f72047i0, zM28619j);
            this.f31023k.mo11711p().m28832L(this.f71964Z, collectionItemView);
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            RelativeLayout relativeLayout = this.f71965a0;
            c22245w2Mo11711p.mo17205u(relativeLayout, relativeLayout.getResources().getDimension(R.dimen.endMargin), 0.0f, collectionItemView, 0);
            this.f31023k.mo11711p().mo16511l(this.f71966b0, collectionItemView);
        }
        if ((j10 & 101) != j11) {
            this.f71964Z.setVisibility(i13);
        }
        if ((j10 & 64) != j11) {
            this.f71966b0.setOnClickListener(this.f72046h0);
            this.f71966b0.setVisibility(8);
            C22245W2 c22245w2Mo11711p2 = this.f31023k.mo11711p();
            LinearLayout linearLayout = this.f71967c0;
            c22245w2Mo11711p2.mo17205u(linearLayout, 0.0f, linearLayout.getResources().getDimension(R.dimen.endMargin), null, 0);
        }
    }

    @Override // p829q8.AbstractC22029J6
    /* JADX INFO: renamed from: o0 */
    public final void mo28660o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f71968d0 = collectionItemView;
        synchronized (this) {
            this.f72048j0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22029J6
    /* JADX INFO: renamed from: p0 */
    public final void mo28661p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f71971g0 = interfaceC11571R0;
        synchronized (this) {
            this.f72048j0 |= 8;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22029J6
    public final void setPosition(int i10) {
        this.f71970f0 = i10;
        synchronized (this) {
            this.f72048j0 |= 2;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72048j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72048j0 = 64L;
        }
        m11684b0();
    }
}
