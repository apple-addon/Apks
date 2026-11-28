package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.EditorialImageType;
import com.apple.android.music.utils.C15564i;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Sc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22187Sc extends AbstractC22182S7 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: c0 */
    public final FrameLayout f72822c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomImageView f72823d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f72824e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnLongClickListenerC6670c f72825f0;

    /* JADX INFO: renamed from: g0 */
    public long f72826g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22187Sc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[2]);
        this.f72826g0 = -1L;
        ((CustomTextView) this.f72795b0).setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f72822c0 = frameLayout;
        frameLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f72823d0 = customImageView;
        customImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72824e0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72825f0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f72826g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72826g0 |= 16;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f72826g0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72792Y;
        int i11 = this.f72793Z;
        CollectionItemView collectionItemView = this.f72791X;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72792Y;
        int i10 = this.f72793Z;
        CollectionItemView collectionItemView = this.f72791X;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (224 == i10) {
            this.f72794a0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72826g0 |= 2;
            }
            notifyPropertyChanged(224);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f72793Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72826g0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f72792Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f72826g0 |= 8;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f72791X = collectionItemView;
        synchronized (this) {
            this.f72826g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String imageUrlWithEditorialType;
        String str;
        boolean z10;
        synchronized (this) {
            j10 = this.f72826g0;
            this.f72826g0 = 0L;
        }
        boolean z11 = this.f72794a0;
        CollectionItemView collectionItemView = this.f72791X;
        long j11 = 115 & j10;
        String title = null;
        boolean zIsExplicit = false;
        if (j11 != 0) {
            imageUrlWithEditorialType = ((j10 & 65) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrlWithEditorialType(EditorialImageType.BROWSE_COVER);
            if (collectionItemView != null) {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
        } else {
            imageUrlWithEditorialType = null;
        }
        if ((81 & j10) != 0) {
            C2177e.m3548a((CustomTextView) this.f72795b0, title);
        }
        if ((65 & j10) != 0) {
            C21972G0.m28629t((CustomTextView) this.f72795b0, collectionItemView);
            str = title;
            z10 = zIsExplicit;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f72823d0, imageUrlWithEditorialType, collectionItemView, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        } else {
            str = title;
            z10 = zIsExplicit;
        }
        if ((j10 & 64) != 0) {
            if (ViewDataBinding.f31006L >= 14) {
                CustomTextView customTextView = (CustomTextView) this.f72795b0;
                this.f31017d.getContext();
                customTextView.setAllCaps(C15564i.m19422e());
            }
            this.f72822c0.setOnClickListener(this.f72824e0);
            this.f72822c0.setOnLongClickListener(this.f72825f0);
        }
        if (j11 != 0) {
            C22193T1.m28763a((CustomTextView) this.f72795b0, z10, z11, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72826g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72826g0 = 64L;
        }
        m11684b0();
    }
}
