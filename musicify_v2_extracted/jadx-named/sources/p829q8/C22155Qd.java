package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2173a;
import p173I2.C2177e;
import p173I2.C2178f;

/* JADX INFO: renamed from: q8.Qd */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22155Qd extends AbstractC22138Pd {

    /* JADX INFO: renamed from: f0 */
    public final CustomTextView f72656f0;

    /* JADX INFO: renamed from: g0 */
    public long f72657g0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22155Qd(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (LinearLayout) objArrM11671C[0], (CustomTextView) objArrM11671C[1], (SwitchCompat) objArrM11671C[3]);
        this.f72657g0 = -1L;
        m11689k(InterfaceC22696w0.class);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[2];
        this.f72656f0 = customTextView;
        customTextView.setTag(null);
        this.f72552X.setTag(null);
        this.f72553Y.setTag(null);
        this.f72554Z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (253 == i10) {
            this.f72557c0 = (Boolean) obj;
            synchronized (this) {
                this.f72657g0 |= 1;
            }
            notifyPropertyChanged(C13449BR.isSelected);
            m11684b0();
            return true;
        }
        if (116 == i10) {
            this.f72555a0 = (String) obj;
            synchronized (this) {
                this.f72657g0 |= 2;
            }
            notifyPropertyChanged(C13449BR.displayTextTitle);
            m11684b0();
            return true;
        }
        if (115 == i10) {
            this.f72556b0 = (String) obj;
            synchronized (this) {
                this.f72657g0 |= 4;
            }
            notifyPropertyChanged(115);
            m11684b0();
            return true;
        }
        if (183 == i10) {
            this.f72559e0 = (Float) obj;
            synchronized (this) {
                this.f72657g0 |= 8;
            }
            notifyPropertyChanged(C13449BR.horizontalPaddingOverride);
            m11684b0();
            return true;
        }
        if (403 != i10) {
            return false;
        }
        this.f72558d0 = ((Boolean) obj).booleanValue();
        synchronized (this) {
            this.f72657g0 |= 16;
        }
        notifyPropertyChanged(C13449BR.skipTopPadding);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046 A[PHI: r2
      0x0046: PHI (r2v1 long) = (r2v0 long), (r2v11 long) binds: [B:11:0x002b, B:20:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0088 A[PHI: r2
      0x0088: PHI (r2v4 long) = (r2v3 long), (r2v8 long) binds: [B:34:0x0067, B:40:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        float dimension;
        synchronized (this) {
            j10 = this.f72657g0;
            this.f72657g0 = 0L;
        }
        Boolean bool = this.f72557c0;
        String str = this.f72555a0;
        String str2 = this.f72556b0;
        Float f10 = this.f72559e0;
        boolean z10 = this.f72558d0;
        boolean z11 = false;
        boolean zM11675f0 = (j10 & 33) != 0 ? ViewDataBinding.m11675f0(bool) : false;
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
                dimension = this.f72552X.getResources().getDimension(R.dimen.default_padding);
            }
        }
        long j14 = j10 & 40;
        if (j14 != r4) {
            dimension2 = z11 ? this.f72552X.getResources().getDimension(R.dimen.endMargin) : f10.floatValue();
        }
        float f11 = dimension2;
        if ((j10 & 36) != r4) {
            C2177e.m3548a(this.f72656f0, str2);
            this.f72656f0.setVisibility(i10);
        }
        if ((j10 & 48) != r4) {
            C2178f.m3554f(this.f72552X, dimension);
        }
        if (j14 != r4) {
            this.f31023k.mo11711p().mo17205u(this.f72552X, f11, f11, null, 0);
        }
        if ((34 & j10) != r4) {
            C2177e.m3548a(this.f72553Y, str);
        }
        if ((j10 & 33) != 0) {
            C2173a.m3547a(this.f72554Z, zM11675f0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72657g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72657g0 = 32L;
        }
        m11684b0();
    }
}
