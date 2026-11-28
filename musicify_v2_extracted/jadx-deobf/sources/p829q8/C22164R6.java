package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.R6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22164R6 extends AbstractC22148Q6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: i0 */
    public static final SparseIntArray f72706i0;

    /* JADX INFO: renamed from: e0 */
    public final RelativeLayout f72707e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f72708f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f72709g0;

    /* JADX INFO: renamed from: h0 */
    public long f72710h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72706i0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.title_text_wrapper, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22164R6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, f72706i0);
        View view2 = (View) objArrM11671C[4];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[3];
        super(interfaceC8877f, view, view2, customTextView, customTextView2, customTextView3);
        this.f72710h0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72594Y.setTag(null);
        this.f72595Z.setTag(null);
        this.f72596a0.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f72707e0 = relativeLayout;
        relativeLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72708f0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72709g0 = new ViewOnClickListenerC6669b(this, 2);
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
                this.f72710h0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72710h0 |= 8;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f72710h0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f72599d0;
            CollectionItemView collectionItemView = this.f72597b0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2734x(view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f72599d0;
        CollectionItemView collectionItemView2 = this.f72597b0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo2734x(view, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            mo28714o0((CollectionItemView) obj);
            return true;
        }
        if (250 != i10) {
            if (95 != i10) {
                return false;
            }
            mo28715p0((InterfaceC11571R0) obj);
            return true;
        }
        this.f72598c0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f72710h0 |= 2;
        }
        notifyPropertyChanged(C13449BR.isSeeAllInvisible);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x0095  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1 A[PHI: r2
      0x00f1: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:64:0x00dc, B:73:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        String string;
        String secondarySubTitle;
        int i10;
        boolean zM28619j;
        boolean z10;
        int i11;
        synchronized (this) {
            j10 = this.f72710h0;
            this.f72710h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72597b0;
        boolean z11 = this.f72598c0;
        Spanned spannedFromHtml = null;
        if ((57 & j10) != 0) {
            long j13 = j10 & 49;
            if (j13 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z10 = secondarySubTitle == null;
                if (j13 != 0) {
                    j10 = z10 ? j10 | 128 : j10 | 64;
                }
            } else {
                secondarySubTitle = null;
                z10 = false;
            }
            long j14 = j10 & 41;
            if (j14 != 0) {
                String title = collectionItemView != null ? collectionItemView.getTitle() : null;
                j11 = 0;
                j12 = 33;
                string = this.f72594Y.getResources().getString(R.string.ax_section_title_heading, title);
                boolean z12 = title == null;
                if (j14 != 0) {
                    j10 |= z12 ? 2048L : 1024L;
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
                j12 = 33;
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
            j12 = 33;
            string = null;
            secondarySubTitle = null;
            i10 = 0;
            zM28619j = false;
            z10 = false;
        }
        long j15 = j10 & 51;
        if (j15 != j11 && j15 != j11) {
            j10 = z11 ? j10 | 8192 : j10 | 4096;
        }
        if ((j10 & 4096) != j11) {
            if (collectionItemView != null) {
                secondarySubTitle = collectionItemView.getSecondarySubTitle();
            }
            z10 = secondarySubTitle == null;
            if ((j10 & 49) != j11) {
                j10 = z10 ? j10 | 128 : j10 | 64;
            }
        }
        long j16 = j10 & 51;
        if (j16 != j11) {
            boolean z13 = z11 ? true : z10;
            if (j16 != j11) {
                j10 |= z13 ? 512L : 256L;
            }
            i11 = z13 ? 8 : 0;
        }
        long j17 = j10 & 49;
        if (j17 != j11) {
            if (z10) {
                secondarySubTitle = "";
            }
            spannedFromHtml = Html.fromHtml(secondarySubTitle);
        }
        Spanned spanned = spannedFromHtml;
        if ((41 & j10) != j11) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f72594Y.setContentDescription(string);
            }
            this.f72707e0.setVisibility(i10);
        }
        if ((j10 & j12) != j11) {
            this.f31023k.mo11711p().m28828G(this.f72594Y, collectionItemView, zM28619j);
            C2178f.m3550b(this.f72594Y, this.f72708f0, zM28619j);
            this.f31023k.mo11711p().mo16511l(this.f72596a0, collectionItemView);
        }
        if (j17 != j11) {
            C2177e.m3548a(this.f72595Z, spanned);
        }
        if ((j10 & 51) != j11) {
            this.f72595Z.setVisibility(i11);
        }
        if ((j10 & 32) != j11) {
            this.f72596a0.setOnClickListener(this.f72709g0);
        }
    }

    @Override // p829q8.AbstractC22148Q6
    /* JADX INFO: renamed from: o0 */
    public final void mo28714o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f72597b0 = collectionItemView;
        synchronized (this) {
            this.f72710h0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22148Q6
    /* JADX INFO: renamed from: p0 */
    public final void mo28715p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f72599d0 = interfaceC11571R0;
        synchronized (this) {
            this.f72710h0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72710h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72710h0 = 32L;
        }
        m11684b0();
    }
}
