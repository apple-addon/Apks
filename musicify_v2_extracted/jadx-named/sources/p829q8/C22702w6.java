package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.model.TvEpisode;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.w6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22702w6 extends AbstractC22685v6 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: q0 */
    public static final ViewDataBinding.C8869f f75470q0;

    /* JADX INFO: renamed from: h0 */
    public final AbstractC22120Oc f75471h0;

    /* JADX INFO: renamed from: i0 */
    public final TintableImageView f75472i0;

    /* JADX INFO: renamed from: j0 */
    public final AbstractC22154Qc f75473j0;

    /* JADX INFO: renamed from: k0 */
    public final PageHeaderActionButton f75474k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f75475l0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnClickListenerC6669b f75476m0;

    /* JADX INFO: renamed from: n0 */
    public final ViewOnClickListenerC6669b f75477n0;

    /* JADX INFO: renamed from: o0 */
    public final ViewOnClickListenerC6669b f75478o0;

    /* JADX INFO: renamed from: p0 */
    public long f75479p0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(13);
        f75470q0 = c8869f;
        c8869f.m11700a(1, new String[]{"shows_bookmark_bar"}, new int[]{11}, new int[]{R.layout.shows_bookmark_bar});
        c8869f.m11700a(4, new String[]{"shows_header_page_bottom"}, new int[]{12}, new int[]{R.layout.shows_header_page_bottom});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22702w6(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 13, f75470q0, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[7], (CustomTextView) objArrM11671C[5], (FrameLayout) objArrM11671C[1], (CustomTextView) objArrM11671C[6], (View) objArrM11671C[0], (CustomImageView) objArrM11671C[2], (ImageView) objArrM11671C[3], (ExpandCollapseTextView) objArrM11671C[8]);
        this.f75479p0 = -1L;
        this.f75390X.setTag(null);
        this.f75391Y.setTag(null);
        this.f75392Z.setTag(null);
        this.f75393a0.setTag(null);
        this.f75394b0.setTag(null);
        this.f75395c0.setTag(null);
        this.f75396d0.setTag(null);
        AbstractC22120Oc abstractC22120Oc = (AbstractC22120Oc) objArrM11671C[11];
        this.f75471h0 = abstractC22120Oc;
        if (abstractC22120Oc != null) {
            abstractC22120Oc.f31024l = this;
        }
        TintableImageView tintableImageView = (TintableImageView) objArrM11671C[10];
        this.f75472i0 = tintableImageView;
        tintableImageView.setTag(null);
        ((LinearLayout) objArrM11671C[4]).setTag(null);
        AbstractC22154Qc abstractC22154Qc = (AbstractC22154Qc) objArrM11671C[12];
        this.f75473j0 = abstractC22154Qc;
        if (abstractC22154Qc != null) {
            abstractC22154Qc.f31024l = this;
        }
        PageHeaderActionButton pageHeaderActionButton = (PageHeaderActionButton) objArrM11671C[9];
        this.f75474k0 = pageHeaderActionButton;
        pageHeaderActionButton.setTag(null);
        this.f75397e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f75475l0 = new ViewOnClickListenerC6669b(this, 1);
        this.f75476m0 = new ViewOnClickListenerC6669b(this, 2);
        this.f75477n0 = new ViewOnClickListenerC6669b(this, 3);
        this.f75478o0 = new ViewOnClickListenerC6669b(this, 4);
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
                this.f75479p0 |= 2;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f75479p0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f75479p0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f75398f0;
            BaseShow baseShow = this.f75399g0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo15840b(view, baseShow);
                return;
            }
            return;
        }
        if (i10 == 2) {
            InterfaceC11571R0 interfaceC11571R1 = this.f75398f0;
            BaseShow baseShow2 = this.f75399g0;
            if (interfaceC11571R1 != null) {
                interfaceC11571R1.mo2734x(view, baseShow2);
                return;
            }
            return;
        }
        if (i10 == 3) {
            InterfaceC11571R0 interfaceC11571R2 = this.f75398f0;
            BaseShow baseShow3 = this.f75399g0;
            if (interfaceC11571R2 != null) {
                interfaceC11571R2.mo15847t(view, baseShow3);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R3 = this.f75398f0;
        BaseShow baseShow4 = this.f75399g0;
        if (interfaceC11571R3 != null) {
            interfaceC11571R3.mo15841f(view, baseShow4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (92 == i10) {
            BaseShow baseShow = (BaseShow) obj;
            m11695n0(0, baseShow);
            this.f75399g0 = baseShow;
            synchronized (this) {
                this.f75479p0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (219 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f75398f0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f75479p0 |= 16;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0189 A[PHI: r2
      0x0189: PHI (r2v2 long) = (r2v1 long), (r2v9 long) binds: [B:94:0x015c, B:111:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        long j12;
        long j13;
        String str;
        String str2;
        String str3;
        String description;
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        String artistName;
        String extraInfo;
        String title;
        int i13;
        int contentType;
        String artistId;
        synchronized (this) {
            j10 = this.f75479p0;
            this.f75479p0 = 0L;
        }
        BaseShow baseShow = this.f75399g0;
        String str4 = null;
        int i14 = 0;
        if ((99 & j10) != 0) {
            long j14 = j10 & 65;
            if (j14 != 0) {
                if (baseShow != null) {
                    artistName = baseShow.getArtistName();
                    description = baseShow.getDescription();
                    extraInfo = baseShow.getExtraInfo();
                    title = baseShow.getTitle();
                    artistId = baseShow.getArtistId();
                } else {
                    artistName = null;
                    description = null;
                    extraInfo = null;
                    title = null;
                    artistId = null;
                }
                z12 = description == null;
                boolean z13 = extraInfo == null;
                boolean z14 = artistId == null;
                if (j14 != 0) {
                    j10 |= z12 ? 1024L : 512L;
                }
                if ((j10 & 65) != 0) {
                    j10 |= z13 ? 4096L : 2048L;
                }
                if ((j10 & 65) != 0) {
                    j10 |= z14 ? 262144L : 131072L;
                }
                i10 = 8;
                i13 = z13 ? 8 : 0;
                if (!z14) {
                    i10 = 0;
                }
            } else {
                artistName = null;
                description = null;
                extraInfo = null;
                title = null;
                i10 = 0;
                z12 = false;
                i13 = 0;
            }
            long j15 = j10 & 67;
            if (j15 != 0) {
                if (baseShow != null) {
                    contentType = baseShow.getContentType();
                    j11 = 0;
                } else {
                    j11 = 0;
                    contentType = 0;
                }
                z10 = contentType == 27;
                if (j15 != 0) {
                    j10 = z10 ? j10 | 65536 : j10 | 32768;
                }
            } else {
                j11 = 0;
                z10 = false;
            }
            long j16 = j10 & 97;
            if (j16 != j11) {
                j12 = 128;
                z11 = (baseShow != null ? baseShow.getContentType() : 0) == 30;
                if (j16 != j11) {
                    j10 = z11 ? j10 | 256 : j10 | 128;
                }
            } else {
                j12 = 128;
                z11 = false;
            }
            str = artistName;
            str2 = extraInfo;
            str3 = title;
            j13 = 256;
            i11 = i13;
        } else {
            j11 = 0;
            j12 = 128;
            j13 = 256;
            str = null;
            str2 = null;
            str3 = null;
            description = null;
            i10 = 0;
            z10 = false;
            z11 = false;
            i11 = 0;
            z12 = false;
        }
        String imageUrlWithEditorialType = ((j10 & j13) == j11 || baseShow == null) ? null : baseShow.getImageUrlWithEditorialType(EditorialImageType.SUBSCRIPTION_COVER, EditorialImageType.SUBSCRIPTION_HERO);
        if ((j10 & 65) == j11) {
            description = null;
        } else if (z12) {
            description = "";
        }
        String imageUrl = ((j10 & j12) == j11 || baseShow == null) ? null : baseShow.getImageUrl();
        long j17 = 65536 & j10;
        if (j17 == j11) {
            i12 = 0;
        } else {
            TvEpisode tvEpisode = baseShow != null ? (TvEpisode) baseShow : null;
            m11695n0(1, tvEpisode);
            boolean z15 = (tvEpisode != null ? tvEpisode.getVideoSubType() : null) == TvEpisode.VideoSubType.TRAILER;
            if (j17 != j11) {
                j10 |= z15 ? 16384L : 8192L;
            }
            if (z15) {
                i12 = 4;
            } else {
                i12 = 0;
            }
        }
        long j18 = j10 & 97;
        if (j18 != j11) {
            str4 = z11 ? imageUrlWithEditorialType : imageUrl;
        }
        String str5 = str4;
        long j19 = j10 & 67;
        if (j19 != j11 && z10) {
            i14 = i12;
        }
        int i15 = i14;
        if ((j10 & 65) != j11) {
            this.f75390X.setVisibility(i10);
            C2177e.m3548a(this.f75390X, str);
            C2177e.m3548a(this.f75391Y, str2);
            this.f75391Y.setVisibility(i11);
            C2177e.m3548a(this.f75393a0, str3);
            this.f75471h0.mo28707o0(baseShow);
            this.f75473j0.mo28716o0(baseShow);
            AbstractC11598a.m15881a(this.f75474k0, baseShow, null, null, false, false, false, 0, false, false, false);
            C2177e.m3548a(this.f75397e0, description);
        }
        if ((j10 & 64) != j11) {
            this.f75390X.setOnClickListener(this.f75476m0);
            this.f75396d0.setOnClickListener(this.f75475l0);
            this.f75472i0.setOnClickListener(this.f75478o0);
            this.f75474k0.setOnClickListener(this.f75477n0);
        }
        if (j18 != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f75395c0, str5, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if (j19 != j11) {
            this.f75474k0.setVisibility(i15);
        }
        this.f75471h0.m11692m();
        this.f75473j0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f75479p0 != 0) {
                    return true;
                }
                return this.f75471h0.mo11696v() || this.f75473j0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75479p0 = 64L;
        }
        this.f75471h0.mo11697x();
        this.f75473j0.mo11697x();
        m11684b0();
    }
}
