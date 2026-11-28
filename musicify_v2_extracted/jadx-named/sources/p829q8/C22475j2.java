package p829q8;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.CollectionItemView;
import p427U8.ViewOnClickListenerC6669b;

/* JADX INFO: renamed from: q8.j2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22475j2 extends AbstractC22330b1 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: a0 */
    public final FrameLayout f74397a0;

    /* JADX INFO: renamed from: b0 */
    public final ViewOnClickListenerC6669b f74398b0;

    /* JADX INFO: renamed from: c0 */
    public long f74399c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22475j2(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f74399c0 = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        this.f74397a0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74398b0 = new ViewOnClickListenerC6669b(this, 1);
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
            this.f74399c0 |= 1;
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
                this.f74399c0 |= 2;
            }
            notifyPropertyChanged(95);
            m11684b0();
            return true;
        }
        if (336 == i10) {
            this.f73594Z = ((Integer) obj).intValue();
            synchronized (this) {
                this.f74399c0 |= 4;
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
            this.f74399c0 |= 1;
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
            j10 = this.f74399c0;
            this.f74399c0 = 0L;
        }
        if ((j10 & 8) != 0) {
            this.f74397a0.setOnClickListener(this.f74398b0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74399c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74399c0 = 8L;
        }
        m11684b0();
    }
}
