package p829q8;

import android.util.SparseIntArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13638Y0;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.ob */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22571ob extends AbstractC22554nb {

    /* JADX INFO: renamed from: b0 */
    public static final SparseIntArray f74856b0;

    /* JADX INFO: renamed from: a0 */
    public long f74857a0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74856b0 = sparseIntArray;
        sparseIntArray.put(R.id.radio_icon, 1);
        sparseIntArray.put(R.id.live_radio_gradient_left, 2);
        sparseIntArray.put(R.id.live_radio_gradient_right, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74857a0 |= 1;
            }
            return true;
        }
        if (i11 != 275) {
            return false;
        }
        synchronized (this) {
            this.f74857a0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (330 == i10) {
            mo28998p0((C13638Y0) obj);
            return true;
        }
        if (182 != i10) {
            return false;
        }
        mo28997o0((Float) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74857a0;
            this.f74857a0 = 0L;
        }
        C13638Y0 c13638y0 = this.f74775Y;
        Float f10 = this.f74776Z;
        long j11 = j10 & 13;
        int i10 = 0;
        if (j11 != 0) {
            boolean z10 = c13638y0 != null ? c13638y0.f47574a : false;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        long j12 = 10 & j10;
        float fM11673c0 = j12 != 0 ? ViewDataBinding.m11673c0(f10) : 0.0f;
        if (j12 != 0) {
            ConstraintLayout constraintLayout = this.f74774X;
            constraintLayout.setPadding(C2178f.m3549a(fM11673c0), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
            ConstraintLayout constraintLayout2 = this.f74774X;
            constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), C2178f.m3549a(fM11673c0), constraintLayout2.getPaddingBottom());
        }
        if ((j10 & 13) != 0) {
            this.f74774X.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22554nb
    /* JADX INFO: renamed from: o0 */
    public final void mo28997o0(Float f10) {
        this.f74776Z = f10;
        synchronized (this) {
            this.f74857a0 |= 2;
        }
        notifyPropertyChanged(C13449BR.horizontalPadding);
        m11684b0();
    }

    @Override // p829q8.AbstractC22554nb
    /* JADX INFO: renamed from: p0 */
    public final void mo28998p0(C13638Y0 c13638y0) {
        m11695n0(0, c13638y0);
        this.f74775Y = c13638y0;
        synchronized (this) {
            this.f74857a0 |= 1;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74857a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74857a0 = 8L;
        }
        m11684b0();
    }
}
