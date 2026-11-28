package p829q8;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.pc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22589pc extends AbstractC21939E1 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: c0 */
    public final ViewOnLongClickListenerC6670c f74921c0;

    /* JADX INFO: renamed from: d0 */
    public final ViewOnClickListenerC6669b f74922d0;

    /* JADX INFO: renamed from: e0 */
    public final ViewOnClickListenerC6669b f74923e0;

    /* JADX INFO: renamed from: f0 */
    public long f74924f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22589pc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (View) objArrM11671C[1], (CustomTextView) objArrM11671C[2]);
        this.f74924f0 = -1L;
        ((ImageView) this.f71542a0).setTag(null);
        ((CustomTextView) this.f71539X).setTag(null);
        ((LinearLayout) objArrM11671C[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74921c0 = new ViewOnLongClickListenerC6670c(this, 3);
        this.f74922d0 = new ViewOnClickListenerC6669b(this, 1);
        this.f74923e0 = new ViewOnClickListenerC6669b(this, 2);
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
                this.f74924f0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f74924f0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f71540Y;
            int i11 = this.f71541Z;
            CollectionItemView collectionItemView = (CollectionItemView) this.f71543b0;
            if (interfaceC11571R0 != null) {
                interfaceC11571R0.mo2737z(i11, view, collectionItemView);
                return;
            }
            return;
        }
        if (i10 != 2) {
            return;
        }
        InterfaceC11571R0 interfaceC11571R1 = (InterfaceC11571R0) this.f71540Y;
        int i12 = this.f71541Z;
        CollectionItemView collectionItemView2 = (CollectionItemView) this.f71543b0;
        if (interfaceC11571R1 != null) {
            interfaceC11571R1.mo2737z(i12, view, collectionItemView2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f71540Y;
        int i10 = this.f71541Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f71543b0;
        if (interfaceC11571R0 != null) {
            return interfaceC11571R0.mo15846s(i10, view, collectionItemView);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (219 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f71541Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74924f0 |= 4;
            }
            notifyPropertyChanged(336);
            m11684b0();
            return true;
        }
        if (95 == i10) {
            this.f71540Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f74924f0 |= 8;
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
        this.f71543b0 = collectionItemView;
        synchronized (this) {
            this.f74924f0 |= 1;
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
            j10 = this.f74924f0;
            this.f74924f0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f71543b0;
        long j11 = 49 & j10;
        String title = null;
        int color = 0;
        if (j11 != 0) {
            title = collectionItemView != null ? collectionItemView.getTitle() : null;
            if ((j10 & 33) != 0) {
                Context context = this.f31017d.getContext();
                int i10 = C22014I8.f71867b;
                color = context.getColor(R.color.label_color);
            }
        }
        if ((32 & j10) != 0) {
            ((ImageView) this.f71542a0).setOnClickListener(this.f74922d0);
            ((CustomTextView) this.f71539X).setOnClickListener(this.f74923e0);
            ((CustomTextView) this.f71539X).setOnLongClickListener(this.f74921c0);
        }
        if (j11 != 0) {
            C2177e.m3548a((CustomTextView) this.f71539X, title);
        }
        if ((j10 & 33) != 0) {
            ((CustomTextView) this.f71539X).setTextColor(color);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74924f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74924f0 = 32L;
        }
        m11684b0();
    }
}
