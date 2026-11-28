package p338q8;

import I2.e;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A1 extends AbstractC6223z1 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final MaterialCardView f69526e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f69527f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public A1(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomTextView) objArrC[3], (CustomTextView) objArrC[2]);
        this.f69527f0 = -1L;
        this.f74014X.setTag(null);
        this.f74015Y.setTag(null);
        ((ConstraintLayout) objArrC[0]).setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArrC[1];
        this.f69526e0 = materialCardView;
        materialCardView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (296 == i10) {
            s0(((Integer) obj).intValue());
            return true;
        }
        if (103 == i10) {
            p0((String) obj);
            return true;
        }
        if (66 == i10) {
            o0(((Integer) obj).intValue());
            return true;
        }
        if (104 == i10) {
            q0(((Integer) obj).intValue());
            return true;
        }
        if (295 != i10) {
            return false;
        }
        r0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f69527f0;
            this.f69527f0 = 0L;
        }
        int i10 = this.f74017a0;
        String str = this.f74020d0;
        int i11 = this.f74016Z;
        int i12 = this.f74018b0;
        String str2 = this.f74019c0;
        long j11 = 33 & j10;
        long j12 = 34 & j10;
        long j13 = 36 & j10;
        long j14 = 40 & j10;
        long j15 = j10 & 48;
        if (j12 != 0) {
            e.a(this.f74014X, str);
        }
        if (j14 != 0) {
            this.f74014X.setTextColor(i12);
        }
        if (j15 != 0) {
            e.a(this.f74015Y, str2);
        }
        if (j11 != 0) {
            this.f74015Y.setTextColor(i10);
        }
        if (j13 != 0) {
            this.f69526e0.setCardBackgroundColor(i11);
        }
    }

    @Override // p338q8.AbstractC6223z1
    public final void o0(int i10) {
        this.f74016Z = i10;
        synchronized (this) {
            this.f69527f0 |= 4;
        }
        notifyPropertyChanged(66);
        b0();
    }

    @Override // p338q8.AbstractC6223z1
    public final void p0(String str) {
        this.f74020d0 = str;
        synchronized (this) {
            this.f69527f0 |= 2;
        }
        notifyPropertyChanged(103);
        b0();
    }

    @Override // p338q8.AbstractC6223z1
    public final void q0(int i10) {
        this.f74018b0 = i10;
        synchronized (this) {
            this.f69527f0 |= 8;
        }
        notifyPropertyChanged(104);
        b0();
    }

    @Override // p338q8.AbstractC6223z1
    public final void r0(String str) {
        this.f74019c0 = str;
        synchronized (this) {
            this.f69527f0 |= 16;
        }
        notifyPropertyChanged(BR.month);
        b0();
    }

    @Override // p338q8.AbstractC6223z1
    public final void s0(int i10) {
        this.f74017a0 = i10;
        synchronized (this) {
            this.f69527f0 |= 1;
        }
        notifyPropertyChanged(BR.monthTextColor);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f69527f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f69527f0 = 32L;
        }
        b0();
    }
}
