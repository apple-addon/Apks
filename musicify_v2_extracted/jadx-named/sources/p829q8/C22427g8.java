package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.g8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22427g8 extends AbstractC22409f8 {

    /* JADX INFO: renamed from: Z */
    public static final SparseIntArray f74135Z;

    /* JADX INFO: renamed from: Y */
    public long f74136Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74135Z = sparseIntArray;
        sparseIntArray.put(R.id.image_container, 1);
        sparseIntArray.put(R.id.button_off, 2);
        sparseIntArray.put(R.id.button_on, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 != i10) {
            return false;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f74136Y = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74136Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74136Y = 2L;
        }
        m11684b0();
    }
}
