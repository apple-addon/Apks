package p338q8;

import I2.e;
import android.widget.ImageView;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y2 extends X2 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f71611f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (409 == i10) {
            q0((String) obj);
            return true;
        }
        if (118 == i10) {
            o0(((Integer) obj).intValue());
            return true;
        }
        if (443 == i10) {
            r0(((Integer) obj).intValue());
            return true;
        }
        if (128 != i10) {
            return false;
        }
        p0((String) obj);
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        float dimension;
        int i10;
        synchronized (this) {
            j10 = this.f71611f0;
            this.f71611f0 = 0L;
        }
        String str = this.f71493e0;
        int i11 = this.f71490b0;
        int i12 = this.f71491c0;
        String str2 = this.f71492d0;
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
            dimension = z11 ? this.f71488Z.getResources().getDimension(R.dimen.quality_disclosure_message_margin_bottom) : 0.0f;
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
            ImageView imageView = this.f71486X;
            DateFormat dateFormat = G0.f69971a;
            imageView.setImageResource(i11);
        }
        if ((20 & j10) != r4) {
            this.f71487Y.setText(i12);
        }
        if ((j10 & 24) != r4) {
            e.a(this.f71488Z, str2);
            this.f71488Z.setVisibility(i13);
        }
        if ((j10 & 17) != 0) {
            G0.A(this.f71488Z, 0.0f, dimension);
            e.a(this.f71489a0, str);
            this.f71489a0.setVisibility(i10);
        }
    }

    @Override // p338q8.X2
    public final void o0(int i10) {
        this.f71490b0 = i10;
        synchronized (this) {
            this.f71611f0 |= 2;
        }
        notifyPropertyChanged(BR.drawableResId);
        b0();
    }

    @Override // p338q8.X2
    public final void p0(String str) {
        this.f71492d0 = str;
        synchronized (this) {
            this.f71611f0 |= 8;
        }
        notifyPropertyChanged(128);
        b0();
    }

    @Override // p338q8.X2
    public final void q0(String str) {
        this.f71493e0 = str;
        synchronized (this) {
            this.f71611f0 |= 1;
        }
        notifyPropertyChanged(BR.sourceData);
        b0();
    }

    @Override // p338q8.X2
    public final void r0(int i10) {
        this.f71491c0 = i10;
        synchronized (this) {
            this.f71611f0 |= 4;
        }
        notifyPropertyChanged(BR.titleResId);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71611f0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71611f0 = 16L;
        }
        b0();
    }
}
