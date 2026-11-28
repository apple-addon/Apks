package p338q8;

import I2.e;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5921h3 extends AbstractC5904g3 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f72513c0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5921h3(f fVar, View[] viewArr) {
        Object[] objArrG = ViewDataBinding.G(fVar, viewArr, 3, null);
        super(fVar, viewArr[0], (ImageView) objArrG[0], (CustomTextView) objArrG[1], (CustomTextView) objArrG[2]);
        this.f72513c0 = -1L;
        this.f72409X.setTag(null);
        this.f72410Y.setTag(null);
        this.f72411Z.setTag(null);
        i0(viewArr);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (340 == i10) {
            p0((Drawable) obj);
            return true;
        }
        if (151 != i10) {
            return false;
        }
        o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72513c0;
            this.f72513c0 = 0L;
        }
        Drawable drawable = this.f72412a0;
        String str = this.f72413b0;
        long j11 = 5 & j10;
        long j12 = j10 & 6;
        if (j11 != 0) {
            this.f72409X.setImageDrawable(drawable);
        }
        if (j12 != 0) {
            e.a(this.f72410Y, str);
        }
    }

    @Override // p338q8.AbstractC5904g3
    public final void o0(String str) {
        this.f72413b0 = str;
        synchronized (this) {
            this.f72513c0 |= 2;
        }
        notifyPropertyChanged(BR.fullName);
        b0();
    }

    @Override // p338q8.AbstractC5904g3
    public final void p0(Drawable drawable) {
        this.f72412a0 = drawable;
        synchronized (this) {
            this.f72513c0 |= 1;
        }
        notifyPropertyChanged(340);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72513c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72513c0 = 4L;
        }
        b0();
    }
}
