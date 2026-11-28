package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15557f1;

/* JADX INFO: renamed from: q8.y4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22734y4 extends AbstractC22700w4 {

    /* JADX INFO: renamed from: d0 */
    public static final ViewDataBinding.C8869f f75621d0;

    /* JADX INFO: renamed from: e0 */
    public static final SparseIntArray f75622e0;

    /* JADX INFO: renamed from: c0 */
    public long f75623c0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(4);
        f75621d0 = c8869f;
        c8869f.m11700a(0, new String[]{"search_layout"}, new int[]{1}, new int[]{R.layout.search_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75622e0 = sparseIntArray;
        sparseIntArray.put(R.id.fragment_container, 2);
        sparseIntArray.put(R.id.root_pager_layout, 3);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75623c0 |= 1;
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
            this.f75623c0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f75446Y.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (181 == i10) {
            mo29068o0((Float) obj);
            return true;
        }
        if (418 == i10) {
            mo29070q0((AbstractC9138H) obj);
            return true;
        }
        if (205 != i10) {
            return false;
        }
        mo29069p0(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float fM11674e0;
        synchronized (this) {
            j10 = this.f75623c0;
            this.f75623c0 = 0L;
        }
        Float f10 = this.f75449b0;
        AbstractC9138H<Integer> abstractC9138H = this.f75448a0;
        boolean z10 = this.f75447Z;
        long j11 = j10 & 25;
        if (j11 != 0 && j11 != 0) {
            j10 = z10 ? j10 | 64 : j10 | 32;
        }
        if ((j10 & 32) != 0) {
            fM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null) + C15557f1.m19400d(this.f31017d.getContext());
        } else {
            fM11674e0 = 0.0f;
        }
        long j12 = 25 & j10;
        if (j12 == 0 || z10) {
            fM11674e0 = 0.0f;
        }
        if (j12 != 0) {
            C21972G0.m28603A(this.f75445X, fM11674e0, 0.0f);
        }
        if ((j10 & 20) != 0) {
            this.f75446Y.mo28980o0(f10);
        }
        this.f75446Y.m11692m();
    }

    @Override // p829q8.AbstractC22700w4
    /* JADX INFO: renamed from: o0 */
    public final void mo29068o0(Float f10) {
        this.f75449b0 = f10;
        synchronized (this) {
            this.f75623c0 |= 4;
        }
        notifyPropertyChanged(C13449BR.horizontalMarginOverride);
        m11684b0();
    }

    @Override // p829q8.AbstractC22700w4
    /* JADX INFO: renamed from: p0 */
    public final void mo29069p0(boolean z10) {
        this.f75447Z = z10;
        synchronized (this) {
            this.f75623c0 |= 8;
        }
        notifyPropertyChanged(C13449BR.isAddMusicMode);
        m11684b0();
    }

    @Override // p829q8.AbstractC22700w4
    /* JADX INFO: renamed from: q0 */
    public final void mo29070q0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f75448a0 = abstractC9138H;
        synchronized (this) {
            this.f75623c0 |= 1;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75623c0 != 0) {
                    return true;
                }
                return this.f75446Y.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75623c0 = 16L;
        }
        this.f75446Y.mo11697x();
        m11684b0();
    }
}
