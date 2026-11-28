package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.mc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22538mc extends AbstractC22521lc {

    /* JADX INFO: renamed from: f0 */
    public static final SparseIntArray f74680f0;

    /* JADX INFO: renamed from: e0 */
    public long f74681e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74680f0 = sparseIntArray;
        sparseIntArray.put(R.id.search_view_background_stroke, 1);
        sparseIntArray.put(R.id.search_view_background, 2);
        sparseIntArray.put(R.id.btn_back, 3);
        sparseIntArray.put(R.id.btn_check, 4);
        sparseIntArray.put(R.id.searchview, 5);
        sparseIntArray.put(R.id.dummyView, 6);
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
        mo28980o0((Float) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        synchronized (this) {
            j10 = this.f74681e0;
            this.f74681e0 = 0L;
        }
        Float f10 = this.f74620d0;
        long j11 = j10 & 3;
        boolean z10 = false;
        if (j11 != 0) {
            z10 = f10 == null;
            if (j11 != 0) {
                j10 |= z10 ? 8L : 4L;
            }
        }
        long j12 = j10 & 3;
        if (j12 != 0) {
            dimension = z10 ? this.f74617a0.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        } else {
            dimension = 0.0f;
        }
        if (j12 != 0) {
            C2178f.m3553e(this.f74617a0, dimension);
            C2178f.m3552d(this.f74617a0, dimension);
        }
    }

    @Override // p829q8.AbstractC22521lc
    /* JADX INFO: renamed from: o0 */
    public final void mo28980o0(Float f10) {
        this.f74620d0 = f10;
        synchronized (this) {
            this.f74681e0 |= 1;
        }
        notifyPropertyChanged(C13449BR.horizontalMarginOverride);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74681e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74681e0 = 2L;
        }
        m11684b0();
    }
}
