package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;

/* JADX INFO: renamed from: q8.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22697w1 extends AbstractC22680v1 {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f75435d0;

    /* JADX INFO: renamed from: Z */
    public final View f75436Z;

    /* JADX INFO: renamed from: a0 */
    public final FrameLayout f75437a0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22646t1 f75438b0;

    /* JADX INFO: renamed from: c0 */
    public long f75439c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f75435d0 = c8869f;
        c8869f.m11700a(2, new String[]{"button_group_play_shuffle_buttons"}, new int[]{3}, new int[]{R.layout.button_group_play_shuffle_buttons});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22697w1(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, f75435d0, null);
        this.f75439c0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        View view2 = (View) objArrM11671C[1];
        this.f75436Z = view2;
        view2.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[2];
        this.f75437a0 = frameLayout;
        frameLayout.setTag(null);
        AbstractC22646t1 abstractC22646t1 = (AbstractC22646t1) objArrM11671C[3];
        this.f75438b0 = abstractC22646t1;
        if (abstractC22646t1 != null) {
            abstractC22646t1.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f75380X = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f75439c0 |= 1;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (336 != i10) {
            return false;
        }
        this.f75381Y = ((Integer) obj).intValue();
        synchronized (this) {
            this.f75439c0 |= 2;
        }
        notifyPropertyChanged(336);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75439c0;
            this.f75439c0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f75380X;
        int i10 = this.f75381Y;
        long j11 = j10 & 6;
        int i11 = 0;
        if (j11 != 0) {
            boolean z10 = i10 == 0;
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
            if (z10) {
                i11 = 8;
            }
        }
        if ((4 & j10) != 0) {
            this.f31023k.mo11711p().mo24260x(this.f75436Z);
            FrameLayout frameLayout = this.f75437a0;
            float dimension = frameLayout.getResources().getDimension(R.dimen.endMargin);
            C21972G0.m28627r(frameLayout, dimension, dimension);
        }
        if ((j10 & 6) != 0) {
            this.f75436Z.setVisibility(i11);
            this.f75438b0.getClass();
        }
        if ((j10 & 5) != 0) {
            this.f75438b0.mo29046o0(interfaceC11571R0);
        }
        this.f75438b0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75439c0 != 0) {
                    return true;
                }
                return this.f75438b0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75439c0 = 4L;
        }
        this.f75438b0.mo11697x();
        m11684b0();
    }
}
