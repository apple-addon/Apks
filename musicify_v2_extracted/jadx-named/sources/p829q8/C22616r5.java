package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.r5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22616r5 extends AbstractC22582p5 {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f75064d0;

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f75065e0;

    /* JADX INFO: renamed from: b0 */
    public final AbstractC22241Vf f75066b0;

    /* JADX INFO: renamed from: c0 */
    public long f75067c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(7);
        f75064d0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75065e0 = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 4);
        sparseIntArray.put(R.id.progress_loader, 5);
        sparseIntArray.put(R.id.library_progress_bar, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22616r5(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, f75064d0, f75065e0);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[2];
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        super(interfaceC8877f, view, linearLayout, relativeLayout, (RecyclerView) objArrM11671C[1]);
        this.f75067c0 = -1L;
        this.f74888X.setTag(null);
        this.f74889Y.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[3];
        this.f75066b0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        this.f74890Z.setTag(null);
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
        if (181 != i10) {
            return false;
        }
        mo29018o0((Float) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[PHI: r0 r8
      0x0028: PHI (r0v2 long) = (r0v1 long), (r0v12 long) binds: [B:6:0x0012, B:14:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0028: PHI (r8v1 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:6:0x0012, B:14:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float f10;
        float dimension;
        float dimension2;
        synchronized (this) {
            j10 = this.f75067c0;
            this.f75067c0 = 0L;
        }
        Float f11 = this.f74891a0;
        long j11 = j10 & 3;
        boolean z10 = false;
        float fFloatValue = 0.0f;
        if (j11 == 0) {
            f10 = 0.0f;
        } else {
            z10 = f11 == null;
            if (j11 != 0) {
                j10 |= z10 ? 680L : 340L;
            }
            if (z10) {
                f10 = 0.0f;
            } else {
                f10 = -1.0f;
            }
        }
        long j12 = j10 & 3;
        if (j12 != 0) {
            fFloatValue = z10 ? 0.0f : f11.floatValue();
            dimension2 = z10 ? this.f74890Z.getResources().getDimension(R.dimen.search_fragment_end_margin) - this.f74890Z.getResources().getDimension(R.dimen.favorite_icon_width_16) : f11.floatValue();
            dimension = z10 ? this.f74890Z.getResources().getDimension(R.dimen.search_fragment_start_margin) - this.f74890Z.getResources().getDimension(R.dimen.favorite_icon_width_16) : f11.floatValue();
        } else {
            dimension = 0.0f;
            dimension2 = 0.0f;
        }
        if (j12 != 0) {
            C22014I8.m28656z(this.f74888X, fFloatValue);
            C22014I8.m28655y(this.f74888X, fFloatValue);
            C21972G0.m28625p(this.f74888X, f10);
            C21972G0.m28635z(this.f74890Z, dimension);
            C21972G0.m28634y(this.f74890Z, dimension2);
            C21972G0.m28625p(this.f74890Z, f10);
        }
        this.f75066b0.m11692m();
    }

    @Override // p829q8.AbstractC22582p5
    /* JADX INFO: renamed from: o0 */
    public final void mo29018o0(Float f10) {
        this.f74891a0 = f10;
        synchronized (this) {
            this.f75067c0 |= 1;
        }
        notifyPropertyChanged(C13449BR.horizontalMarginOverride);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75067c0 != 0) {
                    return true;
                }
                return this.f75066b0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75067c0 = 2L;
        }
        this.f75066b0.mo11697x();
        m11684b0();
    }
}
