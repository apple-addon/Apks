package H3;

import F3.m;
import H3.e;
import H3.f;
import H3.g;
import com.google.android.exoplayer2.C;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h<I extends f, O extends g, E extends e> implements d<I, O, E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6075a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I[] f6079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O[] f6080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public I f6083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public E f6084j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6085k;
    public boolean l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6076b = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6086m = C.TIME_UNSET;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque<I> f6077c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque<O> f6078d = new ArrayDeque<>();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Thread {
        public a() {
            super("ExoPlayer:SimpleDecoder");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            do {
                try {
                } catch (InterruptedException e10) {
                    throw new IllegalStateException(e10);
                }
            } while (h.this.g());
        }
    }

    public h(I[] iArr, O[] oArr) {
        this.f6079e = iArr;
        this.f6081g = iArr.length;
        for (int i10 = 0; i10 < this.f6081g; i10++) {
            ((I[]) this.f6079e)[i10] = c();
        }
        this.f6080f = oArr;
        this.f6082h = oArr.length;
        for (int i11 = 0; i11 < this.f6082h; i11++) {
            ((O[]) this.f6080f)[i11] = d();
        }
        a aVar = new a();
        this.f6075a = aVar;
        aVar.start();
    }

    @Override // H3.d
    public final void a(long j10) {
        synchronized (this.f6076b) {
            try {
                m.y(this.f6081g == this.f6079e.length || this.f6085k);
                this.f6086m = j10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract I c();

    public abstract O d();

    @Override // H3.d
    public final Object dequeueInputBuffer() throws e {
        I i10;
        synchronized (this.f6076b) {
            try {
                E e10 = this.f6084j;
                if (e10 != null) {
                    throw e10;
                }
                m.y(this.f6083i == null);
                int i11 = this.f6081g;
                if (i11 == 0) {
                    i10 = null;
                } else {
                    I[] iArr = this.f6079e;
                    int i12 = i11 - 1;
                    this.f6081g = i12;
                    i10 = iArr[i12];
                }
                this.f6083i = i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    public abstract E e(Throwable th2);

    public abstract E f(I i10, O o10, boolean z10);

    @Override // H3.d
    public final void flush() {
        synchronized (this.f6076b) {
            try {
                this.f6085k = true;
                I i10 = this.f6083i;
                if (i10 != null) {
                    i10.g();
                    int i11 = this.f6081g;
                    this.f6081g = i11 + 1;
                    this.f6079e[i11] = i10;
                    this.f6083i = null;
                }
                while (!this.f6077c.isEmpty()) {
                    I iRemoveFirst = this.f6077c.removeFirst();
                    iRemoveFirst.g();
                    int i12 = this.f6081g;
                    this.f6081g = i12 + 1;
                    this.f6079e[i12] = iRemoveFirst;
                }
                while (!this.f6078d.isEmpty()) {
                    this.f6078d.removeFirst().n();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean g() throws InterruptedException {
        boolean z10;
        E e10;
        synchronized (this.f6076b) {
            while (!this.l) {
                try {
                    if (!this.f6077c.isEmpty() && this.f6082h > 0) {
                        break;
                    }
                    this.f6076b.wait();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.l) {
                return false;
            }
            I iRemoveFirst = this.f6077c.removeFirst();
            O[] oArr = this.f6080f;
            int i10 = this.f6082h - 1;
            this.f6082h = i10;
            O o10 = oArr[i10];
            boolean z11 = this.f6085k;
            this.f6085k = false;
            if (iRemoveFirst.e(4)) {
                o10.a(4);
            } else {
                o10.f6073b = iRemoveFirst.f6070f;
                if (iRemoveFirst.e(134217728)) {
                    o10.a(134217728);
                }
                long j10 = iRemoveFirst.f6070f;
                synchronized (this.f6076b) {
                    long j11 = this.f6086m;
                    z10 = j11 == C.TIME_UNSET || j10 >= j11;
                }
                if (!z10) {
                    o10.f6074c = true;
                }
                try {
                    e10 = (E) f(iRemoveFirst, o10, z11);
                } catch (OutOfMemoryError e11) {
                    e10 = (E) e(e11);
                } catch (RuntimeException e12) {
                    e10 = (E) e(e12);
                }
                if (e10 != null) {
                    synchronized (this.f6076b) {
                        this.f6084j = e10;
                    }
                    return false;
                }
            }
            synchronized (this.f6076b) {
                try {
                    if (this.f6085k || o10.f6074c) {
                        o10.n();
                    } else {
                        this.f6078d.addLast(o10);
                    }
                    iRemoveFirst.g();
                    int i11 = this.f6081g;
                    this.f6081g = i11 + 1;
                    this.f6079e[i11] = iRemoveFirst;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return true;
        }
    }

    @Override // H3.d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final O dequeueOutputBuffer() throws e {
        synchronized (this.f6076b) {
            try {
                E e10 = this.f6084j;
                if (e10 != null) {
                    throw e10;
                }
                if (this.f6078d.isEmpty()) {
                    return null;
                }
                return this.f6078d.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // H3.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void b(I i10) throws e {
        synchronized (this.f6076b) {
            try {
                E e10 = this.f6084j;
                if (e10 != null) {
                    throw e10;
                }
                m.n(i10 == this.f6083i);
                this.f6077c.addLast(i10);
                if (!this.f6077c.isEmpty() && this.f6082h > 0) {
                    this.f6076b.notify();
                }
                this.f6083i = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void j(O o10) {
        synchronized (this.f6076b) {
            o10.g();
            int i10 = this.f6082h;
            this.f6082h = i10 + 1;
            this.f6080f[i10] = o10;
            if (!this.f6077c.isEmpty() && this.f6082h > 0) {
                this.f6076b.notify();
            }
        }
    }

    @Override // H3.d
    public final void release() {
        synchronized (this.f6076b) {
            this.l = true;
            this.f6076b.notify();
        }
        try {
            this.f6075a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
