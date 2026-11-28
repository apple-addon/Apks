package p829q8;

import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.text.DateFormat;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.e7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22390e7 extends AbstractC22372d7 {

    /* JADX INFO: renamed from: e0 */
    public long f73943e0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (1 == i10) {
            mo28871o0((String) obj);
            return true;
        }
        if (59 == i10) {
            mo28872p0(((Integer) obj).intValue());
            return true;
        }
        if (65 == i10) {
            mo28873q0((String) obj);
            return true;
        }
        if (364 != i10) {
            return false;
        }
        mo28874r0((Boolean) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085 A[PHI: r2
      0x0085: PHI (r2v4 long) = (r2v3 long), (r2v7 long) binds: [B:32:0x0061, B:39:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        float dimension;
        int i10;
        long j11;
        long j12;
        int integer;
        ImageView imageView;
        boolean zM11675f0;
        long j13;
        synchronized (this) {
            j10 = this.f73943e0;
            this.f73943e0 = 0L;
        }
        String str = this.f73854d0;
        int i11 = this.f73851a0;
        String str2 = this.f73852b0;
        Boolean bool = this.f73853c0;
        long j14 = j10 & 18;
        if (j14 != 0) {
            boolean z10 = i11 > 0;
            if (j14 != 0) {
                j10 |= z10 ? 5120L : 2560L;
            }
            dimension = this.f73850Z.getResources().getDimension(z10 ? R.dimen.smaller_margin_4 : R.dimen.smaller_margin_0);
            if (!z10) {
                i10 = 8;
            }
            j11 = j10 & 20;
            if (j11 != 0) {
                C21972G0.m28620k(this.f73848X, str2);
                if (j11 != 0) {
                    j10 |= 128;
                }
            }
            j12 = j10 & 24;
            if (j12 != 0) {
                zM11675f0 = ViewDataBinding.m11675f0(bool);
                if (j12 != 0) {
                    if (zM11675f0) {
                        j13 = 64;
                    } else {
                        j13 = 32;
                    }
                    j10 |= j13;
                }
                if (zM11675f0) {
                    integer = this.f73849Y.getResources().getInteger(R.integer.rotation_icon);
                } else {
                    integer = 0;
                }
            } else {
                integer = 0;
            }
            if ((j10 & 17) != 0 && ViewDataBinding.f31006L >= 4) {
                this.f73848X.setContentDescription(str);
            }
            if ((j10 & 18) != 0) {
                ImageView imageView2 = this.f73849Y;
                DateFormat dateFormat = C21972G0.f71679a;
                imageView2.setImageResource(i11);
                this.f73849Y.setVisibility(i10);
                C21972G0.m28635z(this.f73850Z, dimension);
            }
            if ((j10 & 24) != 0) {
                imageView = this.f73849Y;
                DateFormat dateFormat2 = C21972G0.f71679a;
                if (imageView != null) {
                    imageView.setRotationY(integer);
                }
            }
            if ((j10 & 20) != 0) {
                C2177e.m3548a(this.f73850Z, str2);
                this.f73850Z.setVisibility(0);
            }
        }
        dimension = 0.0f;
        i10 = 0;
        j11 = j10 & 20;
        if (j11 != 0) {
            C21972G0.m28620k(this.f73848X, str2);
            if (j11 != 0) {
                j10 |= 128;
            }
        }
        j12 = j10 & 24;
        if (j12 != 0) {
            zM11675f0 = ViewDataBinding.m11675f0(bool);
            if (j12 != 0) {
                if (zM11675f0) {
                    j13 = 64;
                } else {
                    j13 = 32;
                }
                j10 |= j13;
            }
            if (zM11675f0) {
                integer = this.f73849Y.getResources().getInteger(R.integer.rotation_icon);
            } else {
                integer = 0;
            }
        } else {
            integer = 0;
        }
        if ((j10 & 17) != 0) {
            this.f73848X.setContentDescription(str);
        }
        if ((j10 & 18) != 0) {
            ImageView imageView3 = this.f73849Y;
            DateFormat dateFormat3 = C21972G0.f71679a;
            imageView3.setImageResource(i11);
            this.f73849Y.setVisibility(i10);
            C21972G0.m28635z(this.f73850Z, dimension);
        }
        if ((j10 & 24) != 0) {
            imageView = this.f73849Y;
            DateFormat dateFormat4 = C21972G0.f71679a;
            if (imageView != null) {
                imageView.setRotationY(integer);
            }
        }
        if ((j10 & 20) != 0) {
            C2177e.m3548a(this.f73850Z, str2);
            this.f73850Z.setVisibility(0);
        }
    }

    @Override // p829q8.AbstractC22372d7
    /* JADX INFO: renamed from: o0 */
    public final void mo28871o0(String str) {
        this.f73854d0 = str;
        synchronized (this) {
            this.f73943e0 |= 1;
        }
        notifyPropertyChanged(1);
        m11684b0();
    }

    @Override // p829q8.AbstractC22372d7
    /* JADX INFO: renamed from: p0 */
    public final void mo28872p0(int i10) {
        this.f73851a0 = i10;
        synchronized (this) {
            this.f73943e0 |= 2;
        }
        notifyPropertyChanged(59);
        m11684b0();
    }

    @Override // p829q8.AbstractC22372d7
    /* JADX INFO: renamed from: q0 */
    public final void mo28873q0(String str) {
        this.f73852b0 = str;
        synchronized (this) {
            this.f73943e0 |= 4;
        }
        notifyPropertyChanged(65);
        m11684b0();
    }

    @Override // p829q8.AbstractC22372d7
    /* JADX INFO: renamed from: r0 */
    public final void mo28874r0(Boolean bool) {
        this.f73853c0 = bool;
        synchronized (this) {
            this.f73943e0 |= 8;
        }
        notifyPropertyChanged(C13449BR.rtlMirror);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73943e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73943e0 = 16L;
        }
        m11684b0();
    }
}
