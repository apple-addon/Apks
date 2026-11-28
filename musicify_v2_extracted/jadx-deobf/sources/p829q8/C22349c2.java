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
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.c2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22349c2 extends AbstractC22454i implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: b0 */
    public final FrameLayout f73677b0;

    /* JADX INFO: renamed from: c0 */
    public final CustomTextView f73678c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f73679d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnLongClickListenerC6670c f73680e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f73681f0;

    /* JADX INFO: renamed from: g0 */
    public long f73682g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22349c2(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomImageView) objArrM11671C[1]);
        this.f73682g0 = -1L;
        this.f74278X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f73677b0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f73678c0 = customTextView;
        customTextView.setTag(null);
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[3];
        this.f73679d0 = customTextView2;
        customTextView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73680e0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f73681f0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f73682g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73682g0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73682g0 |= 16;
            }
            return true;
        }
        if (i11 == 137) {
            synchronized (this) {
                this.f73682g0 |= 32;
            }
            return true;
        }
        if (i11 != 423) {
            return false;
        }
        synchronized (this) {
            this.f73682g0 |= 64;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74280Z;
        int i11 = this.f74281a0;
        CollectionItemView collectionItemView = this.f74279Y;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74280Z;
        int i10 = this.f74281a0;
        CollectionItemView collectionItemView = this.f74279Y;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f74281a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73682g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            CollectionItemView collectionItemView = (CollectionItemView) obj;
            m11695n0(0, collectionItemView);
            this.f74279Y = collectionItemView;
            synchronized (this) {
                this.f73682g0 |= 1;
            }
            notifyPropertyChanged(92);
            m11684b0();
            return true;
        }
        if (95 != i10) {
            return false;
        }
        this.f74280Z = (InterfaceC11571R0) obj;
        synchronized (this) {
            this.f73682g0 |= 4;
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
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        float f10;
        long j12;
        long j13;
        String subTitle;
        String title;
        synchronized (this) {
            j10 = this.f73682g0;
            this.f73682g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74279Y;
        boolean zIsExplicit = false;
        String strM29034H = null;
        float imageAspectRatio = 0.0f;
        if ((249 & j10) != 0) {
            long j14 = j10 & 193;
            if (j14 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                boolean z10 = subTitle != null;
                if (j14 != 0) {
                    j10 |= z10 ? 512L : 256L;
                }
                i10 = z10 ? 0 : 8;
            } else {
                i10 = 0;
                subTitle = null;
            }
            if ((j10 & 177) == 0 || collectionItemView == null) {
                title = null;
            } else {
                zIsExplicit = collectionItemView.isExplicit();
                title = collectionItemView.getTitle();
            }
            String imageUrl = ((j10 & 137) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            if ((j10 & 129) != 0) {
                j11 = 0;
                strM29034H = C22630s2.m29034H(this.f31017d.getContext(), collectionItemView);
                if (collectionItemView != null) {
                    imageAspectRatio = collectionItemView.getImageAspectRatio();
                }
            } else {
                j11 = 0;
            }
            str = strM29034H;
            str2 = title;
            str3 = imageUrl;
            f10 = imageAspectRatio;
            j12 = 129;
            str4 = subTitle;
        } else {
            j11 = 0;
            i10 = 0;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            f10 = 0.0f;
            j12 = 129;
        }
        if ((j10 & j12) != j11) {
            j13 = 137;
            this.f74278X.setAspectRatio(f10);
            C21972G0.m28632w(this.f73678c0, collectionItemView);
            C21972G0.m28629t(this.f73678c0, collectionItemView);
            if (ViewDataBinding.f31006L >= 4) {
                this.f73677b0.setContentDescription(str);
            }
        } else {
            j13 = 137;
        }
        if ((j10 & j13) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74278X, str3, null, EnumC19326a.BOUNDED_BOX, null, null, null, null, 0.0f, null);
        }
        if ((128 & j10) != j11) {
            this.f73677b0.setOnClickListener(this.f73681f0);
            this.f73677b0.setOnLongClickListener(this.f73680e0);
        }
        if ((145 & j10) != j11) {
            C2177e.m3548a(this.f73678c0, str2);
        }
        if ((j10 & 177) != j11) {
            C22193T1.m28764b(this.f73678c0, zIsExplicit, str2);
        }
        if ((j10 & 193) != j11) {
            C2177e.m3548a(this.f73679d0, str4);
            this.f73679d0.setVisibility(i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73682g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73682g0 = 128L;
        }
        m11684b0();
    }
}
