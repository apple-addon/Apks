package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.rc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22623rc extends AbstractC22606qc {

    /* JADX INFO: renamed from: e0 */
    public static final ViewDataBinding.C8869f f75093e0;

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f75094c0;

    /* JADX INFO: renamed from: d0 */
    public long f75095d0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(3);
        f75093e0 = c8869f;
        c8869f.m11700a(0, new String[]{"listen_now_page_header_c2_profile", "search_layout"}, new int[]{1, 2}, new int[]{R.layout.listen_now_page_header_c2_profile, R.layout.search_layout});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22623rc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, f75093e0, null);
        super(interfaceC8877f, view, (AbstractC22183S8) objArrM11671C[1], (AbstractC22521lc) objArrM11671C[2]);
        this.f75095d0 = -1L;
        AbstractC22183S8 abstractC22183S8 = this.f75008X;
        if (abstractC22183S8 != null) {
            abstractC22183S8.f31024l = this;
        }
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f75094c0 = linearLayout;
        linearLayout.setTag(null);
        AbstractC22521lc abstractC22521lc = this.f75009Y;
        if (abstractC22521lc != null) {
            abstractC22521lc.f31024l = this;
        }
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75095d0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75095d0 |= 2;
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
            this.f75095d0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f75008X.mo11685g0(interfaceC9131C);
        this.f75009Y.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (418 == i10) {
            mo29031q0((AbstractC9138H) obj);
            return true;
        }
        if (14 == i10) {
            mo29029o0(((Float) obj).floatValue());
            return true;
        }
        if (176 != i10) {
            return false;
        }
        mo29030p0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float fM11674e0;
        synchronized (this) {
            j10 = this.f75095d0;
            this.f75095d0 = 0L;
        }
        AbstractC9138H<Integer> abstractC9138H = this.f75010Z;
        float f10 = this.f75011a0;
        boolean z10 = this.f75012b0;
        if ((j10 & 42) != 0) {
            fM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null) + f10;
        } else {
            fM11674e0 = 0.0f;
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
            this.f75008X.f31017d.setVisibility(i10);
        }
        if ((32 & j10) != 0) {
            this.f75008X.mo28749p0(this.f31017d.getResources().getString(R.string.search));
            this.f75008X.mo28748o0(Float.valueOf(0.0f));
        }
        if ((j10 & 42) != 0) {
            C2178f.m3554f(this.f75094c0, fM11674e0);
        }
        this.f75008X.m11692m();
        this.f75009Y.m11692m();
    }

    @Override // p829q8.AbstractC22606qc
    /* JADX INFO: renamed from: o0 */
    public final void mo29029o0(float f10) {
        this.f75011a0 = f10;
        synchronized (this) {
            this.f75095d0 |= 8;
        }
        notifyPropertyChanged(14);
        m11684b0();
    }

    @Override // p829q8.AbstractC22606qc
    /* JADX INFO: renamed from: p0 */
    public final void mo29030p0(boolean z10) {
        this.f75012b0 = z10;
        synchronized (this) {
            this.f75095d0 |= 16;
        }
        notifyPropertyChanged(C13449BR.hideTitle);
        m11684b0();
    }

    @Override // p829q8.AbstractC22606qc
    /* JADX INFO: renamed from: q0 */
    public final void mo29031q0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(1, abstractC9138H);
        this.f75010Z = abstractC9138H;
        synchronized (this) {
            this.f75095d0 |= 2;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75095d0 != 0) {
                    return true;
                }
                return this.f75008X.mo11696v() || this.f75009Y.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75095d0 = 32L;
        }
        this.f75008X.mo11697x();
        this.f75009Y.mo11697x();
        m11684b0();
    }
}
