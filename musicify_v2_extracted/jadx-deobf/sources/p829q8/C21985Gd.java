package p829q8;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.databinding.C8889p;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.Gd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21985Gd extends AbstractC21968Fd implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: m0 */
    public static final SparseIntArray f71741m0;

    /* JADX INFO: renamed from: h0 */
    public final FrameLayout f71742h0;

    /* JADX INFO: renamed from: i0 */
    public final CustomTextView f71743i0;

    /* JADX INFO: renamed from: j0 */
    public final CustomTextView f71744j0;

    /* JADX INFO: renamed from: k0 */
    public final ViewOnClickListenerC6669b f71745k0;

    /* JADX INFO: renamed from: l0 */
    public long f71746l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71741m0 = sparseIntArray;
        sparseIntArray.put(R.id.list_checkbox, 1);
        sparseIntArray.put(R.id.divider, 6);
        sparseIntArray.put(R.id.text_layout, 7);
    }

    public C21985Gd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 8, null, f71741m0);
        View view2 = (View) objArrM11671C[6];
        CustomImageView customImageView = (CustomImageView) objArrM11671C[2];
        C8889p c8889p = new C8889p((ViewStub) objArrM11671C[1]);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[5];
        super(interfaceC8877f, view, view2, customImageView, c8889p, customTextView);
        this.f71746l0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f71653Y.setTag(null);
        this.f71654Z.f31052e = this;
        this.f71655a0.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f71742h0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f71743i0 = customTextView2;
        customTextView2.setTag(null);
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[4];
        this.f71744j0 = customTextView3;
        customTextView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71745k0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f71746l0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71746l0 |= 64;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71746l0 |= 128;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f71746l0 |= 256;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f71746l0 |= 512;
            }
            return true;
        }
        if (i11 != 370) {
            return false;
        }
        synchronized (this) {
            this.f71746l0 |= 1024;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f71657c0;
        int i11 = this.f71658d0;
        CollectionItemView collectionItemView = this.f71656b0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f71660f0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71746l0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f71658d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71746l0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (45 == i10) {
            this.f71661g0 = (InterfaceC22696w0) obj;
            return true;
        }
        if (233 == i10) {
            this.f71659e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f71746l0 |= 16;
            }
            notifyPropertyChanged(C13449BR.isItemSelected);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f71656b0 = collectionItemView;
            synchronized (this) {
                this.f71746l0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71657c0 = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f71746l0 |= 32;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        int i10;
        Drawable drawable;
        String str;
        String str2;
        String str3;
        float f10;
        int i11;
        boolean z10;
        boolean z11;
        boolean zIsExplicit;
        int i12;
        String str4;
        Drawable drawableM28652H;
        boolean z12;
        int i13;
        boolean zM28654J;
        String title;
        synchronized (this) {
            j10 = this.f71746l0;
            j11 = 0;
            this.f71746l0 = 0L;
        }
        boolean z13 = this.f71660f0;
        int i14 = this.f71658d0;
        boolean z14 = this.f71659e0;
        CollectionItemView collectionItemView = this.f71656b0;
        InterfaceC11571R0 interfaceC11571R0 = this.f71657c0;
        if ((j10 & 2050) != 0) {
            int i15 = C22014I8.f71867b;
            if (z13) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        } else {
            i10 = 0;
        }
        String imageUrl = null;
        float f11 = 0.0f;
        if ((4033 & j10) != 0) {
            String subTitle = ((j10 & 2561) == 0 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            long j12 = j10 & 2049;
            if (j12 != 0) {
                int iM28653I = C22014I8.m28653I(collectionItemView);
                zM28654J = C22014I8.m28654J(collectionItemView);
                drawableM28652H = C22014I8.m28652H(this.f31017d.getContext(), collectionItemView);
                int contentType = collectionItemView.getContentType();
                float imageAspectRatio = collectionItemView.getImageAspectRatio();
                z12 = contentType == 6;
                if (j12 != 0) {
                    j10 |= z12 ? 8192L : 4096L;
                }
                i13 = iM28653I;
                f11 = imageAspectRatio;
            } else {
                drawableM28652H = null;
                z12 = false;
                i13 = 0;
                zM28654J = false;
            }
            String secondarySubTitle = ((j10 & 3073) == j11 || collectionItemView == null) ? null : collectionItemView.getSecondarySubTitle();
            if ((j10 & 2433) == j11 || collectionItemView == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 2113) != j11 && collectionItemView != null) {
                imageUrl = collectionItemView.getImageUrl();
            }
            str3 = subTitle;
            str = secondarySubTitle;
            str2 = title;
            drawable = drawableM28652H;
            i11 = i13;
            z11 = z12;
            z10 = zM28654J;
            f10 = f11;
        } else {
            j11 = 0;
            drawable = null;
            str = null;
            str2 = null;
            str3 = null;
            f10 = 0.0f;
            i11 = 0;
            z10 = false;
            z11 = false;
            zIsExplicit = false;
        }
        long j13 = j10 & 2080;
        if ((j10 & 2049) != j11) {
            this.f71653Y.setAspectRatio(f10);
            this.f71653Y.setCircularImage(z11);
            if (this.f71654Z.m11719a()) {
                this.f71654Z.f31049b.mo11688j0(75, collectionItemView);
            }
            this.f71742h0.setForeground(drawable);
            C2178f.m3550b(this.f71742h0, this.f71745k0, z10);
            this.f71743i0.setMaxLines(i11);
            C21972G0.m28632w(this.f71743i0, collectionItemView);
            this.f71661g0.mo11711p().mo15909s(this.f71743i0, collectionItemView);
            C21972G0.m28629t(this.f71743i0, collectionItemView);
            this.f71661g0.mo11711p().m28829H(this.f71744j0, collectionItemView);
            C21972G0.m28629t(this.f71744j0, collectionItemView);
            this.f71661g0.mo11711p().mo24262m(this.f71744j0, collectionItemView);
        }
        if ((j10 & 2113) != j11) {
            i12 = i10;
            C21972G0.m28622m(this.f71661g0, this.f71653Y, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        } else {
            i12 = i10;
        }
        if (j13 != j11 && this.f71654Z.m11719a()) {
            this.f71654Z.f31049b.mo11688j0(95, interfaceC11571R0);
        }
        if ((j10 & 2050) != j11) {
            if (this.f71654Z.m11719a()) {
                this.f71654Z.f31049b.mo11688j0(219, Boolean.valueOf(z13));
            }
            if (this.f71654Z.m11719a()) {
                this.f71654Z.f31049b.mo11688j0(77, Integer.valueOf(i12));
            }
            if (!this.f71654Z.m11719a()) {
                this.f71654Z.f31048a.setVisibility(i12);
            }
        }
        if ((2052 & j10) != j11 && this.f71654Z.m11719a()) {
            this.f71654Z.f31049b.mo11688j0(76, Integer.valueOf(i14));
        }
        if ((2064 & j10) != j11 && this.f71654Z.m11719a()) {
            this.f71654Z.f31049b.mo11688j0(C13449BR.isItemSelected, Boolean.valueOf(z14));
        }
        if ((j10 & 3073) != j11) {
            C2177e.m3548a(this.f71655a0, str);
        }
        if ((2177 & j10) != j11) {
            str4 = str2;
            C2177e.m3548a(this.f71743i0, str4);
        } else {
            str4 = str2;
        }
        if ((j10 & 2433) != j11) {
            C22193T1.m28764b(this.f71743i0, zIsExplicit, str4);
        }
        if ((j10 & 2561) != j11) {
            C2177e.m3548a(this.f71744j0, str3);
        }
        ViewDataBinding viewDataBinding = this.f71654Z.f31049b;
        if (viewDataBinding != null) {
            viewDataBinding.m11692m();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71746l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71746l0 = 2048L;
        }
        m11684b0();
    }
}
