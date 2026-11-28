package p829q8;

import android.util.SparseIntArray;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import kotlin.jvm.internal.C19981l;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Ja */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22033Ja extends AbstractC22016Ia {

    /* JADX INFO: renamed from: g0 */
    public static final SparseIntArray f71989g0;

    /* JADX INFO: renamed from: f0 */
    public long f71990f0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71989g0 = sparseIntArray;
        sparseIntArray.put(R.id.banner_content, 4);
        sparseIntArray.put(R.id.top_guide, 5);
        sparseIntArray.put(R.id.bottom_guide, 6);
        sparseIntArray.put(R.id.start_guide, 7);
        sparseIntArray.put(R.id.end_guide, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (180 == i10) {
            mo28657o0(((Float) obj).floatValue());
            return true;
        }
        if (291 == i10) {
            mo28659q0((String) obj);
            return true;
        }
        if (197 == i10) {
            mo28658p0(((Integer) obj).intValue());
            return true;
        }
        if (441 != i10) {
            return false;
        }
        setTitle((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        synchronized (this) {
            j10 = this.f71990f0;
            this.f71990f0 = 0L;
        }
        float f10 = this.f71873b0;
        String str = this.f71875d0;
        int i10 = this.f71876e0;
        String str2 = this.f71874c0;
        long j11 = 17 & j10;
        long j12 = 18 & j10;
        long j13 = 20 & j10;
        int color = j13 != 0 ? this.f31017d.getContext().getColor(i10) : 0;
        long j14 = j10 & 24;
        if (j11 != 0) {
            C22014I8.m28656z(this.f71869X, f10);
            C22014I8.m28655y(this.f71869X, f10);
        }
        if (j12 != 0) {
            C2177e.m3548a(this.f71870Y, str);
        }
        if (j14 != 0) {
            C2177e.m3548a(this.f71871Z, str2);
        }
        if (j13 != 0) {
            LinearProgressIndicator view = this.f71872a0;
            C19981l.m26525g(view, "view");
            view.setIndicatorColor(color);
        }
    }

    @Override // p829q8.AbstractC22016Ia
    /* JADX INFO: renamed from: o0 */
    public final void mo28657o0(float f10) {
        this.f71873b0 = f10;
        synchronized (this) {
            this.f71990f0 |= 1;
        }
        notifyPropertyChanged(C13449BR.horizontalMargin);
        m11684b0();
    }

    @Override // p829q8.AbstractC22016Ia
    /* JADX INFO: renamed from: p0 */
    public final void mo28658p0(int i10) {
        this.f71876e0 = i10;
        synchronized (this) {
            this.f71990f0 |= 4;
        }
        notifyPropertyChanged(C13449BR.indicatorColor);
        m11684b0();
    }

    @Override // p829q8.AbstractC22016Ia
    /* JADX INFO: renamed from: q0 */
    public final void mo28659q0(String str) {
        this.f71875d0 = str;
        synchronized (this) {
            this.f71990f0 |= 2;
        }
        notifyPropertyChanged(C13449BR.message);
        m11684b0();
    }

    @Override // p829q8.AbstractC22016Ia
    public final void setTitle(String str) {
        this.f71874c0 = str;
        synchronized (this) {
            this.f71990f0 |= 8;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f71990f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f71990f0 = 16L;
        }
        m11684b0();
    }
}
