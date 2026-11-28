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

/* JADX INFO: renamed from: q8.Q9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22151Q9 extends AbstractC22134P9 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: p0 */
    public static final ViewDataBinding.C8869f f72619p0;

    /* JADX INFO: renamed from: q0 */
    public static final SparseIntArray f72620q0;

    /* JADX INFO: renamed from: g0 */
    public final RelativeLayout f72621g0;

    /* JADX INFO: renamed from: h0 */
    public final AbstractC22120Oc f72622h0;

    /* JADX INFO: renamed from: i0 */
    public final CustomImageView f72623i0;

    /* JADX INFO: renamed from: j0 */
    public final CustomTextView f72624j0;

    /* JADX INFO: renamed from: k0 */
    public final CustomTextView f72625k0;

    /* JADX INFO: renamed from: l0 */
    public final ViewOnLongClickListenerC6670c f72626l0;

    /* JADX INFO: renamed from: m0 */
    public final ViewOnClickListenerC6669b f72627m0;

    /* JADX INFO: renamed from: n0 */
    public final ViewOnClickListenerC6669b f72628n0;

    /* JADX INFO: renamed from: o0 */
    public long f72629o0;

    static {
        ViewDataBinding.C8869f c8869f = new ViewDataBinding.C8869f(10);
        f72619p0 = c8869f;
        c8869f.m11700a(2, new String[]{"shows_bookmark_bar"}, new int[]{8}, new int[]{R.layout.shows_bookmark_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72620q0 = sparseIntArray;
        sparseIntArray.put(R.id.list_titlelayout, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22151Q9(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 10, f72619p0, f72620q0);
        ImageView imageView = (ImageView) objArrM11671C[1];
        TintableImageView tintableImageView = (TintableImageView) objArrM11671C[6];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[2];
        super(interfaceC8877f, view, imageView, tintableImageView, frameLayout, (TrackActionButton) objArrM11671C[7]);
        this.f72629o0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f72535X.setTag(null);
        this.f72536Y.setTag(null);
        this.f72537Z.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArrM11671C[0];
        this.f72621g0 = relativeLayout;
        relativeLayout.setTag(null);
        AbstractC22120Oc abstractC22120Oc = (AbstractC22120Oc) objArrM11671C[8];
        this.f72622h0 = abstractC22120Oc;
        if (abstractC22120Oc != null) {
            abstractC22120Oc.f31024l = this;
        }
        CustomImageView customImageView = (CustomImageView) objArrM11671C[3];
        this.f72623i0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[4];
        this.f72624j0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[5];
        this.f72625k0 = customTextView2;
        customTextView2.setTag(null);
        this.f72538a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72626l0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f72627m0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72628n0 = new ViewOnClickListenerC6669b(this, 3);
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
                this.f72629o0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f72629o0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f72540c0;
            int i11 = this.f72541d0;
            BaseShow baseShow = this.f72539b0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, baseShow);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f72540c0;
        int i12 = this.f72541d0;
        BaseShow baseShow2 = this.f72539b0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15846s(i12, view, baseShow2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72540c0;
        int i10 = this.f72541d0;
        BaseShow baseShow = this.f72539b0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, baseShow);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72542e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72629o0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (13 == i10) {
            this.f72543f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72629o0 |= 4;
            }
            notifyPropertyChanged(13);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f72541d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72629o0 |= 8;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            BaseShow baseShow = (BaseShow) obj;
            m11695n0(0, baseShow);
            this.f72539b0 = baseShow;
            synchronized (this) {
                this.f72629o0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f72540c0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72629o0 |= 16;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0038 A[PHI: r2
      0x0038: PHI (r2v1 long) = (r2v0 long), (r2v14 long), (r2v14 long) binds: [B:7:0x001b, B:15:0x0031, B:16:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[PHI: r2
      0x0110: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:59:0x00f8, B:66:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        long j11;
        long j12;
        boolean z10;
        boolean zM15430a;
        boolean z11;
        String imageUrl;
        String str;
        String subTitle;
        int i11;
        boolean zIsExplicit;
        String title;
        int contentType;
        synchronized (this) {
            j10 = this.f72629o0;
            this.f72629o0 = 0L;
        }
        boolean z12 = this.f72542e0;
        boolean z13 = this.f72543f0;
        BaseShow baseShow = this.f72539b0;
        InterfaceC11571R0 interfaceC11571R0 = this.f72540c0;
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
                zM15430a = C10746b.c.m15430a(Integer.valueOf(contentType));
                if (j13 != 0) {
                    j10 |= z11 ? 256L : 128L;
                }
                if ((j10 & 65) != 0) {
                    j10 |= zM15430a ? 66560L : 33280L;
                }
                j11 = 0;
                if (!zM15430a) {
                    dimension = this.f72621g0.getResources().getDimension(R.dimen.padding_20);
                }
            } else {
                j11 = 0;
                zIsExplicit = false;
                zM15430a = false;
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
            zM15430a = false;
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
            boolean zM15414p = C10746b.m15414p(baseShow);
            if (j14 != j11) {
                j10 |= zM15414p ? 4096L : 2048L;
            }
            if (zM15414p) {
                i11 = 0;
            } else {
                i11 = 4;
            }
        } else {
            i11 = 0;
        }
        long j15 = j10 & 65;
        if (j15 != j11) {
            i12 = zM15430a ? i11 : 8;
        }
        if (j15 != j11) {
            this.f72535X.setVisibility(i12);
            C2178f.m3553e(this.f72621g0, dimension);
            this.f72622h0.mo28707o0(baseShow);
            this.f31023k.mo11711p().m28829H(this.f72624j0, baseShow);
            C2177e.m3548a(this.f72624j0, spanned);
            C21972G0.m28629t(this.f72624j0, baseShow);
            C2177e.m3548a(this.f72625k0, str);
            C21972G0.m28632w(this.f72625k0, baseShow);
            C21972G0.m28629t(this.f72625k0, baseShow);
            C22193T1.m28764b(this.f72625k0, z10, str);
        }
        if ((64 & j10) != j11) {
            this.f72536Y.setOnClickListener(this.f72628n0);
            this.f72621g0.setOnClickListener(this.f72627m0);
            this.f72621g0.setOnLongClickListener(this.f72626l0);
        }
        if ((j10 & 66) != j11) {
            this.f72536Y.setVisibility(i10);
        }
        if ((j10 & 97) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72623i0, imageUrl, baseShow, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & j12) != j11) {
            AbstractC11598a.m15881a(this.f72538a0, baseShow, null, interfaceC11571R0, z12, z13, false, 0, false, true, false);
        }
        this.f72622h0.m11692m();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                if (this.f72629o0 != 0) {
                    return true;
                }
                return this.f72622h0.mo11696v();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72629o0 = 64L;
        }
        this.f72622h0.mo11697x();
        m11684b0();
    }
}
