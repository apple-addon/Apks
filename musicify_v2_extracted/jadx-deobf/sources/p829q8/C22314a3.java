package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.a3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22314a3 extends AbstractC22296Z2 {

    /* JADX INFO: renamed from: Z */
    public final View f73517Z;

    /* JADX INFO: renamed from: a0 */
    public long f73518a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22314a3(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f73518a0 = -1L;
        View view2 = (View) objArrM11671C[0];
        this.f73517Z = view2;
        view2.setTag(null);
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
        if (413 == i10) {
            this.f73387X = ((Float) obj).floatValue();
            synchronized (this) {
                this.f73518a0 |= 1;
            }
            notifyPropertyChanged(C13449BR.startMargin);
            m11684b0();
            return true;
        }
        if (129 != i10) {
            return false;
        }
        this.f73388Y = ((Float) obj).floatValue();
        synchronized (this) {
            this.f73518a0 |= 2;
        }
        notifyPropertyChanged(129);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f73518a0;
            this.f73518a0 = 0L;
        }
        float f10 = this.f73387X;
        float f11 = this.f73388Y;
        long j11 = 5 & j10;
        long j12 = j10 & 6;
        if (j11 != 0) {
            C22014I8.m28656z(this.f73517Z, f10);
        }
        if (j12 != 0) {
            C22014I8.m28655y(this.f73517Z, f11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73518a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73518a0 = 4L;
        }
        m11684b0();
    }
}
