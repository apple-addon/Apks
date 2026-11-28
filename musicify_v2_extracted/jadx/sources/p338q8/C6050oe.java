package p338q8;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.oe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6050oe extends AbstractC5816b0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final View f73154Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73155a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6050oe(f fVar, View view) {
        super(fVar, view, 0);
        Object[] objArrC = ViewDataBinding.C(fVar, view, 1, null, null);
        this.f73155a0 = -1L;
        View view2 = (View) objArrC[0];
        this.f73154Z = view2;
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
        if (211 == i10) {
            this.f71882X = (Boolean) obj;
            synchronized (this) {
                this.f73155a0 |= 1;
            }
            notifyPropertyChanged(BR.isDarkArtwork);
            b0();
            return true;
        }
        if (26 != i10) {
            return false;
        }
        this.f71883Y = (Integer) obj;
        synchronized (this) {
            this.f73155a0 |= 2;
        }
        notifyPropertyChanged(26);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f73155a0;
            this.f73155a0 = 0L;
        }
        Boolean bool = (Boolean) this.f71882X;
        Integer num = (Integer) this.f71883Y;
        if ((j10 & 7) != 0) {
            T1.f(this.f73154Z, bool, num);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73155a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73155a0 = 4L;
        }
        b0();
    }
}
