package p338q8;

import I2.e;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: q8.ad, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5812ad extends Zc {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f71854c0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (19 == i10) {
            this.f71769b0 = (String) obj;
            synchronized (this) {
                this.f71854c0 |= 1;
            }
            notifyPropertyChanged(19);
            b0();
            return true;
        }
        if (18 != i10) {
            return false;
        }
        this.f71768a0 = (Drawable) obj;
        synchronized (this) {
            this.f71854c0 |= 2;
        }
        notifyPropertyChanged(18);
        b0();
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f71854c0;
            this.f71854c0 = 0L;
        }
        String str = this.f71769b0;
        Drawable drawable = this.f71768a0;
        long j11 = 5 & j10;
        if ((j10 & 6) != 0) {
            this.f71766Y.setImageDrawable(drawable);
        }
        if (j11 != 0) {
            e.a(this.f71767Z, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71854c0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71854c0 = 4L;
        }
        b0();
    }
}
