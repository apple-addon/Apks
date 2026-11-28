package p338q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.R;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.playback.BR;
import com.google.android.material.tabs.TabLayout;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I4 extends H4 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ViewDataBinding.f f70146f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f70147g0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Vf f70148d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70149e0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(7);
        f70146f0 = fVar;
        fVar.a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70147g0 = sparseIntArray;
        sparseIntArray.put(R.id.library_tabs_and_viewpager2_container, 4);
        sparseIntArray.put(R.id.banner_host, 5);
        sparseIntArray.put(R.id.init_import_progress_loader, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public I4(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 7, f70146f0, f70147g0);
        FrameLayout frameLayout = (FrameLayout) objArrC[5];
        Loader loader = (Loader) objArrC[6];
        FrameLayout frameLayout2 = (FrameLayout) objArrC[0];
        ViewPager2 viewPager2 = (ViewPager2) objArrC[2];
        super(fVar, view, frameLayout, loader, frameLayout2, viewPager2, (TabLayout) objArrC[1]);
        this.f70149e0 = -1L;
        this.f70083Z.setTag(null);
        this.f70084a0.setTag(null);
        Vf vf2 = (Vf) objArrC[3];
        this.f70148d0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        this.f70085b0.setTag(null);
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
            this.f70149e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f70148d0.g0(c10);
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
            j10 = this.f70149e0;
            this.f70149e0 = 0L;
        }
        H<Integer> h3 = this.f70086c0;
        long j11 = 3 & j10;
        if (j11 != 0) {
            iE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null);
        } else {
            iE0 = 0;
        }
        if (j11 != 0) {
            G0.A(this.f70083Z, iE0, 0.0f);
        }
        if ((j10 & 2) != 0) {
            this.f70084a0.setUserInputEnabled(false);
            TabLayout tabLayout = this.f70085b0;
            float dimension = tabLayout.getResources().getDimension(R.dimen.endMargin);
            DateFormat dateFormat = G0.f69971a;
            if (dimension != 0.0f) {
                tabLayout.setPaddingRelative((int) dimension, 0, 0, 0);
            }
        }
        this.f70148d0.m();
    }

    @Override // p338q8.H4
    public final void o0(H<Integer> h3) {
        m0(0, h3);
        this.f70086c0 = h3;
        synchronized (this) {
            this.f70149e0 |= 1;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70149e0 != 0) {
                    return true;
                }
                return this.f70148d0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70149e0 = 2L;
        }
        this.f70148d0.x();
        b0();
    }
}
