package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22473j0 extends AbstractC22455i0 {

    /* JADX INFO: renamed from: b0 */
    public static final ViewDataBinding.C8869f f74385b0;

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f74386c0;

    /* JADX INFO: renamed from: a0 */
    public long f74387a0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f74385b0 = c8869f;
        c8869f.m11700a(0, new String[]{"button_a", "button_a_inverse"}, new int[]{1, 2}, new int[]{R.layout.button_a, R.layout.button_a_inverse});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74386c0 = sparseIntArray;
        sparseIntArray.put(R.id.container, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74387a0 |= 1;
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
            this.f74387a0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f74387a0 = 0L;
        }
        ((AbstractC22226V0) this.f74283Y).m11692m();
        ((AbstractC22260X0) this.f74282X).m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f74387a0 != 0) {
                    return true;
                }
                return ((AbstractC22226V0) this.f74283Y).mo11696v() || ((AbstractC22260X0) this.f74282X).mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74387a0 = 4L;
        }
        ((AbstractC22226V0) this.f74283Y).mo11697x();
        ((AbstractC22260X0) this.f74282X).mo11697x();
        m11684b0();
    }
}
