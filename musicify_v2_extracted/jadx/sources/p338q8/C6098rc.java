package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.rc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6098rc extends AbstractC6082qc {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final ViewDataBinding.f f73385e0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final LinearLayout f73386c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73387d0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(3);
        f73385e0 = fVar;
        fVar.a(0, new String[]{"listen_now_page_header_c2_profile", "search_layout"}, new int[]{1, 2}, new int[]{R.layout.listen_now_page_header_c2_profile, R.layout.search_layout});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6098rc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, f73385e0, null);
        super(fVar, view, (S8) objArrC[1], (AbstractC5997lc) objArrC[2]);
        this.f73387d0 = -1L;
        S8 s10 = this.f73300X;
        if (s10 != null) {
            s10.l = this;
        }
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f73386c0 = linearLayout;
        linearLayout.setTag(null);
        AbstractC5997lc abstractC5997lc = this.f73301Y;
        if (abstractC5997lc != null) {
            abstractC5997lc.l = this;
        }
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
                this.f73387d0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73387d0 |= 2;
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
            this.f73387d0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f73300X.g0(c10);
        this.f73301Y.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (418 == i10) {
            q0((H) obj);
            return true;
        }
        if (14 == i10) {
            o0(((Float) obj).floatValue());
            return true;
        }
        if (176 != i10) {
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
            j10 = this.f73387d0;
            this.f73387d0 = 0L;
        }
        H<Integer> h3 = this.f73302Z;
        float f10 = this.f73303a0;
        boolean z10 = this.f73304b0;
        if ((j10 & 42) != 0) {
            fE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null) + f10;
        } else {
            fE0 = 0.0f;
        }
        long j11 = j10 & 48;
        int i10 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        if ((j10 & 48) != 0) {
            this.f73300X.f30564d.setVisibility(i10);
        }
        if ((32 & j10) != 0) {
            this.f73300X.p0(this.f30564d.getResources().getString(R.string.search));
            this.f73300X.o0(Float.valueOf(0.0f));
        }
        if ((j10 & 42) != 0) {
            I2.f.f(this.f73386c0, fE0);
        }
        this.f73300X.m();
        this.f73301Y.m();
    }

    @Override // p338q8.AbstractC6082qc
    public final void o0(float f10) {
        this.f73303a0 = f10;
        synchronized (this) {
            this.f73387d0 |= 8;
        }
        notifyPropertyChanged(14);
        b0();
    }

    @Override // p338q8.AbstractC6082qc
    public final void p0(boolean z10) {
        this.f73304b0 = z10;
        synchronized (this) {
            this.f73387d0 |= 16;
        }
        notifyPropertyChanged(BR.hideTitle);
        b0();
    }

    @Override // p338q8.AbstractC6082qc
    public final void q0(H<Integer> h3) {
        m0(1, h3);
        this.f73302Z = h3;
        synchronized (this) {
            this.f73387d0 |= 2;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73387d0 != 0) {
                    return true;
                }
                return this.f73300X.v() || this.f73301Y.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73387d0 = 32L;
        }
        this.f73300X.x();
        this.f73301Y.x();
        b0();
    }
}
