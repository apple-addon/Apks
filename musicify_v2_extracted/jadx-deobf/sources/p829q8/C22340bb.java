package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.bb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22340bb extends AbstractC22135Pa {

    /* JADX INFO: renamed from: f0 */
    public static final ViewDataBinding.C8869f f73640f0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22219Ua f73641b0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22287Ya f73642c0;

    /* JADX INFO: renamed from: d0 */
    public final Space f73643d0;

    /* JADX INFO: renamed from: e0 */
    public long f73644e0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f73640f0 = c8869f;
        c8869f.m11700a(0, new String[]{"paragraph_a2_body_layout", "paragraph_a2_description_layout"}, new int[]{3, 4}, new int[]{R.layout.paragraph_a2_body_layout, R.layout.paragraph_a2_description_layout});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22340bb(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, f73640f0, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[1], 1);
        this.f73644e0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        AbstractC22219Ua abstractC22219Ua = (AbstractC22219Ua) objArrM11671C[3];
        this.f73641b0 = abstractC22219Ua;
        if (abstractC22219Ua != null) {
            abstractC22219Ua.f31024l = this;
        }
        AbstractC22287Ya abstractC22287Ya = (AbstractC22287Ya) objArrM11671C[4];
        this.f73642c0 = abstractC22287Ya;
        if (abstractC22287Ya != null) {
            abstractC22287Ya.f31024l = this;
        }
        Space space = (Space) objArrM11671C[2];
        this.f73643d0 = space;
        space.setTag(null);
        this.f72544X.setTag(null);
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
            this.f73644e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (170 == i10) {
            this.f72545Y = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73644e0 |= 2;
            }
            notifyPropertyChanged(C13449BR.hideEllipse);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).intValue();
            synchronized (this) {
                this.f73644e0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f72547a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73644e0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (174 == i10) {
            ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73644e0 |= 16;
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
        this.f72546Z = collectionItemView;
        synchronized (this) {
            this.f73644e0 |= 1;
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
            j10 = this.f73644e0;
            this.f73644e0 = 0L;
        }
        boolean z10 = this.f72545Y;
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f72547a0;
        CollectionItemView collectionItemView = (CollectionItemView) this.f72546Z;
        long j11 = j10 & 33;
        int i10 = 0;
        if (j11 != 0) {
            boolean z11 = (collectionItemView != null ? collectionItemView.getContentTitle1() : null) != null;
            if (j11 != 0) {
                j10 |= z11 ? 128L : 64L;
            }
            if (!z11) {
                i10 = 8;
            }
        }
        if ((33 & j10) != 0) {
            this.f73641b0.mo28791o0(collectionItemView);
            this.f73642c0.mo28848o0(collectionItemView);
            this.f73643d0.setVisibility(i10);
            this.f31023k.mo11711p().mo17204c(this.f72544X, collectionItemView);
        }
        if ((40 & j10) != 0) {
            this.f73641b0.mo28792p0(interfaceC11571R0);
            this.f73642c0.mo28849p0(interfaceC11571R0);
        }
        if ((36 & j10) != 0) {
            this.f73641b0.getClass();
            this.f73642c0.getClass();
        }
        if ((34 & j10) != 0) {
            this.f73641b0.mo28793q0(z10);
            this.f73642c0.getClass();
        }
        if ((j10 & 48) != 0) {
            this.f73641b0.getClass();
            this.f73642c0.getClass();
        }
        this.f73641b0.m11692m();
        this.f73642c0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73644e0 != 0) {
                    return true;
                }
                return this.f73641b0.mo11696v() || this.f73642c0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73644e0 = 32L;
        }
        this.f73641b0.mo11697x();
        this.f73642c0.mo11697x();
        m11684b0();
    }
}
