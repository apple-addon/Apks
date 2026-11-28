package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.b4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22333b4 extends AbstractC22330b1 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f73602a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f73603b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f73604c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f73605d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f73606e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnLongClickListenerC6670c f73607f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f73608g0;

    /* JADX INFO: renamed from: h0 */
    public long f73609h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22333b4(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        this.f73609h0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f73602a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f73603b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f73604c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f73605d0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[4];
        this.f73606e0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73607f0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f73608g0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f73609h0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73609h0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73609h0 |= 16;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f73609h0 |= 32;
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
                this.f73609h0 |= 2;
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
                this.f73609h0 |= 1;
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
            this.f73609h0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        String title;
        EnumC12444i0 enumC12444i0;
        String imageUrl;
        boolean z10;
        int i10;
        String subTitle;
        String shortDescription;
        int contentType;
        synchronized (this) {
            j10 = this.f73609h0;
            this.f73609h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73592X;
        Spanned spannedFromHtml = null;
        boolean z11 = false;
        float imageAspectRatio = 0.0f;
        if ((121 & j10) != 0) {
            title = ((j10 & 81) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            long j13 = j10 & 73;
            imageUrl = (j13 == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            if ((j10 & 105) != 0) {
                if (collectionItemView != null) {
                    contentType = collectionItemView.getContentType();
                    j11 = 0;
                } else {
                    j11 = 0;
                    contentType = 0;
                }
                if (j13 != 0) {
                    boolean z12 = contentType == 6;
                    if (j13 != 0) {
                        j10 |= z12 ? 1024L : 512L;
                    }
                    if ((j10 & 65) != j11) {
                        j10 |= z12 ? 4096L : 2048L;
                    }
                    enumC12444i0 = z12 ? EnumC12444i0.CIRCLE : EnumC12444i0.SQUARE;
                    if ((j10 & 65) != j11 && z12) {
                        i10 = 8;
                    }
                    if ((j10 & 97) != j11) {
                        j12 = 8192;
                        if (contentType == 4) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if ((225 & j10) != j11) {
                            if (z10) {
                                j10 |= 16384;
                            } else {
                                j10 |= 8192;
                            }
                        }
                    } else {
                        j12 = 8192;
                        z10 = false;
                    }
                } else {
                    enumC12444i0 = null;
                }
                i10 = 0;
                if ((j10 & 97) != j11) {
                    j12 = 8192;
                    if (contentType == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if ((225 & j10) != j11) {
                        if (z10) {
                            j10 |= 16384;
                        } else {
                            j10 |= 8192;
                        }
                    }
                } else {
                    j12 = 8192;
                    z10 = false;
                }
            } else {
                j11 = 0;
                j12 = 8192;
                enumC12444i0 = null;
                z10 = false;
                i10 = 0;
            }
            if ((j10 & 65) != j11 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
        } else {
            j11 = 0;
            j12 = 8192;
            title = null;
            enumC12444i0 = null;
            imageUrl = null;
            z10 = false;
            i10 = 0;
        }
        float f10 = imageAspectRatio;
        if ((j10 & 24576) != j11) {
            subTitle = ((j10 & j12) == j11 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            shortDescription = ((16384 & j10) == j11 || collectionItemView == null) ? null : collectionItemView.getShortDescription();
        } else {
            subTitle = null;
            shortDescription = null;
        }
        long j14 = j10 & 97;
        if (j14 != j11) {
            if (z10) {
                subTitle = shortDescription;
            }
            boolean z13 = subTitle == null;
            if (j14 != j11) {
                j10 |= z13 ? 256L : 128L;
            }
            z11 = z13;
        } else {
            subTitle = null;
        }
        long j15 = j10 & 97;
        if (j15 != j11) {
            if (z11) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        }
        if ((64 & j10) != j11) {
            this.f73602a0.setOnClickListener(this.f73608g0);
            this.f73602a0.setOnLongClickListener(this.f73607f0);
        }
        if ((j10 & 65) != j11) {
            this.f73603b0.setAspectRatio(f10);
            this.f73603b0.setBadgeContentItem(collectionItemView);
            this.f73605d0.setVisibility(i10);
            C21972G0.m28606D(this.f73606e0, collectionItemView);
        }
        if ((j10 & 73) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73603b0, imageUrl, collectionItemView, null, enumC12444i0, null, null, null, 0.0f, null);
        }
        if ((j10 & 81) != j11) {
            C2177e.m3548a(this.f73604c0, title);
        }
        if (j15 != j11) {
            C2177e.m3548a(this.f73605d0, spannedFromHtml);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73609h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73609h0 = 64L;
        }
        m11684b0();
    }
}
