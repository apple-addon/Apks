package p829q8;

import android.text.Html;
import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.TrackActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.TintableImageView;
import com.apple.android.music.model.BaseShow;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Y7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22284Y7 extends AbstractC22267X7 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: o0 */
    public static final ViewDataBinding.C8869f f73333o0;

    /* JADX INFO: renamed from: p0 */
    public static final SparseIntArray f73334p0;

    /* JADX INFO: renamed from: g0 */
    public final RelativeLayout f73335g0;

    /* JADX INFO: renamed from: h0 */
    public final AbstractC22120Oc f73336h0;

    /* JADX INFO: renamed from: i0 */
    public final CustomTextView f73337i0;

    /* JADX INFO: renamed from: j0 */
    public final CustomTextView f73338j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnLongClickListenerC6670c f73339k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnClickListenerC6669b f73340l0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnClickListenerC6669b f73341m0;

    /* JADX INFO: renamed from: n0 */
    public long f73342n0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(10);
        f73333o0 = c8869f;
        c8869f.m11700a(2, new String[]{"shows_bookmark_bar"}, new int[]{8}, new int[]{R.layout.shows_bookmark_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73334p0 = sparseIntArray;
        sparseIntArray.put(R.id.list_titlelayout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22284Y7(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, f73333o0, f73334p0);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[3];
        ImageView imageView = (ImageView) objArrM11671C[1];
        TintableImageView tintableImageView = (TintableImageView) objArrM11671C[6];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[2];
        super(interfaceC8877f, view, customImageView, imageView, tintableImageView, frameLayout, (TrackActionButton) objArrM11671C[7]);
        this.f73342n0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f73239X.setTag(null);
        this.f73240Y.setTag(null);
        this.f73241Z.setTag(null);
        this.f73242a0.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f73335g0 = relativeLayout;
        relativeLayout.setTag(null);
        AbstractC22120Oc abstractC22120Oc = (AbstractC22120Oc) objArrM11671C[8];
        this.f73336h0 = abstractC22120Oc;
        if (abstractC22120Oc != null) {
            abstractC22120Oc.f31024l = this;
        }
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        this.f73337i0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[5];
        this.f73338j0 = customTextView2;
        customTextView2.setTag(null);
        this.f73243b0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73339k0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f73340l0 = new ViewOnClickListenerC6669b(this, 3);
        this.f73341m0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f73342n0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f73342n0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f73245d0;
            int i11 = this.f73246e0;
            BaseShow baseShow = this.f73244c0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, baseShow);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f73245d0;
        int i12 = this.f73246e0;
        BaseShow baseShow2 = this.f73244c0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15846s(i12, view, baseShow2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73245d0;
        int i10 = this.f73246e0;
        BaseShow baseShow = this.f73244c0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, baseShow);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f73247f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f73342n0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73246e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73342n0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            BaseShow baseShow = (BaseShow) obj;
            m11695n0(0, baseShow);
            this.f73244c0 = baseShow;
            synchronized (this) {
                this.f73342n0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f73245d0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f73342n0 |= 8;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035 A[PHI: r2
      0x0035: PHI (r2v1 long) = (r2v0 long), (r2v14 long), (r2v14 long) binds: [B:7:0x0019, B:15:0x002e, B:16:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0108 A[PHI: r2
      0x0108: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:58:0x00f0, B:65:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        boolean zIsExplicit;
        boolean z10;
        boolean zM15430a;
        String str;
        String imageUrl;
        String subTitle;
        int i11;
        BaseShow baseShow;
        float f10;
        String title;
        int contentType;
        synchronized (this) {
            j10 = this.f73342n0;
            this.f73342n0 = 0L;
        }
        boolean z11 = this.f73247f0;
        BaseShow baseShow2 = this.f73244c0;
        InterfaceC11571R0 interfaceC11571R0 = this.f73245d0;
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
                zM15430a = C10746b.c.m15430a(Integer.valueOf(contentType));
                if (j12 != 0) {
                    j10 |= z10 ? 128L : 64L;
                }
                if ((j10 & 33) != 0) {
                    j10 |= zM15430a ? 33280L : 16640L;
                }
                if (!zM15430a) {
                    dimension = this.f73335g0.getResources().getDimension(R.dimen.padding_20);
                }
            } else {
                zIsExplicit = false;
                zM15430a = false;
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
            zM15430a = false;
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
            boolean zM15414p = C10746b.m15414p(baseShow2);
            if (j13 != j11) {
                j10 |= zM15414p ? 2048L : 1024L;
            }
            if (zM15414p) {
                i11 = 0;
            } else {
                i11 = 4;
            }
        } else {
            i11 = 0;
        }
        long j14 = 33 & j10;
        if (j14 != j11) {
            if (!zM15430a) {
                i11 = 8;
            }
            i12 = i11;
        }
        if ((49 & j10) != j11) {
            float f11 = dimension;
            baseShow = baseShow2;
            f10 = f11;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73239X, imageUrl, baseShow, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            float f12 = dimension;
            baseShow = baseShow2;
            f10 = f12;
        }
        if (j14 != j11) {
            this.f73240Y.setVisibility(i12);
            C2178f.m3553e(this.f73335g0, f10);
            this.f73336h0.mo28707o0(baseShow);
            C2177e.m3548a(this.f73337i0, str);
            C21972G0.m28632w(this.f73337i0, baseShow);
            C21972G0.m28629t(this.f73337i0, baseShow);
            C22193T1.m28764b(this.f73337i0, zIsExplicit, str);
            this.f31023k.mo11711p().m28829H(this.f73338j0, baseShow);
            C2177e.m3548a(this.f73338j0, spanned);
            C21972G0.m28629t(this.f73338j0, baseShow);
        }
        if ((32 & j10) != j11) {
            this.f73241Z.setOnClickListener(this.f73340l0);
            this.f73335g0.setOnClickListener(this.f73341m0);
            this.f73335g0.setOnLongClickListener(this.f73339k0);
        }
        if ((j10 & 34) != j11) {
            this.f73241Z.setVisibility(i10);
        }
        if ((j10 & 43) != j11) {
            AbstractC11598a.m15881a(this.f73243b0, baseShow, null, interfaceC11571R0, z11, false, false, 0, false, true, false);
        }
        this.f73336h0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f73342n0 != 0) {
                    return true;
                }
                return this.f73336h0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73342n0 = 32L;
        }
        this.f73336h0.mo11697x();
        m11684b0();
    }
}
