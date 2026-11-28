package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.R;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.tabs.TabLayout;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.I4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22010I4 extends AbstractC21993H4 {

    /* JADX INFO: renamed from: f0 */
    public static final ViewDataBinding.C8869f f71854f0;

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f71855g0;

    /* JADX INFO: renamed from: d0 */
    public final AbstractC22241Vf f71856d0;

    /* JADX INFO: renamed from: e0 */
    public long f71857e0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(7);
        f71854f0 = c8869f;
        c8869f.m11700a(0, new String[]{"view_loader_include"}, new int[]{3}, new int[]{R.layout.view_loader_include});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71855g0 = sparseIntArray;
        sparseIntArray.put(R.id.library_tabs_and_viewpager2_container, 4);
        sparseIntArray.put(R.id.banner_host, 5);
        sparseIntArray.put(R.id.init_import_progress_loader, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22010I4(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 7, f71854f0, f71855g0);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[5];
        Loader loader = (Loader) objArrM11671C[6];
        FrameLayout frameLayout2 = (FrameLayout) objArrM11671C[0];
        ViewPager2 viewPager2 = (ViewPager2) objArrM11671C[2];
        super(interfaceC8877f, view, frameLayout, loader, frameLayout2, viewPager2, (TabLayout) objArrM11671C[1]);
        this.f71857e0 = -1L;
        this.f71791Z.setTag(null);
        this.f71792a0.setTag(null);
        AbstractC22241Vf abstractC22241Vf = (AbstractC22241Vf) objArrM11671C[3];
        this.f71856d0 = abstractC22241Vf;
        if (abstractC22241Vf != null) {
            abstractC22241Vf.f31024l = this;
        }
        this.f71793b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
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
            this.f71857e0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: g0 */
    public final void mo11685g0(InterfaceC9131C interfaceC9131C) {
        super.mo11685g0(interfaceC9131C);
        this.f71856d0.mo11685g0(interfaceC9131C);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (418 != i10) {
            return false;
        }
        mo28644o0((AbstractC9138H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM11674e0;
        synchronized (this) {
            j10 = this.f71857e0;
            this.f71857e0 = 0L;
        }
        AbstractC9138H<Integer> abstractC9138H = this.f71794c0;
        long j11 = 3 & j10;
        if (j11 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null);
        } else {
            iM11674e0 = 0;
        }
        if (j11 != 0) {
            C21972G0.m28603A(this.f71791Z, iM11674e0, 0.0f);
        }
        if ((j10 & 2) != 0) {
            this.f71792a0.setUserInputEnabled(false);
            TabLayout tabLayout = this.f71793b0;
            float dimension = tabLayout.getResources().getDimension(R.dimen.endMargin);
            DateFormat dateFormat = C21972G0.f71679a;
            if (dimension != 0.0f) {
                tabLayout.setPaddingRelative((int) dimension, 0, 0, 0);
            }
        }
        this.f71856d0.m11692m();
    }

    @Override // p829q8.AbstractC21993H4
    /* JADX INFO: renamed from: o0 */
    public final void mo28644o0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f71794c0 = abstractC9138H;
        synchronized (this) {
            this.f71857e0 |= 1;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f71857e0 != 0) {
                    return true;
                }
                return this.f71856d0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71857e0 = 2L;
        }
        this.f71856d0.mo11697x();
        m11684b0();
    }
}
