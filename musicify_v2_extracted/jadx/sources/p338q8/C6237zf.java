package p338q8;

import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: renamed from: q8.zf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6237zf extends AbstractC6220yf {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final SparseIntArray f74106k0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f74107j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74106k0 = sparseIntArray;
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
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74107j0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (418 != i10) {
            return false;
        }
        o0((H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iE0;
        synchronized (this) {
            j10 = this.f74107j0;
            this.f74107j0 = 0L;
        }
        H<Integer> h3 = this.f74009i0;
        long j11 = 3 & j10;
        if (j11 != 0) {
            iE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null);
        } else {
            iE0 = 0;
        }
        if ((j10 & 2) != 0 && ViewDataBinding.f30553L >= 14) {
            AppBarLayout appBarLayout = this.f74000Z;
            appBarLayout.setFitsSystemWindows(!appBarLayout.getResources().getBoolean(R.bool.draws_under_system_bars));
        }
        if (j11 != 0) {
            G0.B(this.f74000Z, iE0, 0.0f);
        }
    }

    @Override // p338q8.AbstractC6220yf
    public final void o0(H<Integer> h3) {
        m0(0, h3);
        this.f74009i0 = h3;
        synchronized (this) {
            this.f74107j0 |= 1;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f74107j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f74107j0 = 2L;
        }
        b0();
    }
}
