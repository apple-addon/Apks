package p829q8;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p041Bj.C0433a;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.K8 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22048K8 extends AbstractC22031J8 {

    /* JADX INFO: renamed from: g0 */
    public long f72053g0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (408 == i10) {
            this.f71987f0 = (Integer) obj;
            synchronized (this) {
                this.f72053g0 |= 1;
            }
            notifyPropertyChanged(C13449BR.sortOrdering);
            m11684b0();
            return true;
        }
        if (38 == i10) {
            this.f71985d0 = (Integer) obj;
            synchronized (this) {
                this.f72053g0 |= 2;
            }
            notifyPropertyChanged(38);
            m11684b0();
            return true;
        }
        if (431 == i10) {
            this.f71984c0 = (Integer) obj;
            synchronized (this) {
                this.f72053g0 |= 4;
            }
            notifyPropertyChanged(C13449BR.textColor);
            m11684b0();
            return true;
        }
        if (265 == i10) {
            this.f71986e0 = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.f72053g0 |= 8;
            }
            notifyPropertyChanged(C13449BR.itemChecked);
            m11684b0();
            return true;
        }
        if (441 != i10) {
            return false;
        }
        this.f71983b0 = (String) obj;
        synchronized (this) {
            this.f72053g0 |= 16;
        }
        notifyPropertyChanged(C13449BR.title);
        m11684b0();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00d9 A[PHI: r2
      0x00d9: PHI (r2v4 long) = (r2v3 long), (r2v9 long) binds: [B:65:0x00c6, B:71:0x00d4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        Drawable drawableM810f;
        String string;
        int i10;
        int iM11677p;
        boolean z10;
        int iM11677p2;
        boolean z11;
        int i11;
        synchronized (this) {
            j10 = this.f72053g0;
            this.f72053g0 = 0L;
        }
        Integer num = this.f71987f0;
        Integer num2 = this.f71985d0;
        Integer num3 = this.f71984c0;
        boolean z12 = this.f71986e0;
        String str = this.f71983b0;
        long j11 = j10 & 33;
        int i12 = 0;
        if (j11 != 0) {
            int iM11674e0 = ViewDataBinding.m11674e0(num);
            boolean z13 = num != null;
            if (j11 != 0) {
                j10 |= z13 ? 512L : 256L;
            }
            boolean z14 = iM11674e0 == 0;
            i10 = z13 ? 0 : 4;
            if ((j10 & 33) != 0) {
                j10 |= z14 ? 32896L : 16448L;
            }
            drawableM810f = C0433a.m810f(this.f71982a0.getContext(), z14 ? R.drawable.ic_actionsheet_chevron_up : R.drawable.ic_actionsheet_chevron_down);
            string = this.f71982a0.getResources().getString(z14 ? R.string.ax_playlist_sort_ascending : R.string.ax_playlist_sort_descending);
        } else {
            drawableM810f = null;
            string = null;
            i10 = 0;
        }
        long j12 = j10 & 34;
        if (j12 != r4) {
            iM11677p = ViewDataBinding.m11674e0(num2);
            z10 = iM11677p == 0;
            if (j12 != r4) {
                j10 |= z10 ? 131072L : 65536L;
            }
        } else {
            iM11677p = 0;
            z10 = false;
        }
        long j13 = j10 & 36;
        if (j13 != r4) {
            iM11677p2 = ViewDataBinding.m11674e0(num3);
            z11 = iM11677p2 == 0;
            if (j13 != r4) {
                j10 |= z11 ? 2048L : 1024L;
            }
        } else {
            iM11677p2 = 0;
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
            iM11677p2 = 0;
        } else if (z11) {
            iM11677p2 = ViewDataBinding.m11677p(this.f71981Z, R.color.label_color);
        }
        long j17 = j10 & 34;
        if (j17 != r4) {
            if (z10) {
                iM11677p = ViewDataBinding.m11677p(this.f71981Z, R.color.background_color_layer1);
            }
            i12 = iM11677p;
        }
        if ((j10 & 40) != r4) {
            this.f71979X.setVisibility(i11);
        }
        if (j16 != r4) {
            this.f71981Z.setTextColor(iM11677p2);
        }
        if (j15 != r4) {
            C2177e.m3548a(this.f71981Z, str);
        }
        if (j17 != r4) {
            this.f71981Z.setBackground(new ColorDrawable(i12));
        }
        if ((j10 & 33) != 0) {
            this.f71982a0.setVisibility(i10);
            this.f71982a0.setImageDrawable(drawableM810f);
            if (ViewDataBinding.f31006L >= 4) {
                this.f71982a0.setContentDescription(string);
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f72053g0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f72053g0 = 32L;
        }
        m11684b0();
    }
}
