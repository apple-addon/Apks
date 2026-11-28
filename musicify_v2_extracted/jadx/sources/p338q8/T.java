package p338q8;

import I2.e;
import I2.f;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T extends S {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final SparseIntArray f71142q0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f71143p0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71142q0 = sparseIntArray;
        sparseIntArray.put(R.id.nav_host_fragment_activity_main, 3);
        sparseIntArray.put(R.id.top_and_bottom_gradients, 4);
        sparseIntArray.put(R.id.dialogs_host, 5);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71143p0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71143p0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71143p0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71143p0 |= 8;
            }
            return true;
        }
        if (i10 == 4) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71143p0 |= 16;
            }
            return true;
        }
        if (i10 != 5) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f71143p0 |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (4 == i10) {
            p0((H) obj);
            return true;
        }
        if (6 == i10) {
            r0((H) obj);
            return true;
        }
        if (5 == i10) {
            q0((H) obj);
            return true;
        }
        if (145 == i10) {
            this.f71064o0 = (l) obj;
            return true;
        }
        if (297 == i10) {
            this.f71059j0 = (H) obj;
            return true;
        }
        if (418 == i10) {
            u0((H) obj);
            return true;
        }
        if (3 != i10) {
            return false;
        }
        o0((H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float fC0;
        int iE0;
        int iE1;
        synchronized (this) {
            j10 = this.f71143p0;
            this.f71143p0 = 0L;
        }
        H<String> h3 = this.f71062m0;
        H<Float> h10 = this.f71060k0;
        H<Integer> h11 = this.f71061l0;
        H<Integer> h12 = this.f71058i0;
        H<Float> h13 = this.f71063n0;
        long j11 = 129 & j10;
        String value = (j11 == 0 || h3 == null) ? null : h3.getValue();
        long j12 = 130 & j10;
        float fC1 = 0.0f;
        if (j12 != 0) {
            fC0 = ViewDataBinding.c0(h10 != null ? h10.getValue() : null);
        } else {
            fC0 = 0.0f;
        }
        long j13 = 132 & j10;
        if (j13 != 0) {
            iE0 = ViewDataBinding.e0(h11 != null ? h11.getValue() : null);
        } else {
            iE0 = 0;
        }
        long j14 = j10 & 144;
        if (j14 != 0) {
            iE1 = ViewDataBinding.e0(h12 != null ? h12.getValue() : null);
        } else {
            iE1 = 0;
        }
        long j15 = j10 & 160;
        if (j15 != 0) {
            fC1 = ViewDataBinding.c0(h13 != null ? h13.getValue() : null);
        }
        if (j15 != 0) {
            this.f71054e0.setTextSize(0, fC1);
        }
        if (j12 != 0 && ViewDataBinding.f30553L >= 11) {
            this.f71054e0.setTranslationY(fC0);
        }
        if (j11 != 0) {
            e.a(this.f71054e0, value);
        }
        if (j13 != 0) {
            this.f71054e0.setTextColor(iE0);
        }
        if (j14 != 0) {
            f.f(this.f71055f0, iE1);
        }
    }

    @Override // p338q8.S
    public final void o0(H<Float> h3) {
        m0(5, h3);
        this.f71063n0 = h3;
        synchronized (this) {
            this.f71143p0 |= 32;
        }
        notifyPropertyChanged(3);
        b0();
    }

    @Override // p338q8.S
    public final void p0(H<String> h3) {
        m0(0, h3);
        this.f71062m0 = h3;
        synchronized (this) {
            this.f71143p0 |= 1;
        }
        notifyPropertyChanged(4);
        b0();
    }

    @Override // p338q8.S
    public final void q0(H<Integer> h3) {
        m0(2, h3);
        this.f71061l0 = h3;
        synchronized (this) {
            this.f71143p0 |= 4;
        }
        notifyPropertyChanged(5);
        b0();
    }

    @Override // p338q8.S
    public final void r0(H<Float> h3) {
        m0(1, h3);
        this.f71060k0 = h3;
        synchronized (this) {
            this.f71143p0 |= 2;
        }
        notifyPropertyChanged(6);
        b0();
    }

    @Override // p338q8.S
    public final void s0(l<View, Unit> lVar) {
        this.f71064o0 = lVar;
    }

    @Override // p338q8.S
    public final void t0(H<Integer> h3) {
        this.f71059j0 = h3;
    }

    @Override // p338q8.S
    public final void u0(H<Integer> h3) {
        m0(4, h3);
        this.f71058i0 = h3;
        synchronized (this) {
            this.f71143p0 |= 16;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71143p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71143p0 = 128L;
        }
        b0();
    }
}
