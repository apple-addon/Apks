package p338q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.R0;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Pc extends Oc {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final LinearLayout f70842a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70843b0;

    /* JADX WARN: Illegal instructions before constructor call */
    public Pc(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 2, null, null);
        super(fVar, view, (ProgressBar) objArrC[1]);
        this.f70843b0 = -1L;
        this.f70757X.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrC[0];
        this.f70842a0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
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
            this.f70843b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (95 == i10) {
            this.f70759Z = (R0) obj;
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        o0((BaseShow) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f70843b0;
            this.f70843b0 = 0L;
        }
        BaseShow baseShow = this.f70758Y;
        long j11 = j10 & 9;
        int i11 = 0;
        if (j11 != 0) {
            int bookMarkPercentage = baseShow != null ? baseShow.getBookMarkPercentage() : 0;
            boolean z10 = bookMarkPercentage > 0;
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            i11 = bookMarkPercentage;
            i10 = z10 ? 0 : 8;
        } else {
            i10 = 0;
        }
        if ((j10 & 9) != 0) {
            this.f70757X.setProgress(i11);
            this.f70842a0.setVisibility(i10);
        }
    }

    @Override // p338q8.Oc
    public final void o0(BaseShow baseShow) {
        n0(0, baseShow);
        this.f70758Y = baseShow;
        synchronized (this) {
            this.f70843b0 |= 1;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70843b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70843b0 = 8L;
        }
        b0();
    }
}
