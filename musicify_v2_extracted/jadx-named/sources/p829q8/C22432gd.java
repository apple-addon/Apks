package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.views.SocialBadgeView;
import com.apple.android.music.utils.C15506L0;
import java.util.Collection;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.C6668a;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.gd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22432gd extends AbstractC22414fd implements C6668a.a, ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: G0 */
    public static final SparseIntArray f74164G0;

    /* JADX INFO: renamed from: A0 */
    public final ContentArtDancingBarView f74165A0;

    /* JADX INFO: renamed from: B0 */
    public final C6668a f74166B0;

    /* JADX INFO: renamed from: C0 */
    public final ViewOnClickListenerC6669b f74167C0;

    /* JADX INFO: renamed from: D0 */
    public final ViewOnClickListenerC6669b f74168D0;

    /* JADX INFO: renamed from: E0 */
    public final ViewOnLongClickListenerC6670c f74169E0;

    /* JADX INFO: renamed from: F0 */
    public long f74170F0;

    /* JADX INFO: renamed from: v0 */
    public final SocialBadgeView f74171v0;

    /* JADX INFO: renamed from: w0 */
    public final CustomTextView f74172w0;

    /* JADX INFO: renamed from: x0 */
    public final FrameLayout f74173x0;

    /* JADX INFO: renamed from: y0 */
    public final ContentArtDancingBarView f74174y0;

    /* JADX INFO: renamed from: z0 */
    public final CustomImageView f74175z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f74164G0 = sparseIntArray;
        sparseIntArray.put(R.id.image_view_container, 16);
        sparseIntArray.put(R.id.text_layout, 17);
        sparseIntArray.put(R.id.list_right_icons, 18);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22432gd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 19, null, f74164G0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[11];
        View view2 = (View) objArrM11671C[1];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[7];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[5];
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrM11671C[2];
        ImageView imageView = (ImageView) objArrM11671C[3];
        TintableImageView tintableImageView = (TintableImageView) objArrM11671C[15];
        TrackActionButton trackActionButton = (TrackActionButton) objArrM11671C[14];
        FrameLayout frameLayout2 = (FrameLayout) objArrM11671C[0];
        super(interfaceC8877f, view, null, customTextView, view2, null, frameLayout, customImageView, customCheckBox, imageView, tintableImageView, trackActionButton, frameLayout2, (CustomTextView) objArrM11671C[12]);
        this.f74170F0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74059Y.setTag(null);
        this.f74060Z.setTag(null);
        this.f74062b0.setTag(null);
        this.f74063c0.setTag(null);
        this.f74064d0.setTag(null);
        this.f74065e0.setTag(null);
        this.f74066f0.setTag(null);
        this.f74067g0.setTag(null);
        SocialBadgeView socialBadgeView = (SocialBadgeView) objArrM11671C[10];
        this.f74171v0 = socialBadgeView;
        socialBadgeView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[13];
        this.f74172w0 = customTextView2;
        customTextView2.setTag(null);
        FrameLayout frameLayout3 = (FrameLayout) objArrM11671C[4];
        this.f74173x0 = frameLayout3;
        frameLayout3.setTag(null);
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrM11671C[6];
        this.f74174y0 = contentArtDancingBarView;
        contentArtDancingBarView.setTag(null);
        CustomImageView customImageView2 = (CustomImageView) objArrM11671C[8];
        this.f74175z0 = customImageView2;
        customImageView2.setTag(null);
        ContentArtDancingBarView contentArtDancingBarView2 = (ContentArtDancingBarView) objArrM11671C[9];
        this.f74165A0 = contentArtDancingBarView2;
        contentArtDancingBarView2.setTag(null);
        this.f74068h0.setTag(null);
        this.f74069i0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74166B0 = new C6668a(this, 3);
        this.f74167C0 = new ViewOnClickListenerC6669b(this, 4);
        this.f74168D0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74169E0 = new ViewOnLongClickListenerC6670c(this, 2);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f74170F0 |= 2;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f74170F0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f74170F0 |= 8192;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f74170F0 |= 16384;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74170F0 |= 32768;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f74170F0 |= 65536;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f74170F0 |= 131072;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f74071k0;
            int i11 = this.f74072l0;
            CollectionItemView collectionItemView = this.f74070j0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f74071k0;
        int i12 = this.f74072l0;
        CollectionItemView collectionItemView2 = this.f74070j0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15846s(i12, view, collectionItemView2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74071k0;
        int i10 = this.f74072l0;
        CollectionItemView collectionItemView = this.f74070j0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // p427U8.C6668a.a
    /* JADX INFO: renamed from: i */
    public final void mo9029i(int i10, CompoundButton compoundButton, boolean z10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74071k0;
        int i11 = this.f74072l0;
        CollectionItemView collectionItemView = this.f74070j0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2727e(compoundButton, z10, collectionItemView, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (45 == i10) {
            mo28903q0((InterfaceC22696w0) obj);
            return true;
        }
        if (92 == i10) {
            mo28904r0((CollectionItemView) obj);
            return true;
        }
        if (206 == i10) {
            mo28907u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (37 == i10) {
            this.f74078r0 = ((Integer) obj).intValue();
            return true;
        }
        if (219 == i10) {
            mo28908v0(((Boolean) obj).booleanValue());
            return true;
        }
        if (254 == i10) {
            mo28910x0(((Boolean) obj).booleanValue());
            return true;
        }
        if (13 == i10) {
            mo28901o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (233 == i10) {
            mo28909w0(((Boolean) obj).booleanValue());
            return true;
        }
        if (196 == i10) {
            mo28906t0(((Float) obj).floatValue());
            return true;
        }
        if (95 == i10) {
            mo28905s0((InterfaceC11571R0) obj);
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f74080t0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f74170F0 |= 4096;
        }
        notifyPropertyChanged(C13449BR.hideSeparatorItemAtPosition);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:112:0x0202 A[PHI: r47
      0x0202: PHI (r47v2 long) = (r47v1 long), (r47v19 long) binds: [B:101:0x01e3, B:110:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:115:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0210  */
    /* JADX WARN: Code duplicated, block: B:117:0x0213  */
    /* JADX WARN: Code duplicated, block: B:119:0x0217 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x0219  */
    /* JADX WARN: Code duplicated, block: B:121:0x021c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0224  */
    /* JADX WARN: Code duplicated, block: B:125:0x022e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0234 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0236  */
    /* JADX WARN: Code duplicated, block: B:130:0x023b  */
    /* JADX WARN: Code duplicated, block: B:133:0x0241  */
    /* JADX WARN: Code duplicated, block: B:134:0x0244 A[PHI: r47
      0x0244: PHI (r47v5 long) = (r47v4 long), (r47v15 long) binds: [B:124:0x022c, B:131:0x023e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:137:0x024c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x024e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0253  */
    /* JADX WARN: Code duplicated, block: B:141:0x0257  */
    /* JADX WARN: Code duplicated, block: B:142:0x025a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0262 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x0265  */
    /* JADX WARN: Code duplicated, block: B:150:0x026a  */
    /* JADX WARN: Code duplicated, block: B:152:0x026e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0270  */
    /* JADX WARN: Code duplicated, block: B:155:0x0278  */
    /* JADX WARN: Code duplicated, block: B:157:0x0280  */
    /* JADX WARN: Code duplicated, block: B:158:0x0283  */
    /* JADX WARN: Code duplicated, block: B:160:0x0287  */
    /* JADX WARN: Code duplicated, block: B:161:0x028a  */
    /* JADX WARN: Code duplicated, block: B:164:0x028f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0297 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:168:0x0299  */
    /* JADX WARN: Code duplicated, block: B:170:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:175:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:178:0x02d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:180:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:182:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x02df  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:189:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:192:0x0301 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x0303  */
    /* JADX WARN: Code duplicated, block: B:195:0x0310  */
    /* JADX WARN: Code duplicated, block: B:197:0x031f  */
    /* JADX WARN: Code duplicated, block: B:200:0x032b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x0330  */
    /* JADX WARN: Code duplicated, block: B:205:0x0344  */
    /* JADX WARN: Code duplicated, block: B:208:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:211:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:212:0x0407  */
    /* JADX WARN: Code duplicated, block: B:215:0x0419  */
    /* JADX WARN: Code duplicated, block: B:222:0x0435  */
    /* JADX WARN: Code duplicated, block: B:225:0x044a  */
    /* JADX WARN: Code duplicated, block: B:228:0x0497  */
    /* JADX WARN: Code duplicated, block: B:231:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:234:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:237:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:240:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:241:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:244:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:53:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ef A[PHI: r2
      0x00ef: PHI (r2v17 long) = (r2v2 long), (r2v28 long) binds: [B:45:0x00ca, B:57:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:65:0x0112  */
    /* JADX WARN: Code duplicated, block: B:67:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0120  */
    /* JADX WARN: Code duplicated, block: B:70:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x012c  */
    /* JADX WARN: Code duplicated, block: B:73:0x012f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0133  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0148  */
    /* JADX WARN: Code duplicated, block: B:81:0x014b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x015a  */
    /* JADX WARN: Code duplicated, block: B:86:0x015d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0165  */
    /* JADX WARN: Code duplicated, block: B:92:0x0186  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c0  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        boolean z10;
        int i11;
        String str;
        long j11;
        String imageUrl;
        String[] imageUrls;
        String str2;
        float f10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        boolean z12;
        boolean zM15430a;
        int i15;
        boolean z13;
        Collection<CollectionItemView> socialProfiles;
        long j12;
        int i16;
        long j13;
        boolean z14;
        long j14;
        int i17;
        boolean z15;
        long j15;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z16;
        long j16;
        int i22;
        String string;
        long j17;
        int i23;
        String str3;
        int contentType;
        boolean z17;
        long j18;
        int i24;
        int i25;
        int i26;
        long j19;
        long j20;
        int size;
        boolean zM15414p;
        long j21;
        boolean z18;
        long j22;
        long j23;
        long j24;
        float imageAspectRatio;
        int iM28653I;
        boolean zIsPlaying;
        int positionInPlaylist;
        int i27;
        String title;
        boolean zIsExplicit;
        int contentType2;
        long j25;
        String subTitle;
        boolean z19;
        long j26;
        boolean z20;
        synchronized (this) {
            j10 = this.f74170F0;
            this.f74170F0 = 0L;
        }
        InterfaceC22696w0 interfaceC22696w0 = this.f74076p0;
        CollectionItemView collectionItemView = this.f74070j0;
        boolean z21 = this.f74081u0;
        boolean z22 = this.f74074n0;
        boolean z23 = this.f74079s0;
        boolean z24 = this.f74075o0;
        int i28 = this.f74072l0;
        boolean z25 = this.f74073m0;
        float f11 = this.f74077q0;
        InterfaceC11571R0 interfaceC11571R0 = this.f74071k0;
        int i29 = this.f74080t0;
        if ((j10 & 527341) != 0) {
            if ((j10 & 524320) != 0) {
                j10 |= z22 ? 562952100904960L : 281476050452480L;
            }
            if ((j10 & 524449) != 0) {
                j10 |= z22 ? 34359738368L : 17179869184L;
            }
            if ((j10 & 524416) != 0) {
                j10 |= z24 ? 536870912L : 268435456L;
            }
            if ((j10 & 524320) != 0) {
                i10 = z22 ? 0 : 8;
                z20 = z22;
            } else {
                i10 = 0;
                z20 = false;
            }
            if ((j10 & 524416) != 0) {
                z10 = z20;
                i11 = z24 ? 8 : 0;
            } else {
                z10 = z20;
            }
            str = null;
            if ((j10 & 781293) != 0) {
                j23 = j10 & 655361;
                if (j23 == 0) {
                    i15 = 0;
                } else {
                    if (collectionItemView != null) {
                        subTitle = collectionItemView.getSubTitle();
                    } else {
                        subTitle = null;
                    }
                    if (subTitle == null) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    if (j23 != 0) {
                        if (z19) {
                            j26 = 134217728;
                        } else {
                            j26 = 67108864;
                        }
                        j10 |= j26;
                    }
                    if (z19) {
                        i15 = 8;
                    } else {
                        i15 = 0;
                    }
                }
                j24 = j10 & 524289;
                if (j24 != 0) {
                    iM28653I = C22014I8.m28653I(collectionItemView);
                    if (collectionItemView != null) {
                        socialProfiles = collectionItemView.getSocialProfiles();
                        zIsPlaying = collectionItemView.isPlaying();
                        positionInPlaylist = collectionItemView.getPositionInPlaylist();
                        contentType2 = collectionItemView.getContentType();
                        imageAspectRatio = collectionItemView.getImageAspectRatio();
                    } else {
                        imageAspectRatio = 0.0f;
                        zIsPlaying = false;
                        positionInPlaylist = 0;
                        contentType2 = 0;
                        socialProfiles = null;
                    }
                    if (j24 != 0) {
                        if (zIsPlaying) {
                            j25 = 33554432;
                        } else {
                            j25 = 16777216;
                        }
                        j10 |= j25;
                    }
                    if (socialProfiles != null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (zIsPlaying) {
                        i27 = 0;
                    } else {
                        i27 = 8;
                    }
                    zM15430a = C10746b.c.m15430a(Integer.valueOf(contentType2));
                    if ((j10 & 524289) != 0) {
                        if (z12) {
                            j10 |= 8589934592L;
                        } else {
                            j10 |= 4294967296L;
                        }
                    }
                    if ((j10 & 524289) != 0) {
                        if (zM15430a) {
                            j10 |= 8796093022208L;
                        } else {
                            j10 |= 4398046511104L;
                        }
                    }
                } else {
                    imageAspectRatio = 0.0f;
                    z12 = false;
                    iM28653I = 0;
                    zIsPlaying = false;
                    positionInPlaylist = 0;
                    zM15430a = false;
                    i27 = 0;
                    socialProfiles = null;
                }
                if ((j10 & 622593) != 0 || collectionItemView == null) {
                    title = null;
                    zIsExplicit = false;
                } else {
                    zIsExplicit = collectionItemView.isExplicit();
                    title = collectionItemView.getTitle();
                }
                if ((j10 & 548865) != 0 || collectionItemView == null) {
                    i12 = iM28653I;
                    imageUrl = null;
                    imageUrls = null;
                } else {
                    imageUrl = collectionItemView.getImageUrl();
                    imageUrls = collectionItemView.getImageUrls();
                    i12 = iM28653I;
                }
                f10 = imageAspectRatio;
                z13 = zIsExplicit;
                str2 = title;
                i14 = i27;
                long j27 = j10;
                z11 = zIsPlaying;
                i13 = positionInPlaylist;
                j11 = j27;
            } else {
                z21 = z21;
                j11 = j10;
                imageUrl = null;
                imageUrls = null;
                str2 = null;
                f10 = 0.0f;
                i12 = 0;
                z11 = false;
                i13 = 0;
                i14 = 0;
                z12 = false;
                zM15430a = false;
                i15 = 0;
                z13 = false;
                socialProfiles = null;
            }
            j12 = j11 & 528640;
            if (j12 == 0) {
                i16 = 0;
            } else {
                if (i28 == i29) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                if (j12 != 0) {
                    if (z18) {
                        j22 = 549755813888L;
                    } else {
                        j22 = 274877906944L;
                    }
                    j11 |= j22;
                }
                if (z18) {
                    i16 = 8;
                } else {
                    i16 = 0;
                }
            }
            j13 = j11 & 524449;
            if (j13 != 0) {
                if (z22 != 0) {
                    z14 = true;
                } else {
                    z14 = z24;
                }
                if (j13 != 0) {
                    if (z14) {
                        j11 |= 137438953472L;
                    } else {
                        j11 |= 68719476736L;
                    }
                }
            } else {
                z14 = false;
            }
            j14 = j11 & 8796093022208L;
            if (j14 != 0) {
                zM15414p = C10746b.m15414p(collectionItemView);
                if (j14 != 0) {
                    if (zM15414p) {
                        j21 = 2251799813685248L;
                    } else {
                        j21 = 1125899906842624L;
                    }
                    j11 |= j21;
                }
                if (zM15414p) {
                    i17 = 0;
                } else {
                    i17 = 4;
                }
            } else {
                i17 = 0;
            }
            if ((j11 & 8589934592L) == 0) {
                z15 = false;
            } else {
                if (socialProfiles != null) {
                    size = socialProfiles.size();
                } else {
                    size = 0;
                }
                if (size > 0) {
                    z15 = true;
                } else {
                    z15 = false;
                }
            }
            j15 = j11 & 524289;
            if (j15 != 0) {
                if (!z12) {
                    z15 = false;
                }
                if (!zM15430a) {
                    i17 = 8;
                }
                if (j15 != 0) {
                    if (z15) {
                        j20 = 2199025352704L;
                    } else {
                        j20 = 1099512676352L;
                    }
                    j11 |= j20;
                }
                if (z15) {
                    i24 = 8;
                } else {
                    i24 = 0;
                }
                if (z15) {
                    i25 = 0;
                } else {
                    i25 = 8;
                }
                z16 = i25 == 0;
                if ((j11 & 524289) != 0) {
                    if (z16) {
                        j19 = 35184380477440L;
                    } else {
                        j19 = 17592190238720L;
                    }
                    j11 |= j19;
                }
                if (z16) {
                    i26 = 0;
                } else {
                    i26 = 8;
                }
                i18 = i25;
                i19 = i24;
                i20 = i26;
                i21 = i17;
            } else {
                i18 = 0;
                i19 = 0;
                i20 = 0;
                i21 = 0;
                z16 = false;
            }
            j16 = j11 & 524289;
            if (j16 != 0) {
                if (z16) {
                    z17 = z11;
                } else {
                    z17 = false;
                }
                if (j16 != 0) {
                    if (z17) {
                        j18 = 140737488355328L;
                    } else {
                        j18 = 70368744177664L;
                    }
                    j11 |= j18;
                }
                i22 = z17 ? 0 : 8;
            } else {
                i22 = 0;
            }
            if ((j11 & 137438953472L) != 0) {
                if (collectionItemView != null) {
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                }
                string = C15506L0.m19367b(this.f31017d.getContext(), contentType);
            } else {
                z25 = z25;
                string = null;
            }
            j17 = j11 & 524449;
            if (j17 != 0) {
                if (!z14) {
                    string = this.f74064d0.getResources().getString(R.string.selected);
                }
                str = string;
            }
            if ((j11 & 524289) != 0) {
                this.f74076p0.mo11711p().mo15250j(this.f74059Y, i13);
                this.f74062b0.setVisibility(i18);
                this.f74063c0.setAspectRatio(f10);
                this.f74065e0.setVisibility(i21);
                this.f74171v0.setVisibility(i20);
                this.f74171v0.setBadgeContentItem(collectionItemView);
                this.f74076p0.mo11711p().mo24262m(this.f74172w0, collectionItemView);
                this.f74076p0.mo11711p().mo18848d(this.f74172w0, collectionItemView, false);
                this.f74173x0.setVisibility(i19);
                this.f74174y0.setVisibility(i14);
                this.f74174y0.setAspectRatio(f10);
                this.f74174y0.setContentItemForDancingBar(collectionItemView);
                this.f74174y0.setPlaying(z11);
                this.f74175z0.setVisibility(i20);
                this.f74175z0.setAspectRatio(f10);
                this.f74165A0.setVisibility(i22);
                this.f74165A0.setAspectRatio(f10);
                this.f74165A0.setContentItemForDancingBar(collectionItemView);
                this.f74165A0.setPlaying(z11);
                this.f74069i0.setMaxLines(i12);
                C21972G0.m28632w(this.f74069i0, collectionItemView);
                this.f74076p0.mo11711p().mo15909s(this.f74069i0, collectionItemView);
                C21972G0.m28629t(this.f74069i0, collectionItemView);
            }
            if ((j11 & 528640) != 0) {
                this.f74060Z.setVisibility(i16);
            }
            if ((j11 & 548865) != 0) {
                String str4 = imageUrl;
                String[] strArr = imageUrls;
                i23 = 4;
                C21972G0.m28622m(this.f74076p0, this.f74063c0, str4, collectionItemView, null, null, strArr, null, null, 0.0f, null);
                C21972G0.m28622m(this.f74076p0, this.f74175z0, str4, collectionItemView, null, null, strArr, null, null, 0.0f, null);
            } else {
                i23 = 4;
            }
            if ((j11 & 524800) != 0) {
                this.f74076p0.mo11711p().m28825D(this.f74064d0, z25);
            }
            if (j17 != 0 && ViewDataBinding.f31006L >= i23) {
                this.f74064d0.setContentDescription(str);
            }
            if ((j11 & 524320) != 0) {
                this.f74064d0.setEnabled(z10);
                this.f74064d0.setVisibility(i10);
            }
            if ((j11 & 524288) != 0) {
                this.f74064d0.setOnCheckedChangeListener(this.f74166B0);
                this.f74066f0.setOnClickListener(this.f74167C0);
                C2178f.m3553e(this.f74068h0, C21972G0.m28612c(this.f74068h0.getResources().getDimension(R.dimen.favorite_icon_width_16), this.f31017d.getContext()));
                this.f74068h0.setOnClickListener(this.f74168D0);
                this.f74068h0.setOnLongClickListener(this.f74169E0);
                this.f74076p0.mo11711p().mo17205u(this.f74068h0, 0.0f, 0.0f, null, 0);
            }
            if ((j11 & 524416) != 0) {
                this.f74066f0.setVisibility(i11);
            }
            if ((j11 & 527341) != 0) {
                AbstractC11598a.m15881a(this.f74067g0, collectionItemView, interfaceC22696w0, interfaceC11571R0, z22, z24, z25, i28, z23, true, z21);
            }
            if ((j11 & 655361) != 0) {
                this.f74172w0.setVisibility(i15);
            }
            if ((j11 & 525312) != 0) {
                C21972G0.m28635z(this.f74068h0, r35);
                C21972G0.m28634y(this.f74068h0, f11);
            }
            if ((j11 & 557057) != 0) {
                str3 = str2;
                C2177e.m3548a(this.f74069i0, str3);
            } else {
                str3 = str2;
            }
            if ((j11 & 622593) != 0) {
                C22193T1.m28764b(this.f74069i0, z13, str3);
            }
        }
        i10 = 0;
        z10 = false;
        i11 = 0;
        str = null;
        if ((j10 & 781293) != 0) {
            j23 = j10 & 655361;
            if (j23 == 0) {
                i15 = 0;
            } else {
                if (collectionItemView != null) {
                    subTitle = collectionItemView.getSubTitle();
                } else {
                    subTitle = null;
                }
                if (subTitle == null) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                if (j23 != 0) {
                    if (z19) {
                        j26 = 134217728;
                    } else {
                        j26 = 67108864;
                    }
                    j10 |= j26;
                }
                if (z19) {
                    i15 = 8;
                } else {
                    i15 = 0;
                }
            }
            j24 = j10 & 524289;
            if (j24 != 0) {
                iM28653I = C22014I8.m28653I(collectionItemView);
                if (collectionItemView != null) {
                    socialProfiles = collectionItemView.getSocialProfiles();
                    zIsPlaying = collectionItemView.isPlaying();
                    positionInPlaylist = collectionItemView.getPositionInPlaylist();
                    contentType2 = collectionItemView.getContentType();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    imageAspectRatio = 0.0f;
                    zIsPlaying = false;
                    positionInPlaylist = 0;
                    contentType2 = 0;
                    socialProfiles = null;
                }
                if (j24 != 0) {
                    if (zIsPlaying) {
                        j25 = 33554432;
                    } else {
                        j25 = 16777216;
                    }
                    j10 |= j25;
                }
                if (socialProfiles != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (zIsPlaying) {
                    i27 = 0;
                } else {
                    i27 = 8;
                }
                zM15430a = C10746b.c.m15430a(Integer.valueOf(contentType2));
                if ((j10 & 524289) != 0) {
                    if (z12) {
                        j10 |= 8589934592L;
                    } else {
                        j10 |= 4294967296L;
                    }
                }
                if ((j10 & 524289) != 0) {
                    if (zM15430a) {
                        j10 |= 8796093022208L;
                    } else {
                        j10 |= 4398046511104L;
                    }
                }
            } else {
                imageAspectRatio = 0.0f;
                z12 = false;
                iM28653I = 0;
                zIsPlaying = false;
                positionInPlaylist = 0;
                zM15430a = false;
                i27 = 0;
                socialProfiles = null;
            }
            if ((j10 & 622593) != 0) {
                title = null;
                zIsExplicit = false;
            } else {
                title = null;
                zIsExplicit = false;
            }
            if ((j10 & 548865) != 0) {
                i12 = iM28653I;
                imageUrl = null;
                imageUrls = null;
            } else {
                i12 = iM28653I;
                imageUrl = null;
                imageUrls = null;
            }
            f10 = imageAspectRatio;
            z13 = zIsExplicit;
            str2 = title;
            i14 = i27;
            long j28 = j10;
            z11 = zIsPlaying;
            i13 = positionInPlaylist;
            j11 = j28;
        } else {
            z21 = z21;
            j11 = j10;
            imageUrl = null;
            imageUrls = null;
            str2 = null;
            f10 = 0.0f;
            i12 = 0;
            z11 = false;
            i13 = 0;
            i14 = 0;
            z12 = false;
            zM15430a = false;
            i15 = 0;
            z13 = false;
            socialProfiles = null;
        }
        j12 = j11 & 528640;
        if (j12 == 0) {
            i16 = 0;
        } else {
            if (i28 == i29) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (j12 != 0) {
                if (z18) {
                    j22 = 549755813888L;
                } else {
                    j22 = 274877906944L;
                }
                j11 |= j22;
            }
            if (z18) {
                i16 = 8;
            } else {
                i16 = 0;
            }
        }
        j13 = j11 & 524449;
        if (j13 != 0) {
            if (z22 != 0) {
                z14 = true;
            } else {
                z14 = z24;
            }
            if (j13 != 0) {
                if (z14) {
                    j11 |= 137438953472L;
                } else {
                    j11 |= 68719476736L;
                }
            }
        } else {
            z14 = false;
        }
        j14 = j11 & 8796093022208L;
        if (j14 != 0) {
            zM15414p = C10746b.m15414p(collectionItemView);
            if (j14 != 0) {
                if (zM15414p) {
                    j21 = 2251799813685248L;
                } else {
                    j21 = 1125899906842624L;
                }
                j11 |= j21;
            }
            if (zM15414p) {
                i17 = 0;
            } else {
                i17 = 4;
            }
        } else {
            i17 = 0;
        }
        if ((j11 & 8589934592L) == 0) {
            z15 = false;
        } else {
            if (socialProfiles != null) {
                size = socialProfiles.size();
            } else {
                size = 0;
            }
            if (size > 0) {
                z15 = true;
            } else {
                z15 = false;
            }
        }
        j15 = j11 & 524289;
        if (j15 != 0) {
            if (!z12) {
                z15 = false;
            }
            if (!zM15430a) {
                i17 = 8;
            }
            if (j15 != 0) {
                if (z15) {
                    j20 = 2199025352704L;
                } else {
                    j20 = 1099512676352L;
                }
                j11 |= j20;
            }
            if (z15) {
                i24 = 8;
            } else {
                i24 = 0;
            }
            if (z15) {
                i25 = 0;
            } else {
                i25 = 8;
            }
            if (i25 == 0) {
            }
            if ((j11 & 524289) != 0) {
                if (z16) {
                    j19 = 35184380477440L;
                } else {
                    j19 = 17592190238720L;
                }
                j11 |= j19;
            }
            if (z16) {
                i26 = 0;
            } else {
                i26 = 8;
            }
            i18 = i25;
            i19 = i24;
            i20 = i26;
            i21 = i17;
        } else {
            i18 = 0;
            i19 = 0;
            i20 = 0;
            i21 = 0;
            z16 = false;
        }
        j16 = j11 & 524289;
        if (j16 != 0) {
            if (z16) {
                z17 = z11;
            } else {
                z17 = false;
            }
            if (j16 != 0) {
                if (z17) {
                    j18 = 140737488355328L;
                } else {
                    j18 = 70368744177664L;
                }
                j11 |= j18;
            }
            i22 = z17 ? 0 : 8;
        } else {
            i22 = 0;
        }
        if ((j11 & 137438953472L) != 0) {
            if (collectionItemView != null) {
                contentType = collectionItemView.getContentType();
            } else {
                contentType = 0;
            }
            string = C15506L0.m19367b(this.f31017d.getContext(), contentType);
        } else {
            z25 = z25;
            string = null;
        }
        j17 = j11 & 524449;
        if (j17 != 0) {
            if (!z14) {
                string = this.f74064d0.getResources().getString(R.string.selected);
            }
            str = string;
        }
        if ((j11 & 524289) != 0) {
            this.f74076p0.mo11711p().mo15250j(this.f74059Y, i13);
            this.f74062b0.setVisibility(i18);
            this.f74063c0.setAspectRatio(f10);
            this.f74065e0.setVisibility(i21);
            this.f74171v0.setVisibility(i20);
            this.f74171v0.setBadgeContentItem(collectionItemView);
            this.f74076p0.mo11711p().mo24262m(this.f74172w0, collectionItemView);
            this.f74076p0.mo11711p().mo18848d(this.f74172w0, collectionItemView, false);
            this.f74173x0.setVisibility(i19);
            this.f74174y0.setVisibility(i14);
            this.f74174y0.setAspectRatio(f10);
            this.f74174y0.setContentItemForDancingBar(collectionItemView);
            this.f74174y0.setPlaying(z11);
            this.f74175z0.setVisibility(i20);
            this.f74175z0.setAspectRatio(f10);
            this.f74165A0.setVisibility(i22);
            this.f74165A0.setAspectRatio(f10);
            this.f74165A0.setContentItemForDancingBar(collectionItemView);
            this.f74165A0.setPlaying(z11);
            this.f74069i0.setMaxLines(i12);
            C21972G0.m28632w(this.f74069i0, collectionItemView);
            this.f74076p0.mo11711p().mo15909s(this.f74069i0, collectionItemView);
            C21972G0.m28629t(this.f74069i0, collectionItemView);
        }
        if ((j11 & 528640) != 0) {
            this.f74060Z.setVisibility(i16);
        }
        if ((j11 & 548865) != 0) {
            String str5 = imageUrl;
            String[] strArr2 = imageUrls;
            i23 = 4;
            C21972G0.m28622m(this.f74076p0, this.f74063c0, str5, collectionItemView, null, null, strArr2, null, null, 0.0f, null);
            C21972G0.m28622m(this.f74076p0, this.f74175z0, str5, collectionItemView, null, null, strArr2, null, null, 0.0f, null);
        } else {
            i23 = 4;
        }
        if ((j11 & 524800) != 0) {
            this.f74076p0.mo11711p().m28825D(this.f74064d0, z25);
        }
        if (j17 != 0) {
            this.f74064d0.setContentDescription(str);
        }
        if ((j11 & 524320) != 0) {
            this.f74064d0.setEnabled(z10);
            this.f74064d0.setVisibility(i10);
        }
        if ((j11 & 524288) != 0) {
            this.f74064d0.setOnCheckedChangeListener(this.f74166B0);
            this.f74066f0.setOnClickListener(this.f74167C0);
            C2178f.m3553e(this.f74068h0, C21972G0.m28612c(this.f74068h0.getResources().getDimension(R.dimen.favorite_icon_width_16), this.f31017d.getContext()));
            this.f74068h0.setOnClickListener(this.f74168D0);
            this.f74068h0.setOnLongClickListener(this.f74169E0);
            this.f74076p0.mo11711p().mo17205u(this.f74068h0, 0.0f, 0.0f, null, 0);
        }
        if ((j11 & 524416) != 0) {
            this.f74066f0.setVisibility(i11);
        }
        if ((j11 & 527341) != 0) {
            AbstractC11598a.m15881a(this.f74067g0, collectionItemView, interfaceC22696w0, interfaceC11571R0, z22, z24, z25, i28, z23, true, z21);
        }
        if ((j11 & 655361) != 0) {
            this.f74172w0.setVisibility(i15);
        }
        if ((j11 & 525312) != 0) {
            C21972G0.m28635z(this.f74068h0, r35);
            C21972G0.m28634y(this.f74068h0, f11);
        }
        if ((j11 & 557057) != 0) {
            str3 = str2;
            C2177e.m3548a(this.f74069i0, str3);
        } else {
            str3 = str2;
        }
        if ((j11 & 622593) != 0) {
            C22193T1.m28764b(this.f74069i0, z13, str3);
        }
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: o0 */
    public final void mo28901o0(boolean z10) {
        this.f74075o0 = z10;
        synchronized (this) {
            this.f74170F0 |= 128;
        }
        notifyPropertyChanged(13);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: p0 */
    public final void mo28902p0(int i10) {
        this.f74078r0 = i10;
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: q0 */
    public final void mo28903q0(InterfaceC22696w0 interfaceC22696w0) {
        this.f74076p0 = interfaceC22696w0;
        synchronized (this) {
            this.f74170F0 |= 4;
        }
        notifyPropertyChanged(45);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: r0 */
    public final void mo28904r0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f74070j0 = collectionItemView;
        synchronized (this) {
            this.f74170F0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: s0 */
    public final void mo28905s0(InterfaceC11571R0 interfaceC11571R0) {
        this.f74071k0 = interfaceC11571R0;
        synchronized (this) {
            this.f74170F0 |= 2048;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    public final void setPosition(int i10) {
        this.f74072l0 = i10;
        synchronized (this) {
            this.f74170F0 |= 256;
        }
        notifyPropertyChanged(336);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: t0 */
    public final void mo28906t0(float f10) {
        this.f74077q0 = f10;
        synchronized (this) {
            this.f74170F0 |= 1024;
        }
        notifyPropertyChanged(C13449BR.includedLayoutMargins);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: u0 */
    public final void mo28907u0(boolean z10) {
        this.f74081u0 = z10;
        synchronized (this) {
            this.f74170F0 |= 8;
        }
        notifyPropertyChanged(C13449BR.isAvailable);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74170F0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: v0 */
    public final void mo28908v0(boolean z10) {
        this.f74074n0 = z10;
        synchronized (this) {
            this.f74170F0 |= 32;
        }
        notifyPropertyChanged(219);
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: w0 */
    public final void mo28909w0(boolean z10) {
        this.f74073m0 = z10;
        synchronized (this) {
            this.f74170F0 |= 512;
        }
        notifyPropertyChanged(C13449BR.isItemSelected);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74170F0 = 524288L;
        }
        m11684b0();
    }

    @Override // p829q8.AbstractC22414fd
    /* JADX INFO: renamed from: x0 */
    public final void mo28910x0(boolean z10) {
        this.f74079s0 = z10;
        synchronized (this) {
            this.f74170F0 |= 64;
        }
        notifyPropertyChanged(C13449BR.isShowOffYourPlaylistMode);
        m11684b0();
    }
}
