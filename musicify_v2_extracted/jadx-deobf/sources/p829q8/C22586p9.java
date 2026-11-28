package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.p9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22586p9 extends AbstractC22569o9 {

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f74904e0;

    /* JADX INFO: renamed from: d0 */
    public long f74905d0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74904e0 = sparseIntArray;
        sparseIntArray.put(R.id.bg_line_flexbox, 2);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (178 == i10) {
            mo29008p0((Boolean) obj);
            return true;
        }
        if (177 == i10) {
            mo29007o0((Float) obj);
            return true;
        }
        if (304 != i10) {
            return false;
        }
        mo29009q0((Float) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        boolean zM11675f0;
        float fM11673c0;
        synchronized (this) {
            j10 = this.f74905d0;
            this.f74905d0 = 0L;
        }
        Boolean bool = this.f74839a0;
        Float f10 = this.f74840b0;
        Float f11 = this.f74841c0;
        long j11 = j10 & 15;
        if (j11 != 0) {
            zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j11 != 0) {
                j10 |= zM11675f0 ? 32L : 16L;
            }
        } else {
            zM11675f0 = false;
        }
        long j12 = j10 & 15;
        if (j12 != 0) {
            if (!zM11675f0) {
                f10 = f11;
            }
            fM11673c0 = ViewDataBinding.m11673c0(f10);
        } else {
            fM11673c0 = 0.0f;
        }
        if (j12 == 0 || ViewDataBinding.f31006L < 11) {
            return;
        }
        this.f74837Y.setScaleX(fM11673c0);
        this.f74837Y.setScaleY(fM11673c0);
    }

    @Override // p829q8.AbstractC22569o9
    /* JADX INFO: renamed from: o0 */
    public final void mo29007o0(Float f10) {
        this.f74840b0 = f10;
        synchronized (this) {
            this.f74905d0 |= 2;
        }
        notifyPropertyChanged(C13449BR.highlightScale);
        m11684b0();
    }

    @Override // p829q8.AbstractC22569o9
    /* JADX INFO: renamed from: p0 */
    public final void mo29008p0(Boolean bool) {
        this.f74839a0 = bool;
        synchronized (this) {
            this.f74905d0 |= 1;
        }
        notifyPropertyChanged(C13449BR.highlighted);
        m11684b0();
    }

    @Override // p829q8.AbstractC22569o9
    /* JADX INFO: renamed from: q0 */
    public final void mo29009q0(Float f10) {
        this.f74841c0 = f10;
        synchronized (this) {
            this.f74905d0 |= 4;
        }
        notifyPropertyChanged(C13449BR.normalScale);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74905d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74905d0 = 8L;
        }
        m11684b0();
    }
}
