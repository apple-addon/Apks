package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.text.format.DateUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.EnumC3607i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Editor;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.L0;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N5 extends M5 implements b.a, c.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final SparseIntArray f70632o0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final FrameLayout f70633g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ImageView f70634h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final LinearLayout f70635i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CustomTextView f70636j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final CustomTextView f70637k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f70638l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final c f70639m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f70640n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70632o0 = sparseIntArray;
        sparseIntArray.put(R.id.list_profile_icon_layout, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public N5(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, null, f70632o0);
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        CustomTextView customTextView2 = (CustomTextView) objArrC[5];
        CustomTextView customTextView3 = (CustomTextView) objArrC[8];
        super(fVar, view, customTextView, customTextView2, customTextView3, (CustomTextView) objArrC[7], (CustomImageView) objArrC[1]);
        this.f70640n0 = -1L;
        k(InterfaceC6171w0.class);
        this.f70515X.setTag(null);
        this.f70516Y.setTag(null);
        this.f70517Z.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f70633g0 = frameLayout;
        frameLayout.setTag(null);
        ImageView imageView = (ImageView) objArrC[2];
        this.f70634h0 = imageView;
        imageView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[3];
        this.f70635i0 = linearLayout;
        linearLayout.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrC[6];
        this.f70636j0 = customTextView4;
        customTextView4.setTag(null);
        CustomTextView customTextView5 = (CustomTextView) objArrC[9];
        this.f70637k0 = customTextView5;
        customTextView5.setTag(null);
        this.f70518a0.setTag(null);
        this.f70519b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70638l0 = new b(this, 1);
        this.f70639m0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70640n0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f70640n0 |= 64;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f70640n0 |= 128;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f70640n0 |= 256;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f70640n0 |= 512;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f70521d0;
        int i11 = this.f70522e0;
        CollectionItemView collectionItemView = this.f70520c0;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70521d0;
        int i10 = this.f70522e0;
        CollectionItemView collectionItemView = this.f70520c0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (294 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (235 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (239 != i10) {
            if (95 != i10) {
                return false;
            }
            p0((R0) obj);
            return true;
        }
        this.f70523f0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f70640n0 |= 16;
        }
        notifyPropertyChanged(BR.isMadeForYou);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:108:0x0202  */
    /* JADX WARN: Code duplicated, block: B:110:0x0205  */
    /* JADX WARN: Code duplicated, block: B:112:0x0208 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x020a  */
    /* JADX WARN: Code duplicated, block: B:115:0x020f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0215  */
    /* JADX WARN: Code duplicated, block: B:118:0x0218  */
    /* JADX WARN: Code duplicated, block: B:120:0x021c  */
    /* JADX WARN: Code duplicated, block: B:121:0x021e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0221  */
    /* JADX WARN: Code duplicated, block: B:124:0x0223  */
    /* JADX WARN: Code duplicated, block: B:127:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x022c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0230  */
    /* JADX WARN: Code duplicated, block: B:133:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x023b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0242  */
    /* JADX WARN: Code duplicated, block: B:138:0x0246  */
    /* JADX WARN: Code duplicated, block: B:141:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x0254  */
    /* JADX WARN: Code duplicated, block: B:144:0x0258  */
    /* JADX WARN: Code duplicated, block: B:146:0x0265  */
    /* JADX WARN: Code duplicated, block: B:148:0x026a  */
    /* JADX WARN: Code duplicated, block: B:149:0x02da  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:155:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:158:0x030f  */
    /* JADX WARN: Code duplicated, block: B:161:0x031a  */
    /* JADX WARN: Code duplicated, block: B:164:0x0327  */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x015a  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d7  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        boolean zIsExplicit;
        boolean z10;
        boolean z11;
        float imageAspectRatio;
        long j12;
        String str;
        String str2;
        String[] imageUrls;
        int i10;
        int i11;
        String title;
        String strD;
        String upperCase;
        boolean z12;
        long j13;
        boolean z13;
        boolean z14;
        int i12;
        long j14;
        Spanned spannedFromHtml;
        Spanned spanned;
        boolean z15;
        String str3;
        int i13;
        long j15;
        long j16;
        long j17;
        boolean zP;
        String title2;
        int positionInPlaylist;
        int i14;
        boolean zIsHiddenOnSocialProfile;
        synchronized (this) {
            j10 = this.f70640n0;
            this.f70640n0 = 0L;
        }
        CollectionItemView collectionItemView = this.f70520c0;
        boolean z16 = this.f70523f0;
        long j18 = 1025;
        if ((2001 & j10) != 0) {
            if ((j10 & 1793) != 0) {
                if (collectionItemView != null) {
                    zIsExplicit = collectionItemView.isExplicit();
                    title2 = collectionItemView.getTitle();
                } else {
                    zIsExplicit = false;
                    title2 = null;
                }
                zP = com.apple.android.music.collection.mediaapi.controller.b.p(collectionItemView);
            } else {
                zIsExplicit = false;
                zP = false;
                title2 = null;
            }
            long j19 = j10 & 1025;
            if (j19 != 0) {
                if (collectionItemView != null) {
                    zIsHiddenOnSocialProfile = collectionItemView.isHiddenOnSocialProfile();
                    positionInPlaylist = collectionItemView.getPositionInPlaylist();
                    int contentType = collectionItemView.getContentType();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                    i14 = contentType;
                } else {
                    i14 = 0;
                    positionInPlaylist = 0;
                    imageAspectRatio = 0.0f;
                    zIsHiddenOnSocialProfile = false;
                }
                j11 = 262144;
                if (j19 != 0) {
                    j10 |= zIsHiddenOnSocialProfile ? 4096L : 2048L;
                }
                i10 = zIsHiddenOnSocialProfile ? 0 : 8;
                z10 = i14 == 12;
                if ((j10 & 1025) != 0) {
                    j10 = z10 ? j10 | 65536 : j10 | 32768;
                }
                if ((j10 & 9217) != 0) {
                    j10 = z10 ? j10 | 262144 : j10 | 131072;
                }
                if ((j10 & 2098177) != 0) {
                    j10 |= z10 ? 1048576L : 524288L;
                }
            } else {
                j11 = 262144;
                z10 = false;
                positionInPlaylist = 0;
                imageAspectRatio = 0.0f;
                i10 = 0;
            }
            if ((j10 & 1217) == 0 || collectionItemView == null) {
                i11 = positionInPlaylist;
                j12 = 65536;
                imageUrls = null;
                str = title2;
                z11 = zP;
                str2 = null;
            } else {
                String imageUrl = collectionItemView.getImageUrl();
                imageUrls = collectionItemView.getImageUrls();
                String str4 = title2;
                str2 = imageUrl;
                str = str4;
                i11 = positionInPlaylist;
                j12 = 65536;
                z11 = zP;
            }
        } else {
            j11 = 262144;
            zIsExplicit = false;
            z10 = false;
            z11 = false;
            imageAspectRatio = 0.0f;
            j12 = 65536;
            str = null;
            str2 = null;
            imageUrls = null;
            i10 = 0;
            i11 = 0;
        }
        if ((j10 & 2031616) != 0) {
            title = ((j10 & 655360) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            if ((j10 & j11) != 0) {
                DateFormat dateFormat = G0.f69971a;
                if (collectionItemView instanceof Editor) {
                    Editor editor = (Editor) collectionItemView;
                    if (editor.getStartTime() == null || editor.getEndTime() == null || editor.getEndTime().getTime() <= System.currentTimeMillis()) {
                        strD = "";
                    } else {
                        strD = L0.d(editor.getStartTime(), editor.getEndTime(), false, new int[0]);
                    }
                } else {
                    strD = "";
                }
            } else {
                strD = null;
            }
            if ((1114112 & j10) != 0) {
                DateFormat dateFormat2 = G0.f69971a;
                if (collectionItemView instanceof Editor) {
                    Editor editor2 = (Editor) collectionItemView;
                    if (editor2.getStartTime() == null || editor2.getEndTime() == null || editor2.getEndTime().getTime() <= System.currentTimeMillis()) {
                        i10 = i10;
                        upperCase = "";
                    } else {
                        if (DateUtils.isToday(editor2.getStartTime().getTime())) {
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                            upperCase = AppleMusicApplication.a.a().getString(R.string.today);
                        } else {
                            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                            upperCase = DateUtils.formatDateTime(AppleMusicApplication.a.a(), editor2.getStartTime().getTime(), 65560).toUpperCase();
                        }
                        AppleMusicApplication.a.a();
                        if (C4153i.e()) {
                            upperCase = upperCase.toUpperCase();
                        }
                    }
                } else {
                    i10 = i10;
                    upperCase = "";
                }
                if ((j10 & j12) != 0 && upperCase != null) {
                    z12 = true;
                }
                j13 = j10 & j18;
                if (j13 != 0) {
                    if (!z10) {
                        z12 = false;
                    }
                    if (!z10) {
                        strD = title;
                    }
                    if (z10) {
                        title = upperCase;
                    }
                    if (j13 != 0) {
                        if (z12) {
                            j17 = 16777216;
                        } else {
                            j17 = 8388608;
                        }
                        j10 |= j17;
                    }
                    if (z12) {
                        i13 = 0;
                    } else {
                        i13 = 8;
                    }
                    if (strD == null) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (title == null) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if ((j10 & j18) != 0) {
                        if (z13) {
                            j16 = 16384;
                        } else {
                            j16 = 8192;
                        }
                        j10 |= j16;
                    }
                    if ((j10 & j18) != 0) {
                        if (z14) {
                            j15 = 4194304;
                        } else {
                            j15 = 2097152;
                        }
                        j10 |= j15;
                    }
                    i12 = i13;
                } else {
                    title = null;
                    strD = null;
                    z13 = false;
                    z14 = false;
                    i12 = 0;
                }
                j14 = j10 & j18;
                if (j14 != 0) {
                    if (z13) {
                        strD = "";
                    }
                    if (z14) {
                        title = "";
                    }
                    Spanned spannedFromHtml2 = Html.fromHtml(strD);
                    spannedFromHtml = Html.fromHtml(title);
                    spanned = spannedFromHtml2;
                } else {
                    spannedFromHtml = null;
                    spanned = null;
                }
                if (j14 != 0) {
                    e.a(this.f70515X, spannedFromHtml);
                    e.a(this.f70516Y, spanned);
                    this.f70634h0.setVisibility(i10);
                    this.f70635i0.setVisibility(i12);
                    this.f30570k.p().j(this.f70636j0, i11);
                    this.f30570k.p().E(this.f70637k0, collectionItemView);
                    G0.t(this.f70518a0, collectionItemView);
                    this.f30570k.p().e((InterfaceC6171w0) this.f30570k, this.f70518a0, collectionItemView);
                    str3 = str;
                    z15 = zIsExplicit;
                    G0.m((InterfaceC6171w0) this.f30570k, this.f70518a0, null, collectionItemView, null, null, null, null, null, 0.0f, null);
                    this.f70519b0.setBadgeContentItem(collectionItemView);
                    this.f30570k.p().v(this.f70519b0, imageAspectRatio, collectionItemView);
                } else {
                    z15 = zIsExplicit;
                    str3 = str;
                }
                if ((j10 & 1041) != 0) {
                    this.f30570k.p().d(this.f70517Z, collectionItemView, z16);
                }
                if ((j10 & 1024) != 0) {
                    this.f70633g0.setOnClickListener(this.f70638l0);
                    this.f70633g0.setOnLongClickListener(this.f70639m0);
                }
                if ((j10 & 1281) != 0) {
                    e.a(this.f70518a0, str3);
                }
                if ((j10 & 1793) != 0) {
                    T1.a(this.f70518a0, z15, z11, str3);
                }
                if ((j10 & 1217) != 0) {
                    G0.m((InterfaceC6171w0) this.f30570k, this.f70519b0, str2, collectionItemView, null, EnumC3607i0.SQUARE, imageUrls, null, null, 0.0f, null);
                }
            }
            i10 = i10;
            upperCase = null;
        } else {
            i10 = i10;
            j18 = 1025;
            title = null;
            strD = null;
            upperCase = null;
        }
        z12 = false;
        j13 = j10 & j18;
        if (j13 != 0) {
            if (!z10) {
                z12 = false;
            }
            if (!z10) {
                strD = title;
            }
            if (z10) {
                title = upperCase;
            }
            if (j13 != 0) {
                if (z12) {
                    j17 = 16777216;
                } else {
                    j17 = 8388608;
                }
                j10 |= j17;
            }
            if (z12) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            if (strD == null) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (title == null) {
                z14 = true;
            } else {
                z14 = false;
            }
            if ((j10 & j18) != 0) {
                if (z13) {
                    j16 = 16384;
                } else {
                    j16 = 8192;
                }
                j10 |= j16;
            }
            if ((j10 & j18) != 0) {
                if (z14) {
                    j15 = 4194304;
                } else {
                    j15 = 2097152;
                }
                j10 |= j15;
            }
            i12 = i13;
        } else {
            title = null;
            strD = null;
            z13 = false;
            z14 = false;
            i12 = 0;
        }
        j14 = j10 & j18;
        if (j14 != 0) {
            if (z13) {
                strD = "";
            }
            if (z14) {
                title = "";
            }
            Spanned spannedFromHtml3 = Html.fromHtml(strD);
            spannedFromHtml = Html.fromHtml(title);
            spanned = spannedFromHtml3;
        } else {
            spannedFromHtml = null;
            spanned = null;
        }
        if (j14 != 0) {
            e.a(this.f70515X, spannedFromHtml);
            e.a(this.f70516Y, spanned);
            this.f70634h0.setVisibility(i10);
            this.f70635i0.setVisibility(i12);
            this.f30570k.p().j(this.f70636j0, i11);
            this.f30570k.p().E(this.f70637k0, collectionItemView);
            G0.t(this.f70518a0, collectionItemView);
            this.f30570k.p().e((InterfaceC6171w0) this.f30570k, this.f70518a0, collectionItemView);
            str3 = str;
            z15 = zIsExplicit;
            G0.m((InterfaceC6171w0) this.f30570k, this.f70518a0, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            this.f70519b0.setBadgeContentItem(collectionItemView);
            this.f30570k.p().v(this.f70519b0, imageAspectRatio, collectionItemView);
        } else {
            z15 = zIsExplicit;
            str3 = str;
        }
        if ((j10 & 1041) != 0) {
            this.f30570k.p().d(this.f70517Z, collectionItemView, z16);
        }
        if ((j10 & 1024) != 0) {
            this.f70633g0.setOnClickListener(this.f70638l0);
            this.f70633g0.setOnLongClickListener(this.f70639m0);
        }
        if ((j10 & 1281) != 0) {
            e.a(this.f70518a0, str3);
        }
        if ((j10 & 1793) != 0) {
            T1.a(this.f70518a0, z15, z11, str3);
        }
        if ((j10 & 1217) != 0) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f70519b0, str2, collectionItemView, null, EnumC3607i0.SQUARE, imageUrls, null, null, 0.0f, null);
        }
    }

    @Override // p338q8.M5
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f70520c0 = collectionItemView;
        synchronized (this) {
            this.f70640n0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.M5
    public final void p0(R0 r10) {
        this.f70521d0 = r10;
        synchronized (this) {
            this.f70640n0 |= 32;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.M5
    public final void setPosition(int i10) {
        this.f70522e0 = i10;
        synchronized (this) {
            this.f70640n0 |= 8;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70640n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70640n0 = 1024L;
        }
        b0();
    }
}
