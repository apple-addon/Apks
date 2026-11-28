package p829q8;

import android.view.View;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: q8.oe */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22574oe extends AbstractC22329b0 {

    /* JADX INFO: renamed from: Z */
    public final View f74862Z;

    /* JADX INFO: renamed from: a0 */
    public long f74863a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22574oe(InterfaceC8877f interfaceC8877f, View view) {
        super(interfaceC8877f, view, 0);
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 1, null, null);
        this.f74863a0 = -1L;
        View view2 = (View) objArrM11671C[0];
        this.f74862Z = view2;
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
        if (211 == i10) {
            this.f73590X = (Boolean) obj;
            synchronized (this) {
                this.f74863a0 |= 1;
            }
            notifyPropertyChanged(C13449BR.isDarkArtwork);
            m11684b0();
            return true;
        }
        if (26 != i10) {
            return false;
        }
        this.f73591Y = (Integer) obj;
        synchronized (this) {
            this.f74863a0 |= 2;
        }
        notifyPropertyChanged(26);
        m11684b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74863a0;
            this.f74863a0 = 0L;
        }
        Boolean bool = (Boolean) this.f73590X;
        Integer num = (Integer) this.f73591Y;
        if ((j10 & 7) != 0) {
            C22193T1.m28768f(this.f74862Z, bool, num);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74863a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74863a0 = 4L;
        }
        m11684b0();
    }
}
