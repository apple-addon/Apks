package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p199j7.a;

/* JADX INFO: renamed from: q8.fe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5898fe extends AbstractC6213y8 implements c.a, b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final SparseIntArray f72374l0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final FrameLayout f72375f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextView f72376g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final c f72377h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f72378i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final b f72379j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72380k0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72374l0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_layout, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5898fe(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, null, f72374l0);
        CustomTextView customTextView = (CustomTextView) objArrC[3];
        CustomTextView customTextView2 = (CustomTextView) objArrC[5];
        CustomTextView customTextView3 = (CustomTextView) objArrC[4];
        super(view, (ImageView) objArrC[2], fVar, (CustomImageView) objArrC[1], customTextView, customTextView2, customTextView3);
        this.f72380k0 = -1L;
        k(InterfaceC6171w0.class);
        ((CustomTextView) this.f73940a0).setTag(null);
        ((CustomTextView) this.f73939Z).setTag(null);
        ((CustomTextView) this.f73941b0).setTag(null);
        ((ImageView) this.f73942c0).setTag(null);
        ((CustomImageView) this.f73943d0).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f72375f0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrC[6];
        this.f72376g0 = customTextView4;
        customTextView4.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72377h0 = new c(this, 2);
        this.f72378i0 = new b(this, 3);
        this.f72379j0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72380k0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72380k0 |= 8;
            }
            return true;
        }
        if (i11 == 370) {
            synchronized (this) {
                this.f72380k0 |= 16;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f72380k0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f73937X;
            int i11 = this.f73938Y;
            CollectionItemView collectionItemView = this.f73944e0;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r11 = this.f73937X;
        CollectionItemView collectionItemView2 = this.f73944e0;
        if (r11 != null) {
            r11.b(view, collectionItemView2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f73937X;
        int i10 = this.f73938Y;
        CollectionItemView collectionItemView = this.f73944e0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73938Y = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72380k0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f73944e0 = collectionItemView;
            synchronized (this) {
                this.f72380k0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73937X = (R0) obj;
        synchronized (this) {
            this.f72380k0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float f10;
        long j11;
        long j12;
        String str;
        String str2;
        String secondarySubTitle;
        String str3;
        int i10;
        boolean z10;
        Spanned spannedFromHtml;
        int i11;
        boolean z11;
        String subTitle;
        synchronized (this) {
            j10 = this.f72380k0;
            this.f72380k0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73944e0;
        Spanned spannedFromHtml2 = null;
        boolean z12 = false;
        float imageAspectRatio = 0.0f;
        if ((121 & j10) != 0) {
            long j13 = j10 & 81;
            if (j13 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z11 = secondarySubTitle == null;
                boolean z13 = secondarySubTitle != null;
                if (j13 != 0) {
                    j10 |= z11 ? 1024L : 512L;
                }
                if ((j10 & 81) != 0) {
                    j10 |= z13 ? 256L : 128L;
                }
                i11 = z13 ? 0 : 8;
            } else {
                secondarySubTitle = null;
                i11 = 0;
                z11 = false;
            }
            String title = ((j10 & 97) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            String imageUrl = ((j10 & 73) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            long j14 = j10 & 65;
            if (j14 != 0) {
                if (collectionItemView != null) {
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                    subTitle = collectionItemView.getSubTitle();
                } else {
                    subTitle = null;
                }
                z12 = subTitle == null;
                if (j14 != 0) {
                    j10 |= z12 ? 4096L : 2048L;
                }
                f10 = imageAspectRatio;
                j11 = 0;
                i10 = i11;
                z10 = z12;
                z12 = z11;
                str = title;
                j12 = 65;
                str2 = subTitle;
                str3 = imageUrl;
            } else {
                f10 = 0.0f;
                j11 = 0;
                i10 = i11;
                z10 = false;
                z12 = z11;
                str3 = imageUrl;
                str2 = null;
                str = title;
                j12 = 65;
            }
        } else {
            f10 = 0.0f;
            j11 = 0;
            j12 = 65;
            str = null;
            str2 = null;
            secondarySubTitle = null;
            str3 = null;
            i10 = 0;
            z10 = false;
        }
        long j15 = 81 & j10;
        if (j15 != j11) {
            if (z12) {
                secondarySubTitle = "";
            }
            spannedFromHtml = Html.fromHtml(secondarySubTitle);
        } else {
            spannedFromHtml = null;
        }
        long j16 = j10 & j12;
        if (j16 != j11) {
            if (z10) {
                str2 = "";
            }
            spannedFromHtml2 = Html.fromHtml(str2);
        }
        if (j15 != j11) {
            e.a((CustomTextView) this.f73940a0, spannedFromHtml);
            ((CustomTextView) this.f73940a0).setVisibility(i10);
        }
        if (j16 != j11) {
            e.a((CustomTextView) this.f73939Z, spannedFromHtml2);
            ((CustomImageView) this.f73943d0).setAspectRatio(f10);
            this.f30570k.p().E(this.f72376g0, collectionItemView);
        }
        if ((j10 & 97) != j11) {
            e.a((CustomTextView) this.f73941b0, str);
        }
        if ((64 & j10) != j11) {
            ((ImageView) this.f73942c0).setOnClickListener(this.f72378i0);
            this.f72375f0.setOnClickListener(this.f72379j0);
            this.f72375f0.setOnLongClickListener(this.f72377h0);
        }
        if ((j10 & 73) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, (CustomImageView) this.f73943d0, str3, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72380k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72380k0 = 64L;
        }
        b0();
    }
}
