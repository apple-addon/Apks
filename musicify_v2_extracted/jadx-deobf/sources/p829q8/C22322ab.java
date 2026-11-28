package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.ab */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22322ab extends AbstractC21870A0 {

    /* JADX INFO: renamed from: h0 */
    public static final ViewDataBinding.C8869f f73554h0;

    /* JADX INFO: renamed from: d0 */
    public final LinearLayout f73555d0;

    /* JADX INFO: renamed from: e0 */
    public final AbstractC22219Ua f73556e0;

    /* JADX INFO: renamed from: f0 */
    public final AbstractC22287Ya f73557f0;

    /* JADX INFO: renamed from: g0 */
    public long f73558g0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(6);
        f73554h0 = c8869f;
        c8869f.m11700a(3, new String[]{"paragraph_a2_body_layout", "paragraph_a2_description_layout"}, new int[]{4, 5}, new int[]{R.layout.paragraph_a2_body_layout, R.layout.paragraph_a2_description_layout});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22322ab(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, f73554h0, null);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (CustomTextView) objArrM11671C[2]);
        this.f73558g0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71228X.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f73555d0 = linearLayout;
        linearLayout.setTag(null);
        ((LinearLayout) objArrM11671C[3]).setTag(null);
        AbstractC22219Ua abstractC22219Ua = (AbstractC22219Ua) objArrM11671C[4];
        this.f73556e0 = abstractC22219Ua;
        if (abstractC22219Ua != null) {
            abstractC22219Ua.f31024l = this;
        }
        AbstractC22287Ya abstractC22287Ya = (AbstractC22287Ya) objArrM11671C[5];
        this.f73557f0 = abstractC22287Ya;
        if (abstractC22287Ya != null) {
            abstractC22287Ya.f31024l = this;
        }
        this.f71229Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
            this.f73558g0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (170 == i10) {
            this.f71232b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73558g0 |= 2;
            }
            notifyPropertyChanged(C13449BR.hideEllipse);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f73558g0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f71231a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73558g0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (174 == i10) {
            this.f71233c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73558g0 |= 16;
            }
            notifyPropertyChanged(C13449BR.hideSeparator);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f71230Z = collectionItemView;
        synchronized (this) {
            this.f73558g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73558g0;
            this.f73558g0 = 0L;
        }
        boolean z10 = this.f71232b0;
        InterfaceC11571R0 interfaceC11571R0 = this.f71231a0;
        boolean z11 = this.f71233c0;
        CollectionItemView collectionItemView = this.f71230Z;
        long j11 = j10 & 49;
        if (j11 != 0 && j11 != 0) {
            j10 = z11 ? j10 | 128 : j10 | 64;
        }
        long j12 = 33 & j10;
        int i10 = 0;
        int backgroundColor = (j12 == 0 || collectionItemView == null) ? 0 : collectionItemView.getBackgroundColor();
        int iM28611b = (64 & j10) != 0 ? C21972G0.m28611b(collectionItemView) : 0;
        long j13 = 49 & j10;
        if (j13 != 0) {
            i10 = z11 ? 8 : iM28611b;
        }
        if (j13 != 0) {
            this.f71228X.setVisibility(i10);
        }
        if (j12 != 0) {
            this.f73555d0.setBackground(new ColorDrawable(backgroundColor));
            this.f73556e0.mo28791o0(collectionItemView);
            this.f73557f0.mo28848o0(collectionItemView);
            this.f31023k.mo11711p().mo17204c(this.f71229Y, collectionItemView);
        }
        if ((40 & j10) != 0) {
            this.f73556e0.mo28792p0(interfaceC11571R0);
            this.f73557f0.mo28849p0(interfaceC11571R0);
        }
        if ((34 & j10) != 0) {
            this.f73556e0.mo28793q0(z10);
            this.f73557f0.getClass();
        }
        if ((48 & j10) != 0) {
            this.f73556e0.getClass();
            this.f73557f0.getClass();
        }
        if ((j10 & 36) != 0) {
            this.f73556e0.getClass();
            this.f73557f0.getClass();
        }
        this.f73556e0.m11692m();
        this.f73557f0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73558g0 != 0) {
                    return true;
                }
                return this.f73556e0.mo11696v() || this.f73557f0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73558g0 = 32L;
        }
        this.f73556e0.mo11697x();
        this.f73557f0.mo11697x();
        m11684b0();
    }
}
