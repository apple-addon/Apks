package p829q8;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.card.MaterialCardView;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21871A1 extends AbstractC22748z1 {

    /* JADX INFO: renamed from: e0 */
    public final MaterialCardView f71234e0;

    /* JADX INFO: renamed from: f0 */
    public long f71235f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C21871A1(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 4, null, null);
        super(interfaceC8877f, view, (CustomTextView) objArrM11671C[3], (CustomTextView) objArrM11671C[2]);
        this.f71235f0 = -1L;
        this.f75722X.setTag(null);
        this.f75723Y.setTag(null);
        ((ConstraintLayout) objArrM11671C[0]).setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArrM11671C[1];
        this.f71234e0 = materialCardView;
        materialCardView.setTag(null);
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
        if (296 == i10) {
            mo28561s0(((Integer) obj).intValue());
            return true;
        }
        if (103 == i10) {
            mo28558p0((String) obj);
            return true;
        }
        if (66 == i10) {
            mo28557o0(((Integer) obj).intValue());
            return true;
        }
        if (104 == i10) {
            mo28559q0(((Integer) obj).intValue());
            return true;
        }
        if (295 != i10) {
            return false;
        }
        mo28560r0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71235f0;
            this.f71235f0 = 0L;
        }
        int i10 = this.f75725a0;
        String str = this.f75728d0;
        int i11 = this.f75724Z;
        int i12 = this.f75726b0;
        String str2 = this.f75727c0;
        long j11 = 33 & j10;
        long j12 = 34 & j10;
        long j13 = 36 & j10;
        long j14 = 40 & j10;
        long j15 = j10 & 48;
        if (j12 != 0) {
            C2177e.m3548a(this.f75722X, str);
        }
        if (j14 != 0) {
            this.f75722X.setTextColor(i12);
        }
        if (j15 != 0) {
            C2177e.m3548a(this.f75723Y, str2);
        }
        if (j11 != 0) {
            this.f75723Y.setTextColor(i10);
        }
        if (j13 != 0) {
            this.f71234e0.setCardBackgroundColor(i11);
        }
    }

    @Override // p829q8.AbstractC22748z1
    /* JADX INFO: renamed from: o0 */
    public final void mo28557o0(int i10) {
        this.f75724Z = i10;
        synchronized (this) {
            this.f71235f0 |= 4;
        }
        notifyPropertyChanged(66);
        m11684b0();
    }

    @Override // p829q8.AbstractC22748z1
    /* JADX INFO: renamed from: p0 */
    public final void mo28558p0(String str) {
        this.f75728d0 = str;
        synchronized (this) {
            this.f71235f0 |= 2;
        }
        notifyPropertyChanged(103);
        m11684b0();
    }

    @Override // p829q8.AbstractC22748z1
    /* JADX INFO: renamed from: q0 */
    public final void mo28559q0(int i10) {
        this.f75726b0 = i10;
        synchronized (this) {
            this.f71235f0 |= 8;
        }
        notifyPropertyChanged(104);
        m11684b0();
    }

    @Override // p829q8.AbstractC22748z1
    /* JADX INFO: renamed from: r0 */
    public final void mo28560r0(String str) {
        this.f75727c0 = str;
        synchronized (this) {
            this.f71235f0 |= 16;
        }
        notifyPropertyChanged(C13449BR.month);
        m11684b0();
    }

    @Override // p829q8.AbstractC22748z1
    /* JADX INFO: renamed from: s0 */
    public final void mo28561s0(int i10) {
        this.f75725a0 = i10;
        synchronized (this) {
            this.f71235f0 |= 1;
        }
        notifyPropertyChanged(C13449BR.monthTextColor);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71235f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71235f0 = 32L;
        }
        m11684b0();
    }
}
