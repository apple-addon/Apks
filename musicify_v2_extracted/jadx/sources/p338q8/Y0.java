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
public final class Y0 extends X0 implements b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final FrameLayout f71597f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f71598g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71599h0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Y0(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        super(fVar, view, (CustomTextButton) objArrC[1]);
        this.f71599h0 = -1L;
        this.f71474X.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        this.f71597f0 = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71598g0 = new b(this, 1);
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
            this.f71599h0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71476Z;
        int i11 = this.f71477a0;
        CollectionItemView collectionItemView = this.f71475Y;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (52 == i10) {
            this.f71480d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71599h0 |= 2;
            }
            notifyPropertyChanged(52);
            b0();
            return true;
        }
        if (446 == i10) {
            this.f71481e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71599h0 |= 4;
            }
            notifyPropertyChanged(BR.topPadding);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71477a0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71599h0 |= 8;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f71476Z = (R0) obj;
            synchronized (this) {
                this.f71599h0 |= 16;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (400 == i10) {
            this.f71479c0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71599h0 |= 32;
            }
            notifyPropertyChanged(BR.sidePadding);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71478b0 = (String) obj;
            synchronized (this) {
                this.f71599h0 |= 64;
            }
            notifyPropertyChanged(BR.title);
            b0();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        CollectionItemView collectionItemView = (CollectionItemView) obj;
        n0(0, collectionItemView);
        this.f71475Y = collectionItemView;
        synchronized (this) {
            this.f71599h0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        float dimension;
        synchronized (this) {
            j10 = this.f71599h0;
            this.f71599h0 = 0L;
        }
        int i10 = this.f71480d0;
        int i11 = this.f71481e0;
        int i12 = this.f71479c0;
        String str = this.f71478b0;
        CollectionItemView collectionItemView = this.f71475Y;
        long j11 = j10 & 132;
        boolean z11 = false;
        if (j11 != 0) {
            z10 = i11 == 0;
            if (j11 != 0) {
                j10 |= z10 ? 512L : 256L;
            }
        } else {
            z10 = false;
        }
        long j12 = j10 & 193;
        if (j12 != 0) {
            boolean z12 = str != null;
            if (j12 != 0) {
                j10 = z12 ? j10 | 2048 : j10 | 1024;
            }
            z11 = z12;
        }
        long j13 = 132 & j10;
        if (j13 != 0) {
            dimension = z10 ? this.f71597f0.getResources().getDimension(R.dimen.smaller_margin_8) : i11;
        } else {
            dimension = 0.0f;
        }
        String str2 = null;
        String label = ((j10 & 1024) == 0 || collectionItemView == null) ? null : collectionItemView.getLabel();
        long j14 = j10 & 193;
        if (j14 != 0) {
            if (!z11) {
                str = label;
            }
            str2 = str;
        }
        if ((128 & j10) != 0) {
            this.f71474X.setOnClickListener(this.f71598g0);
            G0.x(this.f71474X);
        }
        if (j14 != 0) {
            e.a(this.f71474X, str2);
        }
        if ((160 & j10) != 0) {
            float f10 = i12;
            I2.f.e(this.f71597f0, f10);
            I2.f.d(this.f71597f0, f10);
        }
        if (j13 != 0) {
            I2.f.f(this.f71597f0, dimension);
        }
        if ((j10 & 130) != 0) {
            I2.f.c(this.f71597f0, i10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71599h0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71599h0 = 128L;
        }
        b0();
    }
}
