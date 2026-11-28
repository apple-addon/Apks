package p829q8;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.text.DateFormat;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.Kd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22053Kd extends AbstractC22036Jd implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f72086i0;

    /* JADX INFO: renamed from: j0 */
    public final ViewOnLongClickListenerC6670c f72087j0;

    /* JADX INFO: renamed from: k0 */
    public long f72088k0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22053Kd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, null);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[6], (TintableImageView) objArrM11671C[5], (ImageView) objArrM11671C[7], (LinearLayout) objArrM11671C[0], (TintableImageView) objArrM11671C[1], (CustomTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[2], (CustomTextView) objArrM11671C[3]);
        this.f72088k0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71997X.setTag(null);
        this.f71998Y.setTag(null);
        this.f71999Z.setTag(null);
        this.f72000a0.setTag(null);
        this.f72001b0.setTag(null);
        this.f72002c0.setTag(null);
        this.f72003d0.setTag(null);
        this.f72004e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72086i0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72087j0 = new ViewOnLongClickListenerC6670c(this, 2);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72088k0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72088k0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72088k0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72006g0;
        int i11 = this.f72007h0;
        CollectionItemView collectionItemView = this.f72005f0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72006g0;
        int i10 = this.f72007h0;
        CollectionItemView collectionItemView = this.f72005f0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f72007h0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72088k0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f72005f0 = collectionItemView;
            synchronized (this) {
                this.f72088k0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72006g0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72088k0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f72088k0;
            this.f72088k0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72005f0;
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
                int i18 = C22014I8.f71867b;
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
            this.f71997X.setVisibility(i10);
            this.f71998Y.setVisibility(i14);
            ImageView imageView = this.f71999Z;
            DateFormat dateFormat = C21972G0.f71679a;
            imageView.setImageResource(i12);
            this.f71999Z.setVisibility(i11);
            this.f31023k.mo11711p();
            this.f72001b0.setImageDrawable(iconDrawable);
            this.f31023k.mo11711p();
            TintableImageView tintableImageView = this.f72001b0;
            if (collectionItemView instanceof CommonHeaderCollectionItem) {
                if (!((CommonHeaderCollectionItem) collectionItemView).isEnabled()) {
                    tintableImageView.setTintColor(tintableImageView.getContext().getResources().getColor(R.color.secondary_label_color));
                }
            } else if (collectionItemView.getContentType() == 0) {
                tintableImageView.getClass();
                tintableImageView.setColorFilter(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{android.R.attr.state_pressed}}, new int[]{16777215, 16777215}));
            }
            this.f31023k.mo11711p();
            this.f31023k.mo11711p().mo15909s(this.f72003d0, collectionItemView);
            C2177e.m3548a(this.f72004e0, spannedFromHtml2);
            this.f72004e0.setVisibility(i13);
        }
        if ((32 & j10) != j11) {
            this.f72000a0.setOnClickListener(this.f72086i0);
            this.f72000a0.setOnLongClickListener(this.f72087j0);
        }
        if (j16 != j11) {
            C2177e.m3548a(this.f72002c0, spannedFromHtml);
            this.f72002c0.setVisibility(i15);
        }
        if ((j10 & 41) != j11) {
            C2177e.m3548a(this.f72003d0, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72088k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72088k0 = 32L;
        }
        m11684b0();
    }
}
