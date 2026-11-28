package p338q8;

import B2.f;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import p430v2.b;

/* JADX INFO: renamed from: q8.v9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6163v9 extends AbstractC6146u9 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73702d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (99 == i10) {
            o0((CharSequence) obj);
            return true;
        }
        if (111 == i10) {
            q0((Drawable) obj);
            return true;
        }
        if (110 != i10) {
            return false;
        }
        p0((CharSequence) obj);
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
    public final void l() {
        long j10;
        b.C0846b c0846bA;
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
            j10 = this.f73702d0;
            this.f73702d0 = 0L;
        }
        CharSequence charSequence = this.f73635a0;
        Drawable drawable = this.f73637c0;
        CharSequence charSequence2 = this.f73636b0;
        long j15 = j10 & 9;
        b.C0846b c0846bA2 = null;
        int i13 = 0;
        if (j15 != 0) {
            boolean zIsEmpty2 = TextUtils.isEmpty(charSequence);
            c0846bA = b.a(charSequence, f.a(this.f73634Z));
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
                c0846bA2 = j13 != 0 ? b.a(charSequence2, f.a(this.f73633Y)) : null;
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
                this.f73632X.setImageDrawable(drawable);
            }
            if ((14 & j10) != 0) {
                this.f73632X.setVisibility(i13);
            }
            if ((j10 & 12) != 0) {
                this.f73633Y.setVisibility(i11);
                this.f73633Y.setTextFuture(c0846bA2);
            }
            if ((j10 & 9) != 0) {
                this.f73634Z.setVisibility(i10);
                this.f73634Z.setTextFuture(c0846bA);
            }
        }
        c0846bA = null;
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
            this.f73632X.setImageDrawable(drawable);
        }
        if ((14 & j10) != 0) {
            this.f73632X.setVisibility(i13);
        }
        if ((j10 & 12) != 0) {
            this.f73633Y.setVisibility(i11);
            this.f73633Y.setTextFuture(c0846bA2);
        }
        if ((j10 & 9) != 0) {
            this.f73634Z.setVisibility(i10);
            this.f73634Z.setTextFuture(c0846bA);
        }
    }

    @Override // p338q8.AbstractC6146u9
    public final void o0(CharSequence charSequence) {
        this.f73635a0 = charSequence;
        synchronized (this) {
            this.f73702d0 |= 1;
        }
        notifyPropertyChanged(99);
        b0();
    }

    @Override // p338q8.AbstractC6146u9
    public final void p0(CharSequence charSequence) {
        this.f73636b0 = charSequence;
        synchronized (this) {
            this.f73702d0 |= 4;
        }
        notifyPropertyChanged(110);
        b0();
    }

    @Override // p338q8.AbstractC6146u9
    public final void q0(Drawable drawable) {
        this.f73637c0 = drawable;
        synchronized (this) {
            this.f73702d0 |= 2;
        }
        notifyPropertyChanged(111);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f73702d0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f73702d0 = 8L;
        }
        b0();
    }
}
