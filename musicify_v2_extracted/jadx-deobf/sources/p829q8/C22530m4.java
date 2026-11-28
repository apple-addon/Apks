package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.m4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22530m4 extends AbstractC22513l4 {

    /* JADX INFO: renamed from: e0 */
    public static final ViewDataBinding.C8869f f74649e0;

    /* JADX INFO: renamed from: f0 */
    public static final SparseIntArray f74650f0;

    /* JADX INFO: renamed from: d0 */
    public long f74651d0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(5);
        f74649e0 = c8869f;
        c8869f.m11700a(0, new String[]{"fragment_amplify_code_loading", "fragment_amplify_code_loading_with_code_input", "fragment_amplify_dialog_error"}, new int[]{1, 2, 3}, new int[]{R.layout.fragment_amplify_code_loading, R.layout.fragment_amplify_code_loading_with_code_input, R.layout.fragment_amplify_dialog_error});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74650f0 = sparseIntArray;
        sparseIntArray.put(R.id.amplify_loading_loader, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74651d0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74651d0 |= 2;
            }
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74651d0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (299 == i10) {
            mo28968p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (133 != i10) {
            return false;
        }
        mo28967o0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74651d0;
            this.f74651d0 = 0L;
        }
        boolean z10 = this.f74561b0;
        boolean z11 = this.f74562c0;
        long j11 = 40 & j10;
        long j12 = j10 & 48;
        if (j11 != 0) {
            this.f74558Y.mo28927p0(z10);
            this.f74560a0.mo28898p0(z10);
        }
        if (j12 != 0) {
            this.f74558Y.mo28926o0(z11);
            this.f74559Z.mo28947o0(z11);
            this.f74560a0.mo28897o0(z11);
        }
        this.f74560a0.m11692m();
        this.f74558Y.m11692m();
        this.f74559Z.m11692m();
    }

    @Override // p829q8.AbstractC22513l4
    /* JADX INFO: renamed from: o0 */
    public final void mo28967o0(boolean z10) {
        this.f74562c0 = z10;
        synchronized (this) {
            this.f74651d0 |= 16;
        }
        notifyPropertyChanged(C13449BR.errorMode);
        m11684b0();
    }

    @Override // p829q8.AbstractC22513l4
    /* JADX INFO: renamed from: p0 */
    public final void mo28968p0(boolean z10) {
        this.f74561b0 = z10;
        synchronized (this) {
            this.f74651d0 |= 8;
        }
        notifyPropertyChanged(C13449BR.needsInputCode);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74651d0 != 0) {
                    return true;
                }
                return this.f74560a0.mo11696v() || this.f74558Y.mo11696v() || this.f74559Z.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74651d0 = 32L;
        }
        this.f74560a0.mo11697x();
        this.f74558Y.mo11697x();
        this.f74559Z.mo11697x();
        m11684b0();
    }
}
