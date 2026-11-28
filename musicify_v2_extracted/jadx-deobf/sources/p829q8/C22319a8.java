package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.a8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22319a8 extends AbstractC22301Z7 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: i0 */
    public final ConstraintLayout f73542i0;

    /* JADX INFO: renamed from: j0 */
    public final CustomTextView f73543j0;

    /* JADX INFO: renamed from: k0 */
    public final CustomTextView f73544k0;

    /* JADX INFO: renamed from: l0 */
    public final CustomTextView f73545l0;

    /* JADX INFO: renamed from: m0 */
    public final CustomTextView f73546m0;

    /* JADX INFO: renamed from: n0 */
    public final ViewOnClickListenerC6669b f73547n0;

    /* JADX INFO: renamed from: o0 */
    public final ViewOnLongClickListenerC6670c f73548o0;

    /* JADX INFO: renamed from: p0 */
    public long f73549p0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22319a8(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, null, null);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[9], (View) objArrM11671C[4], (ImageView) objArrM11671C[2], (CustomImageView) objArrM11671C[3], (View) objArrM11671C[1]);
        this.f73549p0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f73416X.setTag(null);
        this.f73417Y.setTag(null);
        this.f73418Z.setTag(null);
        this.f73419a0.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[0];
        this.f73542i0 = constraintLayout;
        constraintLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[5];
        this.f73543j0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[6];
        this.f73544k0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[7];
        this.f73545l0 = customTextView3;
        customTextView3.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[8];
        this.f73546m0 = customTextView4;
        customTextView4.setTag(null);
        this.f73420b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73547n0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73548o0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f73549p0 |= 1;
            }
            return true;
        }
        if (i11 == 271) {
            synchronized (this) {
                this.f73549p0 |= 64;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73549p0 |= 128;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f73549p0 |= 256;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73549p0 |= 512;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f73549p0 |= 1024;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73422d0;
        int i11 = this.f73423e0;
        CollectionItemView collectionItemView = this.f73421c0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73422d0;
        int i10 = this.f73423e0;
        CollectionItemView collectionItemView = this.f73421c0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f73421c0 = collectionItemView;
            synchronized (this) {
                this.f73549p0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73423e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73549p0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (210 == i10) {
            this.f73426h0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73549p0 |= 4;
            }
            notifyPropertyChanged(C13449BR.isCollaborative);
            m11684b0();
            return true;
        }
        if (264 == i10) {
            this.f73424f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73549p0 |= 8;
            }
            notifyPropertyChanged(C13449BR.isUsedInSwipingLists);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f73422d0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73549p0 |= 16;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f73425g0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f73549p0 |= 32;
        }
        notifyPropertyChanged(C13449BR.hideSeparatorItemAtPosition);
        m11684b0();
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        float f10;
        boolean zIsExplicit;
        int iM28649N;
        String strM28648M;
        String strM28650O;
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
        float fM28651P;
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
            j10 = this.f73549p0;
            this.f73549p0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73421c0;
        int i19 = this.f73423e0;
        boolean z14 = this.f73426h0;
        boolean z15 = this.f73424f0;
        int i20 = this.f73425g0;
        if ((3977 & j10) != 0) {
            long j20 = j10 & 2049;
            if (j20 != 0) {
                iM28649N = C21996H7.m28649N(this.f31017d.getContext(), collectionItemView);
                strM28648M = C21996H7.m28648M(this.f31017d.getContext(), collectionItemView);
                j11 = 2049;
                this.f31017d.getContext();
                strM28650O = C21996H7.m28650O(collectionItemView);
                i10 = (collectionItemView == null || collectionItemView.getSubTitle() == null || collectionItemView.getSubTitle().isEmpty()) ? 8 : 0;
                imageAspectRatio = collectionItemView != null ? collectionItemView.getImageAspectRatio() : 0.0f;
                z10 = strM28648M == null;
                z11 = strM28650O == null;
                if (j20 != 0) {
                    j10 |= z10 ? 33554432L : 16777216L;
                }
                if ((j10 & 2049) != 0) {
                    j10 |= z11 ? 8388608L : 4194304L;
                }
            } else {
                j11 = 2049;
                iM28649N = 0;
                strM28648M = null;
                strM28650O = null;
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
            iM28649N = 0;
            strM28648M = null;
            strM28650O = null;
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
                    dimension = this.f73542i0.getResources().getDimension(R.dimen.smaller_margin);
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
                fM28651P = 0.0f;
            } else {
                if (j13 != 0) {
                    if (z15) {
                        j10 |= 2097152;
                    } else {
                        j10 |= 1048576;
                    }
                }
                if ((j10 & 2057) != 0) {
                    fM28651P = C21996H7.m28651P(collectionItemView, z15);
                } else {
                    fM28651P = 0.0f;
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
                    strM28650O = "";
                }
                if (z10) {
                    strM28648M = "";
                }
                spannedFromHtml2 = Html.fromHtml(strM28650O);
                spannedFromHtml = Html.fromHtml(strM28648M);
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
                this.f73416X.setVisibility(i12);
            }
            if ((j10 & 2082) != 0) {
                this.f73417Y.setVisibility(i11);
            }
            if (j15 != 0) {
                Spanned spanned = spannedFromHtml2;
                int i21 = i10;
                int i22 = iM28649N;
                Spanned spanned2 = spannedFromHtml;
                f11 = fM28651P;
                i15 = i14;
                C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73417Y, null, collectionItemView, null, null, null, null, null, 0.0f, null);
                CustomImageView customImageView = this.f73419a0;
                int i23 = C21996H7.f71804c;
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
                CustomImageView customImageView2 = this.f73419a0;
                contentType2 = collectionItemView.getContentType();
                if (contentType2 != 2 || contentType2 == 4 || contentType2 != 6) {
                    i16 = R.dimen.large_list_playlist_image_height;
                }
                float dimension3 = customImageView2.getContext().getResources().getDimension(i16);
                ViewGroup.LayoutParams layoutParams2 = customImageView2.getLayoutParams();
                layoutParams2.height = (int) dimension3;
                customImageView2.setLayoutParams(layoutParams2);
                this.f73419a0.setAspectRatio(f10);
                this.f73419a0.setBadgeContentItem(collectionItemView);
                C2177e.m3548a(this.f73543j0, spanned2);
                this.f73543j0.setVisibility(i22);
                C21972G0.m28632w(this.f73544k0, collectionItemView);
                C21972G0.m28605C(this.f73544k0, collectionItemView);
                C21972G0.m28629t(this.f73544k0, collectionItemView);
                C2177e.m3548a(this.f73545l0, spanned);
                this.f73545l0.setVisibility(i21);
                C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
                c22245w2Mo11711p.m28831J(this.f73546m0, collectionItemView);
            } else {
                f11 = fM28651P;
                i15 = i14;
            }
            if (j16 != 0) {
                this.f73418Z.setVisibility(i15);
            }
            if ((j10 & 2048) != 0) {
                this.f73419a0.setSmallBadgeSize(true);
                this.f73542i0.setOnClickListener(this.f73547n0);
                this.f73542i0.setOnLongClickListener(this.f73548o0);
            }
            if ((j10 & 2433) != 0) {
                C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73419a0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
            }
            if ((j10 & 2050) != 0) {
                C2178f.m3554f(this.f73542i0, dimension);
                this.f31023k.mo11711p().mo16523a(i19, this.f73420b0, null);
            }
            if ((j10 & 2057) != 0) {
                C2178f.m3551c(this.f73542i0, f11);
            }
            if ((j10 & 2561) != 0) {
                str2 = str;
                C2177e.m3548a(this.f73544k0, str2);
            } else {
                str2 = str;
            }
            if ((j10 & 3585) != 0) {
                C22193T1.m28764b(this.f73544k0, z12, str2);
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
            fM28651P = 0.0f;
        } else {
            if (j13 != 0) {
                if (z15) {
                    j10 |= 2097152;
                } else {
                    j10 |= 1048576;
                }
            }
            if ((j10 & 2057) != 0) {
                fM28651P = C21996H7.m28651P(collectionItemView, z15);
            } else {
                fM28651P = 0.0f;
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
                strM28650O = "";
            }
            if (z10) {
                strM28648M = "";
            }
            spannedFromHtml2 = Html.fromHtml(strM28650O);
            spannedFromHtml = Html.fromHtml(strM28648M);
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
            this.f73416X.setVisibility(i12);
        }
        if ((j10 & 2082) != 0) {
            this.f73417Y.setVisibility(i11);
        }
        if (j15 != 0) {
            Spanned spanned3 = spannedFromHtml2;
            int i24 = i10;
            int i25 = iM28649N;
            Spanned spanned4 = spannedFromHtml;
            f11 = fM28651P;
            i15 = i14;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73417Y, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            CustomImageView customImageView3 = this.f73419a0;
            int i26 = C21996H7.f71804c;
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
            CustomImageView customImageView4 = this.f73419a0;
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
            this.f73419a0.setAspectRatio(f10);
            this.f73419a0.setBadgeContentItem(collectionItemView);
            C2177e.m3548a(this.f73543j0, spanned4);
            this.f73543j0.setVisibility(i25);
            C21972G0.m28632w(this.f73544k0, collectionItemView);
            C21972G0.m28605C(this.f73544k0, collectionItemView);
            C21972G0.m28629t(this.f73544k0, collectionItemView);
            C2177e.m3548a(this.f73545l0, spanned3);
            this.f73545l0.setVisibility(i24);
            C22245W2 c22245w2Mo11711p2 = this.f31023k.mo11711p();
            c22245w2Mo11711p2.m28831J(this.f73546m0, collectionItemView);
        } else {
            f11 = fM28651P;
            i15 = i14;
        }
        if (j16 != 0) {
            this.f73418Z.setVisibility(i15);
        }
        if ((j10 & 2048) != 0) {
            this.f73419a0.setSmallBadgeSize(true);
            this.f73542i0.setOnClickListener(this.f73547n0);
            this.f73542i0.setOnLongClickListener(this.f73548o0);
        }
        if ((j10 & 2433) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73419a0, imageUrl, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        }
        if ((j10 & 2050) != 0) {
            C2178f.m3554f(this.f73542i0, dimension);
            this.f31023k.mo11711p().mo16523a(i19, this.f73420b0, null);
        }
        if ((j10 & 2057) != 0) {
            C2178f.m3551c(this.f73542i0, f11);
        }
        if ((j10 & 2561) != 0) {
            str2 = str;
            C2177e.m3548a(this.f73544k0, str2);
        } else {
            str2 = str;
        }
        if ((j10 & 3585) != 0) {
            C22193T1.m28764b(this.f73544k0, z12, str2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73549p0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73549p0 = 2048L;
        }
        m11684b0();
    }
}
