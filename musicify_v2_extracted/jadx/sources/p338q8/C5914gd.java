package p338q8;

import I2.e;
import U8.a;
import U8.b;
import U8.c;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.ContentArtDancingBarView;
import com.apple.android.music.common.views.CustomCheckBox;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.social.views.SocialBadgeView;
import com.apple.android.music.utils.L0;
import java.util.Collection;

/* JADX INFO: renamed from: q8.gd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5914gd extends AbstractC5897fd implements a.InterfaceC0232a, b.a, c.a {

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final SparseIntArray f72456G0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final ContentArtDancingBarView f72457A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final a f72458B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final b f72459C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final b f72460D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final c f72461E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public long f72462F0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final SocialBadgeView f72463v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final CustomTextView f72464w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final FrameLayout f72465x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final ContentArtDancingBarView f72466y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final CustomImageView f72467z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72456G0 = sparseIntArray;
        sparseIntArray.put(R.id.image_view_container, 16);
        sparseIntArray.put(R.id.text_layout, 17);
        sparseIntArray.put(R.id.list_right_icons, 18);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5914gd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 19, null, f72456G0);
        CustomTextView customTextView = (CustomTextView) objArrC[11];
        View view2 = (View) objArrC[1];
        FrameLayout frameLayout = (FrameLayout) objArrC[7];
        CustomImageView customImageView = (CustomImageView) objArrC[5];
        CustomCheckBox customCheckBox = (CustomCheckBox) objArrC[2];
        ImageView imageView = (ImageView) objArrC[3];
        TintableImageView tintableImageView = (TintableImageView) objArrC[15];
        TrackActionButton trackActionButton = (TrackActionButton) objArrC[14];
        FrameLayout frameLayout2 = (FrameLayout) objArrC[0];
        super(fVar, view, null, customTextView, view2, null, frameLayout, customImageView, customCheckBox, imageView, tintableImageView, trackActionButton, frameLayout2, (CustomTextView) objArrC[12]);
        this.f72462F0 = -1L;
        k(InterfaceC6171w0.class);
        this.f72351Y.setTag(null);
        this.f72352Z.setTag(null);
        this.f72354b0.setTag(null);
        this.f72355c0.setTag(null);
        this.f72356d0.setTag(null);
        this.f72357e0.setTag(null);
        this.f72358f0.setTag(null);
        this.f72359g0.setTag(null);
        SocialBadgeView socialBadgeView = (SocialBadgeView) objArrC[10];
        this.f72463v0 = socialBadgeView;
        socialBadgeView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[13];
        this.f72464w0 = customTextView2;
        customTextView2.setTag(null);
        FrameLayout frameLayout3 = (FrameLayout) objArrC[4];
        this.f72465x0 = frameLayout3;
        frameLayout3.setTag(null);
        ContentArtDancingBarView contentArtDancingBarView = (ContentArtDancingBarView) objArrC[6];
        this.f72466y0 = contentArtDancingBarView;
        contentArtDancingBarView.setTag(null);
        CustomImageView customImageView2 = (CustomImageView) objArrC[8];
        this.f72467z0 = customImageView2;
        customImageView2.setTag(null);
        ContentArtDancingBarView contentArtDancingBarView2 = (ContentArtDancingBarView) objArrC[9];
        this.f72457A0 = contentArtDancingBarView2;
        contentArtDancingBarView2.setTag(null);
        this.f72360h0.setTag(null);
        this.f72361i0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72458B0 = new a(this, 3);
        this.f72459C0 = new b(this, 4);
        this.f72460D0 = new b(this, 1);
        this.f72461E0 = new c(this, 2);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72462F0 |= 2;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f72462F0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72462F0 |= 8192;
            }
            return true;
        }
        if (i11 == 191) {
            synchronized (this) {
                this.f72462F0 |= 16384;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72462F0 |= 32768;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f72462F0 |= 65536;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72462F0 |= 131072;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f72363k0;
            int i11 = this.f72364l0;
            CollectionItemView collectionItemView = this.f72362j0;
            if (r10 != null) {
                r10.z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        R0 r11 = this.f72363k0;
        int i12 = this.f72364l0;
        CollectionItemView collectionItemView2 = this.f72362j0;
        if (r11 != null) {
            r11.s(i12, view, collectionItemView2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f72363k0;
        int i10 = this.f72364l0;
        CollectionItemView collectionItemView = this.f72362j0;
        if (r10 != null) {
            return r10.s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // U8.a.InterfaceC0232a
    public final void i(int i10, CompoundButton compoundButton, boolean z10) {
        R0 r10 = this.f72363k0;
        int i11 = this.f72364l0;
        CollectionItemView collectionItemView = this.f72362j0;
        if (r10 != null) {
            r10.e(compoundButton, z10, collectionItemView, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (45 == i10) {
            q0((InterfaceC6171w0) obj);
            return true;
        }
        if (92 == i10) {
            r0((CollectionItemView) obj);
            return true;
        }
        if (206 == i10) {
            u0(((Boolean) obj).booleanValue());
            return true;
        }
        if (37 == i10) {
            this.f72370r0 = ((Integer) obj).intValue();
            return true;
        }
        if (219 == i10) {
            v0(((Boolean) obj).booleanValue());
            return true;
        }
        if (254 == i10) {
            x0(((Boolean) obj).booleanValue());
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
            w0(((Boolean) obj).booleanValue());
            return true;
        }
        if (196 == i10) {
            t0(((Float) obj).floatValue());
            return true;
        }
        if (95 == i10) {
            s0((R0) obj);
            return true;
        }
        if (175 != i10) {
            return false;
        }
        this.f72372t0 = ((Integer) obj).intValue();
        synchronized (this) {
            this.f72462F0 |= 4096;
        }
        notifyPropertyChanged(BR.hideSeparatorItemAtPosition);
        b0();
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
    public final void l() {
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
        boolean zA;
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
        boolean zP;
        long j21;
        boolean z18;
        long j22;
        long j23;
        long j24;
        float imageAspectRatio;
        int I10;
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
            j10 = this.f72462F0;
            this.f72462F0 = 0L;
        }
        InterfaceC6171w0 interfaceC6171w0 = this.f72368p0;
        CollectionItemView collectionItemView = this.f72362j0;
        boolean z21 = this.f72373u0;
        boolean z22 = this.f72366n0;
        boolean z23 = this.f72371s0;
        boolean z24 = this.f72367o0;
        int i28 = this.f72364l0;
        boolean z25 = this.f72365m0;
        float f11 = this.f72369q0;
        R0 r10 = this.f72363k0;
        int i29 = this.f72372t0;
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
                    I10 = I8.I(collectionItemView);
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
                    zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(contentType2));
                    if ((j10 & 524289) != 0) {
                        if (z12) {
                            j10 |= 8589934592L;
                        } else {
                            j10 |= 4294967296L;
                        }
                    }
                    if ((j10 & 524289) != 0) {
                        if (zA) {
                            j10 |= 8796093022208L;
                        } else {
                            j10 |= 4398046511104L;
                        }
                    }
                } else {
                    imageAspectRatio = 0.0f;
                    z12 = false;
                    I10 = 0;
                    zIsPlaying = false;
                    positionInPlaylist = 0;
                    zA = false;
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
                    i12 = I10;
                    imageUrl = null;
                    imageUrls = null;
                } else {
                    imageUrl = collectionItemView.getImageUrl();
                    imageUrls = collectionItemView.getImageUrls();
                    i12 = I10;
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
                zA = false;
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
                zP = com.apple.android.music.collection.mediaapi.controller.b.p(collectionItemView);
                if (j14 != 0) {
                    if (zP) {
                        j21 = 2251799813685248L;
                    } else {
                        j21 = 1125899906842624L;
                    }
                    j11 |= j21;
                }
                if (zP) {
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
                if (!zA) {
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
                string = L0.b(this.f30564d.getContext(), contentType);
            } else {
                z25 = z25;
                string = null;
            }
            j17 = j11 & 524449;
            if (j17 != 0) {
                if (!z14) {
                    string = this.f72356d0.getResources().getString(R.string.selected);
                }
                str = string;
            }
            if ((j11 & 524289) != 0) {
                this.f72368p0.p().j(this.f72351Y, i13);
                this.f72354b0.setVisibility(i18);
                this.f72355c0.setAspectRatio(f10);
                this.f72357e0.setVisibility(i21);
                this.f72463v0.setVisibility(i20);
                this.f72463v0.setBadgeContentItem(collectionItemView);
                this.f72368p0.p().m(this.f72464w0, collectionItemView);
                this.f72368p0.p().d(this.f72464w0, collectionItemView, false);
                this.f72465x0.setVisibility(i19);
                this.f72466y0.setVisibility(i14);
                this.f72466y0.setAspectRatio(f10);
                this.f72466y0.setContentItemForDancingBar(collectionItemView);
                this.f72466y0.setPlaying(z11);
                this.f72467z0.setVisibility(i20);
                this.f72467z0.setAspectRatio(f10);
                this.f72457A0.setVisibility(i22);
                this.f72457A0.setAspectRatio(f10);
                this.f72457A0.setContentItemForDancingBar(collectionItemView);
                this.f72457A0.setPlaying(z11);
                this.f72361i0.setMaxLines(i12);
                G0.w(this.f72361i0, collectionItemView);
                this.f72368p0.p().s(this.f72361i0, collectionItemView);
                G0.t(this.f72361i0, collectionItemView);
            }
            if ((j11 & 528640) != 0) {
                this.f72352Z.setVisibility(i16);
            }
            if ((j11 & 548865) != 0) {
                String str4 = imageUrl;
                String[] strArr = imageUrls;
                i23 = 4;
                G0.m(this.f72368p0, this.f72355c0, str4, collectionItemView, null, null, strArr, null, null, 0.0f, null);
                G0.m(this.f72368p0, this.f72467z0, str4, collectionItemView, null, null, strArr, null, null, 0.0f, null);
            } else {
                i23 = 4;
            }
            if ((j11 & 524800) != 0) {
                this.f72368p0.p().D(this.f72356d0, z25);
            }
            if (j17 != 0 && ViewDataBinding.f30553L >= i23) {
                this.f72356d0.setContentDescription(str);
            }
            if ((j11 & 524320) != 0) {
                this.f72356d0.setEnabled(z10);
                this.f72356d0.setVisibility(i10);
            }
            if ((j11 & 524288) != 0) {
                this.f72356d0.setOnCheckedChangeListener(this.f72458B0);
                this.f72358f0.setOnClickListener(this.f72459C0);
                I2.f.e(this.f72360h0, G0.c(this.f72360h0.getResources().getDimension(R.dimen.favorite_icon_width_16), this.f30564d.getContext()));
                this.f72360h0.setOnClickListener(this.f72460D0);
                this.f72360h0.setOnLongClickListener(this.f72461E0);
                this.f72368p0.p().u(this.f72360h0, 0.0f, 0.0f, null, 0);
            }
            if ((j11 & 524416) != 0) {
                this.f72358f0.setVisibility(i11);
            }
            if ((j11 & 527341) != 0) {
                AbstractC3407a.a(this.f72359g0, collectionItemView, interfaceC6171w0, r10, z22, z24, z25, i28, z23, true, z21);
            }
            if ((j11 & 655361) != 0) {
                this.f72464w0.setVisibility(i15);
            }
            if ((j11 & 525312) != 0) {
                G0.z(this.f72360h0, r35);
                G0.y(this.f72360h0, f11);
            }
            if ((j11 & 557057) != 0) {
                str3 = str2;
                e.a(this.f72361i0, str3);
            } else {
                str3 = str2;
            }
            if ((j11 & 622593) != 0) {
                T1.b(this.f72361i0, z13, str3);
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
                I10 = I8.I(collectionItemView);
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
                zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(contentType2));
                if ((j10 & 524289) != 0) {
                    if (z12) {
                        j10 |= 8589934592L;
                    } else {
                        j10 |= 4294967296L;
                    }
                }
                if ((j10 & 524289) != 0) {
                    if (zA) {
                        j10 |= 8796093022208L;
                    } else {
                        j10 |= 4398046511104L;
                    }
                }
            } else {
                imageAspectRatio = 0.0f;
                z12 = false;
                I10 = 0;
                zIsPlaying = false;
                positionInPlaylist = 0;
                zA = false;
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
                i12 = I10;
                imageUrl = null;
                imageUrls = null;
            } else {
                i12 = I10;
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
            zA = false;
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
            zP = com.apple.android.music.collection.mediaapi.controller.b.p(collectionItemView);
            if (j14 != 0) {
                if (zP) {
                    j21 = 2251799813685248L;
                } else {
                    j21 = 1125899906842624L;
                }
                j11 |= j21;
            }
            if (zP) {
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
            if (!zA) {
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
            string = L0.b(this.f30564d.getContext(), contentType);
        } else {
            z25 = z25;
            string = null;
        }
        j17 = j11 & 524449;
        if (j17 != 0) {
            if (!z14) {
                string = this.f72356d0.getResources().getString(R.string.selected);
            }
            str = string;
        }
        if ((j11 & 524289) != 0) {
            this.f72368p0.p().j(this.f72351Y, i13);
            this.f72354b0.setVisibility(i18);
            this.f72355c0.setAspectRatio(f10);
            this.f72357e0.setVisibility(i21);
            this.f72463v0.setVisibility(i20);
            this.f72463v0.setBadgeContentItem(collectionItemView);
            this.f72368p0.p().m(this.f72464w0, collectionItemView);
            this.f72368p0.p().d(this.f72464w0, collectionItemView, false);
            this.f72465x0.setVisibility(i19);
            this.f72466y0.setVisibility(i14);
            this.f72466y0.setAspectRatio(f10);
            this.f72466y0.setContentItemForDancingBar(collectionItemView);
            this.f72466y0.setPlaying(z11);
            this.f72467z0.setVisibility(i20);
            this.f72467z0.setAspectRatio(f10);
            this.f72457A0.setVisibility(i22);
            this.f72457A0.setAspectRatio(f10);
            this.f72457A0.setContentItemForDancingBar(collectionItemView);
            this.f72457A0.setPlaying(z11);
            this.f72361i0.setMaxLines(i12);
            G0.w(this.f72361i0, collectionItemView);
            this.f72368p0.p().s(this.f72361i0, collectionItemView);
            G0.t(this.f72361i0, collectionItemView);
        }
        if ((j11 & 528640) != 0) {
            this.f72352Z.setVisibility(i16);
        }
        if ((j11 & 548865) != 0) {
            String str5 = imageUrl;
            String[] strArr2 = imageUrls;
            i23 = 4;
            G0.m(this.f72368p0, this.f72355c0, str5, collectionItemView, null, null, strArr2, null, null, 0.0f, null);
            G0.m(this.f72368p0, this.f72467z0, str5, collectionItemView, null, null, strArr2, null, null, 0.0f, null);
        } else {
            i23 = 4;
        }
        if ((j11 & 524800) != 0) {
            this.f72368p0.p().D(this.f72356d0, z25);
        }
        if (j17 != 0) {
            this.f72356d0.setContentDescription(str);
        }
        if ((j11 & 524320) != 0) {
            this.f72356d0.setEnabled(z10);
            this.f72356d0.setVisibility(i10);
        }
        if ((j11 & 524288) != 0) {
            this.f72356d0.setOnCheckedChangeListener(this.f72458B0);
            this.f72358f0.setOnClickListener(this.f72459C0);
            I2.f.e(this.f72360h0, G0.c(this.f72360h0.getResources().getDimension(R.dimen.favorite_icon_width_16), this.f30564d.getContext()));
            this.f72360h0.setOnClickListener(this.f72460D0);
            this.f72360h0.setOnLongClickListener(this.f72461E0);
            this.f72368p0.p().u(this.f72360h0, 0.0f, 0.0f, null, 0);
        }
        if ((j11 & 524416) != 0) {
            this.f72358f0.setVisibility(i11);
        }
        if ((j11 & 527341) != 0) {
            AbstractC3407a.a(this.f72359g0, collectionItemView, interfaceC6171w0, r10, z22, z24, z25, i28, z23, true, z21);
        }
        if ((j11 & 655361) != 0) {
            this.f72464w0.setVisibility(i15);
        }
        if ((j11 & 525312) != 0) {
            G0.z(this.f72360h0, r35);
            G0.y(this.f72360h0, f11);
        }
        if ((j11 & 557057) != 0) {
            str3 = str2;
            e.a(this.f72361i0, str3);
        } else {
            str3 = str2;
        }
        if ((j11 & 622593) != 0) {
            T1.b(this.f72361i0, z13, str3);
        }
    }

    @Override // p338q8.AbstractC5897fd
    public final void o0(boolean z10) {
        this.f72367o0 = z10;
        synchronized (this) {
            this.f72462F0 |= 128;
        }
        notifyPropertyChanged(13);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void p0(int i10) {
        this.f72370r0 = i10;
    }

    @Override // p338q8.AbstractC5897fd
    public final void q0(InterfaceC6171w0 interfaceC6171w0) {
        this.f72368p0 = interfaceC6171w0;
        synchronized (this) {
            this.f72462F0 |= 4;
        }
        notifyPropertyChanged(45);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void r0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f72362j0 = collectionItemView;
        synchronized (this) {
            this.f72462F0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void s0(R0 r10) {
        this.f72363k0 = r10;
        synchronized (this) {
            this.f72462F0 |= 2048;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void setPosition(int i10) {
        this.f72364l0 = i10;
        synchronized (this) {
            this.f72462F0 |= 256;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void t0(float f10) {
        this.f72369q0 = f10;
        synchronized (this) {
            this.f72462F0 |= 1024;
        }
        notifyPropertyChanged(BR.includedLayoutMargins);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void u0(boolean z10) {
        this.f72373u0 = z10;
        synchronized (this) {
            this.f72462F0 |= 8;
        }
        notifyPropertyChanged(BR.isAvailable);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72462F0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.AbstractC5897fd
    public final void v0(boolean z10) {
        this.f72366n0 = z10;
        synchronized (this) {
            this.f72462F0 |= 32;
        }
        notifyPropertyChanged(219);
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void w0(boolean z10) {
        this.f72365m0 = z10;
        synchronized (this) {
            this.f72462F0 |= 512;
        }
        notifyPropertyChanged(BR.isItemSelected);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72462F0 = 524288L;
        }
        b0();
    }

    @Override // p338q8.AbstractC5897fd
    public final void x0(boolean z10) {
        this.f72371s0 = z10;
        synchronized (this) {
            this.f72462F0 |= 64;
        }
        notifyPropertyChanged(BR.isShowOffYourPlaylistMode);
        b0();
    }
}
