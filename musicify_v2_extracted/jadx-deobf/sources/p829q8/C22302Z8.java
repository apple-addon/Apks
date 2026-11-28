package p829q8;

import android.view.View;
import android.widget.Space;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.Z8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22302Z8 extends AbstractC22056L {

    /* JADX INFO: renamed from: Y */
    public final Space f73427Y;

    /* JADX INFO: renamed from: Z */
    public long f73428Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22302Z8(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 1);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f73428Z = -1L;
        Space space = (Space) objArrM11671C[0];
        this.f73427Y = space;
        space.setTag(null);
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
            this.f73428Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (161 != i10) {
            return false;
        }
        AbstractC9138H abstractC9138H = (AbstractC9138H) obj;
        m11693m0(0, abstractC9138H);
        this.f72110X = abstractC9138H;
        synchronized (this) {
            this.f73428Z |= 1;
        }
        notifyPropertyChanged(C13449BR.height);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        int iM11674e0;
        synchronized (this) {
            j10 = this.f73428Z;
            this.f73428Z = 0L;
        }
        AbstractC9138H abstractC9138H = (AbstractC9138H) this.f72110X;
        long j11 = j10 & 3;
        if (j11 != 0) {
            iM11674e0 = ViewDataBinding.m11674e0(abstractC9138H != null ? (Integer) abstractC9138H.getValue() : null);
        } else {
            iM11674e0 = 0;
        }
        if (j11 != 0) {
            C21972G0.m28631v(this.f73427Y, iM11674e0);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73428Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73428Z = 2L;
        }
        m11684b0();
    }
}
