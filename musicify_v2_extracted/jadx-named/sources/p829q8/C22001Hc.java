package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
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
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.Show;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Hc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22001Hc extends AbstractC21984Gc implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: n0 */
    public static final SparseIntArray f71816n0;

    /* JADX INFO: renamed from: d0 */
    public final LinearLayout f71817d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f71818e0;

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f71819f0;

    /* JADX INFO: renamed from: g0 */
    public final CustomTextView f71820g0;

    /* JADX INFO: renamed from: h0 */
    public final CustomImageView f71821h0;

    /* JADX INFO: renamed from: i0 */
    public final CustomTextView f71822i0;

    /* JADX INFO: renamed from: j0 */
    public final CustomTextView f71823j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnClickListenerC6669b f71824k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnLongClickListenerC6670c f71825l0;

    /* JADX INFO: renamed from: m0 */
    public long f71826m0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71816n0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22001Hc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, f71816n0);
        super(view, (View) objArrM11671C[9], interfaceC8877f, (CustomImageView) objArrM11671C[8]);
        this.f71826m0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71735X.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f71817d0 = linearLayout;
        linearLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        this.f71818e0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        this.f71819f0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[3];
        this.f71820g0 = customTextView3;
        customTextView3.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[4];
        this.f71821h0 = customImageView;
        customImageView.setTag(null);
        ((LinearLayout) objArrM11671C[5]).setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[6];
        this.f71822i0 = customTextView4;
        customTextView4.setTag(null);
        CustomTextView customTextView5 = (CustomTextView) objArrM11671C[7];
        this.f71823j0 = customTextView5;
        customTextView5.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71824k0 = new ViewOnClickListenerC6669b(this, 1);
        this.f71825l0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f71826m0 |= 1;
            }
            return true;
        }
        if (i11 == 68) {
            synchronized (this) {
                this.f71826m0 |= 16;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f71826m0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71738a0;
        int i11 = this.f71739b0;
        CollectionItemView collectionItemView = this.f71737Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71738a0;
        int i10 = this.f71739b0;
        CollectionItemView collectionItemView = this.f71737Z;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (294 == i10) {
            this.f71740c0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71826m0 |= 2;
            }
            notifyPropertyChanged(C13449BR.moduleFcKind);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f71737Z = collectionItemView;
            synchronized (this) {
                this.f71826m0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f71739b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71826m0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71738a0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f71826m0 |= 8;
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
        boolean z10;
        int contentType;
        boolean z11;
        boolean z12;
        String secondaryImageUrl;
        String secondarySubTitle;
        String str;
        String caption;
        Spanned spannedFromHtml;
        Spanned spannedFromHtml2;
        int i12;
        Spanned spanned;
        String tagline;
        int i13;
        String imageUrlWithEditorialType;
        int i14;
        synchronized (this) {
            j10 = this.f71826m0;
            j11 = 0;
            this.f71826m0 = 0L;
        }
        int i15 = this.f71740c0;
        CollectionItemView collectionItemView = this.f71737Z;
        if ((115 & j10) != 0) {
            long j12 = j10 & 65;
            if (j12 != 0) {
                if (collectionItemView != null) {
                    imageUrlWithEditorialType = collectionItemView.getImageUrlWithEditorialType(EditorialImageType.SUBSCRIPTION_HERO, EditorialImageType.SUBSCRIPTION_COVER);
                    secondaryImageUrl = collectionItemView.getSecondaryImageUrl();
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                    imageUrlWithEditorialType = null;
                    secondaryImageUrl = null;
                }
                boolean z13 = secondaryImageUrl == null;
                z10 = contentType == 30;
                if (j12 != 0) {
                    j10 |= z13 ? 262144L : 131072L;
                }
                if ((j10 & 65) != j11) {
                    j10 = z10 ? j10 | 1024 : j10 | 512;
                }
                i11 = z13 ? 8 : 0;
            } else {
                j11 = 0;
                i11 = 0;
                z10 = false;
                contentType = 0;
                imageUrlWithEditorialType = null;
                secondaryImageUrl = null;
            }
            long j13 = j10 & 97;
            if (j13 != j11) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z11 = secondarySubTitle == null;
                if (j13 != j11) {
                    j10 |= z11 ? 69632L : 34816L;
                }
                i14 = z11 ? 8 : 0;
            } else {
                i14 = 0;
                z11 = false;
                secondarySubTitle = null;
            }
            long j14 = j10 & 81;
            if (j14 != j11) {
                caption = collectionItemView != null ? collectionItemView.getCaption() : null;
                z12 = caption == null;
                if (j14 != j11) {
                    j10 |= z12 ? 256L : 128L;
                }
                str = imageUrlWithEditorialType;
                i10 = i14;
            } else {
                str = imageUrlWithEditorialType;
                z12 = false;
                i10 = i14;
                caption = null;
            }
        } else {
            j11 = 0;
            i10 = 0;
            i11 = 0;
            z10 = false;
            contentType = 0;
            z11 = false;
            z12 = false;
            secondaryImageUrl = null;
            secondarySubTitle = null;
            str = null;
            caption = null;
        }
        if ((j10 & 81) != j11) {
            if (z12) {
                caption = "";
            }
            spannedFromHtml = Html.fromHtml(caption);
        } else {
            spannedFromHtml = null;
        }
        boolean z14 = (512 & j10) != j11 && contentType == 27;
        if ((j10 & 97) != j11) {
            if (z11) {
                secondarySubTitle = "";
            }
            spannedFromHtml2 = Html.fromHtml(secondarySubTitle);
        } else {
            spannedFromHtml2 = null;
        }
        long j15 = j10 & 65;
        if (j15 != j11) {
            if (z10) {
                z14 = true;
            }
            if (j15 != j11) {
                j10 = z14 ? j10 | 16384 : j10 | 8192;
            }
        } else {
            z14 = false;
        }
        float f10 = 0.0f;
        float imageAspectRatio = ((j10 & 8192) == j11 || collectionItemView == null) ? 0.0f : collectionItemView.getImageAspectRatio();
        long j16 = 65 & j10;
        if (j16 != j11) {
            if (z14) {
                imageAspectRatio = 1.0f;
            }
            f10 = imageAspectRatio;
        }
        if (j16 != j11) {
            this.f71735X.setVisibility(i11);
            this.f71735X.setAspectRatio(f10);
            String str2 = secondaryImageUrl;
            i12 = 0;
            spanned = spannedFromHtml2;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71735X, str2, collectionItemView, null, null, null, null, null, 0.0f, null);
            this.f31023k.mo11711p().m28833M(this.f71819f0, collectionItemView);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f71821h0, str, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            i12 = 0;
            spanned = spannedFromHtml2;
        }
        if ((64 & j10) != j11) {
            this.f71817d0.setOnClickListener(this.f71824k0);
            this.f71817d0.setOnLongClickListener(this.f71825l0);
        }
        if ((j10 & 81) != j11) {
            C2177e.m3548a(this.f71818e0, spannedFromHtml);
        }
        if ((67 & j10) != j11) {
            this.f31023k.mo11711p();
            CustomTextView customTextView = this.f71820g0;
            String title = collectionItemView.getTitle();
            if (collectionItemView instanceof Show) {
                tagline = ((Show) collectionItemView).getTagline();
            } else {
                tagline = collectionItemView instanceof Movie ? ((Movie) collectionItemView).getTagline() : collectionItemView.getSubTitle();
            }
            if (C21972G0.m28621l(collectionItemView)) {
                title = tagline;
            }
            if (tagline == null || C21972G0.m28621l(collectionItemView)) {
                i13 = 8;
                customTextView.setVisibility(8);
            } else {
                customTextView.setVisibility(i12);
                if (i15 == 320 && title == null) {
                    customTextView.setMaxLines(2);
                    customTextView.setTextColor(customTextView.getContext().getResources().getColor(R.color.label_color));
                } else {
                    customTextView.setMaxLines(1);
                    customTextView.setTextColor(customTextView.getContext().getResources().getColor(R.color.secondary_label_color));
                }
                customTextView.setText(Html.fromHtml(collectionItemView.getSubTitle() == null ? "" : collectionItemView.getSubTitle(), i12));
                i13 = 8;
            }
            this.f31023k.mo11711p();
            this.f31023k.mo11711p();
            CustomTextView customTextView2 = this.f71823j0;
            if (i15 == 316 && (collectionItemView instanceof PageModule)) {
                PageModule pageModule = (PageModule) collectionItemView;
                if (pageModule.getItemAtIndex(i12) instanceof RadioStation) {
                    RadioStation radioStation = (RadioStation) pageModule.getItemAtIndex(i12);
                    String shortNotes = radioStation.getNotes() != null ? radioStation.getNotes().getShortNotes() : null;
                    if (shortNotes == null || collectionItemView.getKind() == 320) {
                        customTextView2.setVisibility(i13);
                    } else {
                        customTextView2.setVisibility(i12);
                        customTextView2.setText(Html.fromHtml(shortNotes));
                    }
                }
            }
        }
        if ((j10 & 97) != j11) {
            C2177e.m3548a(this.f71822i0, spanned);
            this.f71822i0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71826m0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71826m0 = 64L;
        }
        m11684b0();
    }
}
