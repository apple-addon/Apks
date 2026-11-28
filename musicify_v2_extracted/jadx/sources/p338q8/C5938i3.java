package p338q8;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;

/* JADX INFO: renamed from: q8.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5938i3 extends AbstractC5935i0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72581a0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5938i3(f fVar, View[] viewArr) {
        Object[] objArrG = ViewDataBinding.G(fVar, viewArr, 3, null);
        super(fVar, viewArr[0], (ImageView) objArrG[0], (CustomTextView) objArrG[1], (CustomTextView) objArrG[2]);
        this.f72581a0 = -1L;
        ((ImageView) this.f72574X).setTag(null);
        ((CustomTextView) this.f72575Y).setTag(null);
        ((CustomTextView) this.f72576Z).setTag(null);
        i0(viewArr);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        synchronized (this) {
            this.f72581a0 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72581a0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72581a0 = 1L;
        }
        b0();
    }
}
