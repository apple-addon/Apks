package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.oc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22572oc extends AbstractC22511l2 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: d0 */
    public final ViewOnClickListenerC6669b f74858d0;

    /* JADX INFO: renamed from: e0 */
    public long f74859e0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22572oc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[2], (LinearLayout) objArrM11671C[0], (CustomTextButton) objArrM11671C[1]);
        this.f74859e0 = -1L;
        m11689k(InterfaceC22696w0.class);
        this.f74547a0.setTag(null);
        ((LinearLayout) this.f74548b0).setTag(null);
        ((CustomTextButton) this.f74544X).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74858d0 = new ViewOnClickListenerC6669b(this, 1);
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
                this.f74859e0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f74859e0 |= 8;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = this.f74545Y;
        int i11 = this.f74546Z;
        CollectionItemView collectionItemView = this.f74549c0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (336 == i10) {
            this.f74546Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74859e0 |= 2;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f74545Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74859e0 |= 4;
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
            this.f74859e0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74859e0;
            this.f74859e0 = 0L;
        }
        int i10 = this.f74546Z;
        CollectionItemView collectionItemView = this.f74549c0;
        int i11 = 0;
        String title = null;
        if ((j10 & 25) != 0) {
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            long j11 = j10 & 17;
            if (j11 != 0) {
                boolean zIsDividerVisible = collectionItemView != null ? collectionItemView.isDividerVisible() : false;
                if (j11 != 0) {
                    j10 |= zIsDividerVisible ? 64L : 32L;
                }
                if (!zIsDividerVisible) {
                    i11 = 8;
                }
            }
        }
        if ((j10 & 17) != 0) {
            this.f74547a0.setVisibility(i11);
        }
        if ((16 & j10) != 0) {
            ((LinearLayout) this.f74548b0).setOnClickListener(this.f74858d0);
        }
        if ((18 & j10) != 0) {
            C22245W2 c22245w2Mo11711p = this.f31023k.mo11711p();
            LinearLayout linearLayout = (LinearLayout) this.f74548b0;
            c22245w2Mo11711p.mo17205u(linearLayout, linearLayout.getResources().getDimension(R.dimen.endMargin), ((LinearLayout) this.f74548b0).getResources().getDimension(R.dimen.endMargin), null, i10);
        }
        if ((j10 & 25) != 0) {
            C2177e.m3548a((CustomTextButton) this.f74544X, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74859e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74859e0 = 16L;
        }
        m11684b0();
    }
}
