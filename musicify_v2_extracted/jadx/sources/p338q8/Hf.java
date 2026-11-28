package p338q8;

import android.view.View;
import android.widget.Space;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Hf extends Gf {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Space f70126Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f70127Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Hf(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f70127Z = -1L;
        Space space = (Space) objArrC[0];
        this.f70126Y = space;
        space.setTag(null);
        view.setTag(R.id.dataBinding, this);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (161 != i10) {
            return false;
        }
        this.f70058X = ((Float) obj).floatValue();
        synchronized (this) {
            this.f70127Z |= 1;
        }
        notifyPropertyChanged(BR.height);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70127Z;
            this.f70127Z = 0L;
        }
        float f10 = this.f70058X;
        if ((j10 & 3) != 0) {
            G0.v(this.f70126Y, f10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70127Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70127Z = 2L;
        }
        b0();
    }
}
