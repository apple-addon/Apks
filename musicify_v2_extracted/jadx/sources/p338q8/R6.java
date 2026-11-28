package p338q8;

import I2.e;
import U8.b;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R6 extends Q6 implements b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final SparseIntArray f70998i0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final RelativeLayout f70999e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f71000f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f71001g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71002h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70998i0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.title_text_wrapper, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public R6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, f70998i0);
        View view2 = (View) objArrC[4];
        CustomTextView customTextView = (CustomTextView) objArrC[1];
        CustomTextView customTextView2 = (CustomTextView) objArrC[2];
        CustomTextView customTextView3 = (CustomTextView) objArrC[3];
        super(fVar, view, view2, customTextView, customTextView2, customTextView3);
        this.f71002h0 = -1L;
        k(InterfaceC6171w0.class);
        this.f70886Y.setTag(null);
        this.f70887Z.setTag(null);
        this.f70888a0.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f70999e0 = relativeLayout;
        relativeLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71000f0 = new b(this, 1);
        this.f71001g0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71002h0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71002h0 |= 8;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f71002h0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f70891d0;
            CollectionItemView collectionItemView = this.f70889b0;
            if (r10 != null) {
                r10.x(view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        R0 r11 = this.f70891d0;
        CollectionItemView collectionItemView2 = this.f70889b0;
        if (r11 != null) {
            r11.x(view, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (250 != i10) {
            if (95 != i10) {
                return false;
            }
            p0((R0) obj);
            return true;
        }
        this.f70890c0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f71002h0 |= 2;
        }
        notifyPropertyChanged(BR.isSeeAllInvisible);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x0095  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f1 A[PHI: r2
      0x00f1: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:64:0x00dc, B:73:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        String string;
        String secondarySubTitle;
        int i10;
        boolean zJ;
        boolean z10;
        int i11;
        synchronized (this) {
            j10 = this.f71002h0;
            this.f71002h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f70889b0;
        boolean z11 = this.f70890c0;
        Spanned spannedFromHtml = null;
        if ((57 & j10) != 0) {
            long j13 = j10 & 49;
            if (j13 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z10 = secondarySubTitle == null;
                if (j13 != 0) {
                    j10 = z10 ? j10 | 128 : j10 | 64;
                }
            } else {
                secondarySubTitle = null;
                z10 = false;
            }
            long j14 = j10 & 41;
            if (j14 != 0) {
                String title = collectionItemView != null ? collectionItemView.getTitle() : null;
                j11 = 0;
                j12 = 33;
                string = this.f70886Y.getResources().getString(R.string.ax_section_title_heading, title);
                boolean z12 = title == null;
                if (j14 != 0) {
                    j10 |= z12 ? 2048L : 1024L;
                }
                if (z12) {
                    i10 = 8;
                }
                if ((j10 & j12) != j11) {
                    zJ = G0.j(collectionItemView);
                } else {
                    zJ = false;
                }
            } else {
                j11 = 0;
                j12 = 33;
                string = null;
            }
            i10 = 0;
            if ((j10 & j12) != j11) {
                zJ = G0.j(collectionItemView);
            } else {
                zJ = false;
            }
        } else {
            j11 = 0;
            j12 = 33;
            string = null;
            secondarySubTitle = null;
            i10 = 0;
            zJ = false;
            z10 = false;
        }
        long j15 = j10 & 51;
        if (j15 != j11 && j15 != j11) {
            j10 = z11 ? j10 | 8192 : j10 | 4096;
        }
        if ((j10 & 4096) != j11) {
            if (collectionItemView != null) {
                secondarySubTitle = collectionItemView.getSecondarySubTitle();
            }
            z10 = secondarySubTitle == null;
            if ((j10 & 49) != j11) {
                j10 = z10 ? j10 | 128 : j10 | 64;
            }
        }
        long j16 = j10 & 51;
        if (j16 != j11) {
            boolean z13 = z11 ? true : z10;
            if (j16 != j11) {
                j10 |= z13 ? 512L : 256L;
            }
            i11 = z13 ? 8 : 0;
        }
        long j17 = j10 & 49;
        if (j17 != j11) {
            if (z10) {
                secondarySubTitle = "";
            }
            spannedFromHtml = Html.fromHtml(secondarySubTitle);
        }
        Spanned spanned = spannedFromHtml;
        if ((41 & j10) != j11) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f70886Y.setContentDescription(string);
            }
            this.f70999e0.setVisibility(i10);
        }
        if ((j10 & j12) != j11) {
            this.f30570k.p().G(this.f70886Y, collectionItemView, zJ);
            I2.f.b(this.f70886Y, this.f71000f0, zJ);
            this.f30570k.p().l(this.f70888a0, collectionItemView);
        }
        if (j17 != j11) {
            e.a(this.f70887Z, spanned);
        }
        if ((j10 & 51) != j11) {
            this.f70887Z.setVisibility(i11);
        }
        if ((j10 & 32) != j11) {
            this.f70888a0.setOnClickListener(this.f71001g0);
        }
    }

    @Override // p338q8.Q6
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f70889b0 = collectionItemView;
        synchronized (this) {
            this.f71002h0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.Q6
    public final void p0(R0 r10) {
        this.f70891d0 = r10;
        synchronized (this) {
            this.f71002h0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71002h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71002h0 = 32L;
        }
        b0();
    }
}
