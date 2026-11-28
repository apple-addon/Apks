package p829q8;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.h3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22440h3 extends AbstractC22422g3 {

    /* JADX INFO: renamed from: c0 */
    public long f74221c0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C22440h3(InterfaceC8877f interfaceC8877f, View[] viewArr) {
        Object[] objArrM11672G = ViewDataBinding.m11672G(interfaceC8877f, viewArr, 3, null);
        super(interfaceC8877f, viewArr[0], (ImageView) objArrM11672G[0], (CustomTextView) objArrM11672G[1], (CustomTextView) objArrM11672G[2]);
        this.f74221c0 = -1L;
        this.f74117X.setTag(null);
        this.f74118Y.setTag(null);
        this.f74119Z.setTag(null);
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
        if (340 == i10) {
            mo28915p0((Drawable) obj);
            return true;
        }
        if (151 != i10) {
            return false;
        }
        mo28914o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f74221c0;
            this.f74221c0 = 0L;
        }
        Drawable drawable = this.f74120a0;
        String str = this.f74121b0;
        long j11 = 5 & j10;
        long j12 = j10 & 6;
        if (j11 != 0) {
            this.f74117X.setImageDrawable(drawable);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f74118Y, str);
        }
    }

    @Override // p829q8.AbstractC22422g3
    /* JADX INFO: renamed from: o0 */
    public final void mo28914o0(String str) {
        this.f74121b0 = str;
        synchronized (this) {
            this.f74221c0 |= 2;
        }
        notifyPropertyChanged(C13449BR.fullName);
        m11684b0();
    }

    @Override // p829q8.AbstractC22422g3
    /* JADX INFO: renamed from: p0 */
    public final void mo28915p0(Drawable drawable) {
        this.f74120a0 = drawable;
        synchronized (this) {
            this.f74221c0 |= 1;
        }
        notifyPropertyChanged(340);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f74221c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f74221c0 = 4L;
        }
        m11684b0();
    }
}
