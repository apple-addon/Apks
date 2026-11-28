package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5802a3 extends Z2 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f71809Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f71810a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5802a3(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f71810a0 = -1L;
        View view2 = (View) objArrC[0];
        this.f71809Z = view2;
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (413 == i10) {
            this.f71679X = ((Float) obj).floatValue();
            synchronized (this) {
                this.f71810a0 |= 1;
            }
            notifyPropertyChanged(BR.startMargin);
            b0();
            return true;
        }
        if (129 != i10) {
            return false;
        }
        this.f71680Y = ((Float) obj).floatValue();
        synchronized (this) {
            this.f71810a0 |= 2;
        }
        notifyPropertyChanged(129);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71810a0;
            this.f71810a0 = 0L;
        }
        float f10 = this.f71679X;
        float f11 = this.f71680Y;
        long j11 = 5 & j10;
        long j12 = j10 & 6;
        if (j11 != 0) {
            I8.z(this.f71809Z, f10);
        }
        if (j12 != 0) {
            I8.y(this.f71809Z, f11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71810a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71810a0 = 4L;
        }
        b0();
    }
}
