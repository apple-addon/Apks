package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.D2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21923D2 extends AbstractC21906C2 {

    /* JADX INFO: renamed from: c0 */
    public static final SparseIntArray f71462c0;

    /* JADX INFO: renamed from: b0 */
    public long f71463b0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71462c0 = sparseIntArray;
        sparseIntArray.put(R.id.pager, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (181 == i10) {
            mo28583o0((Float) obj);
            return true;
        }
        if (310 != i10) {
            return false;
        }
        ((Boolean) obj).getClass();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        synchronized (this) {
            j10 = this.f71463b0;
            this.f71463b0 = 0L;
        }
        Float f10 = this.f71406a0;
        long j11 = j10 & 5;
        boolean z10 = false;
        if (j11 != 0) {
            z10 = f10 == null;
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
        }
        long j12 = j10 & 5;
        if (j12 != 0) {
            dimension = z10 ? this.f71405Z.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        } else {
            dimension = 0.0f;
        }
        if (j12 != 0) {
            C2178f.m3553e(this.f71405Z, dimension);
            C2178f.m3552d(this.f71405Z, dimension);
        }
    }

    @Override // p829q8.AbstractC21906C2
    /* JADX INFO: renamed from: o0 */
    public final void mo28583o0(Float f10) {
        this.f71406a0 = f10;
        synchronized (this) {
            this.f71463b0 |= 1;
        }
        notifyPropertyChanged(C13449BR.horizontalMarginOverride);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71463b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71463b0 = 4L;
        }
        m11684b0();
    }
}
