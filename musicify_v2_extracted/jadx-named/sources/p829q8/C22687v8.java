package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.v8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22687v8 extends AbstractC22670u8 {

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f75408c0;

    /* JADX INFO: renamed from: b0 */
    public long f75409b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75408c0 = sparseIntArray;
        sparseIntArray.put(R.id.btn_back, 2);
        sparseIntArray.put(R.id.btn_check, 3);
        sparseIntArray.put(R.id.search_view, 4);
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
        mo29063o0((Float) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        synchronized (this) {
            j10 = this.f75409b0;
            this.f75409b0 = 0L;
        }
        Float f10 = this.f75339a0;
        long j11 = j10 & 3;
        boolean z10 = false;
        float dimension2 = 0.0f;
        if (j11 != 0) {
            z10 = f10 == null;
            if (j11 != 0) {
                j10 |= z10 ? 40L : 20L;
            }
            dimension = z10 ? this.f75338Z.getResources().getDimension(R.dimen.endMargin) : -1.0f;
        } else {
            dimension = 0.0f;
        }
        long j12 = j10 & 3;
        if (j12 != 0) {
            dimension2 = z10 ? this.f75338Z.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        }
        if (j12 != 0) {
            C22014I8.m28656z(this.f75338Z, dimension2);
            C22014I8.m28655y(this.f75338Z, dimension2);
            C21972G0.m28626q(this.f75338Z, dimension);
        }
    }

    @Override // p829q8.AbstractC22670u8
    /* JADX INFO: renamed from: o0 */
    public final void mo29063o0(Float f10) {
        this.f75339a0 = f10;
        synchronized (this) {
            this.f75409b0 |= 1;
        }
        notifyPropertyChanged(C13449BR.horizontalMarginOverride);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75409b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75409b0 = 2L;
        }
        m11684b0();
    }
}
