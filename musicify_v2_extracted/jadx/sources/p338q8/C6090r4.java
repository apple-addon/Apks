package p338q8;

import Bj.a;
import I2.e;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.lifecycle.H;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: q8.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6090r4 extends AbstractC6074q4 {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final SparseIntArray f73354m0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f73355l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73354m0 = sparseIntArray;
        sparseIntArray.put(R.id.action_mode_destroy, 7);
        sparseIntArray.put(R.id.dialog_host_view_stub, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f73355l0 |= 1;
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f73355l0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (11 == i10) {
            p0((H) obj);
            return true;
        }
        if (337 == i10) {
            s0((Drawable) obj);
            return true;
        }
        if (345 == i10) {
            t0((H) obj);
            return true;
        }
        if (10 == i10) {
            o0((Drawable) obj);
            return true;
        }
        if (300 == i10) {
            r0((Drawable) obj);
            return true;
        }
        if (203 != i10) {
            return false;
        }
        q0(((Boolean) obj).booleanValue());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x015f  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0100  */
    /* JADX WARN: Code duplicated, block: B:82:0x010e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0116  */
    /* JADX WARN: Code duplicated, block: B:90:0x012a  */
    /* JADX WARN: Code duplicated, block: B:92:0x013b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0146  */
    /* JADX WARN: Code duplicated, block: B:97:0x014d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0154  */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        long j10;
        boolean z10;
        String value;
        int i10;
        long j11;
        boolean z11;
        long j12;
        boolean z12;
        long j13;
        int i11;
        int i12;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        synchronized (this) {
            j10 = this.f73355l0;
            this.f73355l0 = 0L;
        }
        H<String> h3 = this.f73257k0;
        Drawable drawableF = this.f73253g0;
        H<String> h10 = this.f73254h0;
        Drawable drawableF2 = this.f73256j0;
        Drawable drawableF3 = this.f73252f0;
        boolean z13 = this.f73255i0;
        Drawable drawable = null;
        String value2 = ((j10 & 65) == 0 || h3 == null) ? null : h3.getValue();
        long j20 = j10 & 68;
        if (j20 != 0) {
            z10 = drawableF == null;
            if (j20 != 0) {
                j10 |= z10 ? 16384L : 8192L;
            }
        } else {
            z10 = false;
        }
        long j21 = j10 & 66;
        if (j21 != 0) {
            value = h10 != null ? h10.getValue() : null;
            boolean zIsEmpty = TextUtils.isEmpty(value);
            if (j21 != 0) {
                j10 |= zIsEmpty ? 262144L : 131072L;
            }
            if (zIsEmpty) {
                i10 = 8;
            }
            j11 = j10 & 72;
            if (j11 != 0) {
                if (drawableF2 == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (j11 != 0) {
                    if (z11) {
                        j19 = 256;
                    } else {
                        j19 = 128;
                    }
                    j10 |= j19;
                }
            } else {
                z11 = false;
            }
            j12 = j10 & 80;
            if (j12 != 0) {
                z12 = drawableF3 == null;
                if (j12 != 0) {
                    if (z12) {
                        j18 = 1024;
                    } else {
                        j18 = 512;
                    }
                    j10 |= j18;
                }
            } else {
                z12 = false;
            }
            j13 = j10 & 96;
            if (j13 != 0) {
                if (j13 != 0) {
                    if (z13) {
                        j17 = 69632;
                    } else {
                        j17 = 34816;
                    }
                    j10 |= j17;
                }
                int i13 = z13 ? 0 : 8;
                i11 = z13 ? 4 : 0;
                i12 = i13;
            } else {
                i11 = 0;
                i12 = 0;
            }
            j14 = j10 & 72;
            if (j14 != r4) {
                drawableF2 = null;
            } else if (z11) {
                drawableF2 = a.f(this.f73246Z.getContext(), R.drawable.actionitem_delete);
            }
            j15 = j10 & 80;
            if (j15 != r4) {
                drawableF3 = null;
            } else if (z12) {
                drawableF3 = a.f(this.f73249c0.getContext(), R.drawable.ic_close);
            }
            j16 = 68 & j10;
            if (j16 != r4) {
                if (z10) {
                    drawableF = a.f(this.f73250d0.getContext(), R.drawable.ic_checkmark);
                }
                drawable = drawableF;
            }
            if ((j10 & 96) != r4) {
                this.f73244X.setVisibility(i12);
                this.f73249c0.setVisibility(i11);
                this.f73250d0.setVisibility(i11);
            }
            if (j14 != r4) {
                this.f73246Z.setImageDrawable(drawableF2);
            }
            if ((j10 & 65) != r4) {
                e.a(this.f73247a0, value2);
            }
            if (j15 != r4) {
                this.f73249c0.setImageDrawable(drawableF3);
            }
            if (j16 != r4) {
                this.f73250d0.setImageDrawable(drawable);
            }
            if ((j10 & 66) != 0) {
                e.a(this.f73251e0, value);
                this.f73251e0.setVisibility(i10);
            }
        }
        value = null;
        i10 = 0;
        j11 = j10 & 72;
        if (j11 != 0) {
            if (drawableF2 == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (j11 != 0) {
                if (z11) {
                    j19 = 256;
                } else {
                    j19 = 128;
                }
                j10 |= j19;
            }
        } else {
            z11 = false;
        }
        j12 = j10 & 80;
        if (j12 != 0) {
            if (drawableF3 == null) {
            }
            if (j12 != 0) {
                if (z12) {
                    j18 = 1024;
                } else {
                    j18 = 512;
                }
                j10 |= j18;
            }
        } else {
            z12 = false;
        }
        j13 = j10 & 96;
        if (j13 != 0) {
            if (j13 != 0) {
                if (z13) {
                    j17 = 69632;
                } else {
                    j17 = 34816;
                }
                j10 |= j17;
            }
            if (z13) {
            }
            i11 = z13 ? 4 : 0;
            i12 = i13;
        } else {
            i11 = 0;
            i12 = 0;
        }
        j14 = j10 & 72;
        if (j14 != r4) {
            drawableF2 = null;
        } else if (z11) {
            drawableF2 = a.f(this.f73246Z.getContext(), R.drawable.actionitem_delete);
        }
        j15 = j10 & 80;
        if (j15 != r4) {
            drawableF3 = null;
        } else if (z12) {
            drawableF3 = a.f(this.f73249c0.getContext(), R.drawable.ic_close);
        }
        j16 = 68 & j10;
        if (j16 != r4) {
            if (z10) {
                drawableF = a.f(this.f73250d0.getContext(), R.drawable.ic_checkmark);
            }
            drawable = drawableF;
        }
        if ((j10 & 96) != r4) {
            this.f73244X.setVisibility(i12);
            this.f73249c0.setVisibility(i11);
            this.f73250d0.setVisibility(i11);
        }
        if (j14 != r4) {
            this.f73246Z.setImageDrawable(drawableF2);
        }
        if ((j10 & 65) != r4) {
            e.a(this.f73247a0, value2);
        }
        if (j15 != r4) {
            this.f73249c0.setImageDrawable(drawableF3);
        }
        if (j16 != r4) {
            this.f73250d0.setImageDrawable(drawable);
        }
        if ((j10 & 66) != 0) {
            e.a(this.f73251e0, value);
            this.f73251e0.setVisibility(i10);
        }
    }

    @Override // p338q8.AbstractC6074q4
    public final void o0(Drawable drawable) {
        this.f73256j0 = drawable;
        synchronized (this) {
            this.f73355l0 |= 8;
        }
        notifyPropertyChanged(10);
        b0();
    }

    @Override // p338q8.AbstractC6074q4
    public final void p0(H<String> h3) {
        m0(0, h3);
        this.f73257k0 = h3;
        synchronized (this) {
            this.f73355l0 |= 1;
        }
        notifyPropertyChanged(11);
        b0();
    }

    @Override // p338q8.AbstractC6074q4
    public final void q0(boolean z10) {
        this.f73255i0 = z10;
        synchronized (this) {
            this.f73355l0 |= 32;
        }
        notifyPropertyChanged(BR.isActionModeActive);
        b0();
    }

    @Override // p338q8.AbstractC6074q4
    public final void r0(Drawable drawable) {
        this.f73252f0 = drawable;
        synchronized (this) {
            this.f73355l0 |= 16;
        }
        notifyPropertyChanged(BR.negativeOptionDrawable);
        b0();
    }

    @Override // p338q8.AbstractC6074q4
    public final void s0(Drawable drawable) {
        this.f73253g0 = drawable;
        synchronized (this) {
            this.f73355l0 |= 4;
        }
        notifyPropertyChanged(337);
        b0();
    }

    @Override // p338q8.AbstractC6074q4
    public final void t0(H<String> h3) {
        m0(1, h3);
        this.f73254h0 = h3;
        synchronized (this) {
            this.f73355l0 |= 2;
        }
        notifyPropertyChanged(345);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73355l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73355l0 = 64L;
        }
        b0();
    }
}
