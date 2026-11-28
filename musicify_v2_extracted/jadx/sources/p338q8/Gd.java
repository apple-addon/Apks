package p338q8;

import I2.e;
import U8.b;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.databinding.p;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Gd extends Fd implements b.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f70033m0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final FrameLayout f70034h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f70035i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CustomTextView f70036j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final b f70037k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f70038l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70033m0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 1);
        sparseIntArray.put(R.id.divider, 6);
        sparseIntArray.put(R.id.text_layout, 7);
    }

    public Gd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, null, f70033m0);
        View view2 = (View) objArrC[6];
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        p pVar = new p((ViewStub) objArrC[1]);
        CustomTextView customTextView = (CustomTextView) objArrC[5];
        super(fVar, view, view2, customImageView, pVar, customTextView);
        this.f70038l0 = -1L;
        k(InterfaceC6171w0.class);
        this.f69945Y.setTag(null);
        this.f69946Z.f30598e = this;
        this.f69947a0.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f70034h0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f70035i0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[4];
        this.f70036j0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70037k0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70038l0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f70038l0 |= 64;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70038l0 |= 128;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f70038l0 |= 256;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f70038l0 |= 512;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f70038l0 |= 1024;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f69949c0;
        int i11 = this.f69950d0;
        CollectionItemView collectionItemView = this.f69948b0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f69952f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70038l0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f69950d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70038l0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (45 == i10) {
            this.f69953g0 = (InterfaceC6171w0) obj;
            return true;
        }
        if (233 == i10) {
            this.f69951e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70038l0 |= 16;
            }
            notifyPropertyChanged(BR.isItemSelected);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f69948b0 = collectionItemView;
            synchronized (this) {
                this.f70038l0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f69949c0 = (R0) obj;
        synchronized (this) {
            this.f70038l0 |= 32;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        Drawable drawable;
        String str;
        String str2;
        String str3;
        float f10;
        int i11;
        boolean z10;
        boolean z11;
        boolean zIsExplicit;
        int i12;
        String str4;
        Drawable drawableH;
        boolean z12;
        int i13;
        boolean zJ;
        String title;
        synchronized (this) {
            j10 = this.f70038l0;
            j11 = 0;
            this.f70038l0 = 0L;
        }
        boolean z13 = this.f69952f0;
        int i14 = this.f69950d0;
        boolean z14 = this.f69951e0;
        CollectionItemView collectionItemView = this.f69948b0;
        R0 r10 = this.f69949c0;
        if ((j10 & 2050) != 0) {
            int i15 = I8.f70159b;
            if (z13) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        String imageUrl = null;
        float f11 = 0.0f;
        if ((4033 & j10) != 0) {
            String subTitle = ((j10 & 2561) == 0 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            long j12 = j10 & 2049;
            if (j12 != 0) {
                int I10 = I8.I(collectionItemView);
                zJ = I8.J(collectionItemView);
                drawableH = I8.H(this.f30564d.getContext(), collectionItemView);
                int contentType = collectionItemView.getContentType();
                float imageAspectRatio = collectionItemView.getImageAspectRatio();
                z12 = contentType == 6;
                if (j12 != 0) {
                    j10 |= z12 ? 8192L : 4096L;
                }
                i13 = I10;
                f11 = imageAspectRatio;
            } else {
                drawableH = null;
                z12 = false;
                i13 = 0;
                zJ = false;
            }
            String secondarySubTitle = ((j10 & 3073) == j11 || collectionItemView == null) ? null : collectionItemView.getSecondarySubTitle();
            if ((j10 & 2433) == j11 || collectionItemView == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 2113) != j11 && collectionItemView != null) {
                imageUrl = collectionItemView.getImageUrl();
            }
            str3 = subTitle;
            str = secondarySubTitle;
            str2 = title;
            drawable = drawableH;
            i11 = i13;
            z11 = z12;
            z10 = zJ;
            f10 = f11;
        } else {
            j11 = 0;
            drawable = null;
            str = null;
            str2 = null;
            str3 = null;
            f10 = 0.0f;
            i11 = 0;
            z10 = false;
            z11 = false;
            zIsExplicit = false;
        }
        long j13 = j10 & 2080;
        if ((j10 & 2049) != j11) {
            this.f69945Y.setAspectRatio(f10);
            this.f69945Y.setCircularImage(z11);
            if (this.f69946Z.a()) {
                this.f69946Z.f30595b.j0(75, collectionItemView);
            }
            this.f70034h0.setForeground(drawable);
            I2.f.b(this.f70034h0, this.f70037k0, z10);
            this.f70035i0.setMaxLines(i11);
            G0.w(this.f70035i0, collectionItemView);
            this.f69953g0.p().s(this.f70035i0, collectionItemView);
            G0.t(this.f70035i0, collectionItemView);
            this.f69953g0.p().H(this.f70036j0, collectionItemView);
            G0.t(this.f70036j0, collectionItemView);
            this.f69953g0.p().m(this.f70036j0, collectionItemView);
        }
        if ((j10 & 2113) != j11) {
            i12 = i10;
            G0.m(this.f69953g0, this.f69945Y, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        } else {
            i12 = i10;
        }
        if (j13 != j11 && this.f69946Z.a()) {
            this.f69946Z.f30595b.j0(95, r10);
        }
        if ((j10 & 2050) != j11) {
            if (this.f69946Z.a()) {
                this.f69946Z.f30595b.j0(219, Boolean.valueOf(z13));
            }
            if (this.f69946Z.a()) {
                this.f69946Z.f30595b.j0(77, Integer.valueOf(i12));
            }
            if (!this.f69946Z.a()) {
                this.f69946Z.f30594a.setVisibility(i12);
            }
        }
        if ((2052 & j10) != j11 && this.f69946Z.a()) {
            this.f69946Z.f30595b.j0(76, Integer.valueOf(i14));
        }
        if ((2064 & j10) != j11 && this.f69946Z.a()) {
            this.f69946Z.f30595b.j0(BR.isItemSelected, Boolean.valueOf(z14));
        }
        if ((j10 & 3073) != j11) {
            e.a(this.f69947a0, str);
        }
        if ((2177 & j10) != j11) {
            str4 = str2;
            e.a(this.f70035i0, str4);
        } else {
            str4 = str2;
        }
        if ((j10 & 2433) != j11) {
            T1.b(this.f70035i0, zIsExplicit, str4);
        }
        if ((j10 & 2561) != j11) {
            e.a(this.f70036j0, str3);
        }
        ViewDataBinding viewDataBinding = this.f69946Z.f30595b;
        if (viewDataBinding != null) {
            viewDataBinding.m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70038l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70038l0 = 2048L;
        }
        b0();
    }
}
