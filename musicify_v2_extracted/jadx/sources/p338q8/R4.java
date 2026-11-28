package p338q8;

import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.jvm.internal.l;
import p235l2.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R4 extends Q4 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f70989m0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f70990l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70989m0 = sparseIntArray;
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
                this.f70990l0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f70990l0 |= 2;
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
            this.f70990l0 |= 4;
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
            q0((H) obj);
            return true;
        }
        if (418 == i10) {
            this.f70875h0 = (H) obj;
            return true;
        }
        if (51 != i10) {
            return false;
        }
        o0((ColorStateList) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        int iE0;
        synchronized (this) {
            j10 = this.f70990l0;
            this.f70990l0 = 0L;
        }
        H<Integer> h3 = this.f70876i0;
        H<Integer> h10 = this.f70877j0;
        ColorStateList colorStateListB = this.f70878k0;
        ColorStateList colorStateList = null;
        boolean z10 = false;
        if ((j10 & 19) != 0) {
            Integer value = h3 != null ? h3.getValue() : null;
            Integer value2 = h10 != null ? h10.getValue() : null;
            iE0 = ViewDataBinding.e0(value);
            dimension = this.f70869b0.getResources().getDimension(R.dimen.miniplayer_to_navtabs_spacing) + iE0 + ViewDataBinding.e0(value2);
        } else {
            dimension = 0.0f;
            iE0 = 0;
        }
        long j11 = j10 & 24;
        if (j11 != 0) {
            z10 = colorStateListB == null;
            if (j11 != 0) {
                j10 |= z10 ? 64L : 32L;
            }
        }
        long j12 = 24 & j10;
        if (j12 != 0) {
            if (z10) {
                colorStateListB = a.b(this.f70867Z.getContext(), R.color.selector_bottom_navigation_text);
            }
            colorStateList = colorStateListB;
        }
        if ((16 & j10) != 0 && ViewDataBinding.f30553L >= 21) {
            this.f70866Y.setClipToOutline(true);
            this.f70869b0.setClipToOutline(true);
        }
        if (j12 != 0) {
            BottomNavigationView view = this.f70867Z;
            l.g(view, "view");
            view.setItemIconTintList(colorStateList);
            BottomNavigationView view2 = this.f70867Z;
            l.g(view2, "view");
            view2.setItemTextColor(colorStateList);
        }
        if ((17 & j10) != 0) {
            G0.A(this.f70867Z, 0.0f, iE0);
        }
        if ((j10 & 19) != 0) {
            G0.A(this.f70869b0, 0.0f, dimension);
        }
    }

    @Override // p338q8.Q4
    public final void o0(ColorStateList colorStateList) {
        this.f70878k0 = colorStateList;
        synchronized (this) {
            this.f70990l0 |= 8;
        }
        notifyPropertyChanged(51);
        b0();
    }

    @Override // p338q8.Q4
    public final void p0(H<Integer> h3) {
        m0(0, h3);
        this.f70876i0 = h3;
        synchronized (this) {
            this.f70990l0 |= 1;
        }
        notifyPropertyChanged(BR.navBarHeight);
        b0();
    }

    @Override // p338q8.Q4
    public final void q0(H<Integer> h3) {
        m0(1, h3);
        this.f70877j0 = h3;
        synchronized (this) {
            this.f70990l0 |= 2;
        }
        notifyPropertyChanged(BR.navTabsHeight);
        b0();
    }

    @Override // p338q8.Q4
    public final void r0(H<Integer> h3) {
        this.f70875h0 = h3;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70990l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70990l0 = 16L;
        }
        b0();
    }
}
