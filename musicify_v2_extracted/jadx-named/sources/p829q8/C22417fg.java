package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.fg */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22417fg extends AbstractC22399eg {

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f74095c0;

    /* JADX INFO: renamed from: b0 */
    public long f74096b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74095c0 = sparseIntArray;
        sparseIntArray.put(R.id.image_container, 2);
        sparseIntArray.put(R.id.vocal_on, 3);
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
            j10 = this.f74096b0;
            this.f74096b0 = 0L;
        }
        if ((j10 & 1) == 0 || ViewDataBinding.f31006L < 11) {
            return;
        }
        this.f73980Z.setActivated(true);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74096b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74096b0 = 1L;
        }
        m11684b0();
    }
}
