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

/* JADX INFO: renamed from: q8.e2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22385e2 extends AbstractC22367d2 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: c0 */
    public final FrameLayout f73923c0;

    /* JADX INFO: renamed from: d0 */
    public final CustomTextView f73924d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnLongClickListenerC6670c f73925e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f73926f0;

    /* JADX INFO: renamed from: g0 */
    public long f73927g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22385e2(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomImageView) objArrM11671C[1], (CustomTextView) objArrM11671C[2]);
        this.f73927g0 = -1L;
        this.f73815X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f73923c0 = frameLayout;
        frameLayout.setTag(null);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[3];
        this.f73924d0 = customTextView;
        customTextView.setTag(null);
        this.f73816Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73925e0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f73926f0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f73927g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73927g0 |= 8;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73927g0 |= 16;
            }
            return true;
        }
        if (i11 == 423) {
            synchronized (this) {
                this.f73927g0 |= 32;
            }
            return true;
        }
        if (i11 != 108) {
            return false;
        }
        synchronized (this) {
            this.f73927g0 |= 64;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73818a0;
        int i11 = this.f73819b0;
        CollectionItemView collectionItemView = this.f73817Z;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f73818a0;
        int i10 = this.f73819b0;
        CollectionItemView collectionItemView = this.f73817Z;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f73819b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73927g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f73818a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73927g0 |= 4;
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
        this.f73817Z = collectionItemView;
        synchronized (this) {
            this.f73927g0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        long j11;
        String strM29034H;
        String str;
        String subTitle;
        String imageUrl;
        float f10;
        synchronized (this) {
            j10 = this.f73927g0;
            j11 = 0;
            this.f73927g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73817Z;
        boolean z10 = false;
        String str2 = null;
        float imageAspectRatio = 0.0f;
        if ((249 & j10) != 0) {
            long j12 = j10 & 225;
            if (j12 != 0) {
                subTitle = collectionItemView != null ? collectionItemView.getSubTitle() : null;
                z10 = subTitle == null;
                if (j12 != 0) {
                    j10 = z10 ? j10 | 512 : j10 | 256;
                }
            } else {
                subTitle = null;
            }
            imageUrl = ((j10 & 137) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            String title = ((j10 & 145) == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
            if ((j10 & 129) != 0) {
                strM29034H = C22630s2.m29034H(this.f31017d.getContext(), collectionItemView);
                imageAspectRatio = collectionItemView != null ? collectionItemView.getImageAspectRatio() : 0.0f;
            } else {
                strM29034H = null;
            }
            f10 = imageAspectRatio;
            str = title;
        } else {
            j11 = 0;
            strM29034H = null;
            str = null;
            subTitle = null;
            imageUrl = null;
            f10 = 0.0f;
        }
        String description = ((512 & j10) == j11 || collectionItemView == null) ? null : collectionItemView.getDescription();
        long j13 = j10 & 225;
        if (j13 != j11) {
            str2 = z10 ? description : subTitle;
        }
        String str3 = str2;
        if ((129 & j10) != j11) {
            this.f73815X.setAspectRatio(f10);
            if (ViewDataBinding.f31006L >= 4) {
                this.f73923c0.setContentDescription(strM29034H);
            }
        }
        if ((j10 & 137) != j11) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73815X, imageUrl, null, null, null, null, null, null, 0.0f, null);
        }
        if ((128 & j10) != j11) {
            this.f73923c0.setOnClickListener(this.f73926f0);
            this.f73923c0.setOnLongClickListener(this.f73925e0);
        }
        if (j13 != j11) {
            C2177e.m3548a(this.f73924d0, str3);
        }
        if ((j10 & 145) != j11) {
            C2177e.m3548a(this.f73816Y, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73927g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73927g0 = 128L;
        }
        m11684b0();
    }
}
