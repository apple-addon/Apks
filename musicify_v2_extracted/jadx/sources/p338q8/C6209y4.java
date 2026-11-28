package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.f1;

/* JADX INFO: renamed from: q8.y4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6209y4 extends AbstractC6175w4 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final ViewDataBinding.f f73913d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final SparseIntArray f73914e0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73915c0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(4);
        f73913d0 = fVar;
        fVar.a(0, new String[]{"search_layout"}, new int[]{1}, new int[]{R.layout.search_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73914e0 = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 2);
        sparseIntArray.put(R.id.root_pager_layout, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73915c0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73915c0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f73738Y.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (181 == i10) {
            o0((Float) obj);
            return true;
        }
        if (418 == i10) {
            q0((H) obj);
            return true;
        }
        if (205 != i10) {
            return false;
        }
        p0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float fE0;
        synchronized (this) {
            j10 = this.f73915c0;
            this.f73915c0 = 0L;
        }
        Float f10 = this.f73741b0;
        H<Integer> h3 = this.f73740a0;
        boolean z10 = this.f73739Z;
        long j11 = j10 & 25;
        if (j11 != 0 && j11 != 0) {
            j10 = z10 ? j10 | 64 : j10 | 32;
        }
        if ((j10 & 32) != 0) {
            fE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null) + f1.d(this.f30564d.getContext());
        } else {
            fE0 = 0.0f;
        }
        long j12 = 25 & j10;
        if (j12 == 0 || z10) {
            fE0 = 0.0f;
        }
        if (j12 != 0) {
            G0.A(this.f73737X, fE0, 0.0f);
        }
        if ((j10 & 20) != 0) {
            this.f73738Y.o0(f10);
        }
        this.f73738Y.m();
    }

    @Override // p338q8.AbstractC6175w4
    public final void o0(Float f10) {
        this.f73741b0 = f10;
        synchronized (this) {
            this.f73915c0 |= 4;
        }
        notifyPropertyChanged(BR.horizontalMarginOverride);
        b0();
    }

    @Override // p338q8.AbstractC6175w4
    public final void p0(boolean z10) {
        this.f73739Z = z10;
        synchronized (this) {
            this.f73915c0 |= 8;
        }
        notifyPropertyChanged(BR.isAddMusicMode);
        b0();
    }

    @Override // p338q8.AbstractC6175w4
    public final void q0(H<Integer> h3) {
        m0(0, h3);
        this.f73740a0 = h3;
        synchronized (this) {
            this.f73915c0 |= 1;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73915c0 != 0) {
                    return true;
                }
                return this.f73738Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73915c0 = 16L;
        }
        this.f73738Y.x();
        b0();
    }
}
