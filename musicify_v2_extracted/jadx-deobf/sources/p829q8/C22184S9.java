package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.S9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22184S9 extends AbstractC22167R9 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: u0 */
    public static final SparseIntArray f72806u0;

    /* JADX INFO: renamed from: i0 */
    public final RelativeLayout f72807i0;

    /* JADX INFO: renamed from: j0 */
    public final CustomImageView f72808j0;

    /* JADX INFO: renamed from: k0 */
    public final Monogram f72809k0;

    /* JADX INFO: renamed from: l0 */
    public final ImageView f72810l0;

    /* JADX INFO: renamed from: m0 */
    public final ImageView f72811m0;

    /* JADX INFO: renamed from: n0 */
    public final CustomTextView f72812n0;

    /* JADX INFO: renamed from: o0 */
    public final CustomTextView f72813o0;

    /* JADX INFO: renamed from: p0 */
    public final CustomTextView f72814p0;

    /* JADX INFO: renamed from: q0 */
    public final ViewOnLongClickListenerC6670c f72815q0;

    /* JADX INFO: renamed from: r0 */
    public final ViewOnClickListenerC6669b f72816r0;

    /* JADX INFO: renamed from: s0 */
    public final ViewOnClickListenerC6669b f72817s0;

    /* JADX INFO: renamed from: t0 */
    public long f72818t0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72806u0 = sparseIntArray;
        sparseIntArray.put(R.id.list_profile_icon, 11);
        sparseIntArray.put(R.id.list_titlelayout, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22184S9(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 13, null, f72806u0);
        ImageView imageView = (ImageView) objArrM11671C[1];
        super(interfaceC8877f, view, imageView, (TrackActionButton) objArrM11671C[10], (CustomTextView) objArrM11671C[6]);
        this.f72818t0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72714X.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f72807i0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        this.f72808j0 = customImageView;
        customImageView.setTag(null);
        Monogram monogram = (Monogram) objArrM11671C[3];
        this.f72809k0 = monogram;
        monogram.setTag(null);
        ImageView imageView2 = (ImageView) objArrM11671C[4];
        this.f72810l0 = imageView2;
        imageView2.setTag(null);
        ImageView imageView3 = (ImageView) objArrM11671C[5];
        this.f72811m0 = imageView3;
        imageView3.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[7];
        this.f72812n0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[8];
        this.f72813o0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[9];
        this.f72814p0 = customTextView3;
        customTextView3.setTag(null);
        this.f72715Y.setTag(null);
        this.f72716Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72815q0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f72816r0 = new ViewOnClickListenerC6669b(this, 3);
        this.f72817s0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f72818t0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72818t0 |= 512;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f72818t0 |= 1024;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72818t0 |= 2048;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f72818t0 |= 4096;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f72818t0 |= 8192;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f72818t0 |= 16384;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f72718b0;
            int i11 = this.f72719c0;
            CollectionItemView collectionItemView = this.f72717a0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f72718b0;
        CollectionItemView collectionItemView2 = this.f72717a0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15840b(view, collectionItemView2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72718b0;
        int i10 = this.f72719c0;
        CollectionItemView collectionItemView = this.f72717a0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (45 == i10) {
            mo28725p0((InterfaceC22696w0) obj);
            return true;
        }
        if (92 == i10) {
            mo28726q0((CollectionItemView) obj);
            return true;
        }
        if (37 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (280 == i10) {
            mo28730u0(((Float) obj).floatValue());
            return true;
        }
        if (219 == i10) {
            mo28728s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo28724o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (233 == i10) {
            mo28729t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo28727r0((InterfaceC11571R0) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0246 A[PHI: r44
      0x0246: PHI (r44v4 long) = (r44v3 long), (r44v10 long) binds: [B:137:0x0228, B:144:0x0240] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x0287 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x028a  */
    /* JADX WARN: Code duplicated, block: B:171:0x028e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x0290  */
    /* JADX WARN: Code duplicated, block: B:174:0x0296  */
    /* JADX WARN: Code duplicated, block: B:177:0x029d  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a0 A[PHI: r44
      0x02a0: PHI (r44v6 long) = (r44v5 long), (r44v8 long) binds: [B:166:0x0285, B:175:0x029a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:181:0x02a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:184:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:187:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:189:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:190:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:192:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:196:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:197:0x0304  */
    /* JADX WARN: Code duplicated, block: B:199:0x030f  */
    /* JADX WARN: Code duplicated, block: B:201:0x0318  */
    /* JADX WARN: Code duplicated, block: B:208:0x037f  */
    /* JADX WARN: Code duplicated, block: B:212:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:215:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:217:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:220:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:221:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:224:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:227:0x0407  */
    /* JADX WARN: Code duplicated, block: B:230:0x0412  */
    /* JADX WARN: Code duplicated, block: B:233:0x041d  */
    /* JADX WARN: Code duplicated, block: B:236:0x042b  */
    /* JADX WARN: Code duplicated, block: B:239:0x0444  */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        long j13;
        float imageAspectRatio;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean zM15430a;
        String str;
        String str2;
        String[] imageUrls;
        String secondarySubTitle;
        String subTitle;
        boolean z13;
        boolean z14;
        Spanned spannedFromHtml;
        int i14;
        Spanned spannedFromHtml2;
        boolean z15;
        long j14;
        int i15;
        long j15;
        int i16;
        float f10;
        long j16;
        float f11;
        boolean z16;
        InterfaceC11571R0 interfaceC11571R0;
        String string;
        String stationProviderName;
        long j17;
        int i17;
        int i18;
        int i19;
        int iM28614e;
        boolean zIsExplicit;
        String title;
        String imageUrl;
        synchronized (this) {
            j10 = this.f72818t0;
            this.f72818t0 = 0L;
        }
        InterfaceC22696w0 interfaceC22696w0 = this.f72722f0;
        CollectionItemView collectionItemView = this.f72717a0;
        float dimension = this.f72724h0;
        boolean z17 = this.f72720d0;
        boolean z18 = this.f72721e0;
        int i20 = this.f72719c0;
        boolean z19 = this.f72723g0;
        InterfaceC11571R0 interfaceC11571R1 = this.f72718b0;
        float fM28612c = 0.0f;
        boolean z20 = true;
        if ((65531 & j10) != 0) {
            long j18 = j10 & 32769;
            if (j18 != 0) {
                boolean zM28609G = C21972G0.m28609G(collectionItemView);
                int i21 = C22014I8.f71867b;
                i18 = (collectionItemView == null || collectionItemView.getSecondarySubTitle() == null || collectionItemView.getSecondarySubTitle().isEmpty()) ? 8 : 0;
                i19 = (collectionItemView == null || collectionItemView.getStationProviderName() == null || collectionItemView.getStationProviderName().isEmpty()) ? 8 : 0;
                iM28614e = C21972G0.m28614e(collectionItemView);
                if (j18 != 0) {
                    j10 |= zM28609G ? 536870912L : 268435456L;
                }
                imageAspectRatio = collectionItemView != null ? collectionItemView.getImageAspectRatio() : 0.0f;
                i17 = zM28609G ? 0 : 8;
            } else {
                imageAspectRatio = 0.0f;
                i17 = 0;
                i18 = 0;
                i19 = 0;
                iM28614e = 0;
            }
            if ((j10 & 38913) == 0 || collectionItemView == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 34305) != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    imageUrls = collectionItemView.getImageUrls();
                } else {
                    imageUrl = null;
                    imageUrls = null;
                }
                long j19 = j10 & 33281;
                if (j19 != 0) {
                    z10 = imageUrl == null;
                    if (j19 != 0) {
                        j10 = z10 ? j10 | 8388608 : j10 | 4194304;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
                imageUrl = null;
                imageUrls = null;
            }
            long j20 = j10 & 49153;
            if (j20 != 0) {
                secondarySubTitle = collectionItemView != null ? collectionItemView.getSecondarySubTitle() : null;
                z11 = secondarySubTitle == null;
                if (j20 != 0) {
                    j10 |= z11 ? 2147483648L : 1073741824L;
                }
            } else {
                z11 = false;
                secondarySubTitle = null;
            }
            long j21 = j10 & 40961;
            if (j21 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z12 = subTitle == null;
                if (j21 != 0) {
                    j10 |= z12 ? 131072L : 65536L;
                }
            } else {
                z12 = false;
                subTitle = null;
            }
            long j22 = j10 & 32777;
            if (j22 != 0) {
                zM15430a = C10746b.c.m15430a(Integer.valueOf(collectionItemView != null ? collectionItemView.getContentType() : 0));
                if (j22 != 0) {
                    j10 = zM15430a ? j10 | 2097152 : j10 | 1048576;
                }
                if ((j10 & 32769) != 0) {
                    j10 = zM15430a ? j10 | 134217728 : j10 | 67108864;
                }
            } else {
                zM15430a = false;
            }
            i12 = i19;
            i13 = iM28614e;
            z13 = zIsExplicit;
            j13 = 134217728;
            long j23 = j10;
            str = title;
            str2 = imageUrl;
            j11 = j23;
            i10 = i17;
            i11 = i18;
            j12 = 0;
        } else {
            j11 = j10;
            j12 = 0;
            j13 = 134217728;
            imageAspectRatio = 0.0f;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            z10 = false;
            z11 = false;
            z12 = false;
            zM15430a = false;
            str = null;
            str2 = null;
            imageUrls = null;
            secondarySubTitle = null;
            subTitle = null;
            z13 = false;
        }
        if ((j11 & 32776) != j12) {
            z14 = dimension == 0.0f;
            if ((j11 & 1081352) != j12) {
                j11 = z14 ? j11 | 524288 : j11 | 262144;
            }
        } else {
            z14 = false;
        }
        if ((j11 & 40961) != j12) {
            if (z12) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        } else {
            spannedFromHtml = null;
        }
        if ((j11 & 1048576) != j12) {
            z14 = dimension == 0.0f;
            if ((j11 & 1081352) != j12) {
                j11 = z14 ? j11 | 524288 : j11 | 262144;
            }
        }
        long j24 = j11 & j13;
        if (j24 != j12) {
            boolean zM15414p = C10746b.m15414p(collectionItemView);
            if (j24 != j12) {
                j11 |= zM15414p ? 8589934592L : 4294967296L;
            }
            if (zM15414p) {
                i14 = 0;
            } else {
                i14 = 4;
            }
        } else {
            i14 = 0;
        }
        if ((j11 & 49153) != j12) {
            if (z11) {
                secondarySubTitle = "";
            }
            spannedFromHtml2 = Html.fromHtml(secondarySubTitle);
        } else {
            spannedFromHtml2 = null;
        }
        if ((j11 & 8388608) != j12) {
            z15 = z18;
            if ((collectionItemView != null ? collectionItemView.getContentType() : 0) != 37) {
            }
            j14 = j11 & 33281;
            if (j14 == j12) {
                i15 = 0;
            } else {
                if (!z10) {
                    z20 = false;
                }
                if (j14 != j12) {
                    if (z20) {
                        j17 = 33554432;
                    } else {
                        j17 = 16777216;
                    }
                    j11 |= j17;
                }
                if (z20) {
                    i15 = 0;
                } else {
                    i15 = 8;
                }
            }
            j15 = j11 & 32769;
            if (j15 != j12) {
                i16 = zM15430a ? i14 : 8;
            } else {
                i16 = 0;
            }
            if ((j11 & 1081352) != j12) {
                if (z14) {
                    dimension = this.f72807i0.getResources().getDimension(R.dimen.endMargin);
                }
                f10 = dimension;
            } else {
                str2 = str2;
                f10 = 0.0f;
            }
            j16 = j11 & 32777;
            if (j16 == j12) {
                if (zM15430a) {
                    fM28612c = C21972G0.m28612c(this.f72807i0.getResources().getDimension(R.dimen.favorite_icon_width_20), this.f31017d.getContext());
                } else {
                    fM28612c = f10;
                }
            }
            f11 = fM28612c;
            if (j15 != j12) {
                this.f72714X.setVisibility(i16);
                this.f72808j0.setAspectRatio(imageAspectRatio);
                this.f72722f0.mo11711p().mo15910y(this.f72810l0, collectionItemView);
                ImageView imageView = this.f72811m0;
                DateFormat dateFormat = C21972G0.f71679a;
                imageView.setImageResource(i13);
                this.f72811m0.setVisibility(i10);
                this.f72722f0.mo11711p().m28829H(this.f72812n0, collectionItemView);
                C21972G0.m28629t(this.f72812n0, collectionItemView);
                this.f72813o0.setVisibility(i11);
                C21972G0.m28629t(this.f72813o0, collectionItemView);
                this.f72722f0.mo11711p();
                CustomTextView customTextView = this.f72814p0;
                if (collectionItemView == null && (collectionItemView instanceof RadioStation) && (stationProviderName = ((RadioStation) collectionItemView).getStationProviderName()) != null) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    string = AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.radio_provider_name_format, stationProviderName);
                } else {
                    string = null;
                }
                C22245W2.m28823N(customTextView, string);
                this.f72814p0.setVisibility(i12);
                C21972G0.m28629t(this.f72814p0, collectionItemView);
                C21972G0.m28632w(this.f72716Z, collectionItemView);
                C21972G0.m28629t(this.f72716Z, collectionItemView);
            }
            if ((j11 & 32768) != j12) {
                this.f72807i0.setOnClickListener(this.f72817s0);
                this.f72807i0.setOnLongClickListener(this.f72815q0);
                this.f72810l0.setOnClickListener(this.f72816r0);
            }
            if ((j11 & 32776) != j12) {
                C2178f.m3552d(this.f72807i0, f10);
            }
            if (j16 != j12) {
                C2178f.m3553e(this.f72807i0, f11);
            }
            if ((j11 & 34305) != j12) {
                interfaceC11571R0 = interfaceC11571R1;
                z16 = z15;
                C21972G0.m28622m(this.f72722f0, this.f72808j0, str2, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
            } else {
                z16 = z15;
                interfaceC11571R0 = interfaceC11571R1;
            }
            if ((j11 & 34817) != j12) {
                this.f72809k0.setUserName(str);
                C2177e.m3548a(this.f72716Z, str);
            }
            if ((j11 & 33281) != j12) {
                this.f72809k0.setVisibility(i15);
            }
            if ((j11 & 40961) != j12) {
                C2177e.m3548a(this.f72812n0, spannedFromHtml);
            }
            if ((j11 & 49153) != j12) {
                C2177e.m3548a(this.f72813o0, spannedFromHtml2);
            }
            if ((j11 & 33267) != j12) {
                AbstractC11598a.m15881a(this.f72715Y, collectionItemView, interfaceC22696w0, interfaceC11571R0, z17, z16, z19, i20, false, true, false);
            }
            if ((j11 & 38913) != j12) {
                C22193T1.m28764b(this.f72716Z, z13, str);
            }
        }
        interfaceC22696w0 = interfaceC22696w0;
        z15 = z18;
        z20 = false;
        j14 = j11 & 33281;
        if (j14 == j12) {
            i15 = 0;
        } else {
            if (!z10) {
                z20 = false;
            }
            if (j14 != j12) {
                if (z20) {
                    j17 = 33554432;
                } else {
                    j17 = 16777216;
                }
                j11 |= j17;
            }
            if (z20) {
                i15 = 0;
            } else {
                i15 = 8;
            }
        }
        j15 = j11 & 32769;
        if (j15 != j12) {
            i16 = zM15430a ? i14 : 8;
        } else {
            i16 = 0;
        }
        if ((j11 & 1081352) != j12) {
            if (z14) {
                dimension = this.f72807i0.getResources().getDimension(R.dimen.endMargin);
            }
            f10 = dimension;
        } else {
            str2 = str2;
            f10 = 0.0f;
        }
        j16 = j11 & 32777;
        if (j16 == j12) {
            if (zM15430a) {
                fM28612c = C21972G0.m28612c(this.f72807i0.getResources().getDimension(R.dimen.favorite_icon_width_20), this.f31017d.getContext());
            } else {
                fM28612c = f10;
            }
        }
        f11 = fM28612c;
        if (j15 != j12) {
            this.f72714X.setVisibility(i16);
            this.f72808j0.setAspectRatio(imageAspectRatio);
            this.f72722f0.mo11711p().mo15910y(this.f72810l0, collectionItemView);
            ImageView imageView2 = this.f72811m0;
            DateFormat dateFormat2 = C21972G0.f71679a;
            imageView2.setImageResource(i13);
            this.f72811m0.setVisibility(i10);
            this.f72722f0.mo11711p().m28829H(this.f72812n0, collectionItemView);
            C21972G0.m28629t(this.f72812n0, collectionItemView);
            this.f72813o0.setVisibility(i11);
            C21972G0.m28629t(this.f72813o0, collectionItemView);
            this.f72722f0.mo11711p();
            CustomTextView customTextView2 = this.f72814p0;
            if (collectionItemView == null) {
                string = null;
            } else {
                string = null;
            }
            C22245W2.m28823N(customTextView2, string);
            this.f72814p0.setVisibility(i12);
            C21972G0.m28629t(this.f72814p0, collectionItemView);
            C21972G0.m28632w(this.f72716Z, collectionItemView);
            C21972G0.m28629t(this.f72716Z, collectionItemView);
        }
        if ((j11 & 32768) != j12) {
            this.f72807i0.setOnClickListener(this.f72817s0);
            this.f72807i0.setOnLongClickListener(this.f72815q0);
            this.f72810l0.setOnClickListener(this.f72816r0);
        }
        if ((j11 & 32776) != j12) {
            C2178f.m3552d(this.f72807i0, f10);
        }
        if (j16 != j12) {
            C2178f.m3553e(this.f72807i0, f11);
        }
        if ((j11 & 34305) != j12) {
            interfaceC11571R0 = interfaceC11571R1;
            z16 = z15;
            C21972G0.m28622m(this.f72722f0, this.f72808j0, str2, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        } else {
            z16 = z15;
            interfaceC11571R0 = interfaceC11571R1;
        }
        if ((j11 & 34817) != j12) {
            this.f72809k0.setUserName(str);
            C2177e.m3548a(this.f72716Z, str);
        }
        if ((j11 & 33281) != j12) {
            this.f72809k0.setVisibility(i15);
        }
        if ((j11 & 40961) != j12) {
            C2177e.m3548a(this.f72812n0, spannedFromHtml);
        }
        if ((j11 & 49153) != j12) {
            C2177e.m3548a(this.f72813o0, spannedFromHtml2);
        }
        if ((j11 & 33267) != j12) {
            AbstractC11598a.m15881a(this.f72715Y, collectionItemView, interfaceC22696w0, interfaceC11571R0, z17, z16, z19, i20, false, true, false);
        }
        if ((j11 & 38913) != j12) {
            C22193T1.m28764b(this.f72716Z, z13, str);
        }
    }

    @Override // p829q8.AbstractC22167R9
    /* JADX INFO: renamed from: o0 */
    public final void mo28724o0(boolean z10) {
        this.f72721e0 = z10;
        synchronized (this) {
            this.f72818t0 |= 32;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22167R9
    /* JADX INFO: renamed from: p0 */
    public final void mo28725p0(InterfaceC22696w0 interfaceC22696w0) {
        this.f72722f0 = interfaceC22696w0;
        synchronized (this) {
            this.f72818t0 |= 2;
        }
        notifyPropertyChanged(45);
        m11684b0();
    }

    @Override // p829q8.AbstractC22167R9
    /* JADX INFO: renamed from: q0 */
    public final void mo28726q0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f72717a0 = collectionItemView;
        synchronized (this) {
            this.f72818t0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22167R9
    /* JADX INFO: renamed from: r0 */
    public final void mo28727r0(InterfaceC11571R0 interfaceC11571R0) {
        this.f72718b0 = interfaceC11571R0;
        synchronized (this) {
            this.f72818t0 |= 256;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22167R9
    /* JADX INFO: renamed from: s0 */
    public final void mo28728s0(boolean z10) {
        this.f72720d0 = z10;
        synchronized (this) {
            this.f72818t0 |= 16;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22167R9
    public final void setPosition(int i10) {
        this.f72719c0 = i10;
        synchronized (this) {
            this.f72818t0 |= 64;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // p829q8.AbstractC22167R9
    /* JADX INFO: renamed from: t0 */
    public final void mo28729t0(boolean z10) {
        this.f72723g0 = z10;
        synchronized (this) {
            this.f72818t0 |= 128;
        }
        notifyPropertyChanged(C13449BR.isItemSelected);
        m11684b0();
    }

    @Override // p829q8.AbstractC22167R9
    /* JADX INFO: renamed from: u0 */
    public final void mo28730u0(float f10) {
        this.f72724h0 = f10;
        synchronized (this) {
            this.f72818t0 |= 8;
        }
        notifyPropertyChanged(C13449BR.margin);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72818t0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72818t0 = 32768L;
        }
        m11684b0();
    }
}
