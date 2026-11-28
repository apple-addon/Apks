package p338q8;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5990l5 extends AbstractC5973k5 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final ViewDataBinding.f f72855n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final SparseIntArray f72856o0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Vf f72857l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f72858m0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(9);
        f72855n0 = fVar;
        fVar.a(0, new String[]{"search_layout"}, new int[]{3}, new int[]{R.layout.search_layout});
        fVar.a(1, new String[]{"content_layout_search2_results", "view_loader_include", "search_custom_no_content_available"}, new int[]{5, 6, 7}, new int[]{R.layout.content_layout_search2_results, R.layout.view_loader_include, R.layout.search_custom_no_content_available});
        fVar.a(2, new String[]{"query_summarization_search_layout"}, new int[]{4}, new int[]{R.layout.query_summarization_search_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72856o0 = sparseIntArray;
        sparseIntArray.put(R.id.query_context_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5990l5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 9, f72855n0, f72856o0);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        LinearLayout linearLayout2 = (LinearLayout) objArrC[2];
        super(fVar, view, linearLayout, linearLayout2, (Mb) objArrC[4], (C2) objArrC[5], (AbstractC5997lc) objArrC[3], (AbstractC5896fc) objArrC[7]);
        this.f72858m0 = -1L;
        this.f72777X.setTag(null);
        ((CoordinatorLayout) objArrC[1]).setTag(null);
        Vf vf2 = (Vf) objArrC[6];
        this.f72857l0 = vf2;
        if (vf2 != null) {
            vf2.l = this;
        }
        this.f72778Y.setTag(null);
        Mb mb2 = this.f72779Z;
        if (mb2 != null) {
            mb2.l = this;
        }
        C2 c10 = this.f72780a0;
        if (c10 != null) {
            c10.l = this;
        }
        AbstractC5997lc abstractC5997lc = this.f72781b0;
        if (abstractC5997lc != null) {
            abstractC5997lc.l = this;
        }
        AbstractC5896fc abstractC5896fc = this.f72782c0;
        if (abstractC5896fc != null) {
            abstractC5896fc.l = this;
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
                this.f72858m0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72858m0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72858m0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72858m0 |= 8;
            }
            return true;
        }
        if (i10 != 4) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72858m0 |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(C c10) {
        super.g0(c10);
        this.f72781b0.g0(c10);
        this.f72779Z.g0(c10);
        this.f72780a0.g0(c10);
        this.f72857l0.g0(c10);
        this.f72782c0.g0(c10);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (2 == i10) {
            o0(((Integer) obj).intValue());
            return true;
        }
        if (181 == i10) {
            p0((Float) obj);
            return true;
        }
        if (349 == i10) {
            u0((String) obj);
            return true;
        }
        if (205 == i10) {
            q0(((Boolean) obj).booleanValue());
            return true;
        }
        if (347 == i10) {
            s0((String) obj);
            return true;
        }
        if (346 == i10) {
            r0((CharSequence) obj);
            return true;
        }
        if (418 == i10) {
            v0((H) obj);
            return true;
        }
        if (348 != i10) {
            return false;
        }
        t0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean zIsEmpty;
        int iE0;
        synchronized (this) {
            j10 = this.f72858m0;
            this.f72858m0 = 0L;
        }
        int i10 = this.f72785f0;
        Float f10 = this.f72790k0;
        String str = this.f72786g0;
        boolean z10 = this.f72783d0;
        String str2 = this.f72788i0;
        CharSequence charSequence = this.f72789j0;
        H<Integer> h3 = this.f72784e0;
        String str3 = this.f72787h0;
        long j11 = j10 & 6272;
        int i11 = 0;
        if (j11 != 0) {
            zIsEmpty = TextUtils.isEmpty(str);
            if (j11 != 0) {
                j10 = zIsEmpty ? j10 | 65536 : j10 | 32768;
            }
        } else {
            zIsEmpty = false;
        }
        long j12 = j10 & 4392;
        if (j12 != 0 && j12 != 0) {
            j10 = z10 ? j10 | 16384 : j10 | 8192;
        }
        if ((j10 & 8192) != 0) {
            iE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null) + i10;
        } else {
            iE0 = 0;
        }
        boolean zIsEmpty2 = (j10 & 65536) != 0 ? TextUtils.isEmpty(str3) : false;
        float f11 = 0.0f;
        if ((j10 & 4392) != 0 && !z10) {
            f11 = iE0;
        }
        float f12 = f11;
        long j13 = j10 & 6272;
        if (j13 != 0) {
            if (!zIsEmpty) {
                zIsEmpty2 = false;
            }
            if (j13 != 0) {
                j10 |= zIsEmpty2 ? 262144L : 131072L;
            }
            if (zIsEmpty2) {
                i11 = 8;
            }
        }
        int i12 = i11;
        if ((j10 & 4392) != 0) {
            I2.f.f(this.f72777X, f12);
        }
        if ((6272 & j10) != 0) {
            this.f72778Y.setVisibility(i12);
        }
        if ((4160 & j10) != 0) {
            this.f72779Z.o0(f10);
            this.f72780a0.o0(f10);
            this.f72781b0.o0(f10);
            this.f72782c0.o0(f10);
        }
        if ((4608 & j10) != 0) {
            this.f72779Z.q0(str2);
        }
        if ((6144 & j10) != 0) {
            this.f72779Z.r0(str3);
        }
        if ((4224 & j10) != 0) {
            this.f72779Z.s0(str);
        }
        if ((j10 & 5120) != 0) {
            this.f72779Z.p0(charSequence);
        }
        this.f72781b0.m();
        this.f72779Z.m();
        this.f72780a0.m();
        this.f72857l0.m();
        this.f72782c0.m();
    }

    @Override // p338q8.AbstractC5973k5
    public final void o0(int i10) {
        this.f72785f0 = i10;
        synchronized (this) {
            this.f72858m0 |= 32;
        }
        notifyPropertyChanged(2);
        b0();
    }

    @Override // p338q8.AbstractC5973k5
    public final void p0(Float f10) {
        this.f72790k0 = f10;
        synchronized (this) {
            this.f72858m0 |= 64;
        }
        notifyPropertyChanged(BR.horizontalMarginOverride);
        b0();
    }

    @Override // p338q8.AbstractC5973k5
    public final void q0(boolean z10) {
        this.f72783d0 = z10;
        synchronized (this) {
            this.f72858m0 |= 256;
        }
        notifyPropertyChanged(BR.isAddMusicMode);
        b0();
    }

    @Override // p338q8.AbstractC5973k5
    public final void r0(CharSequence charSequence) {
        this.f72789j0 = charSequence;
        synchronized (this) {
            this.f72858m0 |= 1024;
        }
        notifyPropertyChanged(BR.querySummarizationLink);
        b0();
    }

    @Override // p338q8.AbstractC5973k5
    public final void s0(String str) {
        this.f72788i0 = str;
        synchronized (this) {
            this.f72858m0 |= 512;
        }
        notifyPropertyChanged(347);
        b0();
    }

    @Override // p338q8.AbstractC5973k5
    public final void t0(String str) {
        this.f72787h0 = str;
        synchronized (this) {
            this.f72858m0 |= 2048;
        }
        notifyPropertyChanged(BR.querySummarizationText);
        b0();
    }

    @Override // p338q8.AbstractC5973k5
    public final void u0(String str) {
        this.f72786g0 = str;
        synchronized (this) {
            this.f72858m0 |= 128;
        }
        notifyPropertyChanged(BR.querySummarizationTitle);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f72858m0 != 0) {
                    return true;
                }
                return this.f72781b0.v() || this.f72779Z.v() || this.f72780a0.v() || this.f72857l0.v() || this.f72782c0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.AbstractC5973k5
    public final void v0(H<Integer> h3) {
        m0(3, h3);
        this.f72784e0 = h3;
        synchronized (this) {
            this.f72858m0 |= 8;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72858m0 = 4096L;
        }
        this.f72781b0.x();
        this.f72779Z.x();
        this.f72780a0.x();
        this.f72857l0.x();
        this.f72782c0.x();
        b0();
    }
}
