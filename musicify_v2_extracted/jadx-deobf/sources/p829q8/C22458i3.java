package p829q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.i3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22458i3 extends AbstractC22455i0 {

    /* JADX INFO: renamed from: a0 */
    public long f74289a0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22458i3(InterfaceC8877f interfaceC8877f, View[] viewArr) {
        Object[] objArrM11672G = ViewDataBinding.m11672G(interfaceC8877f, viewArr, 3, null);
        super(interfaceC8877f, viewArr[0], (ImageView) objArrM11672G[0], (CustomTextView) objArrM11672G[1], (CustomTextView) objArrM11672G[2]);
        this.f74289a0 = -1L;
        ((ImageView) this.f74282X).setTag(null);
        ((CustomTextView) this.f74283Y).setTag(null);
        ((CustomTextView) this.f74284Z).setTag(null);
        m11687i0(viewArr);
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
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        synchronized (this) {
            this.f74289a0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74289a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74289a0 = 1L;
        }
        m11684b0();
    }
}
