package p338q8;

import I2.e;
import android.util.SparseIntArray;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Lb extends Kb {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final SparseIntArray f70444f0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f70445e0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f70444f0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 3);
        sparseIntArray.put(R.id.top_guide, 4);
        sparseIntArray.put(R.id.bottom_guide, 5);
        sparseIntArray.put(R.id.start_guide, 6);
        sparseIntArray.put(R.id.end_guide, 7);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (343 == i10) {
            r0((Float) obj);
            return true;
        }
        if (180 == i10) {
            o0(((Float) obj).floatValue());
            return true;
        }
        if (291 == i10) {
            q0((String) obj);
            return true;
        }
        if (197 != i10) {
            return false;
        }
        p0(((Integer) obj).intValue());
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        int iRound;
        int i10;
        boolean z10;
        synchronized (this) {
            j10 = this.f70445e0;
            this.f70445e0 = 0L;
        }
        Float f10 = this.f70355c0;
        float f11 = this.f70353a0;
        String str = this.f70354b0;
        int i11 = this.f70356d0;
        long j11 = j10 & 17;
        if (j11 != 0) {
            boolean z11 = f10 != null;
            float fC0 = ViewDataBinding.c0(f10);
            if (j11 != 0) {
                j10 |= z11 ? 64L : 32L;
            }
            i10 = z11 ? 0 : 8;
            z10 = fC0 <= 0.0f;
            iRound = Math.round(fC0);
        } else {
            iRound = 0;
            i10 = 0;
            z10 = false;
        }
        long j12 = 18 & j10;
        long j13 = 20 & j10;
        long j14 = j10 & 24;
        int color = j14 != 0 ? this.f30564d.getContext().getColor(i11) : 0;
        if (j12 != 0) {
            I8.z(this.f70350X, f11);
            I8.y(this.f70350X, f11);
        }
        if (j13 != 0) {
            e.a(this.f70351Y, str);
        }
        if ((j10 & 17) != 0) {
            this.f70352Z.setIndeterminate(z10);
            this.f70352Z.setVisibility(i10);
            Q0.a(this.f70352Z, iRound);
        }
        if (j14 != 0) {
            LinearProgressIndicator view = this.f70352Z;
            l.g(view, "view");
            view.setIndicatorColor(color);
        }
    }

    @Override // p338q8.Kb
    public final void o0(float f10) {
        this.f70353a0 = f10;
        synchronized (this) {
            this.f70445e0 |= 2;
        }
        notifyPropertyChanged(BR.horizontalMargin);
        b0();
    }

    @Override // p338q8.Kb
    public final void p0(int i10) {
        this.f70356d0 = i10;
        synchronized (this) {
            this.f70445e0 |= 8;
        }
        notifyPropertyChanged(BR.indicatorColor);
        b0();
    }

    @Override // p338q8.Kb
    public final void q0(String str) {
        this.f70354b0 = str;
        synchronized (this) {
            this.f70445e0 |= 4;
        }
        notifyPropertyChanged(BR.message);
        b0();
    }

    @Override // p338q8.Kb
    public final void r0(Float f10) {
        this.f70355c0 = f10;
        synchronized (this) {
            this.f70445e0 |= 1;
        }
        notifyPropertyChanged(BR.progress);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70445e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70445e0 = 16L;
        }
        b0();
    }
}
