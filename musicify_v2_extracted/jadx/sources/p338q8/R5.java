package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.EditorialImageType;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R5 extends AbstractC5817b1 implements b.a, c.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f70991a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomImageView f70992b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f70993c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f70994d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final b f70995e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final c f70996f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f70997g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R5(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        this.f70997g0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f70991a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f70992b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f70993c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f70994d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70995e0 = new b(this, 1);
        this.f70996f0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70997g0 |= 1;
            }
            return true;
        }
        if (i11 == 68) {
            synchronized (this) {
                this.f70997g0 |= 8;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f70997g0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71885Y;
        int i11 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f71885Y;
        int i10 = this.f71886Z;
        CollectionItemView collectionItemView = this.f71884X;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70997g0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f71884X = collectionItemView;
            synchronized (this) {
                this.f70997g0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71885Y = (R0) obj;
        synchronized (this) {
            this.f70997g0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        String imageUrlWithEditorialType;
        String secondarySubTitle;
        String caption;
        int i10;
        boolean z10;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f70997g0;
            this.f70997g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71884X;
        Spanned spannedFromHtml2 = null;
        int i11 = 0;
        if ((57 & j10) != 0) {
            long j11 = j10 & 49;
            if (j11 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z10 = secondarySubTitle == null;
                if (j11 != 0) {
                    j10 |= z10 ? 2048L : 1024L;
                }
            } else {
                secondarySubTitle = null;
                z10 = false;
            }
            long j12 = j10 & 41;
            if (j12 != 0) {
                caption = collectionItemView != null ? collectionItemView.getCaption() : null;
                boolean z11 = caption != null;
                int i12 = caption != null ? 0 : 1;
                if (j12 != 0) {
                    j10 |= z11 ? 512L : 256L;
                }
                if ((j10 & 41) != 0) {
                    j10 |= i12 != 0 ? 128L : 64L;
                }
                i10 = z11 ? 0 : 8;
                i11 = i12;
            } else {
                caption = null;
                i10 = 0;
            }
            imageUrlWithEditorialType = ((j10 & 33) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrlWithEditorialType(EditorialImageType.SUBSCRIPTION_HERO, EditorialImageType.SUBSCRIPTION_COVER);
        } else {
            imageUrlWithEditorialType = null;
            secondarySubTitle = null;
            caption = null;
            i10 = 0;
            z10 = false;
        }
        long j13 = 41 & j10;
        if (j13 != r4) {
            if (i11 != 0) {
                caption = "";
            }
            spannedFromHtml = Html.fromHtml(caption);
        } else {
            spannedFromHtml = null;
        }
        long j14 = 49 & j10;
        if (j14 != r4) {
            if (z10) {
                secondarySubTitle = "";
            }
            spannedFromHtml2 = Html.fromHtml(secondarySubTitle);
        }
        if ((32 & j10) != r4) {
            this.f70991a0.setOnClickListener(this.f70995e0);
            this.f70991a0.setOnLongClickListener(this.f70996f0);
        }
        if ((j10 & 33) != 0) {
            this.f70992b0.setBadgeContentItem(collectionItemView);
            G0.m((InterfaceC6171w0) this.f30570k, this.f70992b0, imageUrlWithEditorialType, collectionItemView, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if (j13 != r4) {
            e.a(this.f70993c0, spannedFromHtml);
            this.f70993c0.setVisibility(i10);
        }
        if (j14 != r4) {
            e.a(this.f70994d0, spannedFromHtml2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70997g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70997g0 = 32L;
        }
        b0();
    }
}
