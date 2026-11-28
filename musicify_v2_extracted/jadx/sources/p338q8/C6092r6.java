package p338q8;

import I2.e;
import U8.b;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import p199j7.a;

/* JADX INFO: renamed from: q8.r6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6092r6 extends AbstractC6076q6 implements b.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final SparseIntArray f73360o0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final PageHeaderActionButton f73361h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final TintableImageView f73362i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final b f73363j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final b f73364k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f73365l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f73366m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f73367n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73360o0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_layout, 8);
        sparseIntArray.put(R.id.duration, 9);
        sparseIntArray.put(R.id.meta_data_container, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6092r6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, null, f73360o0);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        CustomTextView customTextView2 = (CustomTextView) objArrC[4];
        CustomTextView customTextView3 = (CustomTextView) objArrC[5];
        ImageView imageView = (ImageView) objArrC[2];
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        super(fVar, view, relativeLayout, customTextView, customTextView2, customTextView3, imageView, customImageView);
        this.f73367n0 = -1L;
        this.f73262X.setTag(null);
        this.f73263Y.setTag(null);
        this.f73264Z.setTag(null);
        this.f73265a0.setTag(null);
        this.f73266b0.setTag(null);
        this.f73267c0.setTag(null);
        PageHeaderActionButton pageHeaderActionButton = (PageHeaderActionButton) objArrC[6];
        this.f73361h0 = pageHeaderActionButton;
        pageHeaderActionButton.setTag(null);
        TintableImageView tintableImageView = (TintableImageView) objArrC[7];
        this.f73362i0 = tintableImageView;
        tintableImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73363j0 = new b(this, 3);
        this.f73364k0 = new b(this, 1);
        this.f73365l0 = new b(this, 4);
        this.f73366m0 = new b(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73367n0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73367n0 |= 16;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73367n0 |= 32;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f73367n0 |= 64;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f73367n0 |= 128;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f73268d0;
            CollectionItemView collectionItemView = this.f73269e0;
            if (r10 != null) {
                r10.b(view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 == 2) {
            R0 r11 = this.f73268d0;
            int i11 = this.f73271g0;
            CollectionItemView collectionItemView2 = this.f73269e0;
            if (r11 != null) {
                r11.z(i11, view, collectionItemView2);
                return;
            }
            return;
        }
        if (i10 == 3) {
            R0 r12 = this.f73268d0;
            CollectionItemView collectionItemView3 = this.f73269e0;
            if (r12 != null) {
                r12.t(view, collectionItemView3);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        R0 r13 = this.f73268d0;
        CollectionItemView collectionItemView4 = this.f73269e0;
        if (r13 != null) {
            r13.f(view, collectionItemView4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f73270f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73367n0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f73271g0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73367n0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f73269e0 = collectionItemView;
            synchronized (this) {
                this.f73367n0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73268d0 = (R0) obj;
        synchronized (this) {
            this.f73367n0 |= 8;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0027 A[PHI: r2
      0x0027: PHI (r2v1 long) = (r2v0 long), (r2v10 long) binds: [B:7:0x0015, B:13:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        boolean z10;
        String title;
        String subTitle;
        String str;
        String secondarySubTitle;
        Spanned spannedFromHtml;
        boolean z11;
        synchronized (this) {
            j10 = this.f73367n0;
            this.f73367n0 = 0L;
        }
        boolean z12 = this.f73270f0;
        CollectionItemView collectionItemView = this.f73269e0;
        long j11 = j10 & 258;
        boolean z13 = false;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z12 ? 16384L : 8192L;
            }
            if (z12) {
                i10 = 8;
            } else {
                i10 = 0;
            }
        }
        Spanned spannedFromHtml2 = null;
        if ((497 & j10) != 0) {
            long j12 = j10 & 321;
            if (j12 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z11 = subTitle == null;
                if (j12 != 0) {
                    j10 |= z11 ? 1024L : 512L;
                }
            } else {
                z11 = false;
                subTitle = null;
            }
            title = ((j10 & 289) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            String imageUrl = ((j10 & 273) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            long j13 = j10 & 385;
            if (j13 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z13 = secondarySubTitle == null;
                if (j13 != 0) {
                    j10 |= z13 ? 4096L : 2048L;
                }
                z10 = z13;
            } else {
                z10 = false;
                secondarySubTitle = null;
            }
            z13 = z11;
            str = imageUrl;
        } else {
            z10 = false;
            title = null;
            subTitle = null;
            str = null;
            secondarySubTitle = null;
        }
        long j14 = j10 & 321;
        if (j14 != 0) {
            if (z13) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        } else {
            spannedFromHtml = null;
        }
        long j15 = 385 & j10;
        if (j15 != 0) {
            if (z10) {
                secondarySubTitle = "";
            }
            spannedFromHtml2 = Html.fromHtml(secondarySubTitle);
        }
        Spanned spanned = spannedFromHtml2;
        if ((289 & j10) != 0) {
            e.a(this.f73263Y, title);
        }
        if ((256 & j10) != 0) {
            this.f73264Z.setOnClickListener(this.f73366m0);
            this.f73266b0.setOnClickListener(this.f73364k0);
            this.f73361h0.setOnClickListener(this.f73363j0);
            this.f73362i0.setOnClickListener(this.f73365l0);
        }
        if (j14 != 0) {
            e.a(this.f73264Z, spannedFromHtml);
        }
        if (j15 != 0) {
            e.a(this.f73265a0, spanned);
        }
        if ((j10 & 273) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f73267c0, str, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if ((258 & j10) != 0) {
            this.f73361h0.setVisibility(i10);
        }
        if ((j10 & 257) != 0) {
            AbstractC3407a.a(this.f73361h0, collectionItemView, null, null, false, false, false, 0, false, false, false);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73367n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73367n0 = 256L;
        }
        b0();
    }
}
