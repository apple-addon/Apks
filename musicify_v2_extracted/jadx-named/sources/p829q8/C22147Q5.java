package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.EnumC12444i0;
import com.apple.android.music.R;
import com.apple.android.music.common.AbstractC11598a;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.PageHeaderActionButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.Q5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22147Q5 extends AbstractC22593q implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: e0 */
    public final CustomImageView f72587e0;

    /* JADX INFO: renamed from: f0 */
    public final PageHeaderActionButton f72588f0;

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f72589g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnClickListenerC6669b f72590h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnLongClickListenerC6670c f72591i0;

    /* JADX INFO: renamed from: j0 */
    public long f72592j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22147Q5(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 6, null, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[2], (CustomTextView) objArrM11671C[4], (CustomTextView) objArrM11671C[3]);
        this.f72592j0 = -1L;
        m11689k(InterfaceC22696w0.class);
        ((LinearLayout) this.f74934X).setTag(null);
        ((CustomTextView) this.f74937a0).setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f72587e0 = customImageView;
        customImageView.setTag(null);
        PageHeaderActionButton pageHeaderActionButton = (PageHeaderActionButton) objArrM11671C[5];
        this.f72588f0 = pageHeaderActionButton;
        pageHeaderActionButton.setTag(null);
        ((CustomTextView) this.f74938b0).setTag(null);
        ((CustomTextView) this.f74939c0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72589g0 = new ViewOnClickListenerC6669b(this, 2);
        this.f72590h0 = new ViewOnClickListenerC6669b(this, 3);
        this.f72591i0 = new ViewOnLongClickListenerC6670c(this, 1);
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
                this.f72592j0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f72592j0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72592j0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f72592j0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 2) {
            InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f74936Z;
            CollectionItemView collectionItemView = (CollectionItemView) this.f74935Y;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(0, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = (InterfaceC11571R0) this.f74936Z;
        CollectionItemView collectionItemView2 = (CollectionItemView) this.f74935Y;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15847t(view, collectionItemView2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f74936Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f74935Y;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(0, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (45 == i10) {
            this.f74940d0 = (InterfaceC22696w0) obj;
            synchronized (this) {
                this.f72592j0 |= 2;
            }
            notifyPropertyChanged(45);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f74935Y = collectionItemView;
            synchronized (this) {
                this.f72592j0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f74936Z = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f72592j0 |= 4;
        }
        notifyPropertyChanged(95);
        m11684b0();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        boolean zIsExplicit;
        String str;
        float f10;
        EnumC12444i0 enumC12444i0;
        String title;
        int contentType;
        Object imageUrl;
        synchronized (this) {
            j10 = this.f72592j0;
            j11 = 0;
            this.f72592j0 = 0L;
        }
        InterfaceC22696w0 interfaceC22696w0 = (InterfaceC22696w0) this.f74940d0;
        CollectionItemView collectionItemView = (CollectionItemView) this.f74935Y;
        Object obj = null;
        float imageAspectRatio = 0.0f;
        if ((123 & j10) != 0) {
            if ((j10 & 113) == 0 || collectionItemView == null) {
                zIsExplicit = false;
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            if ((j10 & 65) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            long j12 = j10 & 73;
            if (j12 != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    contentType = collectionItemView.getContentType();
                } else {
                    contentType = 0;
                    imageUrl = null;
                }
                boolean z10 = contentType == 12;
                if (j12 != 0) {
                    j10 |= z10 ? 256L : 128L;
                }
                obj = z10 ? EnumC12444i0.SQUARE : null;
                f10 = imageAspectRatio;
                str = title;
                enumC12444i0 = obj;
                obj = imageUrl;
            } else {
                j11 = 0;
                f10 = imageAspectRatio;
                str = title;
                enumC12444i0 = 0;
            }
        } else {
            j11 = 0;
            zIsExplicit = false;
            str = null;
            f10 = 0.0f;
            enumC12444i0 = 0;
        }
        if ((64 & j10) != j11) {
            ((LinearLayout) this.f74934X).setOnLongClickListener(this.f72591i0);
            ((LinearLayout) this.f74934X).setOnClickListener(this.f72589g0);
            this.f72588f0.setOnClickListener(this.f72590h0);
        }
        if ((j10 & 65) != j11) {
            ((InterfaceC22696w0) this.f74940d0).mo11711p().m28832L((CustomTextView) this.f74937a0, collectionItemView);
            this.f72587e0.setAspectRatio(f10);
            C21972G0.m28629t((CustomTextView) this.f74938b0, collectionItemView);
            ((InterfaceC22696w0) this.f74940d0).mo11711p();
            ((InterfaceC22696w0) this.f74940d0).mo11711p().mo18848d((CustomTextView) this.f74938b0, collectionItemView, false);
            C21972G0.m28632w((CustomTextView) this.f74939c0, collectionItemView);
            C21972G0.m28629t((CustomTextView) this.f74939c0, collectionItemView);
        }
        if ((j10 & 73) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f74940d0, this.f72587e0, obj, collectionItemView, null, enumC12444i0, null, null, null, 0.0f, null);
        }
        if ((67 & j10) != j11) {
            AbstractC11598a.m15881a(this.f72588f0, collectionItemView, interfaceC22696w0, null, false, false, false, 0, false, false, false);
        }
        if ((81 & j10) != j11) {
            C2177e.m3548a((CustomTextView) this.f74939c0, str);
        }
        if ((j10 & 113) != j11) {
            C22193T1.m28764b((CustomTextView) this.f74939c0, zIsExplicit, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72592j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72592j0 = 64L;
        }
        m11684b0();
    }
}
