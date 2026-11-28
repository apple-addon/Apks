package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CommonHeaderCollectionItem;

/* JADX INFO: renamed from: q8.q8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22602q8 extends AbstractC21939E1 {

    /* JADX INFO: renamed from: e0 */
    public static final ViewDataBinding.C8869f f74987e0;

    /* JADX INFO: renamed from: f0 */
    public static final SparseIntArray f74988f0;

    /* JADX INFO: renamed from: c0 */
    public final AbstractC22578p1 f74989c0;

    /* JADX INFO: renamed from: d0 */
    public long f74990d0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f74987e0 = c8869f;
        c8869f.m11700a(0, new String[]{"button_group_play_shuffle"}, new int[]{1}, new int[]{R.layout.button_group_play_shuffle});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74988f0 = sparseIntArray;
        sparseIntArray.put(R.id.page_header_divider, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22602q8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, f74987e0, f74988f0);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (View) objArrM11671C[2]);
        this.f74990d0 = -1L;
        ((LinearLayout) this.f71539X).setTag(null);
        AbstractC22578p1 abstractC22578p1 = (AbstractC22578p1) objArrM11671C[1];
        this.f74989c0 = abstractC22578p1;
        if (abstractC22578p1 != null) {
            abstractC22578p1.f31024l = this;
        }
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
            this.f74990d0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f71540Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74990d0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (336 != i10) {
            if (92 != i10) {
                return false;
            }
            this.f71543b0 = (CommonHeaderCollectionItem) obj;
            return true;
        }
        this.f71541Z = ((Integer) obj).intValue();
        synchronized (this) {
            this.f74990d0 |= 4;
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
            j10 = this.f74990d0;
            this.f74990d0 = 0L;
        }
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f71540Y;
        int i10 = this.f71541Z;
        long j11 = 10 & j10;
        long j12 = j10 & 12;
        if (j11 != 0) {
            this.f74989c0.mo29017o0(interfaceC11571R0);
        }
        if (j12 != 0) {
            this.f74989c0.setPosition(i10);
        }
        this.f74989c0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74990d0 != 0) {
                    return true;
                }
                return this.f74989c0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74990d0 = 8L;
        }
        this.f74989c0.mo11697x();
        m11684b0();
    }
}
