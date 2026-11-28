package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.EditorialImageType;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.R5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22163R5 extends AbstractC22330b1 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f72699a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f72700b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f72701c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f72702d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f72703e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnLongClickListenerC6670c f72704f0;

    /* JADX INFO: renamed from: g0 */
    public long f72705g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22163R5(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        this.f72705g0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f72699a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f72700b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f72701c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f72702d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72703e0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72704f0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f72705g0 |= 1;
            }
            return true;
        }
        if (i11 == 68) {
            synchronized (this) {
                this.f72705g0 |= 8;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f72705g0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73593Y;
        int i11 = this.f73594Z;
        CollectionItemView collectionItemView = this.f73592X;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73593Y;
        int i10 = this.f73594Z;
        CollectionItemView collectionItemView = this.f73592X;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73594Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72705g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f73592X = collectionItemView;
            synchronized (this) {
                this.f72705g0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73593Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72705g0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String imageUrlWithEditorialType;
        String secondarySubTitle;
        String caption;
        int i10;
        boolean z10;
        Spanned spannedFromHtml;
        synchronized (this) {
            j10 = this.f72705g0;
            this.f72705g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73592X;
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
            this.f72699a0.setOnClickListener(this.f72703e0);
            this.f72699a0.setOnLongClickListener(this.f72704f0);
        }
        if ((j10 & 33) != 0) {
            this.f72700b0.setBadgeContentItem(collectionItemView);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72700b0, imageUrlWithEditorialType, collectionItemView, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if (j13 != r4) {
            C2177e.m3548a(this.f72701c0, spannedFromHtml);
            this.f72701c0.setVisibility(i10);
        }
        if (j14 != r4) {
            C2177e.m3548a(this.f72702d0, spannedFromHtml2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72705g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72705g0 = 32L;
        }
        m11684b0();
    }
}
