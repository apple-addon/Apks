package p829q8;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import p041Bj.C0433a;
import p173I2.C2177e;

/* JADX INFO: renamed from: q8.r4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22615r4 extends AbstractC22598q4 {

    /* JADX INFO: renamed from: m0 */
    public static final SparseIntArray f75062m0;

    /* JADX INFO: renamed from: l0 */
    public long f75063l0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f75062m0 = sparseIntArray;
        sparseIntArray.put(R.id.action_mode_destroy, 7);
        sparseIntArray.put(R.id.dialog_host_view_stub, 8);
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f75063l0 |= 1;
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
            this.f75063l0 |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (11 == i10) {
            mo29023p0((AbstractC9138H) obj);
            return true;
        }
        if (337 == i10) {
            mo29026s0((Drawable) obj);
            return true;
        }
        if (345 == i10) {
            mo29027t0((AbstractC9138H) obj);
            return true;
        }
        if (10 == i10) {
            mo29022o0((Drawable) obj);
            return true;
        }
        if (300 == i10) {
            mo29025r0((Drawable) obj);
            return true;
        }
        if (203 != i10) {
            return false;
        }
        mo29024q0(((Boolean) obj).booleanValue());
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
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
            j10 = this.f75063l0;
            this.f75063l0 = 0L;
        }
        AbstractC9138H<String> abstractC9138H = this.f74965k0;
        Drawable drawableM810f = this.f74961g0;
        AbstractC9138H<String> abstractC9138H2 = this.f74962h0;
        Drawable drawableM810f2 = this.f74964j0;
        Drawable drawableM810f3 = this.f74960f0;
        boolean z13 = this.f74963i0;
        Drawable drawable = null;
        String value2 = ((j10 & 65) == 0 || abstractC9138H == null) ? null : abstractC9138H.getValue();
        long j20 = j10 & 68;
        if (j20 != 0) {
            z10 = drawableM810f == null;
            if (j20 != 0) {
                j10 |= z10 ? 16384L : 8192L;
            }
        } else {
            z10 = false;
        }
        long j21 = j10 & 66;
        if (j21 != 0) {
            value = abstractC9138H2 != null ? abstractC9138H2.getValue() : null;
            boolean zIsEmpty = TextUtils.isEmpty(value);
            if (j21 != 0) {
                j10 |= zIsEmpty ? 262144L : 131072L;
            }
            if (zIsEmpty) {
                i10 = 8;
            }
            j11 = j10 & 72;
            if (j11 != 0) {
                if (drawableM810f2 == null) {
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
                z12 = drawableM810f3 == null;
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
                drawableM810f2 = null;
            } else if (z11) {
                drawableM810f2 = C0433a.m810f(this.f74954Z.getContext(), R.drawable.actionitem_delete);
            }
            j15 = j10 & 80;
            if (j15 != r4) {
                drawableM810f3 = null;
            } else if (z12) {
                drawableM810f3 = C0433a.m810f(this.f74957c0.getContext(), R.drawable.ic_close);
            }
            j16 = 68 & j10;
            if (j16 != r4) {
                if (z10) {
                    drawableM810f = C0433a.m810f(this.f74958d0.getContext(), R.drawable.ic_checkmark);
                }
                drawable = drawableM810f;
            }
            if ((j10 & 96) != r4) {
                this.f74952X.setVisibility(i12);
                this.f74957c0.setVisibility(i11);
                this.f74958d0.setVisibility(i11);
            }
            if (j14 != r4) {
                this.f74954Z.setImageDrawable(drawableM810f2);
            }
            if ((j10 & 65) != r4) {
                C2177e.m3548a(this.f74955a0, value2);
            }
            if (j15 != r4) {
                this.f74957c0.setImageDrawable(drawableM810f3);
            }
            if (j16 != r4) {
                this.f74958d0.setImageDrawable(drawable);
            }
            if ((j10 & 66) != 0) {
                C2177e.m3548a(this.f74959e0, value);
                this.f74959e0.setVisibility(i10);
            }
        }
        value = null;
        i10 = 0;
        j11 = j10 & 72;
        if (j11 != 0) {
            if (drawableM810f2 == null) {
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
            if (drawableM810f3 == null) {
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
            drawableM810f2 = null;
        } else if (z11) {
            drawableM810f2 = C0433a.m810f(this.f74954Z.getContext(), R.drawable.actionitem_delete);
        }
        j15 = j10 & 80;
        if (j15 != r4) {
            drawableM810f3 = null;
        } else if (z12) {
            drawableM810f3 = C0433a.m810f(this.f74957c0.getContext(), R.drawable.ic_close);
        }
        j16 = 68 & j10;
        if (j16 != r4) {
            if (z10) {
                drawableM810f = C0433a.m810f(this.f74958d0.getContext(), R.drawable.ic_checkmark);
            }
            drawable = drawableM810f;
        }
        if ((j10 & 96) != r4) {
            this.f74952X.setVisibility(i12);
            this.f74957c0.setVisibility(i11);
            this.f74958d0.setVisibility(i11);
        }
        if (j14 != r4) {
            this.f74954Z.setImageDrawable(drawableM810f2);
        }
        if ((j10 & 65) != r4) {
            C2177e.m3548a(this.f74955a0, value2);
        }
        if (j15 != r4) {
            this.f74957c0.setImageDrawable(drawableM810f3);
        }
        if (j16 != r4) {
            this.f74958d0.setImageDrawable(drawable);
        }
        if ((j10 & 66) != 0) {
            C2177e.m3548a(this.f74959e0, value);
            this.f74959e0.setVisibility(i10);
        }
    }

    @Override // p829q8.AbstractC22598q4
    /* JADX INFO: renamed from: o0 */
    public final void mo29022o0(Drawable drawable) {
        this.f74964j0 = drawable;
        synchronized (this) {
            this.f75063l0 |= 8;
        }
        notifyPropertyChanged(10);
        m11684b0();
    }

    @Override // p829q8.AbstractC22598q4
    /* JADX INFO: renamed from: p0 */
    public final void mo29023p0(AbstractC9138H<String> abstractC9138H) {
        m11693m0(0, abstractC9138H);
        this.f74965k0 = abstractC9138H;
        synchronized (this) {
            this.f75063l0 |= 1;
        }
        notifyPropertyChanged(11);
        m11684b0();
    }

    @Override // p829q8.AbstractC22598q4
    /* JADX INFO: renamed from: q0 */
    public final void mo29024q0(boolean z10) {
        this.f74963i0 = z10;
        synchronized (this) {
            this.f75063l0 |= 32;
        }
        notifyPropertyChanged(C13449BR.isActionModeActive);
        m11684b0();
    }

    @Override // p829q8.AbstractC22598q4
    /* JADX INFO: renamed from: r0 */
    public final void mo29025r0(Drawable drawable) {
        this.f74960f0 = drawable;
        synchronized (this) {
            this.f75063l0 |= 16;
        }
        notifyPropertyChanged(C13449BR.negativeOptionDrawable);
        m11684b0();
    }

    @Override // p829q8.AbstractC22598q4
    /* JADX INFO: renamed from: s0 */
    public final void mo29026s0(Drawable drawable) {
        this.f74961g0 = drawable;
        synchronized (this) {
            this.f75063l0 |= 4;
        }
        notifyPropertyChanged(337);
        m11684b0();
    }

    @Override // p829q8.AbstractC22598q4
    /* JADX INFO: renamed from: t0 */
    public final void mo29027t0(AbstractC9138H<String> abstractC9138H) {
        m11693m0(1, abstractC9138H);
        this.f74962h0 = abstractC9138H;
        synchronized (this) {
            this.f75063l0 |= 2;
        }
        notifyPropertyChanged(345);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75063l0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75063l0 = 64L;
        }
        m11684b0();
    }
}
