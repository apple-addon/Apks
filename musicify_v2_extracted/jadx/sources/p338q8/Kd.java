package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Kd extends Jd implements b.a, c.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f70378i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final c f70379j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f70380k0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Kd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, null, null);
        super(fVar, view, (ImageView) objArrC[6], (TintableImageView) objArrC[5], (ImageView) objArrC[7], (LinearLayout) objArrC[0], (TintableImageView) objArrC[1], (CustomTextView) objArrC[4], (CustomTextView) objArrC[2], (CustomTextView) objArrC[3]);
        this.f70380k0 = -1L;
        k(InterfaceC6171w0.class);
        this.f70289X.setTag(null);
        this.f70290Y.setTag(null);
        this.f70291Z.setTag(null);
        this.f70292a0.setTag(null);
        this.f70293b0.setTag(null);
        this.f70294c0.setTag(null);
        this.f70295d0.setTag(null);
        this.f70296e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70378i0 = new b(this, 1);
        this.f70379j0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70380k0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70380k0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f70380k0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70298g0;
        int i11 = this.f70299h0;
        CollectionItemView collectionItemView = this.f70297f0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70298g0;
        int i10 = this.f70299h0;
        CollectionItemView collectionItemView = this.f70297f0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            this.f70299h0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70380k0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f70297f0 = collectionItemView;
            synchronized (this) {
                this.f70380k0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f70298g0 = (R0) obj;
        synchronized (this) {
            this.f70380k0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        int i10;
        int i11;
        String submenuItemSubTitle;
        String title;
        String subTitle;
        Drawable iconDrawable;
        int i12;
        int i13;
        int i14;
        int i15;
        Spanned spannedFromHtml;
        Spanned spannedFromHtml2;
        int i16;
        synchronized (this) {
            j10 = this.f70380k0;
            this.f70380k0 = 0L;
        }
        CollectionItemView collectionItemView = this.f70297f0;
        int i17 = 0;
        long j12 = 33;
        long j13 = 49;
        if ((57 & j10) != 0) {
            long j14 = j10 & 49;
            if (j14 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                boolean z10 = subTitle != null;
                i17 = subTitle == null ? 1 : 0;
                if (j14 != 0) {
                    j10 |= z10 ? 512L : 256L;
                }
                if ((j10 & 49) != 0) {
                    j10 |= i17 != 0 ? 2048L : 1024L;
                }
                i15 = z10 ? 0 : 8;
            } else {
                i15 = 0;
                i17 = 0;
                subTitle = null;
            }
            long j15 = j10 & 33;
            if (j15 != 0) {
                int i18 = I8.f70159b;
                j11 = 0;
                boolean z11 = collectionItemView instanceof CommonHeaderCollectionItem;
                i11 = (z11 && ((CommonHeaderCollectionItem) collectionItemView).isShowChevronIcon()) ? 0 : 8;
                i12 = (z11 && ((CommonHeaderCollectionItem) collectionItemView).isSubMenuExpanded()) ? R.drawable.actionsheet_chevrondown : R.drawable.actionsheet_chevronright;
                i14 = (z11 && ((CommonHeaderCollectionItem) collectionItemView).isShowCheckMark()) ? 0 : 8;
                i10 = (z11 && ((CommonHeaderCollectionItem) collectionItemView).isShowArrowUpForward()) ? 0 : 8;
                submenuItemSubTitle = z11 ? ((CommonHeaderCollectionItem) collectionItemView).getSubmenuItemSubTitle() : null;
                iconDrawable = collectionItemView != null ? collectionItemView.getIconDrawable() : null;
                int i19 = submenuItemSubTitle == null ? 1 : 0;
                boolean z12 = submenuItemSubTitle != null;
                if (j15 != 0) {
                    j10 |= i19 != 0 ? 8192L : 4096L;
                }
                if ((j10 & 33) != 0) {
                    j10 |= z12 ? 128L : 64L;
                }
                i16 = z12 ? 0 : 8;
                i17 = i19;
            } else {
                j11 = 0;
                i11 = 0;
                i16 = 0;
                i12 = 0;
                i14 = 0;
                i10 = 0;
                submenuItemSubTitle = null;
                iconDrawable = null;
            }
            if ((j10 & 41) == j11 || collectionItemView == null) {
                i13 = i16;
                title = null;
            } else {
                i13 = i16;
                title = collectionItemView.getTitle();
            }
        } else {
            j11 = 0;
            i17 = 0;
            i10 = 0;
            i11 = 0;
            j12 = 33;
            j13 = 49;
            submenuItemSubTitle = null;
            title = null;
            subTitle = null;
            iconDrawable = null;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        long j16 = j10 & j13;
        if (j16 != j11) {
            if (i17 != 0) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        } else {
            spannedFromHtml = null;
        }
        long j17 = j10 & j12;
        if (j17 != j11) {
            if (i17 != 0) {
                submenuItemSubTitle = "";
            }
            spannedFromHtml2 = Html.fromHtml(submenuItemSubTitle);
        } else {
            spannedFromHtml2 = null;
        }
        if (j17 != j11) {
            this.f70289X.setVisibility(i10);
            this.f70290Y.setVisibility(i14);
            ImageView imageView = this.f70291Z;
            DateFormat dateFormat = G0.f69971a;
            imageView.setImageResource(i12);
            this.f70291Z.setVisibility(i11);
            this.f30570k.p();
            this.f70293b0.setImageDrawable(iconDrawable);
            this.f30570k.p();
            TintableImageView tintableImageView = this.f70293b0;
            if (collectionItemView instanceof CommonHeaderCollectionItem) {
                if (!((CommonHeaderCollectionItem) collectionItemView).isEnabled()) {
                    tintableImageView.setTintColor(tintableImageView.getContext().getResources().getColor(R.color.secondary_label_color));
                }
            } else if (collectionItemView.getContentType() == 0) {
                tintableImageView.getClass();
                tintableImageView.setColorFilter(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{android.R.attr.state_pressed}}, new int[]{16777215, 16777215}));
            }
            this.f30570k.p();
            this.f30570k.p().s(this.f70295d0, collectionItemView);
            e.a(this.f70296e0, spannedFromHtml2);
            this.f70296e0.setVisibility(i13);
        }
        if ((32 & j10) != j11) {
            this.f70292a0.setOnClickListener(this.f70378i0);
            this.f70292a0.setOnLongClickListener(this.f70379j0);
        }
        if (j16 != j11) {
            e.a(this.f70294c0, spannedFromHtml);
            this.f70294c0.setVisibility(i15);
        }
        if ((j10 & 41) != j11) {
            e.a(this.f70295d0, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70380k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70380k0 = 32L;
        }
        b0();
    }
}
