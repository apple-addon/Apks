package p829q8;

import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.Y2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22279Y2 extends AbstractC22262X2 {

    /* JADX INFO: renamed from: f0 */
    public long f73319f0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (409 == i10) {
            mo28842q0((String) obj);
            return true;
        }
        if (118 == i10) {
            mo28840o0(((Integer) obj).intValue());
            return true;
        }
        if (443 == i10) {
            mo28843r0(((Integer) obj).intValue());
            return true;
        }
        if (128 != i10) {
            return false;
        }
        mo28841p0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        int i10;
        synchronized (this) {
            j10 = this.f73319f0;
            this.f73319f0 = 0L;
        }
        String str = this.f73201e0;
        int i11 = this.f73198b0;
        int i12 = this.f73199c0;
        String str2 = this.f73200d0;
        long j11 = j10 & 17;
        int i13 = 0;
        if (j11 != 0) {
            boolean z10 = str != null;
            boolean z11 = str == null;
            if (j11 != 0) {
                j10 |= z10 ? 1024L : 512L;
            }
            if ((j10 & 17) != 0) {
                j10 |= z11 ? 256L : 128L;
            }
            i10 = z10 ? 0 : 8;
            dimension = z11 ? this.f73196Z.getResources().getDimension(R.dimen.quality_disclosure_message_margin_bottom) : 0.0f;
        } else {
            dimension = 0.0f;
            i10 = 0;
        }
        long j12 = j10 & 24;
        if (j12 != r4) {
            boolean z12 = str2 != null;
            if (j12 != r4) {
                j10 |= z12 ? 64L : 32L;
            }
            i13 = z12 ? 0 : 8;
        }
        if ((18 & j10) != r4) {
            ImageView imageView = this.f73194X;
            DateFormat dateFormat = C21972G0.f71679a;
            imageView.setImageResource(i11);
        }
        if ((20 & j10) != r4) {
            this.f73195Y.setText(i12);
        }
        if ((j10 & 24) != r4) {
            C2177e.m3548a(this.f73196Z, str2);
            this.f73196Z.setVisibility(i13);
        }
        if ((j10 & 17) != 0) {
            C21972G0.m28603A(this.f73196Z, 0.0f, dimension);
            C2177e.m3548a(this.f73197a0, str);
            this.f73197a0.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22262X2
    /* JADX INFO: renamed from: o0 */
    public final void mo28840o0(int i10) {
        this.f73198b0 = i10;
        synchronized (this) {
            this.f73319f0 |= 2;
        }
        notifyPropertyChanged(C13449BR.drawableResId);
        m11684b0();
    }

    @Override // p829q8.AbstractC22262X2
    /* JADX INFO: renamed from: p0 */
    public final void mo28841p0(String str) {
        this.f73200d0 = str;
        synchronized (this) {
            this.f73319f0 |= 8;
        }
        notifyPropertyChanged(128);
        m11684b0();
    }

    @Override // p829q8.AbstractC22262X2
    /* JADX INFO: renamed from: q0 */
    public final void mo28842q0(String str) {
        this.f73201e0 = str;
        synchronized (this) {
            this.f73319f0 |= 1;
        }
        notifyPropertyChanged(C13449BR.sourceData);
        m11684b0();
    }

    @Override // p829q8.AbstractC22262X2
    /* JADX INFO: renamed from: r0 */
    public final void mo28843r0(int i10) {
        this.f73199c0 = i10;
        synchronized (this) {
            this.f73319f0 |= 4;
        }
        notifyPropertyChanged(C13449BR.titleResId);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73319f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73319f0 = 16L;
        }
        m11684b0();
    }
}
