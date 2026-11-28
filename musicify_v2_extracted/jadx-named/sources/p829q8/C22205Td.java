package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.Td */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22205Td extends AbstractC22367d2 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: c0 */
    public final LinearLayout f72904c0;

    /* JADX INFO: renamed from: d0 */
    public final ViewOnClickListenerC6669b f72905d0;

    /* JADX INFO: renamed from: e0 */
    public long f72906e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22205Td(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomImageView) objArrM11671C[2], (CustomTextView) objArrM11671C[3]);
        this.f72906e0 = -1L;
        ((RelativeLayout) objArrM11671C[0]).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[1];
        this.f72904c0 = linearLayout;
        linearLayout.setTag(null);
        this.f73815X.setTag(null);
        this.f73816Y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72905d0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f72906e0 |= 1;
            }
            return true;
        }
        if (i11 != 190) {
            return false;
        }
        synchronized (this) {
            this.f72906e0 |= 8;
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

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f73818a0 = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f72906e0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73819b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72906e0 |= 4;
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
        this.f73817Z = collectionItemView;
        synchronized (this) {
            this.f72906e0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        String imageUrl;
        String string;
        synchronized (this) {
            j10 = this.f72906e0;
            this.f72906e0 = 0L;
        }
        CollectionItemView collectionItemView = this.f73817Z;
        long j11 = 25 & j10;
        String str = null;
        if (j11 != 0) {
            if ((j10 & 17) != 0) {
                string = this.f73816Y.getResources().getString(R.string.social_connect_with, collectionItemView != null ? collectionItemView.getTitle() : null);
            } else {
                string = null;
            }
            imageUrl = collectionItemView != null ? collectionItemView.getImageUrl() : null;
            str = string;
        } else {
            imageUrl = null;
        }
        if ((16 & j10) != 0) {
            this.f72904c0.setOnClickListener(this.f72905d0);
        }
        if (j11 != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, this.f73815X, imageUrl, null, null, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 17) != 0) {
            C2177e.m3548a(this.f73816Y, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72906e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72906e0 = 16L;
        }
        m11684b0();
    }
}
