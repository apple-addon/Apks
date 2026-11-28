package p338q8;

import I2.e;
import U8.b;
import U8.c;
import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC3407a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseShow;
import p199j7.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y7 extends X7 implements c.a, b.a {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final ViewDataBinding.f f71625o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f71626p0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final RelativeLayout f71627g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Oc f71628h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomTextView f71629i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CustomTextView f71630j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final c f71631k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final b f71632l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f71633m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f71634n0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(10);
        f71625o0 = fVar;
        fVar.a(2, new String[]{"shows_bookmark_bar"}, new int[]{8}, new int[]{R.layout.shows_bookmark_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71626p0 = sparseIntArray;
        sparseIntArray.put(R.id.list_titlelayout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Y7(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, f71625o0, f71626p0);
        CustomImageView customImageView = (CustomImageView) objArrC[3];
        ImageView imageView = (ImageView) objArrC[1];
        TintableImageView tintableImageView = (TintableImageView) objArrC[6];
        FrameLayout frameLayout = (FrameLayout) objArrC[2];
        super(fVar, view, customImageView, imageView, tintableImageView, frameLayout, (TrackActionButton) objArrC[7]);
        this.f71634n0 = -1L;
        k(InterfaceC6171w0.class);
        this.f71531X.setTag(null);
        this.f71532Y.setTag(null);
        this.f71533Z.setTag(null);
        this.f71534a0.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f71627g0 = relativeLayout;
        relativeLayout.setTag(null);
        Oc oc2 = (Oc) objArrC[8];
        this.f71628h0 = oc2;
        if (oc2 != null) {
            oc2.l = this;
        }
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        this.f71629i0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[5];
        this.f71630j0 = customTextView2;
        customTextView2.setTag(null);
        this.f71535b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71631k0 = new c(this, 2);
        this.f71632l0 = new b(this, 3);
        this.f71633m0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71634n0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f71634n0 |= 16;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f71537d0;
            int i11 = this.f71538e0;
            BaseShow baseShow = this.f71536c0;
            if (r10 != null) {
                r10.z(i11, view, baseShow);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r11 = this.f71537d0;
        int i12 = this.f71538e0;
        BaseShow baseShow2 = this.f71536c0;
        if (r11 != null) {
            r11.s(i12, view, baseShow2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f71537d0;
        int i10 = this.f71538e0;
        BaseShow baseShow = this.f71536c0;
        if (r10 != null) {
            return r10.s(i10, view, baseShow);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f71539f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71634n0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71538e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71634n0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            BaseShow baseShow = (BaseShow) obj;
            n0(0, baseShow);
            this.f71536c0 = baseShow;
            synchronized (this) {
                this.f71634n0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71537d0 = (R0) obj;
        synchronized (this) {
            this.f71634n0 |= 8;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035 A[PHI: r2
      0x0035: PHI (r2v1 long) = (r2v0 long), (r2v14 long), (r2v14 long) binds: [B:7:0x0019, B:15:0x002e, B:16:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0108 A[PHI: r2
      0x0108: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:58:0x00f0, B:65:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        boolean zIsExplicit;
        boolean z10;
        boolean zA;
        String str;
        String imageUrl;
        String subTitle;
        int i11;
        BaseShow baseShow;
        float f10;
        String title;
        int contentType;
        synchronized (this) {
            j10 = this.f71634n0;
            this.f71634n0 = 0L;
        }
        boolean z11 = this.f71539f0;
        BaseShow baseShow2 = this.f71536c0;
        R0 r10 = this.f71537d0;
        int i12 = 0;
        if ((j10 & 43) == 0) {
            i10 = 0;
        } else {
            if ((j10 & 34) != 0) {
                j10 |= z11 ? 8192L : 4096L;
            }
            if ((j10 & 34) == 0 || !z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        float dimension = 0.0f;
        Spanned spannedFromHtml = null;
        if ((59 & j10) != 0) {
            long j12 = j10 & 33;
            if (j12 != 0) {
                if (baseShow2 != null) {
                    zIsExplicit = baseShow2.isExplicit();
                    title = baseShow2.getTitle();
                    subTitle = baseShow2.getSubTitle();
                    contentType = baseShow2.getContentType();
                } else {
                    zIsExplicit = false;
                    contentType = 0;
                    title = null;
                    subTitle = null;
                }
                z10 = subTitle == null;
                zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(contentType));
                if (j12 != 0) {
                    j10 |= z10 ? 128L : 64L;
                }
                if ((j10 & 33) != 0) {
                    j10 |= zA ? 33280L : 16640L;
                }
                if (!zA) {
                    dimension = this.f71627g0.getResources().getDimension(R.dimen.padding_20);
                }
            } else {
                zIsExplicit = false;
                zA = false;
                z10 = false;
                title = null;
                subTitle = null;
            }
            if ((j10 & 49) == 0 || baseShow2 == null) {
                j11 = 0;
                imageUrl = null;
            } else {
                imageUrl = baseShow2.getImageUrl();
                j11 = 0;
            }
            str = title;
        } else {
            j11 = 0;
            zIsExplicit = false;
            z10 = false;
            zA = false;
            str = null;
            imageUrl = null;
            subTitle = null;
        }
        if ((j10 & 33) != j11) {
            if (z10) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        }
        Spanned spanned = spannedFromHtml;
        long j13 = j10 & 512;
        if (j13 != j11) {
            boolean zP = com.apple.android.music.collection.mediaapi.controller.b.p(baseShow2);
            if (j13 != j11) {
                j10 |= zP ? 2048L : 1024L;
            }
            if (zP) {
                i11 = 0;
            } else {
                i11 = 4;
            }
        } else {
            i11 = 0;
        }
        long j14 = 33 & j10;
        if (j14 != j11) {
            if (!zA) {
                i11 = 8;
            }
            i12 = i11;
        }
        if ((49 & j10) != j11) {
            float f11 = dimension;
            baseShow = baseShow2;
            f10 = f11;
            G0.m((InterfaceC6171w0) this.f30570k, this.f71531X, imageUrl, baseShow, a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            float f12 = dimension;
            baseShow = baseShow2;
            f10 = f12;
        }
        if (j14 != j11) {
            this.f71532Y.setVisibility(i12);
            I2.f.e(this.f71627g0, f10);
            this.f71628h0.o0(baseShow);
            e.a(this.f71629i0, str);
            G0.w(this.f71629i0, baseShow);
            G0.t(this.f71629i0, baseShow);
            T1.b(this.f71629i0, zIsExplicit, str);
            this.f30570k.p().H(this.f71630j0, baseShow);
            e.a(this.f71630j0, spanned);
            G0.t(this.f71630j0, baseShow);
        }
        if ((32 & j10) != j11) {
            this.f71533Z.setOnClickListener(this.f71632l0);
            this.f71627g0.setOnClickListener(this.f71633m0);
            this.f71627g0.setOnLongClickListener(this.f71631k0);
        }
        if ((j10 & 34) != j11) {
            this.f71533Z.setVisibility(i10);
        }
        if ((j10 & 43) != j11) {
            AbstractC3407a.a(this.f71535b0, baseShow, null, r10, z11, false, false, 0, false, true, false);
        }
        this.f71628h0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f71634n0 != 0) {
                    return true;
                }
                return this.f71628h0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71634n0 = 32L;
        }
        this.f71628h0.x();
        b0();
    }
}
