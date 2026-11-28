package p829q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: renamed from: q8.zf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22762zf extends AbstractC22745yf {

    /* JADX INFO: renamed from: k0 */
    public static final SparseIntArray f75814k0;

    /* JADX INFO: renamed from: j0 */
    public long f75815j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75814k0 = sparseIntArray;
        sparseIntArray.put(R.id.activity_addmusic_feedback, 1);
        sparseIntArray.put(R.id.activity_offline_feedback, 2);
        sparseIntArray.put(R.id.collapsing_toolbar_layout, 3);
        sparseIntArray.put(R.id.toolbar_actionbar, 4);
        sparseIntArray.put(R.id.main_title, 5);
        sparseIntArray.put(R.id.center_text_view, 6);
        sparseIntArray.put(R.id.right_text_view, 7);
        sparseIntArray.put(R.id.app_bar_view_container, 8);
        sparseIntArray.put(R.id.header_page_layout, 9);
        sparseIntArray.put(R.id.header_page_title, 10);
        sparseIntArray.put(R.id.header_page_subtitle, 11);
        sparseIntArray.put(R.id.header_page_switch, 12);
        sparseIntArray.put(R.id.toolbar_divider, 13);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f75815j0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (418 != i10) {
            return false;
        }
        mo28575o0((AbstractC9138H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM11674e0;
        synchronized (this) {
            j10 = this.f75815j0;
            this.f75815j0 = 0L;
        }
        AbstractC9138H<Integer> abstractC9138H = this.f75717i0;
        long j11 = 3 & j10;
        if (j11 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null);
        } else {
            iM11674e0 = 0;
        }
        if ((j10 & 2) != 0 && ViewDataBinding.f31006L >= 14) {
            AppBarLayout appBarLayout = this.f75708Z;
            appBarLayout.setFitsSystemWindows(!appBarLayout.getResources().getBoolean(R.bool.draws_under_system_bars));
        }
        if (j11 != 0) {
            C21972G0.m28604B(this.f75708Z, iM11674e0, 0.0f);
        }
    }

    @Override // p829q8.AbstractC22745yf
    /* JADX INFO: renamed from: o0 */
    public final void mo28575o0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f75717i0 = abstractC9138H;
        synchronized (this) {
            this.f75815j0 |= 1;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75815j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75815j0 = 2L;
        }
        m11684b0();
    }
}
