package p829q8;

import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import kotlin.jvm.internal.C19981l;
import p742l2.C20117a;

/* JADX INFO: renamed from: q8.R4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22162R4 extends AbstractC22146Q4 {

    /* JADX INFO: renamed from: m0 */
    public static final SparseIntArray f72697m0;

    /* JADX INFO: renamed from: l0 */
    public long f72698l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72697m0 = sparseIntArray;
        sparseIntArray.put(R.id.blur_target, 4);
        sparseIntArray.put(R.id.tab_navigation_host, 5);
        sparseIntArray.put(R.id.top_and_bottom_gradients, 6);
        sparseIntArray.put(R.id.player_coordinator, 7);
        sparseIntArray.put(R.id.player_sheet_container, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72698l0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72698l0 |= 2;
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
            this.f72698l0 |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (297 == i10) {
            mo28711p0((AbstractC9138H) obj);
            return true;
        }
        if (298 == i10) {
            mo28712q0((AbstractC9138H) obj);
            return true;
        }
        if (418 == i10) {
            this.f72583h0 = (AbstractC9138H) obj;
            return true;
        }
        if (51 != i10) {
            return false;
        }
        mo28710o0((ColorStateList) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        int iM11674e0;
        synchronized (this) {
            j10 = this.f72698l0;
            this.f72698l0 = 0L;
        }
        AbstractC9138H<Integer> abstractC9138H = this.f72584i0;
        AbstractC9138H<Integer> abstractC9138H2 = this.f72585j0;
        ColorStateList colorStateListM26662b = this.f72586k0;
        ColorStateList colorStateList = null;
        boolean z10 = false;
        if ((j10 & 19) != 0) {
            Integer value = abstractC9138H != null ? abstractC9138H.getValue() : null;
            Integer value2 = abstractC9138H2 != null ? abstractC9138H2.getValue() : null;
            iM11674e0 = ViewDataBinding.m11674e0(value);
            dimension = this.f72577b0.getResources().getDimension(R.dimen.miniplayer_to_navtabs_spacing) + iM11674e0 + ViewDataBinding.m11674e0(value2);
        } else {
            dimension = 0.0f;
            iM11674e0 = 0;
        }
        long j11 = j10 & 24;
        if (j11 != 0) {
            z10 = colorStateListM26662b == null;
            if (j11 != 0) {
                j10 |= z10 ? 64L : 32L;
            }
        }
        long j12 = 24 & j10;
        if (j12 != 0) {
            if (z10) {
                colorStateListM26662b = C20117a.m26662b(this.f72575Z.getContext(), R.color.selector_bottom_navigation_text);
            }
            colorStateList = colorStateListM26662b;
        }
        if ((16 & j10) != 0 && ViewDataBinding.f31006L >= 21) {
            this.f72574Y.setClipToOutline(true);
            this.f72577b0.setClipToOutline(true);
        }
        if (j12 != 0) {
            BottomNavigationView view = this.f72575Z;
            C19981l.m26525g(view, "view");
            view.setItemIconTintList(colorStateList);
            BottomNavigationView view2 = this.f72575Z;
            C19981l.m26525g(view2, "view");
            view2.setItemTextColor(colorStateList);
        }
        if ((17 & j10) != 0) {
            C21972G0.m28603A(this.f72575Z, 0.0f, iM11674e0);
        }
        if ((j10 & 19) != 0) {
            C21972G0.m28603A(this.f72577b0, 0.0f, dimension);
        }
    }

    @Override // p829q8.AbstractC22146Q4
    /* JADX INFO: renamed from: o0 */
    public final void mo28710o0(ColorStateList colorStateList) {
        this.f72586k0 = colorStateList;
        synchronized (this) {
            this.f72698l0 |= 8;
        }
        notifyPropertyChanged(51);
        m11684b0();
    }

    @Override // p829q8.AbstractC22146Q4
    /* JADX INFO: renamed from: p0 */
    public final void mo28711p0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f72584i0 = abstractC9138H;
        synchronized (this) {
            this.f72698l0 |= 1;
        }
        notifyPropertyChanged(C13449BR.navBarHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22146Q4
    /* JADX INFO: renamed from: q0 */
    public final void mo28712q0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(1, abstractC9138H);
        this.f72585j0 = abstractC9138H;
        synchronized (this) {
            this.f72698l0 |= 2;
        }
        notifyPropertyChanged(C13449BR.navTabsHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22146Q4
    /* JADX INFO: renamed from: r0 */
    public final void mo28713r0(AbstractC9138H<Integer> abstractC9138H) {
        this.f72583h0 = abstractC9138H;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72698l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72698l0 = 16L;
        }
        m11684b0();
    }
}
