package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;

/* JADX INFO: renamed from: q8.vc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22691vc extends AbstractC22525m {

    /* JADX INFO: renamed from: Z */
    public static final SparseIntArray f75421Z;

    /* JADX INFO: renamed from: Y */
    public long f75422Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75421Z = sparseIntArray;
        sparseIntArray.put(R.id.main_content, 1);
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
            j10 = this.f75422Y;
            this.f75422Y = 0L;
        }
        if ((j10 & 1) != 0) {
            C21972G0.m28625p(this.f74637X, 0.0f);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75422Y != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75422Y = 1L;
        }
        m11684b0();
    }
}
