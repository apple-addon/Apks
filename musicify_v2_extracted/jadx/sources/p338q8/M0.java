package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 extends K0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ViewDataBinding.f f70461f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f70462g0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final AbstractC5996lb f70463d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70464e0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(7);
        f70461f0 = fVar;
        fVar.a(2, new String[]{"player"}, new int[]{3}, new int[]{R.layout.player});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70462g0 = sparseIntArray;
        sparseIntArray.put(R.id.bottom_navigation_tabs_frame, 4);
        sparseIntArray.put(R.id.bottom_navigation, 5);
        sparseIntArray.put(R.id.fullscreen_player_fragments_host, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public M0(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, f70461f0, f70462g0);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        View view2 = (View) objArrC[1];
        super(fVar, view, constraintLayout, null, view2, null, (CoordinatorLayout) objArrC[2]);
        this.f70464e0 = -1L;
        this.f70310X.setTag(null);
        this.f70312Z.setTag(null);
        AbstractC5996lb abstractC5996lb = (AbstractC5996lb) objArrC[3];
        this.f70463d0 = abstractC5996lb;
        if (abstractC5996lb != null) {
            abstractC5996lb.l = this;
        }
        this.f70314b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f70464e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f70463d0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (297 == i10) {
            return true;
        }
        if (243 != i10) {
            return false;
        }
        o0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70464e0;
            this.f70464e0 = 0L;
        }
        boolean z10 = this.f70315c0;
        long j11 = j10 & 6;
        int i10 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 16L : 8L;
            }
            if (!z10) {
                i10 = 8;
            }
        }
        if ((4 & j10) != 0 && ViewDataBinding.f30553L >= 14) {
            ConstraintLayout constraintLayout = this.f70310X;
            constraintLayout.setFitsSystemWindows(!constraintLayout.getResources().getBoolean(R.bool.draws_under_system_bars));
        }
        if ((j10 & 6) != 0) {
            this.f70312Z.setVisibility(i10);
            this.f70314b0.setVisibility(i10);
        }
        this.f70463d0.m();
    }

    @Override // p338q8.K0
    public final void o0(boolean z10) {
        this.f70315c0 = z10;
        synchronized (this) {
            this.f70464e0 |= 2;
        }
        notifyPropertyChanged(BR.isPlayerVisible);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70464e0 != 0) {
                    return true;
                }
                return this.f70463d0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70464e0 = 4L;
        }
        this.f70463d0.x();
        b0();
    }
}
