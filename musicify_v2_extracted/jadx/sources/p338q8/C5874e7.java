package p338q8;

import I2.e;
import android.widget.ImageView;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.text.DateFormat;

/* JADX INFO: renamed from: q8.e7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5874e7 extends AbstractC5857d7 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72235e0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (1 == i10) {
            o0((String) obj);
            return true;
        }
        if (59 == i10) {
            p0(((Integer) obj).intValue());
            return true;
        }
        if (65 == i10) {
            q0((String) obj);
            return true;
        }
        if (364 != i10) {
            return false;
        }
        r0((Boolean) obj);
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
    public final void l() {
        long j10;
        float dimension;
        int i10;
        long j11;
        long j12;
        int integer;
        ImageView imageView;
        boolean zF0;
        long j13;
        synchronized (this) {
            j10 = this.f72235e0;
            this.f72235e0 = 0L;
        }
        String str = this.f72146d0;
        int i11 = this.f72143a0;
        String str2 = this.f72144b0;
        Boolean bool = this.f72145c0;
        long j14 = j10 & 18;
        if (j14 != 0) {
            boolean z10 = i11 > 0;
            if (j14 != 0) {
                j10 |= z10 ? 5120L : 2560L;
            }
            dimension = this.f72142Z.getResources().getDimension(z10 ? R.dimen.smaller_margin_4 : R.dimen.smaller_margin_0);
            if (!z10) {
                i10 = 8;
            }
            j11 = j10 & 20;
            if (j11 != 0) {
                G0.k(this.f72140X, str2);
                if (j11 != 0) {
                    j10 |= 128;
                }
            }
            j12 = j10 & 24;
            if (j12 != 0) {
                zF0 = ViewDataBinding.f0(bool);
                if (j12 != 0) {
                    if (zF0) {
                        j13 = 64;
                    } else {
                        j13 = 32;
                    }
                    j10 |= j13;
                }
                if (zF0) {
                    integer = this.f72141Y.getResources().getInteger(R.integer.rotation_icon);
                } else {
                    integer = 0;
                }
            } else {
                integer = 0;
            }
            if ((j10 & 17) != 0 && ViewDataBinding.f30553L >= 4) {
                this.f72140X.setContentDescription(str);
            }
            if ((j10 & 18) != 0) {
                ImageView imageView2 = this.f72141Y;
                DateFormat dateFormat = G0.f69971a;
                imageView2.setImageResource(i11);
                this.f72141Y.setVisibility(i10);
                G0.z(this.f72142Z, dimension);
            }
            if ((j10 & 24) != 0) {
                imageView = this.f72141Y;
                DateFormat dateFormat2 = G0.f69971a;
                if (imageView != null) {
                    imageView.setRotationY(integer);
                }
            }
            if ((j10 & 20) != 0) {
                e.a(this.f72142Z, str2);
                this.f72142Z.setVisibility(0);
            }
        }
        dimension = 0.0f;
        i10 = 0;
        j11 = j10 & 20;
        if (j11 != 0) {
            G0.k(this.f72140X, str2);
            if (j11 != 0) {
                j10 |= 128;
            }
        }
        j12 = j10 & 24;
        if (j12 != 0) {
            zF0 = ViewDataBinding.f0(bool);
            if (j12 != 0) {
                if (zF0) {
                    j13 = 64;
                } else {
                    j13 = 32;
                }
                j10 |= j13;
            }
            if (zF0) {
                integer = this.f72141Y.getResources().getInteger(R.integer.rotation_icon);
            } else {
                integer = 0;
            }
        } else {
            integer = 0;
        }
        if ((j10 & 17) != 0) {
            this.f72140X.setContentDescription(str);
        }
        if ((j10 & 18) != 0) {
            ImageView imageView3 = this.f72141Y;
            DateFormat dateFormat3 = G0.f69971a;
            imageView3.setImageResource(i11);
            this.f72141Y.setVisibility(i10);
            G0.z(this.f72142Z, dimension);
        }
        if ((j10 & 24) != 0) {
            imageView = this.f72141Y;
            DateFormat dateFormat4 = G0.f69971a;
            if (imageView != null) {
                imageView.setRotationY(integer);
            }
        }
        if ((j10 & 20) != 0) {
            e.a(this.f72142Z, str2);
            this.f72142Z.setVisibility(0);
        }
    }

    @Override // p338q8.AbstractC5857d7
    public final void o0(String str) {
        this.f72146d0 = str;
        synchronized (this) {
            this.f72235e0 |= 1;
        }
        notifyPropertyChanged(1);
        b0();
    }

    @Override // p338q8.AbstractC5857d7
    public final void p0(int i10) {
        this.f72143a0 = i10;
        synchronized (this) {
            this.f72235e0 |= 2;
        }
        notifyPropertyChanged(59);
        b0();
    }

    @Override // p338q8.AbstractC5857d7
    public final void q0(String str) {
        this.f72144b0 = str;
        synchronized (this) {
            this.f72235e0 |= 4;
        }
        notifyPropertyChanged(65);
        b0();
    }

    @Override // p338q8.AbstractC5857d7
    public final void r0(Boolean bool) {
        this.f72145c0 = bool;
        synchronized (this) {
            this.f72235e0 |= 8;
        }
        notifyPropertyChanged(BR.rtlMirror);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f72235e0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f72235e0 = 16L;
        }
        b0();
    }
}
