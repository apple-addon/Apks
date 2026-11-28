package p338q8;

import I2.a;
import I2.e;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Qd extends Pd {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final CustomTextView f70948f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f70949g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Qd(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (LinearLayout) objArrC[0], (CustomTextView) objArrC[1], (SwitchCompat) objArrC[3]);
        this.f70949g0 = -1L;
        k(InterfaceC6171w0.class);
        CustomTextView customTextView = (CustomTextView) objArrC[2];
        this.f70948f0 = customTextView;
        customTextView.setTag(null);
        this.f70844X.setTag(null);
        this.f70845Y.setTag(null);
        this.f70846Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (253 == i10) {
            this.f70849c0 = (Boolean) obj;
            synchronized (this) {
                this.f70949g0 |= 1;
            }
            notifyPropertyChanged(BR.isSelected);
            b0();
            return true;
        }
        if (116 == i10) {
            this.f70847a0 = (String) obj;
            synchronized (this) {
                this.f70949g0 |= 2;
            }
            notifyPropertyChanged(BR.displayTextTitle);
            b0();
            return true;
        }
        if (115 == i10) {
            this.f70848b0 = (String) obj;
            synchronized (this) {
                this.f70949g0 |= 4;
            }
            notifyPropertyChanged(115);
            b0();
            return true;
        }
        if (183 == i10) {
            this.f70851e0 = (Float) obj;
            synchronized (this) {
                this.f70949g0 |= 8;
            }
            notifyPropertyChanged(BR.horizontalPaddingOverride);
            b0();
            return true;
        }
        if (403 != i10) {
            return false;
        }
        this.f70850d0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f70949g0 |= 16;
        }
        notifyPropertyChanged(BR.skipTopPadding);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046 A[PHI: r2
      0x0046: PHI (r2v1 long) = (r2v0 long), (r2v11 long) binds: [B:11:0x002b, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0088 A[PHI: r2
      0x0088: PHI (r2v4 long) = (r2v3 long), (r2v8 long) binds: [B:34:0x0067, B:40:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        float dimension;
        synchronized (this) {
            j10 = this.f70949g0;
            this.f70949g0 = 0L;
        }
        Boolean bool = this.f70849c0;
        String str = this.f70847a0;
        String str2 = this.f70848b0;
        Float f10 = this.f70851e0;
        boolean z10 = this.f70850d0;
        boolean z11 = false;
        boolean zF0 = (j10 & 33) != 0 ? ViewDataBinding.f0(bool) : false;
        long j11 = j10 & 36;
        if (j11 == 0) {
            i10 = 0;
        } else {
            boolean z12 = str2 != null;
            if (j11 != 0) {
                j10 |= z12 ? 512L : 256L;
            }
            if (z12) {
                i10 = 0;
            } else {
                i10 = 8;
            }
        }
        long j12 = j10 & 40;
        if (j12 != 0) {
            z11 = f10 == null;
            if (j12 != 0) {
                j10 |= z11 ? 128L : 64L;
            }
        }
        long j13 = j10 & 48;
        float dimension2 = 0.0f;
        if (j13 == 0) {
            dimension = 0.0f;
        } else {
            if (j13 != 0) {
                j10 |= z10 ? 2048L : 1024L;
            }
            if (z10) {
                dimension = 0.0f;
            } else {
                dimension = this.f70844X.getResources().getDimension(R.dimen.default_padding);
            }
        }
        long j14 = j10 & 40;
        if (j14 != r4) {
            dimension2 = z11 ? this.f70844X.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        }
        float f11 = dimension2;
        if ((j10 & 36) != r4) {
            e.a(this.f70948f0, str2);
            this.f70948f0.setVisibility(i10);
        }
        if ((j10 & 48) != r4) {
            I2.f.f(this.f70844X, dimension);
        }
        if (j14 != r4) {
            this.f30570k.p().u(this.f70844X, f11, f11, null, 0);
        }
        if ((34 & j10) != r4) {
            e.a(this.f70845Y, str);
        }
        if ((j10 & 33) != 0) {
            a.a(this.f70846Z, zF0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70949g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70949g0 = 32L;
        }
        b0();
    }
}
