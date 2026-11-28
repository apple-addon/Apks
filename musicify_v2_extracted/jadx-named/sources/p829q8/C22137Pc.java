package p829q8;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.model.BaseShow;

/* JADX INFO: renamed from: q8.Pc */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22137Pc extends AbstractC22120Oc {

    /* JADX INFO: renamed from: a0 */
    public final LinearLayout f72550a0;

    /* JADX INFO: renamed from: b0 */
    public long f72551b0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22137Pc(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 2, null, null);
        super(interfaceC8877f, view, (ProgressBar) objArrM11671C[1]);
        this.f72551b0 = -1L;
        this.f72465X.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArrM11671C[0];
        this.f72550a0 = linearLayout;
        linearLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f72551b0 |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (95 == i10) {
            this.f72467Z = (InterfaceC11571R0) obj;
            return true;
        }
        if (336 == i10) {
            ((Integer) obj).getClass();
            return true;
        }
        if (92 != i10) {
            return false;
        }
        mo28707o0((BaseShow) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.f72551b0;
            this.f72551b0 = 0L;
        }
        BaseShow baseShow = this.f72466Y;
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
            this.f72465X.setProgress(i11);
            this.f72550a0.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22120Oc
    /* JADX INFO: renamed from: o0 */
    public final void mo28707o0(BaseShow baseShow) {
        m11695n0(0, baseShow);
        this.f72466Y = baseShow;
        synchronized (this) {
            this.f72551b0 |= 1;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72551b0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72551b0 = 8L;
        }
        m11684b0();
    }
}
