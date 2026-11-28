package p338q8;

import I2.e;
import android.view.View;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5887f3 extends AbstractC5870e3 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72305d0;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5887f3(f fVar, View[] viewArr) {
        Object[] objArrG = ViewDataBinding.G(fVar, viewArr, 4, null);
        super(viewArr[0], (ImageView) objArrG[0], fVar, (CustomTextView) objArrG[1], (CustomTextView) objArrG[2], (CustomTextView) objArrG[3]);
        this.f72305d0 = -1L;
        this.f72220X.setTag(null);
        this.f72221Y.setTag(null);
        this.f72222Z.setTag(null);
        this.f72223a0.setTag(null);
        i0(viewArr);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (198 == i10) {
            p0((String) obj);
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
            j10 = this.f72305d0;
            this.f72305d0 = 0L;
        }
        String str = this.f72224b0;
        String str2 = this.f72225c0;
        long j11 = 6 & j10;
        if ((5 & j10) != 0) {
            e.a(this.f72220X, str);
        }
        if ((j10 & 4) != 0) {
            this.f72220X.setTextColor(-1);
        }
        if (j11 != 0) {
            e.a(this.f72221Y, str2);
        }
    }

    @Override // p338q8.AbstractC5870e3
    public final void o0(String str) {
        this.f72225c0 = str;
        synchronized (this) {
            this.f72305d0 |= 2;
        }
        notifyPropertyChanged(BR.fullName);
        b0();
    }

    @Override // p338q8.AbstractC5870e3
    public final void p0(String str) {
        this.f72224b0 = str;
        synchronized (this) {
            this.f72305d0 |= 1;
        }
        notifyPropertyChanged(BR.initials);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72305d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72305d0 = 4L;
        }
        b0();
    }
}
