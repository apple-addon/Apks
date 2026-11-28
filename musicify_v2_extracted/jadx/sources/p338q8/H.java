package p338q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H extends G {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final SparseIntArray f70059g0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70060f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70059g0 = sparseIntArray;
        sparseIntArray.put(R.id.subtitles_view, 4);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (242 == i10) {
            this.f69968c0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70060f0 |= 1;
            }
            notifyPropertyChanged(BR.isPiP);
            b0();
            return true;
        }
        if (258 == i10) {
            p0(((Boolean) obj).booleanValue());
            return true;
        }
        if (109 != i10) {
            return false;
        }
        o0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float f10;
        float f11;
        synchronized (this) {
            j10 = this.f70060f0;
            this.f70060f0 = 0L;
        }
        boolean z10 = this.f69968c0;
        boolean z11 = this.f69970e0;
        String str = this.f69969d0;
        long j11 = j10 & 9;
        int i10 = 0;
        if (j11 != 0) {
            if (j11 != 0) {
                j10 |= z10 ? 32L : 16L;
            }
            if (z10) {
                i10 = 8;
            }
        }
        long j12 = j10 & 10;
        float f12 = 0.0f;
        if (j12 != 0) {
            if (j12 != 0) {
                j10 |= z11 ? 2688L : 1344L;
            }
            f11 = z11 ? 1.0f : 0.5f;
            f12 = z11 ? 0.5f : 1.0f;
            f10 = z11 ? 0.0f : 0.5f;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        long j13 = j10 & 12;
        if ((9 & j10) != 0) {
            this.f69964Y.setVisibility(i10);
        }
        if ((j10 & 10) != 0) {
            T1.n(this.f69964Y, Float.valueOf(f12));
            T1.r(this.f69964Y, f11);
            T1.n(this.f69966a0, Float.valueOf(f12));
            T1.r(this.f69966a0, f10);
        }
        if (j13 != 0) {
            G0.a(this.f69967b0, str);
        }
    }

    @Override // p338q8.G
    public final void o0(String str) {
        this.f69969d0 = str;
        synchronized (this) {
            this.f70060f0 |= 4;
        }
        notifyPropertyChanged(109);
        b0();
    }

    @Override // p338q8.G
    public final void p0(boolean z10) {
        this.f69970e0 = z10;
        synchronized (this) {
            this.f70060f0 |= 2;
        }
        notifyPropertyChanged(BR.isTableTopPosture);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70060f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70060f0 = 8L;
        }
        b0();
    }
}
