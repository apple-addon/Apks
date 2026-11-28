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
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: q8.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5820b4 extends AbstractC5817b1 implements c.a, b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f71894a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomImageView f71895b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final CustomTextView f71896c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final CustomTextView f71897d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CustomTextView f71898e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final c f71899f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f71900g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71901h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5820b4(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 5, null, null);
        this.f71901h0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f71894a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f71895b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f71896c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[3];
        this.f71897d0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[4];
        this.f71898e0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71899f0 = new c(this, 2);
        this.f71900g0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71901h0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71901h0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71901h0 |= 16;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f71901h0 |= 32;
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
                this.f71901h0 |= 2;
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
                this.f71901h0 |= 1;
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
            this.f71901h0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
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
    public final void l() {
        long j10;
        long j11;
        long j12;
        String title;
        EnumC3607i0 enumC3607i0;
        String imageUrl;
        boolean z10;
        int i10;
        String subTitle;
        String shortDescription;
        int contentType;
        synchronized (this) {
            j10 = this.f71901h0;
            this.f71901h0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71884X;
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
                    enumC3607i0 = z12 ? EnumC3607i0.CIRCLE : EnumC3607i0.SQUARE;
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
                    enumC3607i0 = null;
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
                enumC3607i0 = null;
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
            enumC3607i0 = null;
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
            this.f71894a0.setOnClickListener(this.f71900g0);
            this.f71894a0.setOnLongClickListener(this.f71899f0);
        }
        if ((j10 & 65) != j11) {
            this.f71895b0.setAspectRatio(f10);
            this.f71895b0.setBadgeContentItem(collectionItemView);
            this.f71897d0.setVisibility(i10);
            G0.D(this.f71898e0, collectionItemView);
        }
        if ((j10 & 73) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f71895b0, imageUrl, collectionItemView, null, enumC3607i0, null, null, null, 0.0f, null);
        }
        if ((j10 & 81) != j11) {
            e.a(this.f71896c0, title);
        }
        if (j15 != j11) {
            e.a(this.f71897d0, spannedFromHtml);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71901h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71901h0 = 64L;
        }
        b0();
    }
}
