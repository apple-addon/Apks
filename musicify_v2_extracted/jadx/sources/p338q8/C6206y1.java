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

/* JADX INFO: renamed from: q8.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6206y1 extends AbstractC6189x1 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final MaterialCardView f73895e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73896f0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6206y1(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 4, null, null);
        super(fVar, view, (CustomTextView) objArrC[3], (CustomTextView) objArrC[2]);
        this.f73896f0 = -1L;
        this.f73814X.setTag(null);
        this.f73815Y.setTag(null);
        ((ConstraintLayout) objArrC[0]).setTag(null);
        MaterialCardView materialCardView = (MaterialCardView) objArrC[1];
        this.f73895e0 = materialCardView;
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
            j10 = this.f73896f0;
            this.f73896f0 = 0L;
        }
        int i10 = this.f73817a0;
        String str = this.f73820d0;
        int i11 = this.f73816Z;
        int i12 = this.f73818b0;
        String str2 = this.f73819c0;
        long j11 = 33 & j10;
        long j12 = 34 & j10;
        long j13 = 36 & j10;
        long j14 = 40 & j10;
        long j15 = j10 & 48;
        if (j12 != 0) {
            e.a(this.f73814X, str);
        }
        if (j14 != 0) {
            this.f73814X.setTextColor(i12);
        }
        if (j15 != 0) {
            e.a(this.f73815Y, str2);
        }
        if (j11 != 0) {
            this.f73815Y.setTextColor(i10);
        }
        if (j13 != 0) {
            this.f73895e0.setCardBackgroundColor(i11);
        }
    }

    @Override // p338q8.AbstractC6189x1
    public final void o0(int i10) {
        this.f73816Z = i10;
        synchronized (this) {
            this.f73896f0 |= 4;
        }
        notifyPropertyChanged(66);
        b0();
    }

    @Override // p338q8.AbstractC6189x1
    public final void p0(String str) {
        this.f73820d0 = str;
        synchronized (this) {
            this.f73896f0 |= 2;
        }
        notifyPropertyChanged(103);
        b0();
    }

    @Override // p338q8.AbstractC6189x1
    public final void q0(int i10) {
        this.f73818b0 = i10;
        synchronized (this) {
            this.f73896f0 |= 8;
        }
        notifyPropertyChanged(104);
        b0();
    }

    @Override // p338q8.AbstractC6189x1
    public final void r0(String str) {
        this.f73819c0 = str;
        synchronized (this) {
            this.f73896f0 |= 16;
        }
        notifyPropertyChanged(BR.month);
        b0();
    }

    @Override // p338q8.AbstractC6189x1
    public final void s0(int i10) {
        this.f73817a0 = i10;
        synchronized (this) {
            this.f73896f0 |= 1;
        }
        notifyPropertyChanged(BR.monthTextColor);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73896f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73896f0 = 32L;
        }
        b0();
    }
}
