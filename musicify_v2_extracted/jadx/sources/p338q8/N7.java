package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N7 extends M7 implements b.a, c.a {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final SparseIntArray f70649k0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final ConstraintLayout f70650g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f70651h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final c f70652i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70653j0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70649k0 = sparseIntArray;
        sparseIntArray.put(R.id.top_guideline, 7);
        sparseIntArray.put(R.id.bottom_guideline, 8);
        sparseIntArray.put(R.id.height_calculation, 9);
        sparseIntArray.put(R.id.image_text_horizontal_space, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public N7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, null, f70649k0);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        CustomTextView customTextView2 = (CustomTextView) objArrC[4];
        View view2 = (View) objArrC[6];
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        CustomTextView customTextView3 = (CustomTextView) objArrC[5];
        CustomTextView customTextView4 = (CustomTextView) objArrC[3];
        super(view, view2, fVar, customImageView, customTextView, customTextView2, customTextView3, customTextView4);
        this.f70653j0 = -1L;
        k(InterfaceC6171w0.class);
        this.f70527Y.setTag(null);
        ((CustomTextView) this.f70531c0).setTag(null);
        this.f70534f0.setTag(null);
        this.f70526X.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f70650g0 = constraintLayout;
        constraintLayout.setTag(null);
        ((CustomTextView) this.f70532d0).setTag(null);
        ((CustomTextView) this.f70533e0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70651h0 = new b(this, 1);
        this.f70652i0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70653j0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f70653j0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70653j0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f70653j0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70529a0;
        int i11 = this.f70530b0;
        CollectionItemView collectionItemView = this.f70528Z;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70529a0;
        int i10 = this.f70530b0;
        CollectionItemView collectionItemView = this.f70528Z;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f70530b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70653j0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f70528Z = collectionItemView;
            synchronized (this) {
                this.f70653j0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f70529a0 = (R0) obj;
        synchronized (this) {
            this.f70653j0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d A[PHI: r2
      0x002d: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x0016, B:16:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        long j12;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        String str;
        String strM;
        String strO;
        String imageUrl;
        Spanned spannedFromHtml;
        Spanned spanned;
        boolean z12;
        int iN;
        int iL;
        boolean z13;
        String title;
        synchronized (this) {
            j10 = this.f70653j0;
            this.f70653j0 = 0L;
        }
        int i13 = this.f70530b0;
        CollectionItemView collectionItemView = this.f70528Z;
        long j13 = j10 & 66;
        boolean zIsExplicit = false;
        if (j13 == 0) {
            i10 = 0;
        } else {
            boolean z14 = i13 == 0;
            if (j13 != 0) {
                j10 |= z14 ? 256L : 128L;
            }
            if (z14) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        if ((121 & j10) != 0) {
            long j14 = j10 & 65;
            j11 = 0;
            if (j14 != 0) {
                iN = H7.N(this.f30564d.getContext(), collectionItemView);
                strM = H7.M(this.f30564d.getContext(), collectionItemView);
                j12 = 66;
                this.f30564d.getContext();
                strO = H7.O(collectionItemView);
                this.f30564d.getContext();
                iL = H7.L(collectionItemView);
                z11 = strM == null;
                z13 = strO == null;
                if (j14 != 0) {
                    j10 |= z11 ? 4096L : 2048L;
                }
                if ((j10 & 65) != 0) {
                    j10 |= z13 ? 1024L : 512L;
                }
            } else {
                j12 = 66;
                iN = 0;
                iL = 0;
                z13 = false;
                z11 = false;
                strM = null;
                strO = null;
            }
            if ((j10 & 113) == 0 || collectionItemView == null) {
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 73) == 0 || collectionItemView == null) {
                int i14 = iL;
                i11 = iN;
                str = title;
                i12 = i14;
                boolean z15 = zIsExplicit;
                zIsExplicit = z13;
                z10 = z15;
                imageUrl = null;
            } else {
                imageUrl = collectionItemView.getImageUrl();
                int i15 = iL;
                i11 = iN;
                str = title;
                i12 = i15;
                boolean z16 = zIsExplicit;
                zIsExplicit = z13;
                z10 = z16;
            }
        } else {
            j11 = 0;
            j12 = 66;
            i11 = 0;
            i12 = 0;
            z10 = false;
            z11 = false;
            str = null;
            strM = null;
            strO = null;
            imageUrl = null;
        }
        long j15 = 65 & j10;
        if (j15 != j11) {
            if (zIsExplicit) {
                strO = "";
            }
            if (z11) {
                strM = "";
            }
            Spanned spannedFromHtml2 = Html.fromHtml(strO);
            spannedFromHtml = Html.fromHtml(strM);
            spanned = spannedFromHtml2;
        } else {
            spannedFromHtml = null;
            spanned = null;
        }
        if (j15 != j11) {
            e.a(this.f70527Y, spannedFromHtml);
            this.f70527Y.setVisibility(i11);
            e.a((CustomTextView) this.f70531c0, spanned);
            ((CustomTextView) this.f70531c0).setVisibility(i12);
            W2 w2P = this.f30570k.p();
            w2P.J((CustomTextView) this.f70532d0, collectionItemView);
            G0.w((CustomTextView) this.f70533e0, collectionItemView);
            G0.t((CustomTextView) this.f70533e0, collectionItemView);
        }
        if ((j10 & j12) != j11) {
            this.f70534f0.setVisibility(i10);
        }
        if ((j10 & 73) != j11) {
            z12 = z10;
            G0.m((InterfaceC6171w0) this.f30570k, this.f70526X, imageUrl, collectionItemView, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            z12 = z10;
        }
        if ((64 & j10) != j11) {
            this.f70650g0.setOnClickListener(this.f70651h0);
            this.f70650g0.setOnLongClickListener(this.f70652i0);
        }
        if ((81 & j10) != j11) {
            e.a((CustomTextView) this.f70533e0, str);
        }
        if ((j10 & 113) != j11) {
            T1.b((CustomTextView) this.f70533e0, z12, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70653j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70653j0 = 64L;
        }
        b0();
    }
}
