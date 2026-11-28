package p338q8;

import Bj.a;
import I2.e;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K8 extends J8 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f70345g0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (408 == i10) {
            this.f70279f0 = (Integer) obj;
            synchronized (this) {
                this.f70345g0 |= 1;
            }
            notifyPropertyChanged(BR.sortOrdering);
            b0();
            return true;
        }
        if (38 == i10) {
            this.f70277d0 = (Integer) obj;
            synchronized (this) {
                this.f70345g0 |= 2;
            }
            notifyPropertyChanged(38);
            b0();
            return true;
        }
        if (431 == i10) {
            this.f70276c0 = (Integer) obj;
            synchronized (this) {
                this.f70345g0 |= 4;
            }
            notifyPropertyChanged(BR.textColor);
            b0();
            return true;
        }
        if (265 == i10) {
            this.f70278e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f70345g0 |= 8;
            }
            notifyPropertyChanged(BR.itemChecked);
            b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f70275b0 = (String) obj;
        synchronized (this) {
            this.f70345g0 |= 16;
        }
        notifyPropertyChanged(BR.title);
        b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00d9 A[PHI: r2
      0x00d9: PHI (r2v4 long) = (r2v3 long), (r2v9 long) binds: [B:65:0x00c6, B:71:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        Drawable drawableF;
        String string;
        int i10;
        int iP;
        boolean z10;
        int iP2;
        boolean z11;
        int i11;
        synchronized (this) {
            j10 = this.f70345g0;
            this.f70345g0 = 0L;
        }
        Integer num = this.f70279f0;
        Integer num2 = this.f70277d0;
        Integer num3 = this.f70276c0;
        boolean z12 = this.f70278e0;
        String str = this.f70275b0;
        long j11 = j10 & 33;
        int i12 = 0;
        if (j11 != 0) {
            int iE0 = ViewDataBinding.e0(num);
            boolean z13 = num != null;
            if (j11 != 0) {
                j10 |= z13 ? 512L : 256L;
            }
            boolean z14 = iE0 == 0;
            i10 = z13 ? 0 : 4;
            if ((j10 & 33) != 0) {
                j10 |= z14 ? 32896L : 16448L;
            }
            drawableF = a.f(this.f70274a0.getContext(), z14 ? R.drawable.ic_actionsheet_chevron_up : R.drawable.ic_actionsheet_chevron_down);
            string = this.f70274a0.getResources().getString(z14 ? R.string.ax_playlist_sort_ascending : R.string.ax_playlist_sort_descending);
        } else {
            drawableF = null;
            string = null;
            i10 = 0;
        }
        long j12 = j10 & 34;
        if (j12 != r4) {
            iP = ViewDataBinding.e0(num2);
            z10 = iP == 0;
            if (j12 != r4) {
                j10 |= z10 ? 131072L : 65536L;
            }
        } else {
            iP = 0;
            z10 = false;
        }
        long j13 = j10 & 36;
        if (j13 != r4) {
            iP2 = ViewDataBinding.e0(num3);
            z11 = iP2 == 0;
            if (j13 != r4) {
                j10 |= z11 ? 2048L : 1024L;
            }
        } else {
            iP2 = 0;
            z11 = false;
        }
        long j14 = j10 & 40;
        if (j14 == r4) {
            i11 = 0;
        } else {
            if (j14 != r4) {
                j10 |= z12 ? 8192L : 4096L;
            }
            if (z12) {
                i11 = 0;
            } else {
                i11 = 4;
            }
        }
        long j15 = j10 & 48;
        long j16 = j10 & 36;
        if (j16 == r4) {
            iP2 = 0;
        } else if (z11) {
            iP2 = ViewDataBinding.p(this.f70273Z, R.color.label_color);
        }
        long j17 = j10 & 34;
        if (j17 != r4) {
            if (z10) {
                iP = ViewDataBinding.p(this.f70273Z, R.color.background_color_layer1);
            }
            i12 = iP;
        }
        if ((j10 & 40) != r4) {
            this.f70271X.setVisibility(i11);
        }
        if (j16 != r4) {
            this.f70273Z.setTextColor(iP2);
        }
        if (j15 != r4) {
            e.a(this.f70273Z, str);
        }
        if (j17 != r4) {
            this.f70273Z.setBackground(new ColorDrawable(i12));
        }
        if ((j10 & 33) != 0) {
            this.f70274a0.setVisibility(i10);
            this.f70274a0.setImageDrawable(drawableF);
            if (ViewDataBinding.f30553L >= 4) {
                this.f70274a0.setContentDescription(string);
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f70345g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f70345g0 = 32L;
        }
        b0();
    }
}
