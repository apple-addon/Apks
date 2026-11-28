package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.W7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22250W7 extends AbstractC22330b1 {

    /* JADX INFO: renamed from: c0 */
    public static final ViewDataBinding.C8869f f73143c0;

    /* JADX INFO: renamed from: a0 */
    public final AbstractC22216U7 f73144a0;

    /* JADX INFO: renamed from: b0 */
    public long f73145b0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(2);
        f73143c0 = c8869f;
        c8869f.m11700a(0, new String[]{"large_list_d_multiroom"}, new int[]{1}, new int[]{R.layout.large_list_d_multiroom});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22250W7(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, f73143c0, null);
        this.f73145b0 = -1L;
        AbstractC22216U7 abstractC22216U7 = (AbstractC22216U7) objArrM11671C[1];
        this.f73144a0 = abstractC22216U7;
        if (abstractC22216U7 != null) {
            abstractC22216U7.f31024l = this;
        }
        ((FrameLayout) objArrM11671C[0]).setTag(null);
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
            this.f73145b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f73593Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73145b0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73594Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73145b0 |= 4;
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
        this.f73592X = collectionItemView;
        synchronized (this) {
            this.f73145b0 |= 1;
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
            j10 = this.f73145b0;
            this.f73145b0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = this.f73593Y;
        int i10 = this.f73594Z;
        CollectionItemView collectionItemView = this.f73592X;
        long j11 = 10 & j10;
        long j12 = 12 & j10;
        if ((9 & j10) != 0) {
            this.f73144a0.mo28788o0(collectionItemView);
        }
        if (j11 != 0) {
            this.f73144a0.mo28789p0(interfaceC11571R0);
        }
        if ((j10 & 8) != 0) {
            this.f73144a0.mo28790q0(true);
        }
        if (j12 != 0) {
            this.f73144a0.setPosition(i10);
        }
        this.f73144a0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73145b0 != 0) {
                    return true;
                }
                return this.f73144a0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73145b0 = 8L;
        }
        this.f73144a0.mo11697x();
        m11684b0();
    }
}
