package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15557f1;

/* JADX INFO: renamed from: q8.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21887B0 extends AbstractC21870A0 {

    /* JADX INFO: renamed from: i0 */
    public static final ViewDataBinding.C8869f f71290i0;

    /* JADX INFO: renamed from: d0 */
    public final FrameLayout f71291d0;

    /* JADX INFO: renamed from: e0 */
    public final AbstractC22219Ua f71292e0;

    /* JADX INFO: renamed from: f0 */
    public final FrameLayout f71293f0;

    /* JADX INFO: renamed from: g0 */
    public final AbstractC22287Ya f71294g0;

    /* JADX INFO: renamed from: h0 */
    public long f71295h0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(7);
        f71290i0 = c8869f;
        c8869f.m11700a(3, new String[]{"paragraph_a2_body_layout"}, new int[]{5}, new int[]{R.layout.paragraph_a2_body_layout});
        c8869f.m11700a(4, new String[]{"paragraph_a2_description_layout"}, new int[]{6}, new int[]{R.layout.paragraph_a2_description_layout});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21887B0(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, f71290i0, null);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (CustomTextView) objArrM11671C[2]);
        this.f71295h0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71228X.setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[3];
        this.f71291d0 = frameLayout;
        frameLayout.setTag(null);
        AbstractC22219Ua abstractC22219Ua = (AbstractC22219Ua) objArrM11671C[5];
        this.f71292e0 = abstractC22219Ua;
        if (abstractC22219Ua != null) {
            abstractC22219Ua.f31024l = this;
        }
        FrameLayout frameLayout2 = (FrameLayout) objArrM11671C[4];
        this.f71293f0 = frameLayout2;
        frameLayout2.setTag(null);
        AbstractC22287Ya abstractC22287Ya = (AbstractC22287Ya) objArrM11671C[6];
        this.f71294g0 = abstractC22287Ya;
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
            this.f71295h0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (170 == i10) {
            this.f71232b0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71295h0 |= 2;
            }
            notifyPropertyChanged(C13449BR.hideEllipse);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f71295h0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f71231a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f71295h0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (174 == i10) {
            this.f71233c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71295h0 |= 16;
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
            this.f71295h0 |= 1;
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
            j10 = this.f71295h0;
            this.f71295h0 = 0L;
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
        int iM28611b = (64 & j10) != 0 ? C21972G0.m28611b(collectionItemView) : 0;
        long j13 = 49 & j10;
        if (j13 != 0) {
            i10 = z11 ? 8 : iM28611b;
        }
        if (j13 != 0) {
            this.f71228X.setVisibility(i10);
        }
        if (j12 != 0) {
            FrameLayout frameLayout = this.f71291d0;
            frameLayout.getLayoutParams().width = C15557f1.m19411o(frameLayout.getContext().getResources().getInteger(R.integer.grid_b_column_count), 2);
            this.f71292e0.mo28791o0(collectionItemView);
            FrameLayout frameLayout2 = this.f71293f0;
            int integer = frameLayout2.getContext().getResources().getInteger(R.integer.grid_b_column_count);
            frameLayout2.getLayoutParams().width = frameLayout2.getContext().getResources().getDimensionPixelSize(R.dimen.endMargin) + frameLayout2.getContext().getResources().getDimensionPixelSize(R.dimen.middleMargin) + C15557f1.m19411o(integer, integer - 2);
            this.f71294g0.mo28848o0(collectionItemView);
            this.f31023k.mo11711p().mo17204c(this.f71229Y, collectionItemView);
        }
        if ((40 & j10) != 0) {
            this.f71292e0.mo28792p0(interfaceC11571R0);
            this.f71294g0.mo28849p0(interfaceC11571R0);
        }
        if ((34 & j10) != 0) {
            this.f71292e0.mo28793q0(z10);
            this.f71294g0.getClass();
        }
        if ((48 & j10) != 0) {
            this.f71292e0.getClass();
            this.f71294g0.getClass();
        }
        if ((j10 & 36) != 0) {
            this.f71292e0.getClass();
            this.f71294g0.getClass();
        }
        this.f71292e0.m11692m();
        this.f71294g0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71295h0 != 0) {
                    return true;
                }
                return this.f71292e0.mo11696v() || this.f71294g0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71295h0 = 32L;
        }
        this.f71292e0.mo11697x();
        this.f71294g0.mo11697x();
        m11684b0();
    }
}
