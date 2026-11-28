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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q9 extends P9 implements c.a, b.a {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final ViewDataBinding.f f70911p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final SparseIntArray f70912q0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final RelativeLayout f70913g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Oc f70914h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final CustomImageView f70915i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final CustomTextView f70916j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final CustomTextView f70917k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final c f70918l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final b f70919m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final b f70920n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f70921o0;

    static {
        ViewDataBinding.f fVar = new ViewDataBinding.f(10);
        f70911p0 = fVar;
        fVar.a(2, new String[]{"shows_bookmark_bar"}, new int[]{8}, new int[]{R.layout.shows_bookmark_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70912q0 = sparseIntArray;
        sparseIntArray.put(R.id.list_titlelayout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Q9(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 10, f70911p0, f70912q0);
        ImageView imageView = (ImageView) objArrC[1];
        TintableImageView tintableImageView = (TintableImageView) objArrC[6];
        FrameLayout frameLayout = (FrameLayout) objArrC[2];
        super(fVar, view, imageView, tintableImageView, frameLayout, (TrackActionButton) objArrC[7]);
        this.f70921o0 = -1L;
        k(InterfaceC6171w0.class);
        this.f70827X.setTag(null);
        this.f70828Y.setTag(null);
        this.f70829Z.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrC[0];
        this.f70913g0 = relativeLayout;
        relativeLayout.setTag(null);
        Oc oc2 = (Oc) objArrC[8];
        this.f70914h0 = oc2;
        if (oc2 != null) {
            oc2.l = this;
        }
        CustomImageView customImageView = (CustomImageView) objArrC[3];
        this.f70915i0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrC[4];
        this.f70916j0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrC[5];
        this.f70917k0 = customTextView2;
        customTextView2.setTag(null);
        this.f70830a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f70918l0 = new c(this, 2);
        this.f70919m0 = new b(this, 1);
        this.f70920n0 = new b(this, 3);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f70921o0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f70921o0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            R0 r10 = this.f70832c0;
            int i11 = this.f70833d0;
            BaseShow baseShow = this.f70831b0;
            if (r10 != null) {
                r10.z(i11, view, baseShow);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        R0 r11 = this.f70832c0;
        int i12 = this.f70833d0;
        BaseShow baseShow2 = this.f70831b0;
        if (r11 != null) {
            r11.s(i12, view, baseShow2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        R0 r10 = this.f70832c0;
        int i10 = this.f70833d0;
        BaseShow baseShow = this.f70831b0;
        if (r10 != null) {
            return r10.s(i10, view, baseShow);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (219 == i10) {
            this.f70834e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70921o0 |= 2;
            }
            notifyPropertyChanged(219);
            b0();
            return true;
        }
        if (13 == i10) {
            this.f70835f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70921o0 |= 4;
            }
            notifyPropertyChanged(13);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f70833d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f70921o0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (92 == i10) {
            BaseShow baseShow = (BaseShow) obj;
            n0(0, baseShow);
            this.f70831b0 = baseShow;
            synchronized (this) {
                this.f70921o0 |= 1;
            }
            notifyPropertyChanged(92);
            b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f70832c0 = (R0) obj;
        synchronized (this) {
            this.f70921o0 |= 16;
        }
        notifyPropertyChanged(95);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038 A[PHI: r2
      0x0038: PHI (r2v1 long) = (r2v0 long), (r2v14 long), (r2v14 long) binds: [B:7:0x001b, B:15:0x0031, B:16:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[PHI: r2
      0x0110: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:59:0x00f8, B:66:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        long j11;
        long j12;
        boolean z10;
        boolean zA;
        boolean z11;
        String imageUrl;
        String str;
        String subTitle;
        int i11;
        boolean zIsExplicit;
        String title;
        int contentType;
        synchronized (this) {
            j10 = this.f70921o0;
            this.f70921o0 = 0L;
        }
        boolean z12 = this.f70834e0;
        boolean z13 = this.f70835f0;
        BaseShow baseShow = this.f70831b0;
        R0 r10 = this.f70832c0;
        int i12 = 0;
        if ((j10 & 87) == 0) {
            i10 = 0;
        } else {
            if ((j10 & 66) != 0) {
                j10 |= z12 ? 16384L : 8192L;
            }
            if ((j10 & 66) == 0 || !z12) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        float dimension = 0.0f;
        Spanned spannedFromHtml = null;
        if ((j10 & 119) != 0) {
            long j13 = j10 & 65;
            if (j13 != 0) {
                if (baseShow != null) {
                    zIsExplicit = baseShow.isExplicit();
                    title = baseShow.getTitle();
                    subTitle = baseShow.getSubTitle();
                    contentType = baseShow.getContentType();
                } else {
                    zIsExplicit = false;
                    contentType = 0;
                    title = null;
                    subTitle = null;
                }
                z11 = subTitle == null;
                zA = com.apple.android.music.collection.mediaapi.controller.b.c.a(Integer.valueOf(contentType));
                if (j13 != 0) {
                    j10 |= z11 ? 256L : 128L;
                }
                if ((j10 & 65) != 0) {
                    j10 |= zA ? 66560L : 33280L;
                }
                j11 = 0;
                if (!zA) {
                    dimension = this.f70913g0.getResources().getDimension(R.dimen.padding_20);
                }
            } else {
                j11 = 0;
                zIsExplicit = false;
                zA = false;
                z11 = false;
                title = null;
                subTitle = null;
            }
            imageUrl = ((j10 & 97) == j11 || baseShow == null) ? null : baseShow.getImageUrl();
            z10 = zIsExplicit;
            str = title;
            j12 = 87;
        } else {
            j11 = 0;
            j12 = 87;
            z10 = false;
            zA = false;
            z11 = false;
            dimension = 0.0f;
            imageUrl = null;
            str = null;
            subTitle = null;
        }
        if ((j10 & 65) != j11) {
            if (z11) {
                subTitle = "";
            }
            spannedFromHtml = Html.fromHtml(subTitle);
        }
        Spanned spanned = spannedFromHtml;
        long j14 = j10 & 1024;
        if (j14 != j11) {
            boolean zP = com.apple.android.music.collection.mediaapi.controller.b.p(baseShow);
            if (j14 != j11) {
                j10 |= zP ? 4096L : 2048L;
            }
            if (zP) {
                i11 = 0;
            } else {
                i11 = 4;
            }
        } else {
            i11 = 0;
        }
        long j15 = j10 & 65;
        if (j15 != j11) {
            i12 = zA ? i11 : 8;
        }
        if (j15 != j11) {
            this.f70827X.setVisibility(i12);
            I2.f.e(this.f70913g0, dimension);
            this.f70914h0.o0(baseShow);
            this.f30570k.p().H(this.f70916j0, baseShow);
            e.a(this.f70916j0, spanned);
            G0.t(this.f70916j0, baseShow);
            e.a(this.f70917k0, str);
            G0.w(this.f70917k0, baseShow);
            G0.t(this.f70917k0, baseShow);
            T1.b(this.f70917k0, z10, str);
        }
        if ((64 & j10) != j11) {
            this.f70828Y.setOnClickListener(this.f70920n0);
            this.f70913g0.setOnClickListener(this.f70919m0);
            this.f70913g0.setOnLongClickListener(this.f70918l0);
        }
        if ((j10 & 66) != j11) {
            this.f70828Y.setVisibility(i10);
        }
        if ((j10 & 97) != j11) {
            G0.m((InterfaceC6171w0) this.f30570k, this.f70915i0, imageUrl, baseShow, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & j12) != j11) {
            AbstractC3407a.a(this.f70830a0, baseShow, null, r10, z12, z13, false, 0, false, true, false);
        }
        this.f70914h0.m();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                if (this.f70921o0 != 0) {
                    return true;
                }
                return this.f70914h0.v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70921o0 = 64L;
        }
        this.f70914h0.x();
        b0();
    }
}
