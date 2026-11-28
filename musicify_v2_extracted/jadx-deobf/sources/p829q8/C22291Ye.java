package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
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
import p709j7.EnumC19326a;

/* JADX INFO: renamed from: q8.Ye */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22291Ye extends AbstractC22511l2 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: h0 */
    public static final SparseIntArray f73364h0;

    /* JADX INFO: renamed from: d0 */
    public final LinearLayout f73365d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f73366e0;

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f73367f0;

    /* JADX INFO: renamed from: g0 */
    public long f73368g0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73364h0 = sparseIntArray;
        sparseIntArray.put(R.id.header_main_layout, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22291Ye(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 5, null, f73364h0);
        super(interfaceC8877f, view, (ImageView) objArrM11671C[2], (CustomImageView) objArrM11671C[1], (CustomTextView) objArrM11671C[3]);
        this.f73368g0 = -1L;
        ((ImageView) this.f74544X).setTag(null);
        ((CustomImageView) this.f74547a0).setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f73365d0 = linearLayout;
        linearLayout.setTag(null);
        ((CustomTextView) this.f74548b0).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73366e0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73367f0 = new ViewOnClickListenerC6669b(this, 2);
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
                this.f73368g0 |= 1;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73368g0 |= 8;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f73368g0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f74545Y;
            int i11 = this.f74546Z;
            CollectionItemView collectionItemView = this.f74549c0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f74545Y;
        CollectionItemView collectionItemView2 = this.f74549c0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo15840b(view, collectionItemView2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f74546Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f73368g0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74545Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f73368g0 |= 4;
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
        this.f74549c0 = collectionItemView;
        synchronized (this) {
            this.f73368g0 |= 1;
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
            j10 = this.f73368g0;
            this.f73368g0 = 0L;
        }
        CollectionItemView collectionItemView = this.f74549c0;
        String title = null;
        float imageAspectRatio = 0.0f;
        if ((57 & j10) != 0) {
            String imageUrl = ((j10 & 41) == 0 || collectionItemView == null) ? null : collectionItemView.getImageUrl();
            if ((j10 & 49) != 0 && collectionItemView != null) {
                title = collectionItemView.getTitle();
            }
            if ((j10 & 33) != 0 && collectionItemView != null) {
                imageAspectRatio = collectionItemView.getImageAspectRatio();
            }
            str = imageUrl;
        } else {
            str = null;
        }
        if ((32 & j10) != 0) {
            ((ImageView) this.f74544X).setOnClickListener(this.f73367f0);
            this.f73365d0.setOnClickListener(this.f73366e0);
        }
        if ((j10 & 33) != 0) {
            ((CustomImageView) this.f74547a0).setAspectRatio(imageAspectRatio);
        }
        if ((j10 & 41) != 0) {
            C21972G0.m28622m((InterfaceC22696w0) this.f31023k, (CustomImageView) this.f74547a0, str, null, EnumC19326a.SPECIFIC_RECTANGLE, null, null, null, null, 0.0f, null);
        }
        if ((j10 & 49) != 0) {
            C2177e.m3548a((CustomTextView) this.f74548b0, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73368g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73368g0 = 32L;
        }
        m11684b0();
    }
}
