package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.ConnectSharedContentImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.g2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22421g2 extends AbstractC22330b1 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: a0 */
    public final ConnectSharedContentImageView f74114a0;

    /* JADX INFO: renamed from: b0 */
    public final ViewOnClickListenerC6669b f74115b0;

    /* JADX INFO: renamed from: c0 */
    public long f74116c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22421g2(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
        this.f74116c0 = -1L;
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        ConnectSharedContentImageView connectSharedContentImageView = (ConnectSharedContentImageView) objArrM11671C[1];
        this.f74114a0 = connectSharedContentImageView;
        connectSharedContentImageView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74115b0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f74116c0 |= 1;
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

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f73593Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74116c0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73594Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74116c0 |= 4;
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
        this.f73592X = collectionItemView;
        synchronized (this) {
            this.f74116c0 |= 1;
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
        synchronized (this) {
            j10 = this.f74116c0;
            this.f74116c0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73592X;
        long j11 = 9 & j10;
        String strM29034H = null;
        float imageAspectRatio = 0.0f;
        if (j11 != 0) {
            if (collectionItemView != null) {
                strM29034H = collectionItemView.getImageUrl();
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            str = strM29034H;
            strM29034H = C22630s2.m29034H(this.f31017d.getContext(), collectionItemView);
        } else {
            str = null;
        }
        if (j11 != 0) {
            this.f74114a0.setAspectRatio(imageAspectRatio);
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f74114a0, str, null, null, null, null, null, null, 0.0f, null);
            if (ViewDataBinding.f31006L >= 4) {
                this.f74114a0.setContentDescription(strM29034H);
            }
        }
        if ((j10 & 8) != 0) {
            this.f74114a0.setOnClickListener(this.f74115b0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74116c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74116c0 = 8L;
        }
        m11684b0();
    }
}
