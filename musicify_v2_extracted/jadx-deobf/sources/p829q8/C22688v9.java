package p829q8;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import p024B2.C0226f;
import p907v2.C23636b;

/* JADX INFO: renamed from: q8.v9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22688v9 extends AbstractC22671u9 {

    /* JADX INFO: renamed from: d0 */
    public long f75410d0;

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (99 == i10) {
            mo29064o0((CharSequence) obj);
            return true;
        }
        if (111 == i10) {
            mo29066q0((Drawable) obj);
            return true;
        }
        if (110 != i10) {
            return false;
        }
        mo29065p0((CharSequence) obj);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        long j10;
        C23636b.b bVarM29979a;
        int i10;
        int i11;
        boolean zIsEmpty;
        boolean z10;
        long j11;
        boolean z11;
        long j12;
        long j13;
        int i12;
        long j14;
        synchronized (this) {
            j10 = this.f75410d0;
            this.f75410d0 = 0L;
        }
        CharSequence charSequence = this.f75343a0;
        Drawable drawable = this.f75345c0;
        CharSequence charSequence2 = this.f75344b0;
        long j15 = j10 & 9;
        C23636b.b bVarM29979a2 = null;
        int i13 = 0;
        if (j15 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(charSequence);
            bVarM29979a = C23636b.m29979a(charSequence, C0226f.m469a(this.f75342Z));
            if (j15 != 0) {
                j10 |= zIsEmpty2 ? 32L : 16L;
            }
            if (zIsEmpty2) {
                i10 = 8;
            }
            if ((j10 & 14) != 0) {
                zIsEmpty = TextUtils.isEmpty(charSequence2);
                if ((j10 & 12) != 0) {
                    if (zIsEmpty) {
                        j14 = 512;
                    } else {
                        j14 = 256;
                    }
                    j10 |= j14;
                }
                if ((j10 & 14) != 0) {
                    if (zIsEmpty) {
                        j10 |= 2048;
                    } else {
                        j10 |= 1024;
                    }
                }
                j13 = j10 & 12;
                if (j13 == 0 && zIsEmpty) {
                    i12 = 8;
                } else {
                    i12 = 0;
                }
                bVarM29979a2 = j13 != 0 ? C23636b.m29979a(charSequence2, C0226f.m469a(this.f75341Y)) : null;
                i11 = i12;
            } else {
                i11 = 0;
                zIsEmpty = false;
            }
            if ((j10 & 1024) == 0 && drawable == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            j11 = j10 & 14;
            if (j11 != 0) {
                z11 = zIsEmpty ? true : z10;
                if (j11 != 0) {
                    if (z11) {
                        j12 = 128;
                    } else {
                        j12 = 64;
                    }
                    j10 |= j12;
                }
                i13 = z11 ? 8 : 0;
            }
            if ((j10 & 10) != 0) {
                this.f75340X.setImageDrawable(drawable);
            }
            if ((14 & j10) != 0) {
                this.f75340X.setVisibility(i13);
            }
            if ((j10 & 12) != 0) {
                this.f75341Y.setVisibility(i11);
                this.f75341Y.setTextFuture(bVarM29979a2);
            }
            if ((j10 & 9) != 0) {
                this.f75342Z.setVisibility(i10);
                this.f75342Z.setTextFuture(bVarM29979a);
            }
        }
        bVarM29979a = null;
        i10 = 0;
        if ((j10 & 14) != 0) {
            zIsEmpty = TextUtils.isEmpty(charSequence2);
            if ((j10 & 12) != 0) {
                if (zIsEmpty) {
                    j14 = 512;
                } else {
                    j14 = 256;
                }
                j10 |= j14;
            }
            if ((j10 & 14) != 0) {
                if (zIsEmpty) {
                    j10 |= 2048;
                } else {
                    j10 |= 1024;
                }
            }
            j13 = j10 & 12;
            if (j13 == 0) {
                i12 = 0;
            } else {
                i12 = 0;
            }
            if (j13 != 0) {
            }
            i11 = i12;
        } else {
            i11 = 0;
            zIsEmpty = false;
        }
        if ((j10 & 1024) == 0) {
            z10 = false;
        } else {
            z10 = false;
        }
        j11 = j10 & 14;
        if (j11 != 0) {
            if (zIsEmpty) {
            }
            if (j11 != 0) {
                if (z11) {
                    j12 = 128;
                } else {
                    j12 = 64;
                }
                j10 |= j12;
            }
            i13 = z11 ? 8 : 0;
        }
        if ((j10 & 10) != 0) {
            this.f75340X.setImageDrawable(drawable);
        }
        if ((14 & j10) != 0) {
            this.f75340X.setVisibility(i13);
        }
        if ((j10 & 12) != 0) {
            this.f75341Y.setVisibility(i11);
            this.f75341Y.setTextFuture(bVarM29979a2);
        }
        if ((j10 & 9) != 0) {
            this.f75342Z.setVisibility(i10);
            this.f75342Z.setTextFuture(bVarM29979a);
        }
    }

    @Override // p829q8.AbstractC22671u9
    /* JADX INFO: renamed from: o0 */
    public final void mo29064o0(CharSequence charSequence) {
        this.f75343a0 = charSequence;
        synchronized (this) {
            this.f75410d0 |= 1;
        }
        notifyPropertyChanged(99);
        m11684b0();
    }

    @Override // p829q8.AbstractC22671u9
    /* JADX INFO: renamed from: p0 */
    public final void mo29065p0(CharSequence charSequence) {
        this.f75344b0 = charSequence;
        synchronized (this) {
            this.f75410d0 |= 4;
        }
        notifyPropertyChanged(110);
        m11684b0();
    }

    @Override // p829q8.AbstractC22671u9
    /* JADX INFO: renamed from: q0 */
    public final void mo29066q0(Drawable drawable) {
        this.f75345c0 = drawable;
        synchronized (this) {
            this.f75410d0 |= 2;
        }
        notifyPropertyChanged(111);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f75410d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f75410d0 = 8L;
        }
        m11684b0();
    }
}
