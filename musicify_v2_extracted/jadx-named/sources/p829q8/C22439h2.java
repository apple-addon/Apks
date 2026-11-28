package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.h2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22439h2 extends AbstractC22330b1 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f74214a0;

    /* JADX INFO: renamed from: b0 */
    public final CustomImageView f74215b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f74216c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f74217d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f74218e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnLongClickListenerC6670c f74219f0;

    /* JADX INFO: renamed from: g0 */
    public long f74220g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22439h2(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        this.f74220g0 = -1L;
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f74214a0 = linearLayout;
        linearLayout.setTag(null);
        CustomImageView customImageView = (CustomImageView) objArrM11671C[1];
        this.f74215b0 = customImageView;
        customImageView.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f74216c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f74217d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74218e0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74219f0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f74220g0 |= 1;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f74220g0 |= 8;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f74220g0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73593Y;
        int i11 = this.f73594Z;
        CollectionItemView collectionItemView = this.f73592X;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73593Y;
        int i10 = this.f73594Z;
        CollectionItemView collectionItemView = this.f73592X;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73594Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74220g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f73593Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74220g0 |= 4;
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
        this.f73592X = collectionItemView;
        synchronized (this) {
            this.f74220g0 |= 1;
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
        String str2;
        float f10;
        String imageUrl;
        String str3;
        String strM29034H;
        float imageAspectRatio;
        synchronized (this) {
            j10 = this.f74220g0;
            this.f74220g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73592X;
        String title = null;
        if ((57 & j10) != 0) {
            String subTitle = ((j10 & 49) == 0 || collectionItemView == null) ? null : collectionItemView.getSubTitle();
            if ((j10 & 33) != 0) {
                if (collectionItemView != null) {
                    imageUrl = collectionItemView.getImageUrl();
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                } else {
                    imageAspectRatio = 0.0f;
                    imageUrl = null;
                }
                strM29034H = C22630s2.m29034H(this.f31017d.getContext(), collectionItemView);
            } else {
                strM29034H = null;
                imageAspectRatio = 0.0f;
                imageUrl = null;
            }
            if ((j10 & 41) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            float f11 = imageAspectRatio;
            str2 = subTitle;
            str = title;
            title = strM29034H;
            f10 = f11;
        } else {
            str = null;
            str2 = null;
            f10 = 0.0f;
            imageUrl = null;
        }
        if ((33 & j10) != 0) {
            if (ViewDataBinding.f31006L >= 4) {
                this.f74214a0.setContentDescription(title);
            }
            this.f74215b0.setAspectRatio(f10);
            str3 = str2;
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74215b0, imageUrl, collectionItemView, null, null, null, null, null, 0.0f, null);
        } else {
            str3 = str2;
        }
        if ((32 & j10) != r4) {
            this.f74214a0.setOnClickListener(this.f74218e0);
            this.f74214a0.setOnLongClickListener(this.f74219f0);
        }
        if ((j10 & 41) != r4) {
            C2177e.m3548a(this.f74216c0, str);
        }
        if ((j10 & 49) != 0) {
            C2177e.m3548a(this.f74217d0, str3);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74220g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74220g0 = 32L;
        }
        m11684b0();
    }
}
