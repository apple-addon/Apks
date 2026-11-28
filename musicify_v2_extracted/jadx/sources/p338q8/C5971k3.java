package p338q8;

import I2.e;
import U8.b;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: renamed from: q8.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5971k3 extends AbstractC5954j3 implements b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f72772f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72773g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5971k3(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (Toolbar) objArrC[1], (ConstraintLayout) objArrC[0], (CustomTextView) objArrC[2]);
        this.f72773g0 = -1L;
        this.f72692X.setTag(null);
        this.f72693Y.setTag(null);
        this.f72694Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f72772f0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72773g0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        l<View, Unit> lVar = this.f72697c0;
        if (lVar != null) {
            lVar.invoke(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (288 == i10) {
            p0((l) obj);
            return true;
        }
        if (261 == i10) {
            o0(((Boolean) obj).booleanValue());
            return true;
        }
        if (418 == i10) {
            r0((H) obj);
            return true;
        }
        if (289 == i10) {
            q0((Drawable) obj);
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
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f72773g0;
            this.f72773g0 = 0L;
        }
        boolean z10 = this.f72699e0;
        H<Integer> h3 = this.f72695a0;
        Drawable drawable = this.f72696b0;
        String str = this.f72698d0;
        long j11 = j10 & 36;
        int iE0 = 0;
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
            iE0 = ViewDataBinding.e0(h3 != null ? h3.getValue() : null);
        }
        long j13 = 48 & j10;
        if ((40 & j10) != 0) {
            this.f72692X.setNavigationIcon(drawable);
        }
        if ((32 & j10) != 0) {
            this.f72692X.setNavigationOnClickListener(this.f72772f0);
        }
        if (j12 != 0) {
            G0.A(this.f72693Y, iE0, 0.0f);
        }
        if (j13 != 0) {
            e.a(this.f72694Z, str);
        }
        if ((j10 & 36) != 0) {
            this.f72694Z.setVisibility(i10);
        }
    }

    @Override // p338q8.AbstractC5954j3
    public final void o0(boolean z10) {
        this.f72699e0 = z10;
        synchronized (this) {
            this.f72773g0 |= 4;
        }
        notifyPropertyChanged(BR.isTitleVisible);
        b0();
    }

    @Override // p338q8.AbstractC5954j3
    public final void p0(l<View, Unit> lVar) {
        this.f72697c0 = lVar;
        synchronized (this) {
            this.f72773g0 |= 2;
        }
        notifyPropertyChanged(BR.menuAction);
        b0();
    }

    @Override // p338q8.AbstractC5954j3
    public final void q0(Drawable drawable) {
        this.f72696b0 = drawable;
        synchronized (this) {
            this.f72773g0 |= 8;
        }
        notifyPropertyChanged(BR.menuIcon);
        b0();
    }

    @Override // p338q8.AbstractC5954j3
    public final void r0(H<Integer> h3) {
        m0(0, h3);
        this.f72695a0 = h3;
        synchronized (this) {
            this.f72773g0 |= 1;
        }
        notifyPropertyChanged(BR.statusBarHeight);
        b0();
    }

    @Override // p338q8.AbstractC5954j3
    public final void setTitle(String str) {
        this.f72698d0 = str;
        synchronized (this) {
            this.f72773g0 |= 16;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72773g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72773g0 = 32L;
        }
        b0();
    }
}
