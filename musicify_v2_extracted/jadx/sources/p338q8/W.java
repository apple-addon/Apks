package p338q8;

import I2.e;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.common.views.DialogFrameLayout;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W extends V {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final ViewDataBinding.f f71397i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final SparseIntArray f71398j0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final K0 f71399f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final TextView f71400g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71401h0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(7);
        f71397i0 = fVar;
        fVar.a(0, new String[]{"toolbar_collapsing_actionbar", "bottom_navigation"}, new int[]{3, 4}, new int[]{R.layout.toolbar_collapsing_actionbar, R.layout.bottom_navigation});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71398j0 = sparseIntArray;
        sparseIntArray.put(R.id.dialog_view, 5);
        sparseIntArray.put(R.id.compose_view, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public W(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, f71397i0, f71398j0);
        super(fVar, view, (AbstractC6220yf) objArrC[3], (ComposeView) objArrC[6], (CoordinatorLayout) objArrC[0], (DialogFrameLayout) objArrC[5], (FrameLayout) objArrC[1]);
        this.f71401h0 = -1L;
        AbstractC6220yf abstractC6220yf = this.f71286X;
        if (abstractC6220yf != null) {
            abstractC6220yf.l = this;
        }
        this.f71288Z.setTag(null);
        K0 k10 = (K0) objArrC[4];
        this.f71399f0 = k10;
        if (k10 != null) {
            k10.l = this;
        }
        TextView textView = (TextView) objArrC[2];
        this.f71400g0 = textView;
        textView.setTag(null);
        this.f71290b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71401h0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71401h0 |= 2;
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
            this.f71401h0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f71286X.g0(c10);
        this.f71399f0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (297 == i10) {
            o0((H) obj);
            return true;
        }
        if (389 == i10) {
            return true;
        }
        if (418 == i10) {
            p0((H) obj);
            return true;
        }
        if (287 != i10) {
            return false;
        }
        this.f71293e0 = (String) obj;
        synchronized (this) {
            this.f71401h0 |= 16;
        }
        notifyPropertyChanged(BR.memoryUsageString);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iE0;
        synchronized (this) {
            j10 = this.f71401h0;
            this.f71401h0 = 0L;
        }
        H<Integer> h3 = this.f71292d0;
        H<Integer> h10 = this.f71291c0;
        String str = this.f71293e0;
        int i10 = 0;
        if ((j10 & 33) != 0) {
            iE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null);
        } else {
            iE0 = 0;
        }
        if ((j10 & 34) != 0 && h10 != null) {
            h10.getValue();
        }
        long j11 = j10 & 48;
        if (j11 != 0) {
            boolean z10 = str != null;
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((34 & j10) != 0) {
            this.f71286X.o0(h10);
        }
        if ((33 & j10) != 0) {
            this.f71399f0.getClass();
            G0.A(this.f71290b0, 0.0f, iE0);
        }
        if ((j10 & 48) != 0) {
            this.f71400g0.setVisibility(i10);
            e.a(this.f71400g0, str);
        }
        this.f71286X.m();
        this.f71399f0.m();
    }

    @Override // p338q8.V
    public final void o0(H<Integer> h3) {
        m0(0, h3);
        this.f71292d0 = h3;
        synchronized (this) {
            this.f71401h0 |= 1;
        }
        notifyPropertyChanged(BR.navBarHeight);
        b0();
    }

    @Override // p338q8.V
    public final void p0(H<Integer> h3) {
        m0(1, h3);
        this.f71291c0 = h3;
        synchronized (this) {
            this.f71401h0 |= 2;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71401h0 != 0) {
                    return true;
                }
                return this.f71286X.v() || this.f71399f0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71401h0 = 32L;
        }
        this.f71286X.x();
        this.f71399f0.x();
        b0();
    }
}
