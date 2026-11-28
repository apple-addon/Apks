package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.text.format.DateUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Editor;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15506L0;
import com.apple.android.music.utils.C15564i;
import java.text.DateFormat;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.N5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22096N5 extends AbstractC22079M5 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: o0 */
    public static final SparseIntArray f72340o0;

    /* JADX INFO: renamed from: g0 */
    public final FrameLayout f72341g0;

    /* JADX INFO: renamed from: h0 */
    public final ImageView f72342h0;

    /* JADX INFO: renamed from: i0 */
    public final LinearLayout f72343i0;

    /* JADX INFO: renamed from: j0 */
    public final CustomTextView f72344j0;

    /* JADX INFO: renamed from: k0 */
    public final CustomTextView f72345k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f72346l0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnLongClickListenerC6670c f72347m0;

    /* JADX INFO: renamed from: n0 */
    public long f72348n0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72340o0 = sparseIntArray;
        sparseIntArray.put(R.id.list_profile_icon_layout, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22096N5(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, f72340o0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[5];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[8];
        super(interfaceC8877f, view, customTextView, customTextView2, customTextView3, (CustomTextView) objArrM11671C[7], (CustomImageView) objArrM11671C[1]);
        this.f72348n0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72223X.setTag(null);
        this.f72224Y.setTag(null);
        this.f72225Z.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f72341g0 = frameLayout;
        frameLayout.setTag(null);
        ImageView imageView = (ImageView) objArrM11671C[2];
        this.f72342h0 = imageView;
        imageView.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[3];
        this.f72343i0 = linearLayout;
        linearLayout.setTag(null);
        CustomTextView customTextView4 = (CustomTextView) objArrM11671C[6];
        this.f72344j0 = customTextView4;
        customTextView4.setTag(null);
        CustomTextView customTextView5 = (CustomTextView) objArrM11671C[9];
        this.f72345k0 = customTextView5;
        customTextView5.setTag(null);
        this.f72226a0.setTag(null);
        this.f72227b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72346l0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72347m0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f72348n0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72348n0 |= 64;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f72348n0 |= 128;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72348n0 |= 256;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f72348n0 |= 512;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72229d0;
        int i11 = this.f72230e0;
        CollectionItemView collectionItemView = this.f72228c0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72229d0;
        int i10 = this.f72230e0;
        CollectionItemView collectionItemView = this.f72228c0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (294 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 == i10) {
            mo28673o0((CollectionItemView) obj);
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
            mo28674p0((InterfaceC11571R0) obj);
            return true;
        }
        this.f72231f0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f72348n0 |= 16;
        }
        notifyPropertyChanged(C13449BR.isMadeForYou);
        m11684b0();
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
        String strM19369d;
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
        boolean zM15414p;
        String title2;
        int positionInPlaylist;
        int i14;
        boolean zIsHiddenOnSocialProfile;
        synchronized (this) {
            j10 = this.f72348n0;
            this.f72348n0 = 0L;
        }
        CollectionItemView collectionItemView = this.f72228c0;
        boolean z16 = this.f72231f0;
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
                zM15414p = C10746b.m15414p(collectionItemView);
            } else {
                zIsExplicit = false;
                zM15414p = false;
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
                z11 = zM15414p;
                str2 = null;
            } else {
                String imageUrl = collectionItemView.getImageUrl();
                imageUrls = collectionItemView.getImageUrls();
                String str4 = title2;
                str2 = imageUrl;
                str = str4;
                i11 = positionInPlaylist;
                j12 = 65536;
                z11 = zM15414p;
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
                DateFormat dateFormat = C21972G0.f71679a;
                if (collectionItemView instanceof Editor) {
                    Editor editor = (Editor) collectionItemView;
                    if (editor.getStartTime() == null || editor.getEndTime() == null || editor.getEndTime().getTime() <= System.currentTimeMillis()) {
                        strM19369d = "";
                    } else {
                        strM19369d = C15506L0.m19369d(editor.getStartTime(), editor.getEndTime(), false, new int[0]);
                    }
                } else {
                    strM19369d = "";
                }
            } else {
                strM19369d = null;
            }
            if ((1114112 & j10) != 0) {
                DateFormat dateFormat2 = C21972G0.f71679a;
                if (collectionItemView instanceof Editor) {
                    Editor editor2 = (Editor) collectionItemView;
                    if (editor2.getStartTime() == null || editor2.getEndTime() == null || editor2.getEndTime().getTime() <= System.currentTimeMillis()) {
                        i10 = i10;
                        upperCase = "";
                    } else {
                        if (DateUtils.isToday(editor2.getStartTime().getTime())) {
                            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                            upperCase = AppleMusicApplication.C10541a.m15193a().getString(R.string.today);
                        } else {
                            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                            upperCase = DateUtils.formatDateTime(AppleMusicApplication.C10541a.m15193a(), editor2.getStartTime().getTime(), 65560).toUpperCase();
                        }
                        AppleMusicApplication.C10541a.m15193a();
                        if (C15564i.m19422e()) {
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
                        strM19369d = title;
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
                    if (strM19369d == null) {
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
                    strM19369d = null;
                    z13 = false;
                    z14 = false;
                    i12 = 0;
                }
                j14 = j10 & j18;
                if (j14 != 0) {
                    if (z13) {
                        strM19369d = "";
                    }
                    if (z14) {
                        title = "";
                    }
                    Spanned spannedFromHtml2 = Html.fromHtml(strM19369d);
                    spannedFromHtml = Html.fromHtml(title);
                    spanned = spannedFromHtml2;
                } else {
                    spannedFromHtml = null;
                    spanned = null;
                }
                if (j14 != 0) {
                    C2177e.m3548a(this.f72223X, spannedFromHtml);
                    C2177e.m3548a(this.f72224Y, spanned);
                    this.f72342h0.setVisibility(i10);
                    this.f72343i0.setVisibility(i12);
                    this.f31023k.mo11711p().mo15250j(this.f72344j0, i11);
                    this.f31023k.mo11711p().m28826E(this.f72345k0, collectionItemView);
                    C21972G0.m28629t(this.f72226a0, collectionItemView);
                    this.f31023k.mo11711p().mo16495e((InterfaceC22696w0) this.f31023k, this.f72226a0, collectionItemView);
                    str3 = str;
                    z15 = zIsExplicit;
                    C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72226a0, null, collectionItemView, null, null, null, null, null, 0.0f, null);
                    this.f72227b0.setBadgeContentItem(collectionItemView);
                    this.f31023k.mo11711p().mo16512v(this.f72227b0, imageAspectRatio, collectionItemView);
                } else {
                    z15 = zIsExplicit;
                    str3 = str;
                }
                if ((j10 & 1041) != 0) {
                    this.f31023k.mo11711p().mo18848d(this.f72225Z, collectionItemView, z16);
                }
                if ((j10 & 1024) != 0) {
                    this.f72341g0.setOnClickListener(this.f72346l0);
                    this.f72341g0.setOnLongClickListener(this.f72347m0);
                }
                if ((j10 & 1281) != 0) {
                    C2177e.m3548a(this.f72226a0, str3);
                }
                if ((j10 & 1793) != 0) {
                    C22193T1.m28763a(this.f72226a0, z15, z11, str3);
                }
                if ((j10 & 1217) != 0) {
                    C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72227b0, str2, collectionItemView, null, EnumC12444i0.SQUARE, imageUrls, null, null, 0.0f, null);
                }
            }
            i10 = i10;
            upperCase = null;
        } else {
            i10 = i10;
            j18 = 1025;
            title = null;
            strM19369d = null;
            upperCase = null;
        }
        z12 = false;
        j13 = j10 & j18;
        if (j13 != 0) {
            if (!z10) {
                z12 = false;
            }
            if (!z10) {
                strM19369d = title;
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
            if (strM19369d == null) {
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
            strM19369d = null;
            z13 = false;
            z14 = false;
            i12 = 0;
        }
        j14 = j10 & j18;
        if (j14 != 0) {
            if (z13) {
                strM19369d = "";
            }
            if (z14) {
                title = "";
            }
            Spanned spannedFromHtml3 = Html.fromHtml(strM19369d);
            spannedFromHtml = Html.fromHtml(title);
            spanned = spannedFromHtml3;
        } else {
            spannedFromHtml = null;
            spanned = null;
        }
        if (j14 != 0) {
            C2177e.m3548a(this.f72223X, spannedFromHtml);
            C2177e.m3548a(this.f72224Y, spanned);
            this.f72342h0.setVisibility(i10);
            this.f72343i0.setVisibility(i12);
            this.f31023k.mo11711p().mo15250j(this.f72344j0, i11);
            this.f31023k.mo11711p().m28826E(this.f72345k0, collectionItemView);
            C21972G0.m28629t(this.f72226a0, collectionItemView);
            this.f31023k.mo11711p().mo16495e((InterfaceC22696w0) this.f31023k, this.f72226a0, collectionItemView);
            str3 = str;
            z15 = zIsExplicit;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72226a0, null, collectionItemView, null, null, null, null, null, 0.0f, null);
            this.f72227b0.setBadgeContentItem(collectionItemView);
            this.f31023k.mo11711p().mo16512v(this.f72227b0, imageAspectRatio, collectionItemView);
        } else {
            z15 = zIsExplicit;
            str3 = str;
        }
        if ((j10 & 1041) != 0) {
            this.f31023k.mo11711p().mo18848d(this.f72225Z, collectionItemView, z16);
        }
        if ((j10 & 1024) != 0) {
            this.f72341g0.setOnClickListener(this.f72346l0);
            this.f72341g0.setOnLongClickListener(this.f72347m0);
        }
        if ((j10 & 1281) != 0) {
            C2177e.m3548a(this.f72226a0, str3);
        }
        if ((j10 & 1793) != 0) {
            C22193T1.m28763a(this.f72226a0, z15, z11, str3);
        }
        if ((j10 & 1217) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72227b0, str2, collectionItemView, null, EnumC12444i0.SQUARE, imageUrls, null, null, 0.0f, null);
        }
    }

    @Override // p829q8.AbstractC22079M5
    /* JADX INFO: renamed from: o0 */
    public final void mo28673o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f72228c0 = collectionItemView;
        synchronized (this) {
            this.f72348n0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22079M5
    /* JADX INFO: renamed from: p0 */
    public final void mo28674p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f72229d0 = interfaceC11571R0;
        synchronized (this) {
            this.f72348n0 |= 32;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22079M5
    public final void setPosition(int i10) {
        this.f72230e0 = i10;
        synchronized (this) {
            this.f72348n0 |= 8;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72348n0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72348n0 = 1024L;
        }
        m11684b0();
    }
}
