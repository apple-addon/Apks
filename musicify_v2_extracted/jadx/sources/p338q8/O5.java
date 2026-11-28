package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O5 extends AbstractC5817b1 implements b.a, c.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f70717a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final CustomImageView f70718b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Monogram f70719c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final ImageView f70720d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final ImageView f70721e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f70722f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final CustomTextView f70723g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CustomTextView f70724h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final b f70725i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final c f70726j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f70727k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O5(f fVar, View view) {
        super(fVar, view, 1);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 8, null, null);
        this.f70727k0 = -1L;
        k(InterfaceC6171w0.class);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f70717a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[1];
        this.f70718b0 = customImageView;
        customImageView.setTag(null);
        Monogram monogram = (Monogram) objArrC[2];
        this.f70719c0 = monogram;
        monogram.setTag(null);
        ImageView imageView = (ImageView) objArrC[3];
        this.f70720d0 = imageView;
        imageView.setTag(null);
        ImageView imageView2 = (ImageView) objArrC[4];
        this.f70721e0 = imageView2;
        imageView2.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[5];
        this.f70722f0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[6];
        this.f70723g0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[7];
        this.f70724h0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70725i0 = new b(this, 1);
        this.f70726j0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70727k0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f70727k0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70727k0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f70727k0 |= 32;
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
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            n0(0, collectionItemView);
            this.f71884X = collectionItemView;
            synchronized (this) {
                this.f70727k0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71886Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70727k0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71885Y = (R0) obj;
        synchronized (this) {
            this.f70727k0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0196 A[PHI: r2
      0x0196: PHI (r2v2 long) = (r2v1 long), (r2v8 long) binds: [B:104:0x017e, B:113:0x0191] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0118  */
    /* JADX WARN: Code duplicated, block: B:89:0x011b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0124  */
    /* JADX WARN: Code duplicated, block: B:95:0x013c  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        float f10;
        EnumC3607i0 enumC3607i0;
        String title;
        long j13;
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z11;
        boolean z12;
        int i16;
        float imageAspectRatio;
        int i17;
        int i18;
        int iE;
        boolean zIsExplicit;
        boolean zP;
        int contentType;
        boolean z13;
        boolean zIsHiddenOnSocialProfile;
        int position;
        synchronized (this) {
            j10 = this.f70727k0;
            this.f70727k0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71884X;
        int i19 = this.f71886Z;
        String imageUrl = null;
        if ((123 & j10) != 0) {
            long j14 = j10 & 65;
            int i20 = 2;
            if (j14 != 0) {
                boolean zG = G0.G(collectionItemView);
                iE = G0.e(collectionItemView);
                if (j14 != 0) {
                    j10 |= zG ? 1048576L : 524288L;
                }
                if (collectionItemView != null) {
                    zIsHiddenOnSocialProfile = collectionItemView.isHiddenOnSocialProfile();
                    position = collectionItemView.getPosition();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    imageAspectRatio = 0.0f;
                    zIsHiddenOnSocialProfile = false;
                    position = 0;
                }
                if ((j10 & 65) != 0) {
                    j10 |= zIsHiddenOnSocialProfile ? 1024L : 512L;
                }
                i18 = zG ? 0 : 8;
                i10 = zIsHiddenOnSocialProfile ? 0 : 4;
                boolean z14 = position > 0;
                if ((j10 & 65) != 0) {
                    j10 |= z14 ? 256L : 128L;
                }
                i17 = z14 ? 1 : 2;
            } else {
                imageAspectRatio = 0.0f;
                i10 = 0;
                i17 = 0;
                i18 = 0;
                iE = 0;
            }
            if ((j10 & 113) != 0) {
                if (collectionItemView != null) {
                    zIsExplicit = collectionItemView.isExplicit();
                    title = collectionItemView.getTitle();
                } else {
                    title = null;
                    zIsExplicit = false;
                }
                zP = com.apple.android.music.collection.mediaapi.controller.b.p(collectionItemView);
            } else {
                title = null;
                zIsExplicit = false;
                zP = false;
            }
            if ((j10 & 73) != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                }
                j12 = 32768;
                EnumC3607i0 enumC3607i0E = EnumC3607i0.e(collectionItemView);
                long j15 = j10 & 65;
                if (j15 != 0) {
                    boolean z15 = contentType == 11;
                    j11 = 73;
                    boolean z16 = contentType == 6;
                    if (j15 != 0) {
                        j10 |= z15 ? 16384L : 8192L;
                    }
                    if ((j10 & 65) != 0) {
                        j10 |= z16 ? 262144L : 131072L;
                    }
                    i12 = z15 ? 2 : 0;
                    if (!z16) {
                    }
                    if (contentType != 37) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if ((j10 & j11) != 0) {
                        if (z13) {
                            j10 |= 65536;
                        } else {
                            j10 |= 32768;
                        }
                    }
                    enumC3607i0 = enumC3607i0E;
                    i13 = i20;
                    z11 = zIsExplicit;
                    z12 = zP;
                    z10 = z13;
                    i11 = i17;
                    f10 = imageAspectRatio;
                    i14 = i18;
                    j13 = 65;
                    i15 = iE;
                } else {
                    j11 = 73;
                    i12 = 0;
                }
                i20 = 0;
                if (contentType != 37) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((j10 & j11) != 0) {
                    if (z13) {
                        j10 |= 65536;
                    } else {
                        j10 |= 32768;
                    }
                }
                enumC3607i0 = enumC3607i0E;
                i13 = i20;
                z11 = zIsExplicit;
                z12 = zP;
                z10 = z13;
                i11 = i17;
                f10 = imageAspectRatio;
                i14 = i18;
                j13 = 65;
                i15 = iE;
            } else {
                j11 = 73;
                j12 = 32768;
                i14 = i18;
                j13 = 65;
                i11 = i17;
                enumC3607i0 = null;
                i15 = iE;
                f10 = imageAspectRatio;
                z11 = zIsExplicit;
                z12 = zP;
                z10 = false;
                i12 = 0;
                i13 = 0;
            }
        } else {
            j11 = 73;
            j12 = 32768;
            f10 = 0.0f;
            enumC3607i0 = null;
            title = null;
            j13 = 65;
            i10 = 0;
            i11 = 0;
            z10 = false;
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            z11 = false;
            z12 = false;
        }
        boolean z17 = ((j10 & j12) == 0 || imageUrl == null) ? false : true;
        long j16 = j10 & j11;
        if (j16 == 0) {
            i16 = 0;
        } else {
            boolean z18 = z10 ? true : z17;
            if (j16 != 0) {
                j10 |= z18 ? 4096L : 2048L;
            }
            if (z18) {
                i16 = 8;
            } else {
                i16 = 0;
            }
        }
        if ((j10 & 64) != 0) {
            this.f70717a0.setOnClickListener(this.f70725i0);
            this.f70717a0.setOnLongClickListener(this.f70726j0);
        }
        if ((j10 & j13) != 0) {
            this.f70718b0.setAspectRatio(f10);
            this.f70718b0.setBadgeContentItem(collectionItemView);
            this.f70720d0.setVisibility(i10);
            ImageView imageView = this.f70721e0;
            DateFormat dateFormat = G0.f69971a;
            imageView.setImageResource(i15);
            this.f70721e0.setVisibility(i14);
            this.f70722f0.setMaxLines(i11);
            this.f70722f0.setMinLines(i12);
            G0.t(this.f70722f0, collectionItemView);
            G0.w(this.f70722f0, collectionItemView);
            G0.D(this.f70722f0, collectionItemView);
            this.f70723g0.setMinLines(i13);
            G0.D(this.f70723g0, collectionItemView);
            this.f30570k.p().d(this.f70723g0, collectionItemView, false);
            this.f30570k.p().E(this.f70724h0, collectionItemView);
            G0.D(this.f70724h0, collectionItemView);
        }
        if ((j10 & j11) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f70718b0, imageUrl, collectionItemView, null, enumC3607i0, null, null, null, 0.0f, null);
            this.f70719c0.setVisibility(i16);
        }
        if ((81 & j10) != 0) {
            this.f70719c0.setUserName(title);
            e.a(this.f70722f0, title);
        }
        if ((j10 & 113) != 0) {
            T1.a(this.f70722f0, z11, z12, title);
        }
        if ((j10 & 67) != 0) {
            this.f30570k.p().a(i19, this.f70723g0, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70727k0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70727k0 = 64L;
        }
        b0();
    }
}
