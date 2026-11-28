package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import kotlin.jvm.internal.C19981l;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Lb */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22068Lb extends AbstractC22051Kb {

    /* JADX INFO: renamed from: f0 */
    public static final SparseIntArray f72152f0;

    /* JADX INFO: renamed from: e0 */
    public long f72153e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72152f0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 3);
        sparseIntArray.put(R.id.top_guide, 4);
        sparseIntArray.put(R.id.bottom_guide, 5);
        sparseIntArray.put(R.id.start_guide, 6);
        sparseIntArray.put(R.id.end_guide, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (343 == i10) {
            mo28670r0((Float) obj);
            return true;
        }
        if (180 == i10) {
            mo28667o0(((Float) obj).floatValue());
            return true;
        }
        if (291 == i10) {
            mo28669q0((String) obj);
            return true;
        }
        if (197 != i10) {
            return false;
        }
        mo28668p0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iRound;
        int i10;
        boolean z10;
        synchronized (this) {
            j10 = this.f72153e0;
            this.f72153e0 = 0L;
        }
        Float f10 = this.f72063c0;
        float f11 = this.f72061a0;
        String str = this.f72062b0;
        int i11 = this.f72064d0;
        long j11 = j10 & 17;
        if (j11 != 0) {
            boolean z11 = f10 != null;
            float fM11673c0 = ViewDataBinding.m11673c0(f10);
            if (j11 != 0) {
                j10 |= z11 ? 64L : 32L;
            }
            i10 = z11 ? 0 : 8;
            z10 = fM11673c0 <= 0.0f;
            iRound = Math.round(fM11673c0);
        } else {
            iRound = 0;
            i10 = 0;
            z10 = false;
        }
        long j12 = 18 & j10;
        long j13 = 20 & j10;
        long j14 = j10 & 24;
        int color = j14 != 0 ? this.f31017d.getContext().getColor(i11) : 0;
        if (j12 != 0) {
            C22014I8.m28656z(this.f72058X, f11);
            C22014I8.m28655y(this.f72058X, f11);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f72059Y, str);
        }
        if ((j10 & 17) != 0) {
            this.f72060Z.setIndeterminate(z10);
            this.f72060Z.setVisibility(i10);
            C22142Q0.m28708a(this.f72060Z, iRound);
        }
        if (j14 != 0) {
            LinearProgressIndicator view = this.f72060Z;
            C19981l.m26525g(view, "view");
            view.setIndicatorColor(color);
        }
    }

    @Override // p829q8.AbstractC22051Kb
    /* JADX INFO: renamed from: o0 */
    public final void mo28667o0(float f10) {
        this.f72061a0 = f10;
        synchronized (this) {
            this.f72153e0 |= 2;
        }
        notifyPropertyChanged(C13449BR.horizontalMargin);
        m11684b0();
    }

    @Override // p829q8.AbstractC22051Kb
    /* JADX INFO: renamed from: p0 */
    public final void mo28668p0(int i10) {
        this.f72064d0 = i10;
        synchronized (this) {
            this.f72153e0 |= 8;
        }
        notifyPropertyChanged(C13449BR.indicatorColor);
        m11684b0();
    }

    @Override // p829q8.AbstractC22051Kb
    /* JADX INFO: renamed from: q0 */
    public final void mo28669q0(String str) {
        this.f72062b0 = str;
        synchronized (this) {
            this.f72153e0 |= 4;
        }
        notifyPropertyChanged(C13449BR.message);
        m11684b0();
    }

    @Override // p829q8.AbstractC22051Kb
    /* JADX INFO: renamed from: r0 */
    public final void mo28670r0(Float f10) {
        this.f72063c0 = f10;
        synchronized (this) {
            this.f72153e0 |= 1;
        }
        notifyPropertyChanged(C13449BR.progress);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72153e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72153e0 = 16L;
        }
        m11684b0();
    }
}
