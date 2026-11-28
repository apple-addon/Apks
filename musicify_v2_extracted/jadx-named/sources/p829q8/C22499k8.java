package p829q8;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15557f1;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.k8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22499k8 extends AbstractC22481j8 {

    /* JADX INFO: renamed from: e0 */
    public static final ViewDataBinding.C8869f f74501e0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22394eb f74502c0;

    /* JADX INFO: renamed from: d0 */
    public long f74503d0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f74501e0 = c8869f;
        c8869f.m11700a(0, new String[]{"paragraph_b2_layout", "button_a"}, new int[]{1, 2}, new int[]{R.layout.paragraph_b2_layout, R.layout.button_a});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22499k8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, f74501e0, null);
        super(interfaceC8877f, view, (AbstractC22226V0) objArrM11671C[2]);
        this.f74503d0 = -1L;
        AbstractC22226V0 abstractC22226V0 = this.f74425X;
        if (abstractC22226V0 != null) {
            abstractC22226V0.f31024l = this;
        }
        AbstractC22394eb abstractC22394eb = (AbstractC22394eb) objArrM11671C[1];
        this.f74502c0 = abstractC22394eb;
        if (abstractC22394eb != null) {
            abstractC22394eb.f31024l = this;
        }
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74503d0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74503d0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f74427Z = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74503d0 |= 4;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (266 == i10) {
            this.f74429b0 = (String) obj;
            synchronized (this) {
                this.f74503d0 |= 8;
            }
            notifyPropertyChanged(C13449BR.label);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74428a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74503d0 |= 16;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74426Y = collectionItemView;
        synchronized (this) {
            this.f74503d0 |= 1;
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
            j10 = this.f74503d0;
            this.f74503d0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f74427Z;
        String str = this.f74429b0;
        int i10 = this.f74428a0;
        CollectionItemView collectionItemView = this.f74426Y;
        long j11 = 36 & j10;
        long j12 = 40 & j10;
        long j13 = 48 & j10;
        long j14 = 33 & j10;
        if ((j10 & 32) != 0) {
            AbstractC22226V0 abstractC22226V0 = this.f74425X;
            Context context = this.f31017d.getContext();
            DateFormat dateFormat = C21972G0.f71679a;
            abstractC22226V0.mo28798q0(C15557f1.m19406j(context) ? context.getResources().getDisplayMetrics().widthPixels / 4 : context.getResources().getDimensionPixelSize(R.dimen.endMargin));
            this.f74502c0.mo28890p0(this.f31017d.getResources().getDimension(R.dimen.smaller_margin_4));
        }
        if (j14 != 0) {
            this.f74425X.mo28796o0(collectionItemView);
            this.f74502c0.mo28889o0(collectionItemView);
        }
        if (j12 != 0) {
            this.f74425X.setLabel(str);
        }
        if (j11 != 0) {
            this.f74425X.mo28797p0(interfaceC11571R0);
        }
        if (j13 != 0) {
            this.f74425X.setPosition(i10);
        }
        this.f74502c0.m11692m();
        this.f74425X.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74503d0 != 0) {
                    return true;
                }
                return this.f74502c0.mo11696v() || this.f74425X.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74503d0 = 32L;
        }
        this.f74502c0.mo11697x();
        this.f74425X.mo11697x();
        m11684b0();
    }
}
