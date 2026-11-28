package p338q8;

import I2.e;
import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ja extends Ia {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f70281g0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70282f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70281g0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 4);
        sparseIntArray.put(R.id.top_guide, 5);
        sparseIntArray.put(R.id.bottom_guide, 6);
        sparseIntArray.put(R.id.start_guide, 7);
        sparseIntArray.put(R.id.end_guide, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (180 == i10) {
            o0(((Float) obj).floatValue());
            return true;
        }
        if (291 == i10) {
            q0((String) obj);
            return true;
        }
        if (197 == i10) {
            p0(((Integer) obj).intValue());
            return true;
        }
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        synchronized (this) {
            j10 = this.f70282f0;
            this.f70282f0 = 0L;
        }
        float f10 = this.f70165b0;
        String str = this.f70167d0;
        int i10 = this.f70168e0;
        String str2 = this.f70166c0;
        long j11 = 17 & j10;
        long j12 = 18 & j10;
        long j13 = 20 & j10;
        int color = j13 != 0 ? this.f30564d.getContext().getColor(i10) : 0;
        long j14 = j10 & 24;
        if (j11 != 0) {
            I8.z(this.f70161X, f10);
            I8.y(this.f70161X, f10);
        }
        if (j12 != 0) {
            e.a(this.f70162Y, str);
        }
        if (j14 != 0) {
            e.a(this.f70163Z, str2);
        }
        if (j13 != 0) {
            LinearProgressIndicator view = this.f70164a0;
            l.g(view, "view");
            view.setIndicatorColor(color);
        }
    }

    @Override // p338q8.Ia
    public final void o0(float f10) {
        this.f70165b0 = f10;
        synchronized (this) {
            this.f70282f0 |= 1;
        }
        notifyPropertyChanged(BR.horizontalMargin);
        b0();
    }

    @Override // p338q8.Ia
    public final void p0(int i10) {
        this.f70168e0 = i10;
        synchronized (this) {
            this.f70282f0 |= 4;
        }
        notifyPropertyChanged(BR.indicatorColor);
        b0();
    }

    @Override // p338q8.Ia
    public final void q0(String str) {
        this.f70167d0 = str;
        synchronized (this) {
            this.f70282f0 |= 2;
        }
        notifyPropertyChanged(BR.message);
        b0();
    }

    @Override // p338q8.Ia
    public final void setTitle(String str) {
        this.f70166c0 = str;
        synchronized (this) {
            this.f70282f0 |= 8;
        }
        notifyPropertyChanged(BR.title);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70282f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70282f0 = 16L;
        }
        b0();
    }
}
