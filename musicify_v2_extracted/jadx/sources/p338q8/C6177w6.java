package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.ExpandCollapseTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.model.TvEpisode;
import p199j7.a;

/* JADX INFO: renamed from: q8.w6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6177w6 extends AbstractC6160v6 implements b.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final ViewDataBinding.f f73762q0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Oc f73763h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final TintableImageView f73764i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Qc f73765j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final PageHeaderActionButton f73766k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f73767l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f73768m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final b f73769n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final b f73770o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73771p0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(13);
        f73762q0 = fVar;
        fVar.a(1, new String[]{"shows_bookmark_bar"}, new int[]{11}, new int[]{R.layout.shows_bookmark_bar});
        fVar.a(4, new String[]{"shows_header_page_bottom"}, new int[]{12}, new int[]{R.layout.shows_header_page_bottom});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6177w6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 13, f73762q0, null);
        super(fVar, view, (CustomTextView) objArrC[7], (CustomTextView) objArrC[5], (FrameLayout) objArrC[1], (CustomTextView) objArrC[6], (View) objArrC[0], (CustomImageView) objArrC[2], (ImageView) objArrC[3], (ExpandCollapseTextView) objArrC[8]);
        this.f73771p0 = -1L;
        this.f73682X.setTag(null);
        this.f73683Y.setTag(null);
        this.f73684Z.setTag(null);
        this.f73685a0.setTag(null);
        this.f73686b0.setTag(null);
        this.f73687c0.setTag(null);
        this.f73688d0.setTag(null);
        Oc oc2 = (Oc) objArrC[11];
        this.f73763h0 = oc2;
        if (oc2 != null) {
            oc2.l = this;
        }
        TintableImageView tintableImageView = (TintableImageView) objArrC[10];
        this.f73764i0 = tintableImageView;
        tintableImageView.setTag(null);
        ((LinearLayout) objArrC[4]).setTag(null);
        Qc qc2 = (Qc) objArrC[12];
        this.f73765j0 = qc2;
        if (qc2 != null) {
            qc2.l = this;
        }
        PageHeaderActionButton pageHeaderActionButton = (PageHeaderActionButton) objArrC[9];
        this.f73766k0 = pageHeaderActionButton;
        pageHeaderActionButton.setTag(null);
        this.f73689e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73767l0 = new b(this, 1);
        this.f73768m0 = new b(this, 2);
        this.f73769n0 = new b(this, 3);
        this.f73770o0 = new b(this, 4);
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
                this.f73771p0 |= 2;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73771p0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f73771p0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f73690f0;
            BaseShow baseShow = this.f73691g0;
            if (r10 != null) {
                r10.b(view, baseShow);
                return;
            }
            return;
        }
        if (i10 == 2) {
            R0 r11 = this.f73690f0;
            BaseShow baseShow2 = this.f73691g0;
            if (r11 != null) {
                r11.x(view, baseShow2);
                return;
            }
            return;
        }
        if (i10 == 3) {
            R0 r12 = this.f73690f0;
            BaseShow baseShow3 = this.f73691g0;
            if (r12 != null) {
                r12.t(view, baseShow3);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        R0 r13 = this.f73690f0;
        BaseShow baseShow4 = this.f73691g0;
        if (r13 != null) {
            r13.f(view, baseShow4);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            BaseShow baseShow = (BaseShow) obj;
            n0(0, baseShow);
            this.f73691g0 = baseShow;
            synchronized (this) {
                this.f73771p0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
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
        this.f73690f0 = (R0) obj;
        synchronized (this) {
            this.f73771p0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0189 A[PHI: r2
      0x0189: PHI (r2v2 long) = (r2v1 long), (r2v9 long) binds: [B:94:0x015c, B:111:0x0185] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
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
            j10 = this.f73771p0;
            this.f73771p0 = 0L;
        }
        BaseShow baseShow = this.f73691g0;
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
            n0(1, tvEpisode);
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
            this.f73682X.setVisibility(i10);
            e.a(this.f73682X, str);
            e.a(this.f73683Y, str2);
            this.f73683Y.setVisibility(i11);
            e.a(this.f73685a0, str3);
            this.f73763h0.o0(baseShow);
            this.f73765j0.o0(baseShow);
            AbstractC3407a.a(this.f73766k0, baseShow, null, null, false, false, false, 0, false, false, false);
            e.a(this.f73689e0, description);
        }
        if ((j10 & 64) != j11) {
            this.f73682X.setOnClickListener(this.f73768m0);
            this.f73688d0.setOnClickListener(this.f73767l0);
            this.f73764i0.setOnClickListener(this.f73770o0);
            this.f73766k0.setOnClickListener(this.f73769n0);
        }
        if (j18 != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f73687c0, str5, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if (j19 != j11) {
            this.f73766k0.setVisibility(i15);
        }
        this.f73763h0.m();
        this.f73765j0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73771p0 != 0) {
                    return true;
                }
                return this.f73763h0.v() || this.f73765j0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73771p0 = 64L;
        }
        this.f73763h0.x();
        this.f73765j0.x();
        b0();
    }
}
