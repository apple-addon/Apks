package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.Yf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22292Yf extends AbstractC22275Xf {

    /* JADX INFO: renamed from: d0 */
    public static final SparseIntArray f73369d0;

    /* JADX INFO: renamed from: c0 */
    public long f73370c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73369d0 = sparseIntArray;
        sparseIntArray.put(R.id.motion_texture, 2);
        sparseIntArray.put(R.id.motion_barrier, 3);
        sparseIntArray.put(R.id.motion_legibility_gradient, 4);
        sparseIntArray.put(R.id.motion_blur, 5);
        sparseIntArray.put(R.id.motion_color_gradient_overlay, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73370c0;
            this.f73370c0 = 0L;
        }
        if ((j10 & 1) != 0) {
            this.f73299a0.setDefaultBackgroundVisible(false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73370c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73370c0 = 1L;
        }
        m11684b0();
    }
}
