package p829q8;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.navigation.NavigationView;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import kotlin.Unit;
import p173I2.C2177e;
import p173I2.C2178f;
import p427U8.ViewOnClickListenerC6669b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: q8.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22208U extends AbstractC22174S implements ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: r0 */
    public static final SparseIntArray f72920r0;

    /* JADX INFO: renamed from: p0 */
    public final ViewOnClickListenerC6669b f72921p0;

    /* JADX INFO: renamed from: q0 */
    public long f72922q0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72920r0 = sparseIntArray;
        sparseIntArray.put(R.id.main_container, 6);
        sparseIntArray.put(R.id.blur_target, 7);
        sparseIntArray.put(R.id.content_container, 8);
        sparseIntArray.put(R.id.nav_host_fragment_activity_main, 9);
        sparseIntArray.put(R.id.top_and_bottom_gradients, 10);
        sparseIntArray.put(R.id.dialogs_host, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22208U(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 12, null, f72920r0);
        BlurTarget blurTarget = (BlurTarget) objArrM11671C[7];
        super(interfaceC8877f, view, blurTarget, (ComposeView) objArrM11671C[11], (BlurView) objArrM11671C[3], (ConstraintLayout) objArrM11671C[5], (DrawerLayout) objArrM11671C[0], (NavigationView) objArrM11671C[4], (View) objArrM11671C[6], (CustomTextView) objArrM11671C[2], (Toolbar) objArrM11671C[1], (FragmentContainerView) objArrM11671C[9], (ComposeView) objArrM11671C[10]);
        this.f72922q0 = -1L;
        this.f72757Z.setTag(null);
        this.f72758a0.setTag(null);
        this.f72759b0.setTag(null);
        this.f72760c0.setTag(null);
        this.f72762e0.setTag(null);
        this.f72763f0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72921p0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72922q0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72922q0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72922q0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72922q0 |= 8;
            }
            return true;
        }
        if (i10 == 4) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f72922q0 |= 16;
            }
            return true;
        }
        if (i10 != 5) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72922q0 |= 32;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        InterfaceC21233l<View, Unit> interfaceC21233l = this.f72772o0;
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (4 == i10) {
            mo28738p0((AbstractC9138H) obj);
            return true;
        }
        if (6 == i10) {
            mo28740r0((AbstractC9138H) obj);
            return true;
        }
        if (5 == i10) {
            mo28739q0((AbstractC9138H) obj);
            return true;
        }
        if (145 == i10) {
            mo28741s0((InterfaceC21233l) obj);
            return true;
        }
        if (297 == i10) {
            mo28742t0((AbstractC9138H) obj);
            return true;
        }
        if (418 == i10) {
            mo28743u0((AbstractC9138H) obj);
            return true;
        }
        if (3 != i10) {
            return false;
        }
        mo28737o0((AbstractC9138H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float fM11673c0;
        int iM11674e0;
        int iM11674e1;
        int iM11674e2;
        synchronized (this) {
            j10 = this.f72922q0;
            this.f72922q0 = 0L;
        }
        AbstractC9138H<String> abstractC9138H = this.f72770m0;
        AbstractC9138H<Float> abstractC9138H2 = this.f72768k0;
        AbstractC9138H<Integer> abstractC9138H3 = this.f72769l0;
        AbstractC9138H<Integer> abstractC9138H4 = this.f72767j0;
        AbstractC9138H<Integer> abstractC9138H5 = this.f72766i0;
        AbstractC9138H<Float> abstractC9138H6 = this.f72771n0;
        long j11 = 129 & j10;
        String value = (j11 == 0 || abstractC9138H == null) ? null : abstractC9138H.getValue();
        long j12 = 130 & j10;
        float fM11673c1 = 0.0f;
        if (j12 != 0) {
            fM11673c0 = ViewDataBinding.m11673c0(abstractC9138H2 != null ? abstractC9138H2.getValue() : null);
        } else {
            fM11673c0 = 0.0f;
        }
        long j13 = 132 & j10;
        if (j13 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H3 != null ? abstractC9138H3.getValue() : null);
        } else {
            iM11674e0 = 0;
        }
        long j14 = j10 & 136;
        if (j14 != 0) {
            iM11674e1 = ViewDataBinding.m11674e0(abstractC9138H4 != null ? abstractC9138H4.getValue() : null);
        } else {
            iM11674e1 = 0;
        }
        long j15 = j10 & 144;
        if (j15 != 0) {
            iM11674e2 = ViewDataBinding.m11674e0(abstractC9138H5 != null ? abstractC9138H5.getValue() : null);
        } else {
            iM11674e2 = 0;
        }
        long j16 = j10 & 160;
        if (j16 != 0) {
            fM11673c1 = ViewDataBinding.m11673c0(abstractC9138H6 != null ? abstractC9138H6.getValue() : null);
        }
        if ((j10 & 128) != 0) {
            if (ViewDataBinding.f31006L >= 21) {
                this.f72757Z.setClipToOutline(true);
            }
            this.f72758a0.setOnClickListener(this.f72921p0);
            DrawerLayout drawerLayout = this.f72759b0;
            drawerLayout.setScrimColor(ViewDataBinding.m11677p(drawerLayout, R.color.black_alpha_20));
        }
        if (j14 != 0) {
            C2178f.m3551c(this.f72760c0, iM11674e1);
        }
        if (j16 != 0) {
            this.f72762e0.setTextSize(0, fM11673c1);
        }
        if (j12 != 0 && ViewDataBinding.f31006L >= 11) {
            this.f72762e0.setTranslationY(fM11673c0);
        }
        if (j11 != 0) {
            C2177e.m3548a(this.f72762e0, value);
        }
        if (j13 != 0) {
            this.f72762e0.setTextColor(iM11674e0);
        }
        if (j15 != 0) {
            C2178f.m3554f(this.f72763f0, iM11674e2);
        }
    }

    @Override // p829q8.AbstractC22174S
    /* JADX INFO: renamed from: o0 */
    public final void mo28737o0(AbstractC9138H<Float> abstractC9138H) {
        m11693m0(5, abstractC9138H);
        this.f72771n0 = abstractC9138H;
        synchronized (this) {
            this.f72922q0 |= 32;
        }
        notifyPropertyChanged(3);
        m11684b0();
    }

    @Override // p829q8.AbstractC22174S
    /* JADX INFO: renamed from: p0 */
    public final void mo28738p0(AbstractC9138H<String> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f72770m0 = abstractC9138H;
        synchronized (this) {
            this.f72922q0 |= 1;
        }
        notifyPropertyChanged(4);
        m11684b0();
    }

    @Override // p829q8.AbstractC22174S
    /* JADX INFO: renamed from: q0 */
    public final void mo28739q0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(2, abstractC9138H);
        this.f72769l0 = abstractC9138H;
        synchronized (this) {
            this.f72922q0 |= 4;
        }
        notifyPropertyChanged(5);
        m11684b0();
    }

    @Override // p829q8.AbstractC22174S
    /* JADX INFO: renamed from: r0 */
    public final void mo28740r0(AbstractC9138H<Float> abstractC9138H) {
        m11693m0(1, abstractC9138H);
        this.f72768k0 = abstractC9138H;
        synchronized (this) {
            this.f72922q0 |= 2;
        }
        notifyPropertyChanged(6);
        m11684b0();
    }

    @Override // p829q8.AbstractC22174S
    /* JADX INFO: renamed from: s0 */
    public final void mo28741s0(InterfaceC21233l<View, Unit> interfaceC21233l) {
        this.f72772o0 = interfaceC21233l;
        synchronized (this) {
            this.f72922q0 |= 64;
        }
        notifyPropertyChanged(C13449BR.footerAction);
        m11684b0();
    }

    @Override // p829q8.AbstractC22174S
    /* JADX INFO: renamed from: t0 */
    public final void mo28742t0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(3, abstractC9138H);
        this.f72767j0 = abstractC9138H;
        synchronized (this) {
            this.f72922q0 |= 8;
        }
        notifyPropertyChanged(C13449BR.navBarHeight);
        m11684b0();
    }

    @Override // p829q8.AbstractC22174S
    /* JADX INFO: renamed from: u0 */
    public final void mo28743u0(AbstractC9138H<Integer> abstractC9138H) {
        m11693m0(4, abstractC9138H);
        this.f72766i0 = abstractC9138H;
        synchronized (this) {
            this.f72922q0 |= 16;
        }
        notifyPropertyChanged(C13449BR.statusBarHeight);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72922q0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72922q0 = 128L;
        }
        m11684b0();
    }
}
