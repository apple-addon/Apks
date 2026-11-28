package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.P3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22128P3 extends AbstractC22111O3 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: g0 */
    public final ViewOnClickListenerC6669b f72503g0;

    /* JADX INFO: renamed from: h0 */
    public final ViewOnLongClickListenerC6670c f72504h0;

    /* JADX INFO: renamed from: i0 */
    public final ViewOnClickListenerC6669b f72505i0;

    /* JADX INFO: renamed from: j0 */
    public long f72506j0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22128P3(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (ImageView) objArrM11671C[2], (CustomTextView) objArrM11671C[3], (FrameLayout) objArrM11671C[0]);
        this.f72506j0 = -1L;
        this.f72414X.setTag(null);
        this.f72415Y.setTag(null);
        this.f72416Z.setTag(null);
        this.f72417a0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72503g0 = new ViewOnClickListenerC6669b(this, 1);
        this.f72504h0 = new ViewOnLongClickListenerC6670c(this, 3);
        this.f72505i0 = new ViewOnClickListenerC6669b(this, 2);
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
                this.f72506j0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f72506j0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = this.f72419c0;
            int i11 = this.f72420d0;
            CollectionItemView collectionItemView = this.f72418b0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = this.f72419c0;
        int i12 = this.f72420d0;
        CollectionItemView collectionItemView2 = this.f72418b0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo2737z(i12, view, collectionItemView2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = this.f72419c0;
        int i10 = this.f72420d0;
        CollectionItemView collectionItemView = this.f72418b0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            this.f72421e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72506j0 |= 2;
            }
            notifyPropertyChanged(219);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f72420d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f72506j0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (92 == i10) {
            mo28692o0((CollectionItemView) obj);
            return true;
        }
        if (95 == i10) {
            mo28693p0((InterfaceC11571R0) obj);
            return true;
        }
        if (211 != i10) {
            return false;
        }
        this.f72422f0 = (Boolean) obj;
        synchronized (this) {
            this.f72506j0 |= 16;
        }
        notifyPropertyChanged(C13449BR.isDarkArtwork);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        synchronized (this) {
            j10 = this.f72506j0;
            this.f72506j0 = 0L;
        }
        boolean z10 = this.f72421e0;
        CollectionItemView collectionItemView = this.f72418b0;
        Boolean bool = this.f72422f0;
        long j11 = j10 & 66;
        int i10 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 1280L : 640L;
            }
            dimension = this.f72416Z.getResources().getDimension(z10 ? R.dimen.smaller_margin_0 : R.dimen.endMargin);
            if (!z10) {
                i10 = 8;
            }
        } else {
            dimension = 0.0f;
        }
        long j12 = 97 & j10;
        String title = (j12 == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
        if ((80 & j10) != 0) {
            C22193T1.m28771i(this.f72414X, bool);
            C22193T1.m28772j(this.f72416Z, bool);
            C22193T1.m28769g(this.f72416Z, bool);
            C22193T1.m28769g(this.f72417a0, bool);
        }
        if ((64 & j10) != 0) {
            this.f72415Y.setOnClickListener(this.f72503g0);
            this.f72416Z.setOnClickListener(this.f72505i0);
            this.f72416Z.setOnLongClickListener(this.f72504h0);
        }
        if ((j10 & 66) != 0) {
            this.f72415Y.setVisibility(i10);
            C2178f.m3553e(this.f72416Z, dimension);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f72416Z, title);
        }
    }

    @Override // p829q8.AbstractC22111O3
    /* JADX INFO: renamed from: o0 */
    public final void mo28692o0(CollectionItemView collectionItemView) {
        m11695n0(0, collectionItemView);
        this.f72418b0 = collectionItemView;
        synchronized (this) {
            this.f72506j0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22111O3
    /* JADX INFO: renamed from: p0 */
    public final void mo28693p0(InterfaceC11571R0 interfaceC11571R0) {
        this.f72419c0 = interfaceC11571R0;
        synchronized (this) {
            this.f72506j0 |= 8;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72506j0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72506j0 = 64L;
        }
        m11684b0();
    }
}
