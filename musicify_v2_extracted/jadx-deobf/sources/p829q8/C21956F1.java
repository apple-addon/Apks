package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21956F1 extends AbstractC21939E1 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: f0 */
    public static final SparseIntArray f71610f0;

    /* JADX INFO: renamed from: c0 */
    public final ViewOnClickListenerC6669b f71611c0;

    /* JADX INFO: renamed from: d0 */
    public final ViewOnLongClickListenerC6670c f71612d0;

    /* JADX INFO: renamed from: e0 */
    public long f71613e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71610f0 = sparseIntArray;
        sparseIntArray.put(R.id.divider, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C21956F1(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, f71610f0);
        super(interfaceC8877f, view, (View) objArrM11671C[2], (CustomTextView) objArrM11671C[1]);
        this.f71613e0 = -1L;
        ((CustomTextView) this.f71539X).setTag(null);
        ((FrameLayout) objArrM11671C[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71611c0 = new ViewOnClickListenerC6669b(this, 1);
        this.f71612d0 = new ViewOnLongClickListenerC6670c(this, 2);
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
                this.f71613e0 |= 1;
            }
            return true;
        }
        if (i11 != 441) {
            return false;
        }
        synchronized (this) {
            this.f71613e0 |= 16;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC11571R0 interfaceC11571R0 = (InterfaceC11571R0) this.f71540Y;
        int i11 = this.f71541Z;
        CollectionItemView collectionItemView = (CollectionItemView) this.f71543b0;
        if (interfaceC11571R0 != null) {
            interfaceC11571R0.mo2737z(i11, view, collectionItemView);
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
        if (95 == i10) {
            this.f71540Y = (InterfaceC11571R0) obj;
            synchronized (this) {
                this.f71613e0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (219 == i10) {
            ((Boolean) obj).getClass();
            return true;
        }
        if (336 == i10) {
            this.f71541Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71613e0 |= 8;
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
        this.f71543b0 = collectionItemView;
        synchronized (this) {
            this.f71613e0 |= 1;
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
            j10 = this.f71613e0;
            this.f71613e0 = 0L;
        }
        CollectionItemView collectionItemView = (CollectionItemView) this.f71543b0;
        long j11 = 49 & j10;
        String title = (j11 == 0 || collectionItemView == null) ? null : collectionItemView.getTitle();
        if ((j10 & 32) != 0) {
            ((CustomTextView) this.f71539X).setOnClickListener(this.f71611c0);
            ((CustomTextView) this.f71539X).setOnLongClickListener(this.f71612d0);
        }
        if (j11 != 0) {
            C2177e.m3548a((CustomTextView) this.f71539X, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71613e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71613e0 = 32L;
        }
        m11684b0();
    }
}
