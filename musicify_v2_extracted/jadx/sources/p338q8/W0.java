package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 extends V0 implements b.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final FrameLayout f71402e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f71403f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71404g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public W0(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        super(fVar, view, (CustomTextButton) objArrC[1]);
        this.f71404g0 = -1L;
        this.f71294X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f71402e0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71403f0 = new b(this, 1);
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
            this.f71404g0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71296Z;
        int i11 = this.f71297a0;
        CollectionItemView collectionItemView = this.f71295Y;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (336 == i10) {
            setPosition(((Integer) obj).intValue());
            return true;
        }
        if (95 == i10) {
            p0((R0) obj);
            return true;
        }
        if (266 == i10) {
            setLabel((String) obj);
            return true;
        }
        if (63 == i10) {
            this.f71299c0 = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71404g0 |= 16;
            }
            notifyPropertyChanged(63);
            b0();
            return true;
        }
        if (400 == i10) {
            q0(((Float) obj).floatValue());
            return true;
        }
        if (92 != i10) {
            return false;
        }
        o0((CollectionItemView) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71404g0;
            this.f71404g0 = 0L;
        }
        String str = this.f71300d0;
        float f10 = this.f71299c0;
        float f11 = this.f71298b0;
        CollectionItemView collectionItemView = this.f71295Y;
        long j11 = j10 & 73;
        boolean z10 = false;
        if (j11 != 0) {
            z10 = str != null;
            if (j11 != 0) {
                j10 = z10 ? j10 | 256 : j10 | 128;
            }
        }
        long j12 = 80 & j10;
        long j13 = 96 & j10;
        String str2 = null;
        String label = ((128 & j10) == 0 || collectionItemView == null) ? null : collectionItemView.getLabel();
        long j14 = 73 & j10;
        if (j14 != 0) {
            if (!z10) {
                str = label;
            }
            str2 = str;
        }
        if (j12 != 0) {
            I2.f.e(this.f71294X, f10);
            I2.f.d(this.f71294X, f10);
        }
        if ((j10 & 64) != 0) {
            this.f71294X.setOnClickListener(this.f71403f0);
        }
        if (j14 != 0) {
            e.a(this.f71294X, str2);
        }
        if (j13 != 0) {
            I2.f.e(this.f71402e0, f11);
            I2.f.d(this.f71402e0, f11);
        }
    }

    @Override // p338q8.V0
    public final void o0(CollectionItemView collectionItemView) {
        n0(0, collectionItemView);
        this.f71295Y = collectionItemView;
        synchronized (this) {
            this.f71404g0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.V0
    public final void p0(R0 r10) {
        this.f71296Z = r10;
        synchronized (this) {
            this.f71404g0 |= 4;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.V0
    public final void q0(float f10) {
        this.f71298b0 = f10;
        synchronized (this) {
            this.f71404g0 |= 32;
        }
        notifyPropertyChanged(BR.sidePadding);
        b0();
    }

    @Override // p338q8.V0
    public final void setLabel(String str) {
        this.f71300d0 = str;
        synchronized (this) {
            this.f71404g0 |= 8;
        }
        notifyPropertyChanged(BR.label);
        b0();
    }

    @Override // p338q8.V0
    public final void setPosition(int i10) {
        this.f71297a0 = i10;
        synchronized (this) {
            this.f71404g0 |= 2;
        }
        notifyPropertyChanged(336);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71404g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71404g0 = 64L;
        }
        b0();
    }
}
