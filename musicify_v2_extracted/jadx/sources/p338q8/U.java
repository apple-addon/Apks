package p338q8;

import I2.e;
import U8.b;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.google.android.material.navigation.NavigationView;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U extends S implements b.a {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final SparseIntArray f71212r0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final b f71213p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f71214q0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71212r0 = sparseIntArray;
        sparseIntArray.put(R.id.main_container, 6);
        sparseIntArray.put(R.id.blur_target, 7);
        sparseIntArray.put(R.id.content_container, 8);
        sparseIntArray.put(R.id.nav_host_fragment_activity_main, 9);
        sparseIntArray.put(R.id.top_and_bottom_gradients, 10);
        sparseIntArray.put(R.id.dialogs_host, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public U(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 12, null, f71212r0);
        BlurTarget blurTarget = (BlurTarget) objArrC[7];
        super(fVar, view, blurTarget, (ComposeView) objArrC[11], (BlurView) objArrC[3], (ConstraintLayout) objArrC[5], (DrawerLayout) objArrC[0], (NavigationView) objArrC[4], (View) objArrC[6], (CustomTextView) objArrC[2], (Toolbar) objArrC[1], (FragmentContainerView) objArrC[9], (ComposeView) objArrC[10]);
        this.f71214q0 = -1L;
        this.f71049Z.setTag(null);
        this.f71050a0.setTag(null);
        this.f71051b0.setTag(null);
        this.f71052c0.setTag(null);
        this.f71054e0.setTag(null);
        this.f71055f0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71213p0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71214q0 |= 1;
            }
            return true;
        }
        if (i10 == 1) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71214q0 |= 2;
            }
            return true;
        }
        if (i10 == 2) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71214q0 |= 4;
            }
            return true;
        }
        if (i10 == 3) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71214q0 |= 8;
            }
            return true;
        }
        if (i10 == 4) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71214q0 |= 16;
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
            this.f71214q0 |= 32;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        l<View, Unit> lVar = this.f71064o0;
        if (lVar != null) {
            lVar.invoke(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (4 == i10) {
            p0((H) obj);
            return true;
        }
        if (6 == i10) {
            r0((H) obj);
            return true;
        }
        if (5 == i10) {
            q0((H) obj);
            return true;
        }
        if (145 == i10) {
            s0((l) obj);
            return true;
        }
        if (297 == i10) {
            t0((H) obj);
            return true;
        }
        if (418 == i10) {
            u0((H) obj);
            return true;
        }
        if (3 != i10) {
            return false;
        }
        o0((H) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float fC0;
        int iE0;
        int iE1;
        int iE2;
        synchronized (this) {
            j10 = this.f71214q0;
            this.f71214q0 = 0L;
        }
        H<String> h3 = this.f71062m0;
        H<Float> h10 = this.f71060k0;
        H<Integer> h11 = this.f71061l0;
        H<Integer> h12 = this.f71059j0;
        H<Integer> h13 = this.f71058i0;
        H<Float> h14 = this.f71063n0;
        long j11 = 129 & j10;
        String value = (j11 == 0 || h3 == null) ? null : h3.getValue();
        long j12 = 130 & j10;
        float fC1 = 0.0f;
        if (j12 != 0) {
            fC0 = ViewDataBinding.c0(h10 != null ? h10.getValue() : null);
        } else {
            fC0 = 0.0f;
        }
        long j13 = 132 & j10;
        if (j13 != 0) {
            iE0 = ViewDataBinding.e0(h11 != null ? h11.getValue() : null);
        } else {
            iE0 = 0;
        }
        long j14 = j10 & 136;
        if (j14 != 0) {
            iE1 = ViewDataBinding.e0(h12 != null ? h12.getValue() : null);
        } else {
            iE1 = 0;
        }
        long j15 = j10 & 144;
        if (j15 != 0) {
            iE2 = ViewDataBinding.e0(h13 != null ? h13.getValue() : null);
        } else {
            iE2 = 0;
        }
        long j16 = j10 & 160;
        if (j16 != 0) {
            fC1 = ViewDataBinding.c0(h14 != null ? h14.getValue() : null);
        }
        if ((j10 & 128) != 0) {
            if (ViewDataBinding.f30553L >= 21) {
                this.f71049Z.setClipToOutline(true);
            }
            this.f71050a0.setOnClickListener(this.f71213p0);
            DrawerLayout drawerLayout = this.f71051b0;
            drawerLayout.setScrimColor(ViewDataBinding.p(drawerLayout, R.color.black_alpha_20));
        }
        if (j14 != 0) {
            I2.f.c(this.f71052c0, iE1);
        }
        if (j16 != 0) {
            this.f71054e0.setTextSize(0, fC1);
        }
        if (j12 != 0 && ViewDataBinding.f30553L >= 11) {
            this.f71054e0.setTranslationY(fC0);
        }
        if (j11 != 0) {
            e.a(this.f71054e0, value);
        }
        if (j13 != 0) {
            this.f71054e0.setTextColor(iE0);
        }
        if (j15 != 0) {
            I2.f.f(this.f71055f0, iE2);
        }
    }

    @Override // p338q8.S
    public final void o0(H<Float> h3) {
        m0(5, h3);
        this.f71063n0 = h3;
        synchronized (this) {
            this.f71214q0 |= 32;
        }
        notifyPropertyChanged(3);
        b0();
    }

    @Override // p338q8.S
    public final void p0(H<String> h3) {
        m0(0, h3);
        this.f71062m0 = h3;
        synchronized (this) {
            this.f71214q0 |= 1;
        }
        notifyPropertyChanged(4);
        b0();
    }

    @Override // p338q8.S
    public final void q0(H<Integer> h3) {
        m0(2, h3);
        this.f71061l0 = h3;
        synchronized (this) {
            this.f71214q0 |= 4;
        }
        notifyPropertyChanged(5);
        b0();
    }

    @Override // p338q8.S
    public final void r0(H<Float> h3) {
        m0(1, h3);
        this.f71060k0 = h3;
        synchronized (this) {
            this.f71214q0 |= 2;
        }
        notifyPropertyChanged(6);
        b0();
    }

    @Override // p338q8.S
    public final void s0(l<View, Unit> lVar) {
        this.f71064o0 = lVar;
        synchronized (this) {
            this.f71214q0 |= 64;
        }
        notifyPropertyChanged(BR.footerAction);
        b0();
    }

    @Override // p338q8.S
    public final void t0(H<Integer> h3) {
        m0(3, h3);
        this.f71059j0 = h3;
        synchronized (this) {
            this.f71214q0 |= 8;
        }
        notifyPropertyChanged(BR.navBarHeight);
        b0();
    }

    @Override // p338q8.S
    public final void u0(H<Integer> h3) {
        m0(4, h3);
        this.f71058i0 = h3;
        synchronized (this) {
            this.f71214q0 |= 16;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71214q0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71214q0 = 128L;
        }
        b0();
    }
}
