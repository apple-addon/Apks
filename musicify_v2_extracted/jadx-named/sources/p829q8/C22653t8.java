package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.text.DateFormat;
import p041Bj.C0433a;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.t8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22653t8 extends AbstractC22636s8 {

    /* JADX INFO: renamed from: q0 */
    public static final ViewDataBinding.C8869f f75264q0;

    /* JADX INFO: renamed from: r0 */
    public static final SparseIntArray f75265r0;

    /* JADX INFO: renamed from: p0 */
    public long f75266p0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(15);
        f75264q0 = c8869f;
        c8869f.m11700a(1, new String[]{"content_layout_library_section"}, new int[]{8}, new int[]{R.layout.content_layout_library_section});
        c8869f.m11700a(3, new String[]{"library_details_search_bar", "library_details_search_bar"}, new int[]{6, 7}, new int[]{R.layout.library_details_search_bar, R.layout.library_details_search_bar});
        c8869f.m11700a(5, new String[]{"bubble_tip_standard"}, new int[]{9}, new int[]{R.layout.bubble_tip_standard});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75265r0 = sparseIntArray;
        sparseIntArray.put(R.id.floating_app_bar_container, 10);
        sparseIntArray.put(R.id.blur_target, 11);
        sparseIntArray.put(R.id.app_bar, 12);
        sparseIntArray.put(R.id.library_artist_detail_page_header, 13);
        sparseIntArray.put(R.id.toolbar_title, 14);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75266p0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75266p0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75266p0 |= 4;
            }
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f75266p0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (27 == i10) {
            mo29037q0(((Integer) obj).intValue());
            return true;
        }
        if (292 == i10) {
            mo29039s0(((Float) obj).floatValue());
            return true;
        }
        if (310 == i10) {
            mo29040t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (83 == i10) {
            mo29038r0(((Integer) obj).intValue());
            return true;
        }
        if (23 == i10) {
            mo29036p0((String) obj);
            return true;
        }
        if (22 != i10) {
            return false;
        }
        mo29035o0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f75266p0;
            this.f75266p0 = 0L;
        }
        int i10 = this.f75158k0;
        float f10 = this.f75162o0;
        boolean z10 = this.f75161n0;
        int i11 = this.f75160m0;
        String str = this.f75157j0;
        int i12 = this.f75159l0;
        long j11 = 1056 & j10;
        long j12 = 1088 & j10;
        long j13 = 1152 & j10;
        long j14 = 1792 & j10;
        if ((1040 & j10) != 0) {
            this.f75146Y.setBackground(new ColorDrawable(i10));
        }
        if (j14 != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f75146Y, str, null, EnumC19326a.SPECIFIC_RECTANGLE, EnumC12444i0.CIRCLE, null, Integer.valueOf(i12), null, 0.0f, null);
        }
        if (j12 != 0) {
            this.f75151d0.mo28562o0(z10);
        }
        if ((j10 & 1024) != 0) {
            this.f75154g0.mo28752o0(this.f31017d.getResources().getDimension(R.dimen.endMargin));
            this.f75154g0.mo28757t0(true);
            this.f75154g0.mo28759v0(this.f31017d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f75154g0.mo28758u0(-1.0f);
            this.f75154g0.mo28751A0(false);
            this.f75154g0.mo28756s0(this.f31017d.getResources().getDimension(R.dimen.tooltip_symbol_width));
            this.f75154g0.mo28753p0(this.f31017d.getResources().getDimension(R.dimen.tooltip_symbol_height));
            this.f75154g0.mo28754q0(C0433a.m810f(this.f31017d.getContext(), R.drawable.ic_bubbletip_clock));
            this.f75154g0.mo28755r0(Integer.valueOf(ViewDataBinding.m11677p(this.f31017d, R.color.secondary_label_color)));
            this.f75154g0.setTitle(this.f31017d.getResources().getString(R.string.tooltip_sort_title));
            this.f75154g0.mo28760w0(this.f31017d.getResources().getString(R.string.tooltip_sort_description));
        }
        if (j11 != 0) {
            CollapsingToolbarLayout collapsingToolbarLayout = this.f75155h0;
            DateFormat dateFormat = C21972G0.f71679a;
            if (collapsingToolbarLayout != null) {
                collapsingToolbarLayout.setMinimumHeight((int) f10);
            }
        }
        if (j13 != 0) {
            this.f31023k.mo11711p();
            CollapsingToolbarLayout collapsingToolbarLayout2 = this.f75155h0;
            AppBarLayout.C17535e c17535e = (AppBarLayout.C17535e) collapsingToolbarLayout2.getLayoutParams();
            c17535e.f55704a = i11;
            collapsingToolbarLayout2.setLayoutParams(c17535e);
        }
        this.f75147Z.m11692m();
        this.f75153f0.m11692m();
        this.f75151d0.m11692m();
        this.f75154g0.m11692m();
    }

    @Override // p829q8.AbstractC22636s8
    /* JADX INFO: renamed from: o0 */
    public final void mo29035o0(int i10) {
        this.f75159l0 = i10;
        synchronized (this) {
            this.f75266p0 |= 512;
        }
        notifyPropertyChanged(22);
        m11684b0();
    }

    @Override // p829q8.AbstractC22636s8
    /* JADX INFO: renamed from: p0 */
    public final void mo29036p0(String str) {
        this.f75157j0 = str;
        synchronized (this) {
            this.f75266p0 |= 256;
        }
        notifyPropertyChanged(23);
        m11684b0();
    }

    @Override // p829q8.AbstractC22636s8
    /* JADX INFO: renamed from: q0 */
    public final void mo29037q0(int i10) {
        this.f75158k0 = i10;
        synchronized (this) {
            this.f75266p0 |= 16;
        }
        notifyPropertyChanged(27);
        m11684b0();
    }

    @Override // p829q8.AbstractC22636s8
    /* JADX INFO: renamed from: r0 */
    public final void mo29038r0(int i10) {
        this.f75160m0 = i10;
        synchronized (this) {
            this.f75266p0 |= 128;
        }
        notifyPropertyChanged(83);
        m11684b0();
    }

    @Override // p829q8.AbstractC22636s8
    /* JADX INFO: renamed from: s0 */
    public final void mo29039s0(float f10) {
        this.f75162o0 = f10;
        synchronized (this) {
            this.f75266p0 |= 32;
        }
        notifyPropertyChanged(C13449BR.minHeightCollapsingToolbar);
        m11684b0();
    }

    @Override // p829q8.AbstractC22636s8
    /* JADX INFO: renamed from: t0 */
    public final void mo29040t0(boolean z10) {
        this.f75161n0 = z10;
        synchronized (this) {
            this.f75266p0 |= 64;
        }
        notifyPropertyChanged(C13449BR.offline);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75266p0 != 0) {
                    return true;
                }
                return this.f75147Z.mo11696v() || this.f75153f0.mo11696v() || this.f75151d0.mo11696v() || this.f75154g0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75266p0 = 1024L;
        }
        this.f75147Z.mo11697x();
        this.f75153f0.mo11697x();
        this.f75151d0.mo11697x();
        this.f75154g0.mo11697x();
        m11684b0();
    }
}
