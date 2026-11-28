package androidx.databinding;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c<C, T, A> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f30579a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f30580b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f30581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a<C, T, A> f30583e;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<C, T, A> {
        public abstract void a(Object obj, androidx.databinding.a aVar, int i10);
    }

    public c(a<C, T, A> aVar) {
        this.f30583e = aVar;
    }

    public final synchronized void a(C c10) {
        try {
            if (c10 == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.f30579a.lastIndexOf(c10);
            if (iLastIndexOf < 0 || b(iLastIndexOf)) {
                this.f30579a.add(c10);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean b(int i10) {
        int i11;
        if (i10 < 64) {
            return (this.f30580b & (1 << i10)) != 0;
        }
        long[] jArr = this.f30581c;
        if (jArr != null && (i11 = (i10 / 64) - 1) < jArr.length) {
            return ((1 << (i10 % 64)) & jArr[i11]) != 0;
        }
        return false;
    }

    public final synchronized void c(androidx.databinding.a aVar, int i10) {
        try {
            try {
                this.f30582d++;
                int size = this.f30579a.size();
                long[] jArr = this.f30581c;
                int length = jArr == null ? -1 : jArr.length - 1;
                f(aVar, i10, length);
                e(aVar, i10, (length + 2) * 64, size, 0L);
                int i11 = this.f30582d - 1;
                this.f30582d = i11;
                if (i11 == 0) {
                    long[] jArr2 = this.f30581c;
                    if (jArr2 != null) {
                        for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                            long j10 = this.f30581c[length2];
                            if (j10 != 0) {
                                h((length2 + 1) * 64, j10);
                                this.f30581c[length2] = 0;
                            }
                        }
                    }
                    long j11 = this.f30580b;
                    if (j11 != 0) {
                        h(0, j11);
                        this.f30580b = 0L;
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
        c cVar;
        CloneNotSupportedException e10;
        synchronized (this) {
            try {
                cVar = (c) super.clone();
                try {
                    cVar.f30580b = 0L;
                    cVar.f30581c = null;
                    cVar.f30582d = 0;
                    cVar.f30579a = new ArrayList();
                    int size = this.f30579a.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (!b(i10)) {
                            cVar.f30579a.add(this.f30579a.get(i10));
                        }
                    }
                } catch (CloneNotSupportedException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                }
            } catch (CloneNotSupportedException e12) {
                cVar = null;
                e10 = e12;
            }
        }
        return cVar;
    }

    public final void e(androidx.databinding.a aVar, int i10, int i11, int i12, long j10) {
        long j11 = 1;
        while (i11 < i12) {
            if ((j10 & j11) == 0) {
                this.f30583e.a(this.f30579a.get(i11), aVar, i10);
            }
            j11 <<= 1;
            i11++;
        }
    }

    public final void f(androidx.databinding.a aVar, int i10, int i11) {
        if (i11 < 0) {
            e(aVar, i10, 0, Math.min(64, this.f30579a.size()), this.f30580b);
            return;
        }
        long j10 = this.f30581c[i11];
        int i12 = (i11 + 1) * 64;
        int iMin = Math.min(this.f30579a.size(), i12 + 64);
        f(aVar, i10, i11 - 1);
        e(aVar, i10, i12, iMin, j10);
    }

    public final synchronized void g(C c10) {
        try {
            if (this.f30582d == 0) {
                this.f30579a.remove(c10);
            } else {
                int iLastIndexOf = this.f30579a.lastIndexOf(c10);
                if (iLastIndexOf >= 0) {
                    i(iLastIndexOf);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void h(int i10, long j10) {
        long j11 = Long.MIN_VALUE;
        for (int i11 = i10 + 63; i11 >= i10; i11--) {
            if ((j10 & j11) != 0) {
                this.f30579a.remove(i11);
            }
            j11 >>>= 1;
        }
    }

    public final void i(int i10) {
        if (i10 < 64) {
            this.f30580b = (1 << i10) | this.f30580b;
            return;
        }
        int i11 = (i10 / 64) - 1;
        long[] jArr = this.f30581c;
        if (jArr == null) {
            this.f30581c = new long[this.f30579a.size() / 64];
        } else if (jArr.length <= i11) {
            long[] jArr2 = new long[this.f30579a.size() / 64];
            long[] jArr3 = this.f30581c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f30581c = jArr2;
        }
        long[] jArr4 = this.f30581c;
        jArr4[i11] = (1 << (i10 % 64)) | jArr4[i11];
    }
}
