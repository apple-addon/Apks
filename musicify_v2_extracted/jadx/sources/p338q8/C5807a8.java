package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.a8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5807a8 extends Z7 implements b.a, c.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final ConstraintLayout f71834i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CustomTextView f71835j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final CustomTextView f71836k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final CustomTextView f71837l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final CustomTextView f71838m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final b f71839n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final c f71840o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f71841p0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5807a8(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, null, null);
        super(fVar, view, (ImageView) objArrC[9], (View) objArrC[4], (ImageView) objArrC[2], (CustomImageView) objArrC[3], (View) objArrC[1]);
        this.f71841p0 = -1L;
        k(InterfaceC6171w0.class);
        this.f71708X.setTag(null);
        this.f71709Y.setTag(null);
        this.f71710Z.setTag(null);
        this.f71711a0.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[0];
        this.f71834i0 = constraintLayout;
        constraintLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[5];
        this.f71835j0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[6];
        this.f71836k0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[7];
        this.f71837l0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrC[8];
        this.f71838m0 = customTextView4;
        customTextView4.setTag(null);
        this.f71712b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71839n0 = new b(this, 1);
        this.f71840o0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71841p0 |= 1;
            }
            return true;
        }
        if (i11 == 271) {
            synchronized (this) {
                this.f71841p0 |= 64;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71841p0 |= 128;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f71841p0 |= 256;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71841p0 |= 512;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f71841p0 |= 1024;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71714d0;
        int i11 = this.f71715e0;
        CollectionItemView collectionItemView = this.f71713c0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f71714d0;
        int i10 = this.f71715e0;
        CollectionItemView collectionItemView = this.f71713c0;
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
            this.f71713c0 = collectionItemView;
            synchronized (this) {
                this.f71841p0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71715e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71841p0 |= 2;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (210 == i10) {
            this.f71718h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71841p0 |= 4;
            }
            notifyPropertyChanged(BR.isCollaborative);
            b0();
            return true;
        }
        if (264 == i10) {
            this.f71716f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71841p0 |= 8;
            }
            notifyPropertyChanged(BR.isUsedInSwipingLists);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f71714d0 = (R0) obj;
            synchronized (this) {
                this.f71841p0 |= 16;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f71717g0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f71841p0 |= 32;
        }
        notifyPropertyChanged(BR.hideSeparatorItemAtPosition);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0184  */
    /* JADX WARN: Code duplicated, block: B:104:0x018f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0194  */
    /* JADX WARN: Code duplicated, block: B:107:0x0196  */
    /* JADX WARN: Code duplicated, block: B:109:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x019b  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01af  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:123:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01da  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:144:0x023f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0265  */
    /* JADX WARN: Code duplicated, block: B:153:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:155:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:164:0x030d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0326  */
    /* JADX WARN: Code duplicated, block: B:170:0x0335  */
    /* JADX WARN: Code duplicated, block: B:171:0x033d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0345  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0119 A[PHI: r2
      0x0119: PHI (r2v41 long) = (r2v1 long), (r2v45 long) binds: [B:54:0x00f4, B:63:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x013f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0143  */
    /* JADX WARN: Code duplicated, block: B:85:0x0149  */
    /* JADX WARN: Code duplicated, block: B:88:0x0150  */
    /* JADX WARN: Code duplicated, block: B:89:0x0153 A[PHI: r2
      0x0153: PHI (r2v4 long) = (r2v3 long), (r2v39 long) binds: [B:80:0x013d, B:86:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0161  */
    /* JADX WARN: Code duplicated, block: B:93:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0165  */
    /* JADX WARN: Code duplicated, block: B:95:0x016b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173  */
    /* JADX WARN: Code duplicated, block: B:99:0x0178 A[PHI: r2
      0x0178: PHI (r2v6 long) = (r2v5 long), (r2v36 long) binds: [B:91:0x015f, B:97:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        float f10;
        boolean zIsExplicit;
        int iN;
        String strM;
        String strO;
        int i10;
        boolean z10;
        boolean z11;
        String imageUrl;
        String[] imageUrls;
        String str;
        float dimension;
        int i11;
        long j12;
        int i12;
        long j13;
        float fP;
        long j14;
        boolean z12;
        int i13;
        long j15;
        Spanned spannedFromHtml;
        Spanned spannedFromHtml2;
        long j16;
        int i14;
        float f11;
        int i15;
        String str2;
        int contentType;
        int i16;
        int i17;
        int contentType2;
        long j17;
        int likeState;
        boolean z13;
        int i18;
        long j18;
        long j19;
        float imageAspectRatio;
        String title;
        synchronized (this) {
            j10 = this.f71841p0;
            this.f71841p0 = 0L;
        }
        CollectionItemView collectionItemView = this.f71713c0;
        int i19 = this.f71715e0;
        boolean z14 = this.f71718h0;
        boolean z15 = this.f71716f0;
        int i20 = this.f71717g0;
        if ((3977 & j10) != 0) {
            long j20 = j10 & 2049;
            if (j20 != 0) {
                iN = H7.N(this.f30564d.getContext(), collectionItemView);
                strM = H7.M(this.f30564d.getContext(), collectionItemView);
                j11 = 2049;
                this.f30564d.getContext();
                strO = H7.O(collectionItemView);
                i10 = (collectionItemView == null || collectionItemView.getSubTitle() == null || collectionItemView.getSubTitle().isEmpty()) ? 8 : 0;
                imageAspectRatio = collectionItemView != null ? collectionItemView.getImageAspectRatio() : 0.0f;
                z10 = strM == null;
                z11 = strO == null;
                if (j20 != 0) {
                    j10 |= z10 ? 33554432L : 16777216L;
                }
                if ((j10 & 2049) != 0) {
                    j10 |= z11 ? 8388608L : 4194304L;
                }
            } else {
                j11 = 2049;
                iN = 0;
                strM = null;
                strO = null;
                i10 = 0;
                imageAspectRatio = 0.0f;
                z10 = false;
                z11 = false;
            }
            if ((j10 & 3585) == 0 || collectionItemView == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 2433) == 0 || collectionItemView == null) {
                f10 = imageAspectRatio;
                str = title;
                imageUrl = null;
                imageUrls = null;
            } else {
                imageUrl = collectionItemView.getImageUrl();
                imageUrls = collectionItemView.getImageUrls();
                f10 = imageAspectRatio;
                str = title;
            }
        } else {
            j11 = 2049;
            f10 = 0.0f;
            zIsExplicit = false;
            iN = 0;
            strM = null;
            strO = null;
            i10 = 0;
            z10 = false;
            z11 = false;
            imageUrl = null;
            imageUrls = null;
            str = null;
        }
        if ((j10 & 2082) != 0) {
            long j21 = j10 & 2050;
            if (j21 == 0) {
                dimension = 0.0f;
            } else {
                boolean z16 = i19 == 0;
                if (j21 != 0) {
                    j10 |= z16 ? 8192L : 4096L;
                }
                if (z16) {
                    dimension = this.f71834i0.getResources().getDimension(R.dimen.smaller_margin);
                } else {
                    dimension = 0.0f;
                }
            }
            boolean z17 = i19 == i20;
            if ((j10 & 2082) != 0) {
                j10 |= z17 ? 32768L : 16384L;
            }
            i11 = z17 ? 8 : 0;
            j12 = j10 & 2052;
            if (j12 == 0) {
                i12 = 0;
            } else {
                if (j12 != 0) {
                    if (z14) {
                        j19 = 524288;
                    } else {
                        j19 = 262144;
                    }
                    j10 |= j19;
                }
                if (z14) {
                    i12 = 0;
                } else {
                    i12 = 8;
                }
            }
            j13 = j10 & 2121;
            if (j13 == 0) {
                fP = 0.0f;
            } else {
                if (j13 != 0) {
                    if (z15) {
                        j10 |= 2097152;
                    } else {
                        j10 |= 1048576;
                    }
                }
                if ((j10 & 2057) != 0) {
                    fP = H7.P(collectionItemView, z15);
                } else {
                    fP = 0.0f;
                }
            }
            j14 = j10 & 1048576;
            z12 = zIsExplicit;
            if (j14 != 0) {
                if (collectionItemView != null) {
                    long j22 = j10;
                    likeState = collectionItemView.getLikeState();
                    j17 = j22;
                } else {
                    j17 = j10;
                    likeState = 0;
                }
                if (likeState == 2) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (j14 != 0) {
                    if (z13) {
                        j18 = 131072;
                    } else {
                        j18 = 65536;
                    }
                    j17 |= j18;
                }
                if (z13) {
                    i18 = 0;
                } else {
                    i18 = 4;
                }
                i13 = i18;
                j10 = j17;
            } else {
                i13 = 0;
            }
            j15 = j10 & j11;
            if (j15 != 0) {
                if (z11) {
                    strO = "";
                }
                if (z10) {
                    strM = "";
                }
                spannedFromHtml2 = Html.fromHtml(strO);
                spannedFromHtml = Html.fromHtml(strM);
            } else {
                spannedFromHtml = null;
                spannedFromHtml2 = null;
            }
            j16 = j10 & 2121;
            if (j16 != 0) {
                i14 = 0;
            } else if (z15) {
                i14 = 8;
            } else {
                i14 = i13;
            }
            if ((j10 & 2052) != 0) {
                this.f71708X.setVisibility(i12);
            }
            if ((j10 & 2082) != 0) {
                this.f71709Y.setVisibility(i11);
            }
            if (j15 != 0) {
                Spanned spanned = spannedFromHtml2;
                int i21 = i10;
                int i22 = iN;
                Spanned spanned2 = spannedFromHtml;
                f11 = fP;
                i15 = i14;
                G0.m((InterfaceC6171w0) this.f30570k, this.f71709Y, null, collectionItemView, null, null, null, null, null, 0.0f, null);
                CustomImageView customImageView = this.f71711a0;
                int i23 = H7.f70096c;
                contentType = collectionItemView.getContentType();
                i16 = R.dimen.large_list_artist_image_height;
                if (contentType == 2 && contentType != 4 && contentType == 6) {
                    i17 = R.dimen.large_list_artist_image_height;
                } else {
                    i17 = R.dimen.large_list_playlist_image_height;
                }
                float dimension2 = customImageView.getContext().getResources().getDimension(i17);
                ViewGroup.LayoutParams layoutParams = customImageView.getLayoutParams();
                layoutParams.width = (int) dimension2;
                customImageView.setLayoutParams(layoutParams);
                CustomImageView customImageView2 = this.f71711a0;
                contentType2 = collectionItemView.getContentType();
                if (contentType2 != 2 || contentType2 == 4 || contentType2 != 6) {
                    i16 = R.dimen.large_list_playlist_image_height;
                }
                float dimension3 = customImageView2.getContext().getResources().getDimension(i16);
                ViewGroup.LayoutParams layoutParams2 = customImageView2.getLayoutParams();
                layoutParams2.height = (int) dimension3;
                customImageView2.setLayoutParams(layoutParams2);
                this.f71711a0.setAspectRatio(f10);
                this.f71711a0.setBadgeContentItem(collectionItemView);
                e.a(this.f71835j0, spanned2);
                this.f71835j0.setVisibility(i22);
                G0.w(this.f71836k0, collectionItemView);
                G0.C(this.f71836k0, collectionItemView);
                G0.t(this.f71836k0, collectionItemView);
                e.a(this.f71837l0, spanned);
                this.f71837l0.setVisibility(i21);
                W2 w2P = this.f30570k.p();
                w2P.J(this.f71838m0, collectionItemView);
            } else {
                f11 = fP;
                i15 = i14;
            }
            if (j16 != 0) {
                this.f71710Z.setVisibility(i15);
            }
            if ((j10 & 2048) != 0) {
                this.f71711a0.setSmallBadgeSize(true);
                this.f71834i0.setOnClickListener(this.f71839n0);
                this.f71834i0.setOnLongClickListener(this.f71840o0);
            }
            if ((j10 & 2433) != 0) {
                G0.m((InterfaceC6171w0) this.f30570k, this.f71711a0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
            }
            if ((j10 & 2050) != 0) {
                I2.f.f(this.f71834i0, dimension);
                this.f30570k.p().a(i19, this.f71712b0, null);
            }
            if ((j10 & 2057) != 0) {
                I2.f.c(this.f71834i0, f11);
            }
            if ((j10 & 2561) != 0) {
                str2 = str;
                e.a(this.f71836k0, str2);
            } else {
                str2 = str;
            }
            if ((j10 & 3585) != 0) {
                T1.b(this.f71836k0, z12, str2);
            }
        }
        dimension = 0.0f;
        j12 = j10 & 2052;
        if (j12 == 0) {
            i12 = 0;
        } else {
            if (j12 != 0) {
                if (z14) {
                    j19 = 524288;
                } else {
                    j19 = 262144;
                }
                j10 |= j19;
            }
            if (z14) {
                i12 = 0;
            } else {
                i12 = 8;
            }
        }
        j13 = j10 & 2121;
        if (j13 == 0) {
            fP = 0.0f;
        } else {
            if (j13 != 0) {
                if (z15) {
                    j10 |= 2097152;
                } else {
                    j10 |= 1048576;
                }
            }
            if ((j10 & 2057) != 0) {
                fP = H7.P(collectionItemView, z15);
            } else {
                fP = 0.0f;
            }
        }
        j14 = j10 & 1048576;
        z12 = zIsExplicit;
        if (j14 != 0) {
            if (collectionItemView != null) {
                long j23 = j10;
                likeState = collectionItemView.getLikeState();
                j17 = j23;
            } else {
                j17 = j10;
                likeState = 0;
            }
            if (likeState == 2) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (j14 != 0) {
                if (z13) {
                    j18 = 131072;
                } else {
                    j18 = 65536;
                }
                j17 |= j18;
            }
            if (z13) {
                i18 = 0;
            } else {
                i18 = 4;
            }
            i13 = i18;
            j10 = j17;
        } else {
            i13 = 0;
        }
        j15 = j10 & j11;
        if (j15 != 0) {
            if (z11) {
                strO = "";
            }
            if (z10) {
                strM = "";
            }
            spannedFromHtml2 = Html.fromHtml(strO);
            spannedFromHtml = Html.fromHtml(strM);
        } else {
            spannedFromHtml = null;
            spannedFromHtml2 = null;
        }
        j16 = j10 & 2121;
        if (j16 != 0) {
            i14 = 0;
        } else if (z15) {
            i14 = 8;
        } else {
            i14 = i13;
        }
        if ((j10 & 2052) != 0) {
            this.f71708X.setVisibility(i12);
        }
        if ((j10 & 2082) != 0) {
            this.f71709Y.setVisibility(i11);
        }
        if (j15 != 0) {
            Spanned spanned3 = spannedFromHtml2;
            int i24 = i10;
            int i25 = iN;
            Spanned spanned4 = spannedFromHtml;
            f11 = fP;
            i15 = i14;
            G0.m((InterfaceC6171w0) this.f30570k, this.f71709Y, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            CustomImageView customImageView3 = this.f71711a0;
            int i26 = H7.f70096c;
            contentType = collectionItemView.getContentType();
            i16 = R.dimen.large_list_artist_image_height;
            if (contentType == 2) {
                i17 = R.dimen.large_list_playlist_image_height;
            } else {
                i17 = R.dimen.large_list_playlist_image_height;
            }
            float dimension4 = customImageView3.getContext().getResources().getDimension(i17);
            ViewGroup.LayoutParams layoutParams3 = customImageView3.getLayoutParams();
            layoutParams3.width = (int) dimension4;
            customImageView3.setLayoutParams(layoutParams3);
            CustomImageView customImageView4 = this.f71711a0;
            contentType2 = collectionItemView.getContentType();
            if (contentType2 != 2) {
                i16 = R.dimen.large_list_playlist_image_height;
            } else {
                i16 = R.dimen.large_list_playlist_image_height;
            }
            float dimension5 = customImageView4.getContext().getResources().getDimension(i16);
            ViewGroup.LayoutParams layoutParams4 = customImageView4.getLayoutParams();
            layoutParams4.height = (int) dimension5;
            customImageView4.setLayoutParams(layoutParams4);
            this.f71711a0.setAspectRatio(f10);
            this.f71711a0.setBadgeContentItem(collectionItemView);
            e.a(this.f71835j0, spanned4);
            this.f71835j0.setVisibility(i25);
            G0.w(this.f71836k0, collectionItemView);
            G0.C(this.f71836k0, collectionItemView);
            G0.t(this.f71836k0, collectionItemView);
            e.a(this.f71837l0, spanned3);
            this.f71837l0.setVisibility(i24);
            W2 w2P2 = this.f30570k.p();
            w2P2.J(this.f71838m0, collectionItemView);
        } else {
            f11 = fP;
            i15 = i14;
        }
        if (j16 != 0) {
            this.f71710Z.setVisibility(i15);
        }
        if ((j10 & 2048) != 0) {
            this.f71711a0.setSmallBadgeSize(true);
            this.f71834i0.setOnClickListener(this.f71839n0);
            this.f71834i0.setOnLongClickListener(this.f71840o0);
        }
        if ((j10 & 2433) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f71711a0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        }
        if ((j10 & 2050) != 0) {
            I2.f.f(this.f71834i0, dimension);
            this.f30570k.p().a(i19, this.f71712b0, null);
        }
        if ((j10 & 2057) != 0) {
            I2.f.c(this.f71834i0, f11);
        }
        if ((j10 & 2561) != 0) {
            str2 = str;
            e.a(this.f71836k0, str2);
        } else {
            str2 = str;
        }
        if ((j10 & 3585) != 0) {
            T1.b(this.f71836k0, z12, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71841p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71841p0 = 2048L;
        }
        b0();
    }
}
