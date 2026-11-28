package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5906g5 extends AbstractC5889f5 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f72416f0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72417e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f72416f0 = sparseIntArray;
        sparseIntArray.put(R.id.qrcode, 3);
        sparseIntArray.put(R.id.fuse_progress_indicator, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (441 == i10) {
            setTitle((String) obj);
            return true;
        }
        if (424 != i10) {
            return false;
        }
        o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f72417e0;
            this.f72417e0 = 0L;
        }
        String str = this.f72315c0;
        String str2 = this.f72316d0;
        long j11 = 5 & j10;
        if ((j10 & 6) != 0) {
            e.a(this.f72313a0, str2);
        }
        if (j11 != 0) {
            e.a(this.f72314b0, str);
        }
    }

    @Override // p338q8.AbstractC5889f5
    public final void o0(String str) {
        this.f72316d0 = str;
        synchronized (this) {
            this.f72417e0 |= 2;
        }
        notifyPropertyChanged(BR.subtitle);
        b0();
    }

    @Override // p338q8.AbstractC5889f5
    public final void setTitle(String str) {
        this.f72315c0 = str;
        synchronized (this) {
            this.f72417e0 |= 1;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72417e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72417e0 = 4L;
        }
        b0();
    }
}
