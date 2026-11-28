package p338q8;

import I2.e;
import U8.b;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5800a1 extends Z0 implements b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final LinearLayout f71793g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final b f71794h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f71795i0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5800a1(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 3, null, null);
        super(fVar, view, (CustomTextButton) objArrC[1], (CustomTextView) objArrC[2]);
        this.f71795i0 = -1L;
        this.f71667X.setTag(null);
        this.f71668Y.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f71793g0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71794h0 = new b(this, 1);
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
            this.f71795i0 |= 1;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        R0 r10 = this.f71670a0;
        int i11 = this.f71671b0;
        CollectionItemView collectionItemView = this.f71669Z;
        if (r10 != null) {
            r10.z(i11, view, collectionItemView);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (52 == i10) {
            this.f71674e0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71795i0 |= 2;
            }
            notifyPropertyChanged(52);
            b0();
            return true;
        }
        if (336 == i10) {
            this.f71671b0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71795i0 |= 4;
            }
            notifyPropertyChanged(336);
            b0();
            return true;
        }
        if (95 == i10) {
            this.f71670a0 = (R0) obj;
            synchronized (this) {
                this.f71795i0 |= 8;
            }
            notifyPropertyChanged(95);
            b0();
            return true;
        }
        if (422 == i10) {
            this.f71675f0 = (String) obj;
            synchronized (this) {
                this.f71795i0 |= 16;
            }
            notifyPropertyChanged(BR.subText);
            b0();
            return true;
        }
        if (400 == i10) {
            this.f71673d0 = ((Integer) obj).intValue();
            synchronized (this) {
                this.f71795i0 |= 32;
            }
            notifyPropertyChanged(BR.sidePadding);
            b0();
            return true;
        }
        if (441 == i10) {
            this.f71672c0 = (String) obj;
            synchronized (this) {
                this.f71795i0 |= 64;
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
        this.f71669Z = collectionItemView;
        synchronized (this) {
            this.f71795i0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035 A[PHI: r2
      0x0035: PHI (r2v1 long) = (r2v0 long), (r2v9 long) binds: [B:7:0x001c, B:16:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f71795i0;
            this.f71795i0 = 0L;
        }
        int i11 = this.f71674e0;
        String str = this.f71675f0;
        int i12 = this.f71673d0;
        String str2 = this.f71672c0;
        CollectionItemView collectionItemView = this.f71669Z;
        long j11 = j10 & 144;
        boolean z10 = false;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z11 = str != null;
            if (j11 != 0) {
                j10 |= z11 ? 2048L : 1024L;
            }
            if (z11) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = j10 & 193;
        if (j12 != 0) {
            boolean z12 = str2 != null;
            if (j12 != 0) {
                j10 = z12 ? j10 | 512 : j10 | 256;
            }
            z10 = z12;
        }
        String label = ((j10 & 256) == 0 || collectionItemView == null) ? null : collectionItemView.getLabel();
        long j13 = 193 & j10;
        if (j13 == 0) {
            str2 = null;
        } else if (!z10) {
            str2 = label;
        }
        if ((128 & j10) != 0) {
            G0.x(this.f71667X);
            this.f71667X.setOnClickListener(this.f71794h0);
            G0.x(this.f71668Y);
        }
        if (j13 != 0) {
            e.a(this.f71667X, str2);
        }
        if ((j10 & 144) != 0) {
            e.a(this.f71668Y, str);
            this.f71668Y.setVisibility(i10);
        }
        if ((160 & j10) != 0) {
            float f10 = i12;
            I2.f.e(this.f71793g0, f10);
            I2.f.d(this.f71793g0, f10);
        }
        if ((j10 & 130) != 0) {
            I2.f.c(this.f71793g0, i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71795i0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71795i0 = 128L;
        }
        b0();
    }
}
