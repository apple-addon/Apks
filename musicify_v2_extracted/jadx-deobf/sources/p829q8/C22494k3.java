package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p173I2.C2177e;
import p427U8.ViewOnClickListenerC6669b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: q8.k3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22494k3 extends AbstractC22476j3 implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: f0 */
    public final ViewOnClickListenerC6669b f74480f0;

    /* JADX INFO: renamed from: g0 */
    public long f74481g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22494k3(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 3, null, null);
        super(interfaceC8877f, view, (Toolbar) objArrM11671C[1], (ConstraintLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[2]);
        this.f74481g0 = -1L;
        this.f74400X.setTag(null);
        this.f74401Y.setTag(null);
        this.f74402Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f74480f0 = new ViewOnClickListenerC6669b(this, 1);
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
            this.f74481g0 |= 1;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC21233l<View, Unit> interfaceC21233l = this.f74405c0;
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (288 == i10) {
            mo28944p0((InterfaceC21233l) obj);
            return true;
        }
        if (261 == i10) {
            mo28943o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (418 == i10) {
            mo28946r0((AbstractC9138H) obj);
            return true;
        }
        if (289 == i10) {
            mo28945q0((Drawable) obj);
            return true;
        }
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a A[PHI: r0
      0x002a: PHI (r0v2 long) = (r0v1 long), (r0v6 long) binds: [B:6:0x0017, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f74481g0;
            this.f74481g0 = 0L;
        }
        boolean z10 = this.f74407e0;
        AbstractC9138H<Integer> abstractC9138H = this.f74403a0;
        Drawable drawable = this.f74404b0;
        String str = this.f74406d0;
        long j11 = j10 & 36;
        int iM11674e0 = 0;
        if (j11 == 0) {
            i10 = 0;
        } else {
            if (j11 != 0) {
                j10 |= z10 ? 128L : 64L;
            }
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = 33 & j10;
        if (j12 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? abstractC9138H.getValue() : null);
        }
        long j13 = 48 & j10;
        if ((40 & j10) != 0) {
            this.f74400X.setNavigationIcon(drawable);
        }
        if ((32 & j10) != 0) {
            this.f74400X.setNavigationOnClickListener(this.f74480f0);
        }
        if (j12 != 0) {
            C21972G0.m28603A(this.f74401Y, iM11674e0, 0.0f);
        }
        if (j13 != 0) {
            C2177e.m3548a(this.f74402Z, str);
        }
        if ((j10 & 36) != 0) {
            this.f74402Z.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22476j3
    /* JADX INFO: renamed from: o0 */
    public final void mo28943o0(boolean z10) {
        this.f74407e0 = z10;
        synchronized (this) {
            this.f74481g0 |= 4;
        }
        notifyPropertyChanged(C13449BR.isTitleVisible);
        m11684b0();
    }

    @Override // p829q8.AbstractC22476j3
    /* JADX INFO: renamed from: p0 */
    public final void mo28944p0(InterfaceC21233l<View, Unit> interfaceC21233l) {
        this.f74405c0 = interfaceC21233l;
        synchronized (this) {
            this.f74481g0 |= 2;
        }
        notifyPropertyChanged(C13449BR.menuAction);
        m11684b0();
    }

    @Override // p829q8.AbstractC22476j3
    /* JADX INFO: renamed from: q0 */
    public final void mo28945q0(Drawable drawable) {
        this.f74404b0 = drawable;
        synchronized (this) {
            this.f74481g0 |= 8;
        }
        notifyPropertyChanged(C13449BR.menuIcon);
        m11684b0();
    }

    @Override // p829q8.AbstractC22476j3
    /* JADX INFO: renamed from: r0 */
    public final void mo28946r0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f74403a0 = abstractC9138H;
        synchronized (this) {
            this.f74481g0 |= 1;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22476j3
    public final void setTitle(String str) {
        this.f74406d0 = str;
        synchronized (this) {
            this.f74481g0 |= 16;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74481g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74481g0 = 32L;
        }
        m11684b0();
    }
}
