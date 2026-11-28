package p338q8;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import java.text.DateFormat;
import p199j7.a;

/* JADX INFO: renamed from: q8.t8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6128t8 extends AbstractC6111s8 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final ViewDataBinding.f f73556q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final SparseIntArray f73557r0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73558p0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(15);
        f73556q0 = fVar;
        fVar.a(1, new String[]{"content_layout_library_section"}, new int[]{8}, new int[]{R.layout.content_layout_library_section});
        fVar.a(3, new String[]{"library_details_search_bar", "library_details_search_bar"}, new int[]{6, 7}, new int[]{R.layout.library_details_search_bar, R.layout.library_details_search_bar});
        fVar.a(5, new String[]{"bubble_tip_standard"}, new int[]{9}, new int[]{R.layout.bubble_tip_standard});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73557r0 = sparseIntArray;
        sparseIntArray.put(R.id.floating_app_bar_container, 10);
        sparseIntArray.put(R.id.blur_target, 11);
        sparseIntArray.put(R.id.app_bar, 12);
        sparseIntArray.put(R.id.library_artist_detail_page_header, 13);
        sparseIntArray.put(R.id.toolbar_title, 14);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73558p0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73558p0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73558p0 |= 4;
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
            this.f73558p0 |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (27 == i10) {
            q0(((Integer) obj).intValue());
            return true;
        }
        if (292 == i10) {
            s0(((Float) obj).floatValue());
            return true;
        }
        if (310 == i10) {
            t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (83 == i10) {
            r0(((Integer) obj).intValue());
            return true;
        }
        if (23 == i10) {
            p0((String) obj);
            return true;
        }
        if (22 != i10) {
            return false;
        }
        o0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73558p0;
            this.f73558p0 = 0L;
        }
        int i10 = this.f73450k0;
        float f10 = this.f73454o0;
        boolean z10 = this.f73453n0;
        int i11 = this.f73452m0;
        String str = this.f73449j0;
        int i12 = this.f73451l0;
        long j11 = 1056 & j10;
        long j12 = 1088 & j10;
        long j13 = 1152 & j10;
        long j14 = 1792 & j10;
        if ((1040 & j10) != 0) {
            this.f73438Y.setBackground(new ColorDrawable(i10));
        }
        if (j14 != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f73438Y, str, null, a.SPECIFIC_RECTANGLE, EnumC3607i0.CIRCLE, null, Integer.valueOf(i12), null, 0.0f, null);
        }
        if (j12 != 0) {
            this.f73443d0.o0(z10);
        }
        if ((j10 & 1024) != 0) {
            this.f73446g0.o0(this.f30564d.getResources().getDimension(R.dimen.endMargin));
            this.f73446g0.t0(true);
            this.f73446g0.v0(this.f30564d.getResources().getDimension(R.dimen.tooltip_arrow_height));
            this.f73446g0.u0(-1.0f);
            this.f73446g0.A0(false);
            this.f73446g0.s0(this.f30564d.getResources().getDimension(R.dimen.tooltip_symbol_width));
            this.f73446g0.p0(this.f30564d.getResources().getDimension(R.dimen.tooltip_symbol_height));
            this.f73446g0.q0(Bj.a.f(this.f30564d.getContext(), R.drawable.ic_bubbletip_clock));
            this.f73446g0.r0(Integer.valueOf(ViewDataBinding.p(this.f30564d, R.color.secondary_label_color)));
            this.f73446g0.setTitle(this.f30564d.getResources().getString(R.string.tooltip_sort_title));
            this.f73446g0.w0(this.f30564d.getResources().getString(R.string.tooltip_sort_description));
        }
        if (j11 != 0) {
            CollapsingToolbarLayout collapsingToolbarLayout = this.f73447h0;
            DateFormat dateFormat = G0.f69971a;
            if (collapsingToolbarLayout != null) {
                collapsingToolbarLayout.setMinimumHeight((int) f10);
            }
        }
        if (j13 != 0) {
            this.f30570k.p();
            CollapsingToolbarLayout collapsingToolbarLayout2 = this.f73447h0;
            AppBarLayout.e eVar = (AppBarLayout.e) collapsingToolbarLayout2.getLayoutParams();
            eVar.f54257a = i11;
            collapsingToolbarLayout2.setLayoutParams(eVar);
        }
        this.f73439Z.m();
        this.f73445f0.m();
        this.f73443d0.m();
        this.f73446g0.m();
    }

    @Override // p338q8.AbstractC6111s8
    public final void o0(int i10) {
        this.f73451l0 = i10;
        synchronized (this) {
            this.f73558p0 |= 512;
        }
        notifyPropertyChanged(22);
        b0();
    }

    @Override // p338q8.AbstractC6111s8
    public final void p0(String str) {
        this.f73449j0 = str;
        synchronized (this) {
            this.f73558p0 |= 256;
        }
        notifyPropertyChanged(23);
        b0();
    }

    @Override // p338q8.AbstractC6111s8
    public final void q0(int i10) {
        this.f73450k0 = i10;
        synchronized (this) {
            this.f73558p0 |= 16;
        }
        notifyPropertyChanged(27);
        b0();
    }

    @Override // p338q8.AbstractC6111s8
    public final void r0(int i10) {
        this.f73452m0 = i10;
        synchronized (this) {
            this.f73558p0 |= 128;
        }
        notifyPropertyChanged(83);
        b0();
    }

    @Override // p338q8.AbstractC6111s8
    public final void s0(float f10) {
        this.f73454o0 = f10;
        synchronized (this) {
            this.f73558p0 |= 32;
        }
        notifyPropertyChanged(BR.minHeightCollapsingToolbar);
        b0();
    }

    @Override // p338q8.AbstractC6111s8
    public final void t0(boolean z10) {
        this.f73453n0 = z10;
        synchronized (this) {
            this.f73558p0 |= 64;
        }
        notifyPropertyChanged(BR.offline);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73558p0 != 0) {
                    return true;
                }
                return this.f73439Z.v() || this.f73445f0.v() || this.f73443d0.v() || this.f73446g0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73558p0 = 1024L;
        }
        this.f73439Z.x();
        this.f73445f0.x();
        this.f73443d0.x();
        this.f73446g0.x();
        b0();
    }
}
