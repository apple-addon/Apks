package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Monogram;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S9 extends R9 implements c.a, b.a {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final SparseIntArray f71098u0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final RelativeLayout f71099i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CustomImageView f71100j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Monogram f71101k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final ImageView f71102l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final ImageView f71103m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final CustomTextView f71104n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final CustomTextView f71105o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final CustomTextView f71106p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final c f71107q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final b f71108r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final b f71109s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public long f71110t0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71098u0 = sparseIntArray;
        sparseIntArray.put(R.id.list_profile_icon, 11);
        sparseIntArray.put(R.id.list_titlelayout, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public S9(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 13, null, f71098u0);
        ImageView imageView = (ImageView) objArrC[1];
        super(fVar, view, imageView, (TrackActionButton) objArrC[10], (CustomTextView) objArrC[6]);
        this.f71110t0 = -1L;
        k(InterfaceC6171w0.class);
        this.f71006X.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f71099i0 = relativeLayout;
        relativeLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        this.f71100j0 = customImageView;
        customImageView.setTag(null);
        Monogram monogram = (Monogram) objArrC[3];
        this.f71101k0 = monogram;
        monogram.setTag(null);
        ImageView imageView2 = (ImageView) objArrC[4];
        this.f71102l0 = imageView2;
        imageView2.setTag(null);
        ImageView imageView3 = (ImageView) objArrC[5];
        this.f71103m0 = imageView3;
        imageView3.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[7];
        this.f71104n0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[8];
        this.f71105o0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrC[9];
        this.f71106p0 = customTextView3;
        customTextView3.setTag(null);
        this.f71007Y.setTag(null);
        this.f71008Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71107q0 = new c(this, 2);
        this.f71108r0 = new b(this, 3);
        this.f71109s0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71110t0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71110t0 |= 512;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f71110t0 |= 1024;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71110t0 |= 2048;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f71110t0 |= 4096;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f71110t0 |= 8192;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f71110t0 |= 16384;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f71010b0;
            int i11 = this.f71011c0;
            CollectionItemView collectionItemView = this.f71009a0;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r11 = this.f71010b0;
        CollectionItemView collectionItemView2 = this.f71009a0;
        if (r11 != null) {
            r11.b(view, collectionItemView2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f71010b0;
        int i10 = this.f71011c0;
        CollectionItemView collectionItemView = this.f71009a0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (45 == i10) {
            p0((InterfaceC6171w0) obj);
            return true;
        }
        if (92 == i10) {
            q0((CollectionItemView) obj);
            return true;
        }
        if (37 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (280 == i10) {
            u0(((Float) obj).floatValue());
            return true;
        }
        if (219 == i10) {
            s0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (233 == i10) {
            t0(((Boolean) obj).booleanValue());
            return true;
        }
        if (95 != i10) {
            return false;
        }
        r0((R0) obj);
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
    public final void l() {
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
        boolean zA;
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
        R0 r10;
        String string;
        String stationProviderName;
        long j17;
        int i17;
        int i18;
        int i19;
        int iE;
        boolean zIsExplicit;
        String title;
        String imageUrl;
        synchronized (this) {
            j10 = this.f71110t0;
            this.f71110t0 = 0L;
        }
        InterfaceC6171w0 interfaceC6171w0 = this.f71014f0;
        CollectionItemView collectionItemView = this.f71009a0;
        float dimension = this.f71016h0;
        boolean z17 = this.f71012d0;
        boolean z18 = this.f71013e0;
        int i20 = this.f71011c0;
        boolean z19 = this.f71015g0;
        R0 r11 = this.f71010b0;
        float fC = 0.0f;
        boolean z20 = true;
        if ((65531 & j10) != 0) {
            long j18 = j10 & 32769;
            if (j18 != 0) {
                boolean zG = G0.G(collectionItemView);
                int i21 = I8.f70159b;
                i18 = (collectionItemView == null || collectionItemView.getSecondarySubTitle() == null || collectionItemView.getSecondarySubTitle().isEmpty()) ? 8 : 0;
                i19 = (collectionItemView == null || collectionItemView.getStationProviderName() == null || collectionItemView.getStationProviderName().isEmpty()) ? 8 : 0;
                iE = G0.e(collectionItemView);
                if (j18 != 0) {
                    j10 |= zG ? 536870912L : 268435456L;
                }
                imageAspectRatio = collectionItemView != null ? collectionItemView.getImageAspectRatio() : 0.0f;
                i17 = zG ? 0 : 8;
            } else {
                imageAspectRatio = 0.0f;
                i17 = 0;
                i18 = 0;
                i19 = 0;
                iE = 0;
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
                zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(collectionItemView != null ? collectionItemView.getContentType() : 0));
                if (j22 != 0) {
                    j10 = zA ? j10 | 2097152 : j10 | 1048576;
                }
                if ((j10 & 32769) != 0) {
                    j10 = zA ? j10 | 134217728 : j10 | 67108864;
                }
            } else {
                zA = false;
            }
            i12 = i19;
            i13 = iE;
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
            zA = false;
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
            boolean zP = com.apple.android.music.collection.mediaapi.controller.b.p(collectionItemView);
            if (j24 != j12) {
                j11 |= zP ? 8589934592L : 4294967296L;
            }
            if (zP) {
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
                i16 = zA ? i14 : 8;
            } else {
                i16 = 0;
            }
            if ((j11 & 1081352) != j12) {
                if (z14) {
                    dimension = this.f71099i0.getResources().getDimension(R.dimen.endMargin);
                }
                f10 = dimension;
            } else {
                str2 = str2;
                f10 = 0.0f;
            }
            j16 = j11 & 32777;
            if (j16 == j12) {
                if (zA) {
                    fC = G0.c(this.f71099i0.getResources().getDimension(R.dimen.favorite_icon_width_20), this.f30564d.getContext());
                } else {
                    fC = f10;
                }
            }
            f11 = fC;
            if (j15 != j12) {
                this.f71006X.setVisibility(i16);
                this.f71100j0.setAspectRatio(imageAspectRatio);
                this.f71014f0.p().y(this.f71102l0, collectionItemView);
                ImageView imageView = this.f71103m0;
                DateFormat dateFormat = G0.f69971a;
                imageView.setImageResource(i13);
                this.f71103m0.setVisibility(i10);
                this.f71014f0.p().H(this.f71104n0, collectionItemView);
                G0.t(this.f71104n0, collectionItemView);
                this.f71105o0.setVisibility(i11);
                G0.t(this.f71105o0, collectionItemView);
                this.f71014f0.p();
                CustomTextView customTextView = this.f71106p0;
                if (collectionItemView == null && (collectionItemView instanceof RadioStation) && (stationProviderName = ((RadioStation) collectionItemView).getStationProviderName()) != null) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    string = AppleMusicApplication.a.a().getResources().getString(R.string.radio_provider_name_format, stationProviderName);
                } else {
                    string = null;
                }
                W2.N(customTextView, string);
                this.f71106p0.setVisibility(i12);
                G0.t(this.f71106p0, collectionItemView);
                G0.w(this.f71008Z, collectionItemView);
                G0.t(this.f71008Z, collectionItemView);
            }
            if ((j11 & 32768) != j12) {
                this.f71099i0.setOnClickListener(this.f71109s0);
                this.f71099i0.setOnLongClickListener(this.f71107q0);
                this.f71102l0.setOnClickListener(this.f71108r0);
            }
            if ((j11 & 32776) != j12) {
                I2.f.d(this.f71099i0, f10);
            }
            if (j16 != j12) {
                I2.f.e(this.f71099i0, f11);
            }
            if ((j11 & 34305) != j12) {
                r10 = r11;
                z16 = z15;
                G0.m(this.f71014f0, this.f71100j0, str2, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
            } else {
                z16 = z15;
                r10 = r11;
            }
            if ((j11 & 34817) != j12) {
                this.f71101k0.setUserName(str);
                e.a(this.f71008Z, str);
            }
            if ((j11 & 33281) != j12) {
                this.f71101k0.setVisibility(i15);
            }
            if ((j11 & 40961) != j12) {
                e.a(this.f71104n0, spannedFromHtml);
            }
            if ((j11 & 49153) != j12) {
                e.a(this.f71105o0, spannedFromHtml2);
            }
            if ((j11 & 33267) != j12) {
                AbstractC3407a.a(this.f71007Y, collectionItemView, interfaceC6171w0, r10, z17, z16, z19, i20, false, true, false);
            }
            if ((j11 & 38913) != j12) {
                T1.b(this.f71008Z, z13, str);
            }
        }
        interfaceC6171w0 = interfaceC6171w0;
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
            i16 = zA ? i14 : 8;
        } else {
            i16 = 0;
        }
        if ((j11 & 1081352) != j12) {
            if (z14) {
                dimension = this.f71099i0.getResources().getDimension(R.dimen.endMargin);
            }
            f10 = dimension;
        } else {
            str2 = str2;
            f10 = 0.0f;
        }
        j16 = j11 & 32777;
        if (j16 == j12) {
            if (zA) {
                fC = G0.c(this.f71099i0.getResources().getDimension(R.dimen.favorite_icon_width_20), this.f30564d.getContext());
            } else {
                fC = f10;
            }
        }
        f11 = fC;
        if (j15 != j12) {
            this.f71006X.setVisibility(i16);
            this.f71100j0.setAspectRatio(imageAspectRatio);
            this.f71014f0.p().y(this.f71102l0, collectionItemView);
            ImageView imageView2 = this.f71103m0;
            DateFormat dateFormat2 = G0.f69971a;
            imageView2.setImageResource(i13);
            this.f71103m0.setVisibility(i10);
            this.f71014f0.p().H(this.f71104n0, collectionItemView);
            G0.t(this.f71104n0, collectionItemView);
            this.f71105o0.setVisibility(i11);
            G0.t(this.f71105o0, collectionItemView);
            this.f71014f0.p();
            CustomTextView customTextView2 = this.f71106p0;
            if (collectionItemView == null) {
                string = null;
            } else {
                string = null;
            }
            W2.N(customTextView2, string);
            this.f71106p0.setVisibility(i12);
            G0.t(this.f71106p0, collectionItemView);
            G0.w(this.f71008Z, collectionItemView);
            G0.t(this.f71008Z, collectionItemView);
        }
        if ((j11 & 32768) != j12) {
            this.f71099i0.setOnClickListener(this.f71109s0);
            this.f71099i0.setOnLongClickListener(this.f71107q0);
            this.f71102l0.setOnClickListener(this.f71108r0);
        }
        if ((j11 & 32776) != j12) {
            I2.f.d(this.f71099i0, f10);
        }
        if (j16 != j12) {
            I2.f.e(this.f71099i0, f11);
        }
        if ((j11 & 34305) != j12) {
            r10 = r11;
            z16 = z15;
            G0.m(this.f71014f0, this.f71100j0, str2, collectionItemView, null, null, imageUrls, null, null, 0.0f, null);
        } else {
            z16 = z15;
            r10 = r11;
        }
        if ((j11 & 34817) != j12) {
            this.f71101k0.setUserName(str);
            e.a(this.f71008Z, str);
        }
        if ((j11 & 33281) != j12) {
            this.f71101k0.setVisibility(i15);
        }
        if ((j11 & 40961) != j12) {
            e.a(this.f71104n0, spannedFromHtml);
        }
        if ((j11 & 49153) != j12) {
            e.a(this.f71105o0, spannedFromHtml2);
        }
        if ((j11 & 33267) != j12) {
            AbstractC3407a.a(this.f71007Y, collectionItemView, interfaceC6171w0, r10, z17, z16, z19, i20, false, true, false);
        }
        if ((j11 & 38913) != j12) {
            T1.b(this.f71008Z, z13, str);
        }
    }

    @Override // p338q8.R9
    public final void o0(boolean z10) {
        this.f71013e0 = z10;
        synchronized (this) {
            this.f71110t0 |= 32;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.R9
    public final void p0(InterfaceC6171w0 interfaceC6171w0) {
        this.f71014f0 = interfaceC6171w0;
        synchronized (this) {
            this.f71110t0 |= 2;
        }
        notifyPropertyChanged(45);
        b0();
    }

    @Override // p338q8.R9
    public final void q0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f71009a0 = collectionItemView;
        synchronized (this) {
            this.f71110t0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.R9
    public final void r0(R0 r10) {
        this.f71010b0 = r10;
        synchronized (this) {
            this.f71110t0 |= 256;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.R9
    public final void s0(boolean z10) {
        this.f71012d0 = z10;
        synchronized (this) {
            this.f71110t0 |= 16;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.R9
    public final void setPosition(int i10) {
        this.f71011c0 = i10;
        synchronized (this) {
            this.f71110t0 |= 64;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.R9
    public final void t0(boolean z10) {
        this.f71015g0 = z10;
        synchronized (this) {
            this.f71110t0 |= 128;
        }
        notifyPropertyChanged(BR.isItemSelected);
        b0();
    }

    @Override // p338q8.R9
    public final void u0(float f10) {
        this.f71016h0 = f10;
        synchronized (this) {
            this.f71110t0 |= 8;
        }
        notifyPropertyChanged(BR.margin);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71110t0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71110t0 = 32768L;
        }
        b0();
    }
}
