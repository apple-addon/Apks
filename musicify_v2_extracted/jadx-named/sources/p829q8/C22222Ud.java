package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.Ud */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22222Ud extends AbstractC22567o7 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: b0 */
    public final CustomTextView f72973b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f72974c0;

    /* JADX INFO: renamed from: d0 */
    public final ViewOnClickListenerC6669b f72975d0;

    /* JADX INFO: renamed from: e0 */
    public long f72976e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22222Ud(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomTextButton) objArrM11671C[3]);
        this.f72976e0 = -1L;
        ((CustomTextButton) this.f74833a0).setTag(null);
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[1];
        this.f72973b0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[2];
        this.f72974c0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72975d0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f72976e0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f72976e0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f72976e0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74831Y;
        int i11 = this.f74832Z;
        CollectionItemView collectionItemView = this.f74830X;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f74831Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f72976e0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f74832Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72976e0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        m11695n0(0, collectionItemView);
        this.f74830X = collectionItemView;
        synchronized (this) {
            this.f72976e0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String str;
        String subTitle;
        String label;
        synchronized (this) {
            j10 = this.f72976e0;
            this.f72976e0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74830X;
        String title = null;
        boolean zIsHiddenOnSocialProfile = false;
        if ((57 & j10) != 0) {
            if ((j10 & 33) == 0 || collectionItemView == null) {
                label = null;
            } else {
                label = collectionItemView.getLabel();
                zIsHiddenOnSocialProfile = collectionItemView.isHiddenOnSocialProfile();
            }
            subTitle = ((j10 & 49) == 0 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            if ((j10 & 41) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            str = title;
            title = label;
        } else {
            str = null;
            subTitle = null;
        }
        if ((j10 & 32) != 0) {
            ((CustomTextButton) this.f74833a0).setOnClickListener(this.f72975d0);
        }
        if ((j10 & 33) != r4) {
            C2177e.m3548a((CustomTextButton) this.f74833a0, title);
            ((CustomTextButton) this.f74833a0).setEnabled(zIsHiddenOnSocialProfile);
        }
        if ((j10 & 41) != r4) {
            C2177e.m3548a(this.f72973b0, str);
        }
        if ((j10 & 49) != 0) {
            C2177e.m3548a(this.f72974c0, subTitle);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72976e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72976e0 = 32L;
        }
        m11684b0();
    }
}
