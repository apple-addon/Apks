package p338q8;

import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S4 extends Q4 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f71070m0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f71071l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71070m0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 4);
        sparseIntArray.put(R.id.tab_navigation_host, 5);
        sparseIntArray.put(R.id.top_and_bottom_gradients, 6);
        sparseIntArray.put(R.id.player_coordinator, 7);
        sparseIntArray.put(R.id.player_sheet_container, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71071l0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71071l0 |= 2;
            }
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71071l0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (297 == i10) {
            p0((H) obj);
            return true;
        }
        if (298 == i10) {
            this.f70877j0 = (H) obj;
            return true;
        }
        if (418 == i10) {
            r0((H) obj);
            return true;
        }
        if (51 != i10) {
            return false;
        }
        this.f70878k0 = (ColorStateList) obj;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        int iE0;
        synchronized (this) {
            j10 = this.f71071l0;
            this.f71071l0 = 0L;
        }
        H<Integer> h3 = this.f70876i0;
        H<Integer> h10 = this.f70875h0;
        long j11 = 17 & j10;
        if (j11 != 0) {
            dimension = this.f70869b0.getResources().getDimension(R.dimen.miniplayer_to_navtabs_spacing) + ViewDataBinding.e0(h3 != null ? h3.getValue() : null);
        } else {
            dimension = 0.0f;
        }
        long j12 = 20 & j10;
        if (j12 != 0) {
            iE0 = ViewDataBinding.e0(h10 != null ? h10.getValue() : null);
        } else {
            iE0 = 0;
        }
        if ((j10 & 16) != 0 && ViewDataBinding.f30553L >= 21) {
            this.f70869b0.setClipToOutline(true);
            this.f70873f0.setClipToOutline(true);
        }
        if (j11 != 0) {
            G0.A(this.f70869b0, 0.0f, dimension);
        }
        if (j12 != 0) {
            G0.A(this.f70874g0, iE0, 0.0f);
        }
    }

    @Override // p338q8.Q4
    public final void o0(ColorStateList colorStateList) {
        this.f70878k0 = colorStateList;
    }

    @Override // p338q8.Q4
    public final void p0(H<Integer> h3) {
        m0(0, h3);
        this.f70876i0 = h3;
        synchronized (this) {
            this.f71071l0 |= 1;
        }
        notifyPropertyChanged(BR.navBarHeight);
        b0();
    }

    @Override // p338q8.Q4
    public final void q0(H<Integer> h3) {
        this.f70877j0 = h3;
    }

    @Override // p338q8.Q4
    public final void r0(H<Integer> h3) {
        m0(2, h3);
        this.f70875h0 = h3;
        synchronized (this) {
            this.f71071l0 |= 4;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71071l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71071l0 = 16L;
        }
        b0();
    }
}
