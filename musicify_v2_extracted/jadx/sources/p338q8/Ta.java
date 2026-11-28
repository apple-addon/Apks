package p338q8;

import I2.e;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ta extends Ra {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f71191d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (221 == i10) {
            q0((Boolean) obj);
            return true;
        }
        if (170 == i10) {
            p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (134 == i10) {
            o0((View.OnClickListener) obj);
            return true;
        }
        if (430 != i10) {
            return false;
        }
        setText((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71191d0;
            this.f71191d0 = 0L;
        }
        Boolean bool = this.f71021b0;
        boolean z10 = this.f71020a0;
        View.OnClickListener onClickListener = this.f71022c0;
        String str = this.f71019Z;
        long j11 = 17 & j10;
        boolean zF0 = j11 != 0 ? ViewDataBinding.f0(bool) : false;
        long j12 = 18 & j10;
        boolean z11 = j12 != 0 ? !z10 : false;
        long j13 = 20 & j10;
        if ((j10 & 24) != 0) {
            e.a(this.f71017X, str);
        }
        if (j12 != 0) {
            this.f71017X.setEllipsizeEnabled(z11);
        }
        if (j11 != 0) {
            this.f71017X.setExpanded(zF0);
        }
        if (j13 != 0) {
            this.f71017X.setExternalListener(onClickListener);
        }
    }

    @Override // p338q8.Ra
    public final void o0(View.OnClickListener onClickListener) {
        this.f71022c0 = onClickListener;
        synchronized (this) {
            this.f71191d0 |= 4;
        }
        notifyPropertyChanged(134);
        b0();
    }

    @Override // p338q8.Ra
    public final void p0(boolean z10) {
        this.f71020a0 = z10;
        synchronized (this) {
            this.f71191d0 |= 2;
        }
        notifyPropertyChanged(BR.hideEllipse);
        b0();
    }

    @Override // p338q8.Ra
    public final void q0(Boolean bool) {
        this.f71021b0 = bool;
        synchronized (this) {
            this.f71191d0 |= 1;
        }
        notifyPropertyChanged(BR.isExpanded);
        b0();
    }

    @Override // p338q8.Ra
    public final void setText(String str) {
        this.f71019Z = str;
        synchronized (this) {
            this.f71191d0 |= 8;
        }
        notifyPropertyChanged(BR.text);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71191d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71191d0 = 16L;
        }
        b0();
    }
}
