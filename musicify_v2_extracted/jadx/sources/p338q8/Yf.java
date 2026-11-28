package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Yf extends Xf {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final SparseIntArray f71661d0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f71662c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71661d0 = sparseIntArray;
        sparseIntArray.put(R.id.motion_texture, 2);
        sparseIntArray.put(R.id.motion_barrier, 3);
        sparseIntArray.put(R.id.motion_legibility_gradient, 4);
        sparseIntArray.put(R.id.motion_blur, 5);
        sparseIntArray.put(R.id.motion_color_gradient_overlay, 6);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71662c0;
            this.f71662c0 = 0L;
        }
        if ((j10 & 1) != 0) {
            this.f71591a0.setDefaultBackgroundVisible(false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71662c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71662c0 = 1L;
        }
        b0();
    }
}
