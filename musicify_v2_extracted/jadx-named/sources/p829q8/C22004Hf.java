package p829q8;

import android.view.View;
import android.widget.Space;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.Hf */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22004Hf extends AbstractC21987Gf {

    /* JADX INFO: renamed from: Y */
    public final Space f71834Y;

    /* JADX INFO: renamed from: Z */
    public long f71835Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22004Hf(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f71835Z = -1L;
        Space space = (Space) objArrM11671C[0];
        this.f71834Y = space;
        space.setTag(null);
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
        if (161 != i10) {
            return false;
        }
        this.f71766X = ((Float) obj).floatValue();
        synchronized (this) {
            this.f71835Z |= 1;
        }
        notifyPropertyChanged(C13449BR.height);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71835Z;
            this.f71835Z = 0L;
        }
        float f10 = this.f71766X;
        if ((j10 & 3) != 0) {
            C21972G0.m28631v(this.f71834Y, f10);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71835Z != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71835Z = 2L;
        }
        m11684b0();
    }
}
