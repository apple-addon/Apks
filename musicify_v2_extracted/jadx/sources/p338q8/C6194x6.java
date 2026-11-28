package p338q8;

import I2.e;
import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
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

/* JADX INFO: renamed from: q8.x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6194x6 extends AbstractC6160v6 implements b.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final ViewDataBinding.f f73829q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final SparseIntArray f73830r0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Oc f73831h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomImageView f73832i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Qc f73833j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final PageHeaderActionButton f73834k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final TintableImageView f73835l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f73836m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final b f73837n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final b f73838o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73839p0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(15);
        f73829q0 = fVar;
        fVar.a(1, new String[]{"shows_bookmark_bar"}, new int[]{10}, new int[]{R.layout.shows_bookmark_bar});
        fVar.a(4, new String[]{"shows_header_page_bottom"}, new int[]{11}, new int[]{R.layout.shows_header_page_bottom});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73830r0 = sparseIntArray;
        sparseIntArray.put(R.id.guideline, 12);
        sparseIntArray.put(R.id.header_description, 13);
        sparseIntArray.put(R.id.header_description_actions, 14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6194x6(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 15, f73829q0, f73830r0);
        CustomTextView customTextView = (CustomTextView) objArrC[5];
        super(fVar, view, null, customTextView, (FrameLayout) objArrC[1], (CustomTextView) objArrC[6], (View) objArrC[0], null, (ImageView) objArrC[3], (ExpandCollapseTextView) objArrC[7]);
        this.f73839p0 = -1L;
        k(InterfaceC6171w0.class);
        this.f73683Y.setTag(null);
        this.f73684Z.setTag(null);
        this.f73685a0.setTag(null);
        this.f73686b0.setTag(null);
        this.f73688d0.setTag(null);
        Oc oc2 = (Oc) objArrC[10];
        this.f73831h0 = oc2;
        if (oc2 != null) {
            oc2.l = this;
        }
        CustomImageView customImageView = (CustomImageView) objArrC[2];
        this.f73832i0 = customImageView;
        customImageView.setTag(null);
        ((LinearLayout) objArrC[4]).setTag(null);
        Qc qc2 = (Qc) objArrC[11];
        this.f73833j0 = qc2;
        if (qc2 != null) {
            qc2.l = this;
        }
        PageHeaderActionButton pageHeaderActionButton = (PageHeaderActionButton) objArrC[8];
        this.f73834k0 = pageHeaderActionButton;
        pageHeaderActionButton.setTag(null);
        TintableImageView tintableImageView = (TintableImageView) objArrC[9];
        this.f73835l0 = tintableImageView;
        tintableImageView.setTag(null);
        this.f73689e0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73836m0 = new b(this, 3);
        this.f73837n0 = new b(this, 1);
        this.f73838o0 = new b(this, 2);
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
                this.f73839p0 |= 2;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73839p0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f73839p0 |= 32;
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
                r11.t(view, baseShow2);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r12 = this.f73690f0;
        BaseShow baseShow3 = this.f73691g0;
        if (r12 != null) {
            r12.f(view, baseShow3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (92 == i10) {
            BaseShow baseShow = (BaseShow) obj;
            n0(0, baseShow);
            this.f73691g0 = baseShow;
            synchronized (this) {
                this.f73839p0 |= 1;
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
            this.f73839p0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0148 A[PHI: r2
      0x0148: PHI (r2v2 long) = (r2v1 long), (r2v8 long) binds: [B:81:0x011b, B:98:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        long j11;
        long j12;
        String str;
        String str2;
        String description;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        String extraInfo;
        String title;
        int contentType;
        synchronized (this) {
            j10 = this.f73839p0;
            this.f73839p0 = 0L;
        }
        BaseShow baseShow = this.f73691g0;
        String str3 = null;
        int i12 = 0;
        if ((99 & j10) != 0) {
            long j13 = j10 & 65;
            if (j13 != 0) {
                if (baseShow != null) {
                    description = baseShow.getDescription();
                    extraInfo = baseShow.getExtraInfo();
                    title = baseShow.getTitle();
                } else {
                    description = null;
                    extraInfo = null;
                    title = null;
                }
                z12 = description == null;
                boolean z13 = extraInfo == null;
                if (j13 != 0) {
                    j10 |= z12 ? 1024L : 512L;
                }
                if ((j10 & 65) != 0) {
                    j10 |= z13 ? 4096L : 2048L;
                }
                i10 = z13 ? 8 : 0;
            } else {
                description = null;
                extraInfo = null;
                title = null;
                i10 = 0;
                z12 = false;
            }
            long j14 = j10 & 67;
            if (j14 != 0) {
                if (baseShow != null) {
                    contentType = baseShow.getContentType();
                    j11 = 0;
                } else {
                    j11 = 0;
                    contentType = 0;
                }
                z10 = contentType == 27;
                if (j14 != 0) {
                    j10 = z10 ? j10 | 65536 : j10 | 32768;
                }
            } else {
                j11 = 0;
                z10 = false;
            }
            long j15 = j10 & 97;
            if (j15 != j11) {
                j12 = 128;
                z11 = (baseShow != null ? baseShow.getContentType() : 0) == 30;
                if (j15 != j11) {
                    j10 = z11 ? j10 | 256 : j10 | 128;
                }
            } else {
                j12 = 128;
                z11 = false;
            }
            str = extraInfo;
            str2 = title;
        } else {
            j11 = 0;
            j12 = 128;
            str = null;
            str2 = null;
            description = null;
            i10 = 0;
            z10 = false;
            z11 = false;
            z12 = false;
        }
        String imageUrlWithEditorialType = ((256 & j10) == j11 || baseShow == null) ? null : baseShow.getImageUrlWithEditorialType(EditorialImageType.SUBSCRIPTION_COVER, EditorialImageType.SUBSCRIPTION_HERO);
        if ((j10 & 65) == j11) {
            description = null;
        } else if (z12) {
            description = "";
        }
        String imageUrl = ((j10 & j12) == j11 || baseShow == null) ? null : baseShow.getImageUrl();
        long j16 = 65536 & j10;
        if (j16 == j11) {
            i11 = 0;
        } else {
            TvEpisode tvEpisode = baseShow != null ? (TvEpisode) baseShow : null;
            n0(1, tvEpisode);
            boolean z14 = (tvEpisode != null ? tvEpisode.getVideoSubType() : null) == TvEpisode.VideoSubType.TRAILER;
            if (j16 != j11) {
                j10 |= z14 ? 16384L : 8192L;
            }
            if (z14) {
                i11 = 4;
            } else {
                i11 = 0;
            }
        }
        long j17 = 97 & j10;
        if (j17 != j11) {
            str3 = z11 ? imageUrlWithEditorialType : imageUrl;
        }
        String str4 = str3;
        long j18 = j10 & 67;
        if (j18 != j11 && z10) {
            i12 = i11;
        }
        int i13 = i12;
        if ((j10 & 65) != j11) {
            e.a(this.f73683Y, str);
            this.f73683Y.setVisibility(i10);
            e.a(this.f73685a0, str2);
            this.f30570k.p().r((ConstraintLayout) this.f73686b0, baseShow);
            this.f73831h0.o0(baseShow);
            this.f73833j0.o0(baseShow);
            AbstractC3407a.a(this.f73834k0, baseShow, null, null, false, false, false, 0, false, false, false);
            e.a(this.f73689e0, description);
        }
        if ((j10 & 64) != j11) {
            this.f73688d0.setOnClickListener(this.f73837n0);
            this.f73834k0.setOnClickListener(this.f73838o0);
            this.f73835l0.setOnClickListener(this.f73836m0);
        }
        if (j17 != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f73832i0, str4, null, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if (j18 != j11) {
            this.f73834k0.setVisibility(i13);
        }
        this.f73831h0.m();
        this.f73833j0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f73839p0 != 0) {
                    return true;
                }
                return this.f73831h0.v() || this.f73833j0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73839p0 = 64L;
        }
        this.f73831h0.x();
        this.f73833j0.x();
        b0();
    }
}
