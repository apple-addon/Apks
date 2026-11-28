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

/* JADX INFO: renamed from: q8.b7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5823b7 extends AbstractC5806a7 implements b.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final SparseIntArray f71922i0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final RelativeLayout f71923e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f71924f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f71925g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71926h0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71922i0 = sparseIntArray;
        sparseIntArray.put(R.id.title_text_wrapper, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5823b7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 6, null, f71922i0);
        View view2 = (View) objArrC[1];
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        CustomTextView customTextView3 = (CustomTextView) objArrC[4];
        super(fVar, view, view2, customTextView, customTextView2, customTextView3);
        this.f71926h0 = -1L;
        k(InterfaceC6171w0.class);
        this.f71827X.setTag(null);
        this.f71828Y.setTag(null);
        this.f71829Z.setTag(null);
        this.f71830a0.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f71923e0 = relativeLayout;
        relativeLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71924f0 = new b(this, 2);
        this.f71925g0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71926h0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71926h0 |= 16;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f71926h0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f71833d0;
            CollectionItemView collectionItemView = this.f71831b0;
            if (r10 != null) {
                r10.x(view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        R0 r11 = this.f71833d0;
        CollectionItemView collectionItemView2 = this.f71831b0;
        if (r11 != null) {
            r11.x(view, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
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
        this.f71832c0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f71926h0 |= 4;
        }
        notifyPropertyChanged(BR.isSeeAllInvisible);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x0099  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7 A[PHI: r2
      0x00f7: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:64:0x00e2, B:73:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        String string;
        String secondarySubTitle;
        int i10;
        boolean zJ;
        int iB;
        boolean z10;
        int i11;
        synchronized (this) {
            j10 = this.f71926h0;
            this.f71926h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71831b0;
        boolean z11 = this.f71832c0;
        Spanned spannedFromHtml = null;
        if ((113 & j10) != 0) {
            long j13 = j10 & 97;
            if (j13 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z10 = secondarySubTitle == null;
                if (j13 != 0) {
                    j10 = z10 ? j10 | 256 : j10 | 128;
                }
            } else {
                secondarySubTitle = null;
                z10 = false;
            }
            long j14 = j10 & 81;
            if (j14 != 0) {
                String title = collectionItemView != null ? collectionItemView.getTitle() : null;
                j11 = 0;
                j12 = 65;
                string = this.f71828Y.getResources().getString(R.string.ax_section_title_heading, title);
                boolean z12 = title == null;
                if (j14 != 0) {
                    j10 |= z12 ? 4096L : 2048L;
                }
                if (z12) {
                    i10 = 8;
                }
                if ((j10 & j12) != j11) {
                    zJ = G0.j(collectionItemView);
                    iB = G0.b(collectionItemView);
                } else {
                    zJ = false;
                    iB = 0;
                }
            } else {
                j11 = 0;
                j12 = 65;
                string = null;
            }
            i10 = 0;
            if ((j10 & j12) != j11) {
                zJ = G0.j(collectionItemView);
                iB = G0.b(collectionItemView);
            } else {
                zJ = false;
                iB = 0;
            }
        } else {
            j11 = 0;
            j12 = 65;
            string = null;
            secondarySubTitle = null;
            i10 = 0;
            zJ = false;
            iB = 0;
            z10 = false;
        }
        long j15 = j10 & 101;
        if (j15 != j11 && j15 != j11) {
            j10 = z11 ? j10 | 16384 : j10 | 8192;
        }
        if ((j10 & 8192) != j11) {
            if (collectionItemView != null) {
                secondarySubTitle = collectionItemView.getSecondarySubTitle();
            }
            z10 = secondarySubTitle == null;
            if ((j10 & 97) != j11) {
                j10 = z10 ? j10 | 256 : j10 | 128;
            }
        }
        long j16 = j10 & 101;
        if (j16 != j11) {
            boolean z13 = z11 ? true : z10;
            if (j16 != j11) {
                j10 |= z13 ? 1024L : 512L;
            }
            i11 = z13 ? 8 : 0;
        }
        long j17 = j10 & 97;
        if (j17 != j11) {
            if (z10) {
                secondarySubTitle = "";
            }
            spannedFromHtml = Html.fromHtml(secondarySubTitle);
        }
        Spanned spanned = spannedFromHtml;
        if ((j10 & j12) != j11) {
            this.f71827X.setVisibility(iB);
            this.f30570k.p().G(this.f71828Y, collectionItemView, zJ);
            I2.f.b(this.f71828Y, this.f71925g0, zJ);
            this.f30570k.p().l(this.f71830a0, collectionItemView);
        }
        if ((j10 & 81) != j11) {
            if (ViewDataBinding.f30553L >= 4) {
                this.f71828Y.setContentDescription(string);
            }
            this.f71923e0.setVisibility(i10);
        }
        if (j17 != j11) {
            e.a(this.f71829Z, spanned);
        }
        if ((j10 & 101) != j11) {
            this.f71829Z.setVisibility(i11);
        }
        if ((j10 & 64) != j11) {
            this.f71830a0.setOnClickListener(this.f71924f0);
        }
    }

    @Override // p338q8.AbstractC5806a7
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f71831b0 = collectionItemView;
        synchronized (this) {
            this.f71926h0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC5806a7
    public final void p0(R0 r10) {
        this.f71833d0 = r10;
        synchronized (this) {
            this.f71926h0 |= 8;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71926h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71926h0 = 64L;
        }
        b0();
    }
}
