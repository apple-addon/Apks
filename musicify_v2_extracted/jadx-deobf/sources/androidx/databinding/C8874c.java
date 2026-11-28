package androidx.databinding;

import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.databinding.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8874c<C, T, A> implements Cloneable {

    /* JADX INFO: renamed from: a */
    public ArrayList f31033a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public long f31034b = 0;

    /* JADX INFO: renamed from: c */
    public long[] f31035c;

    /* JADX INFO: renamed from: d */
    public int f31036d;

    /* JADX INFO: renamed from: e */
    public final a<C, T, A> f31037e;

    /* JADX INFO: renamed from: androidx.databinding.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<C, T, A> {
        /* JADX INFO: renamed from: a */
        public abstract void mo11699a(Object obj, C8872a c8872a, int i10);
    }

    public C8874c(a<C, T, A> aVar) {
        this.f31037e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m11702a(C c10) {
        try {
            if (c10 == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.f31033a.lastIndexOf(c10);
            if (iLastIndexOf < 0 || m11703b(iLastIndexOf)) {
                this.f31033a.add(c10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11703b(int i10) {
        int i11;
        if (i10 < 64) {
            return (this.f31034b & (1 << i10)) != 0;
        }
        long[] jArr = this.f31035c;
        if (jArr != null && (i11 = (i10 / 64) - 1) < jArr.length) {
            return ((1 << (i10 % 64)) & jArr[i11]) != 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m11704c(C8872a c8872a, int i10) {
        try {
            try {
                this.f31036d++;
                int size = this.f31033a.size();
                long[] jArr = this.f31035c;
                int length = jArr == null ? -1 : jArr.length - 1;
                m11706f(c8872a, i10, length);
                m11705e(c8872a, i10, (length + 2) * 64, size, 0L);
                int i11 = this.f31036d - 1;
                this.f31036d = i11;
                if (i11 == 0) {
                    long[] jArr2 = this.f31035c;
                    if (jArr2 != null) {
                        for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                            long j10 = this.f31035c[length2];
                            if (j10 != 0) {
                                m11708h((length2 + 1) * 64, j10);
                                this.f31035c[length2] = 0;
                            }
                        }
                    }
                    long j11 = this.f31034b;
                    if (j11 != 0) {
                        m11708h(0, j11);
                        this.f31034b = 0L;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Object clone() throws CloneNotSupportedException {
        C8874c c8874c;
        CloneNotSupportedException e10;
        synchronized (this) {
            try {
                c8874c = (C8874c) super.clone();
                try {
                    c8874c.f31034b = 0L;
                    c8874c.f31035c = null;
                    c8874c.f31036d = 0;
                    c8874c.f31033a = new ArrayList();
                    int size = this.f31033a.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (!m11703b(i10)) {
                            c8874c.f31033a.add(this.f31033a.get(i10));
                        }
                    }
                } catch (CloneNotSupportedException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                }
            } catch (CloneNotSupportedException e12) {
                c8874c = null;
                e10 = e12;
            }
        }
        return c8874c;
    }

    /* JADX INFO: renamed from: e */
    public final void m11705e(C8872a c8872a, int i10, int i11, int i12, long j10) {
        long j11 = 1;
        while (i11 < i12) {
            if ((j10 & j11) == 0) {
                this.f31037e.mo11699a(this.f31033a.get(i11), c8872a, i10);
            }
            j11 <<= 1;
            i11++;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11706f(C8872a c8872a, int i10, int i11) {
        if (i11 < 0) {
            m11705e(c8872a, i10, 0, Math.min(64, this.f31033a.size()), this.f31034b);
            return;
        }
        long j10 = this.f31035c[i11];
        int i12 = (i11 + 1) * 64;
        int iMin = Math.min(this.f31033a.size(), i12 + 64);
        m11706f(c8872a, i10, i11 - 1);
        m11705e(c8872a, i10, i12, iMin, j10);
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m11707g(C c10) {
        try {
            if (this.f31036d == 0) {
                this.f31033a.remove(c10);
            } else {
                int iLastIndexOf = this.f31033a.lastIndexOf(c10);
                if (iLastIndexOf >= 0) {
                    m11709i(iLastIndexOf);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11708h(int i10, long j10) {
        long j11 = Long.MIN_VALUE;
        for (int i11 = i10 + 63; i11 >= i10; i11--) {
            if ((j10 & j11) != 0) {
                this.f31033a.remove(i11);
            }
            j11 >>>= 1;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m11709i(int i10) {
        if (i10 < 64) {
            this.f31034b = (1 << i10) | this.f31034b;
            return;
        }
        int i11 = (i10 / 64) - 1;
        long[] jArr = this.f31035c;
        if (jArr == null) {
            this.f31035c = new long[this.f31033a.size() / 64];
        } else if (jArr.length <= i11) {
            long[] jArr2 = new long[this.f31033a.size() / 64];
            long[] jArr3 = this.f31035c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f31035c = jArr2;
        }
        long[] jArr4 = this.f31035c;
        jArr4[i11] = (1 << (i10 % 64)) | jArr4[i11];
    }
}
