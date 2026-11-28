package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.Z3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22297Z3 extends AbstractC21939E1 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f73389c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomImageView f73390d0;

    /* JADX INFO: renamed from: e0 */
    public final CustomTextView f73391e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f73392f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnLongClickListenerC6670c f73393g0;

    /* JADX INFO: renamed from: h0 */
    public long f73394h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22297Z3(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[3], (View) objArrM11671C[4]);
        this.f73394h0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((CustomTextView) this.f71539X).setTag(null);
        ((CustomTextView) this.f71542a0).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f73389c0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f73390d0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f73391e0 = customTextView;
        customTextView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73392f0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73393g0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f73394h0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73394h0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73394h0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f73394h0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f71540Y;
        int i11 = this.f71541Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f71543b0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f71540Y;
        int i10 = this.f71541Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f71543b0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f71541Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73394h0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f71543b0 = collectionItemView;
            synchronized (this) {
                this.f73394h0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f71540Y = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f73394h0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        String str;
        long j12;
        boolean zIsExplicit;
        int i10;
        EnumC12444i0 enumC12444i0;
        String title;
        int contentType;
        synchronized (this) {
            j10 = this.f73394h0;
            j11 = 0;
            this.f73394h0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f71543b0;
        String imageUrl = null;
        float imageAspectRatio = 0.0f;
        if ((121 & j10) != 0) {
            if ((j10 & 65) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            if ((j10 & 113) == 0 || collectionItemView == null) {
                title = null;
                zIsExplicit = false;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            long j13 = j10 & 73;
            if (j13 != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                }
                boolean z10 = contentType == 6;
                if (j13 != 0) {
                    j10 |= z10 ? 256L : 128L;
                }
                if ((j10 & 65) != j11) {
                    j10 |= z10 ? 1024L : 512L;
                }
                EnumC12444i0 enumC12444i1 = z10 ? EnumC12444i0.CIRCLE : EnumC12444i0.SQUARE;
                if ((j10 & 65) != j11) {
                    i10 = z10 ? 8 : 0;
                    enumC12444i0 = enumC12444i1;
                    str = title;
                    j12 = 65;
                } else {
                    enumC12444i0 = enumC12444i1;
                    str = title;
                    j12 = 65;
                    i10 = 0;
                }
            } else {
                j11 = 0;
                i10 = 0;
                str = title;
                j12 = 65;
                enumC12444i0 = null;
            }
        } else {
            j11 = 0;
            str = null;
            j12 = 65;
            zIsExplicit = false;
            i10 = 0;
            enumC12444i0 = null;
        }
        if ((j12 & j10) != j11) {
            ((CustomTextView) this.f71539X).setVisibility(i10);
            this.f31023k.mo11711p().mo18848d((CustomTextView) this.f71539X, collectionItemView, false);
            this.f31023k.mo11711p().m28826E((CustomTextView) this.f71542a0, collectionItemView);
            C21972G0.m28606D((CustomTextView) this.f71542a0, collectionItemView);
            this.f73390d0.setAspectRatio(imageAspectRatio);
            this.f73390d0.setBadgeContentItem(collectionItemView);
            C21972G0.m28632w(this.f73391e0, collectionItemView);
            C21972G0.m28629t(this.f73391e0, collectionItemView);
        }
        if ((64 & j10) != j11) {
            this.f73389c0.setOnClickListener(this.f73392f0);
            this.f73389c0.setOnLongClickListener(this.f73393g0);
        }
        if ((73 & j10) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73390d0, imageUrl, collectionItemView, null, enumC12444i0, null, null, null, 0.0f, null);
        }
        if ((81 & j10) != j11) {
            C2177e.m3548a(this.f73391e0, str);
        }
        if ((j10 & 113) != j11) {
            C22193T1.m28764b(this.f73391e0, zIsExplicit, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73394h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73394h0 = 64L;
        }
        m11684b0();
    }
}
