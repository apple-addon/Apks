package p154H3;

import com.google.android.exoplayer2.C16311C;
import java.util.ArrayDeque;
import p112F3.C1255m;
import p154H3.AbstractC1891g;
import p154H3.C1889e;
import p154H3.C1890f;

/* JADX INFO: renamed from: H3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1892h<I extends C1890f, O extends AbstractC1891g, E extends C1889e> implements InterfaceC1888d<I, O, E> {

    /* JADX INFO: renamed from: a */
    public final a f6125a;

    /* JADX INFO: renamed from: e */
    public final I[] f6129e;

    /* JADX INFO: renamed from: f */
    public final O[] f6130f;

    /* JADX INFO: renamed from: g */
    public int f6131g;

    /* JADX INFO: renamed from: h */
    public int f6132h;

    /* JADX INFO: renamed from: i */
    public I f6133i;

    /* JADX INFO: renamed from: j */
    public E f6134j;

    /* JADX INFO: renamed from: k */
    public boolean f6135k;

    /* JADX INFO: renamed from: l */
    public boolean f6136l;

    /* JADX INFO: renamed from: b */
    public final Object f6126b = new Object();

    /* JADX INFO: renamed from: m */
    public long f6137m = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: c */
    public final ArrayDeque<I> f6127c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    public final ArrayDeque<O> f6128d = new ArrayDeque<>();

    /* JADX INFO: renamed from: H3.h$a */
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
            } while (AbstractC1892h.this.m3190g());
        }
    }

    public AbstractC1892h(I[] iArr, O[] oArr) {
        this.f6129e = iArr;
        this.f6131g = iArr.length;
        for (int i10 = 0; i10 < this.f6131g; i10++) {
            ((I[]) this.f6129e)[i10] = mo3186c();
        }
        this.f6130f = oArr;
        this.f6132h = oArr.length;
        for (int i11 = 0; i11 < this.f6132h; i11++) {
            ((O[]) this.f6130f)[i11] = mo3187d();
        }
        a aVar = new a();
        this.f6125a = aVar;
        aVar.start();
    }

    @Override // p154H3.InterfaceC1888d
    /* JADX INFO: renamed from: a */
    public final void mo3178a(long j10) {
        synchronized (this.f6126b) {
            try {
                C1255m.m2211y(this.f6131g == this.f6129e.length || this.f6135k);
                this.f6137m = j10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract I mo3186c();

    /* JADX INFO: renamed from: d */
    public abstract O mo3187d();

    @Override // p154H3.InterfaceC1888d
    public final Object dequeueInputBuffer() throws C1889e {
        I i10;
        synchronized (this.f6126b) {
            try {
                E e10 = this.f6134j;
                if (e10 != null) {
                    throw e10;
                }
                C1255m.m2211y(this.f6133i == null);
                int i11 = this.f6131g;
                if (i11 == 0) {
                    i10 = null;
                } else {
                    I[] iArr = this.f6129e;
                    int i12 = i11 - 1;
                    this.f6131g = i12;
                    i10 = iArr[i12];
                }
                this.f6133i = i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public abstract E mo3188e(Throwable th2);

    /* JADX INFO: renamed from: f */
    public abstract E mo3189f(I i10, O o10, boolean z10);

    @Override // p154H3.InterfaceC1888d
    public final void flush() {
        synchronized (this.f6126b) {
            try {
                this.f6135k = true;
                I i10 = this.f6133i;
                if (i10 != null) {
                    i10.mo3180g();
                    int i11 = this.f6131g;
                    this.f6131g = i11 + 1;
                    this.f6129e[i11] = i10;
                    this.f6133i = null;
                }
                while (!this.f6127c.isEmpty()) {
                    I iRemoveFirst = this.f6127c.removeFirst();
                    iRemoveFirst.mo3180g();
                    int i12 = this.f6131g;
                    this.f6131g = i12 + 1;
                    this.f6129e[i12] = iRemoveFirst;
                }
                while (!this.f6128d.isEmpty()) {
                    this.f6128d.removeFirst().mo3185n();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3190g() throws InterruptedException {
        boolean z10;
        E e10;
        synchronized (this.f6126b) {
            while (!this.f6136l) {
                try {
                    if (!this.f6127c.isEmpty() && this.f6132h > 0) {
                        break;
                    }
                    this.f6126b.wait();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f6136l) {
                return false;
            }
            I iRemoveFirst = this.f6127c.removeFirst();
            O[] oArr = this.f6130f;
            int i10 = this.f6132h - 1;
            this.f6132h = i10;
            O o10 = oArr[i10];
            boolean z11 = this.f6135k;
            this.f6135k = false;
            if (iRemoveFirst.m3177e(4)) {
                o10.m3176a(4);
            } else {
                o10.f6123b = iRemoveFirst.f6120f;
                if (iRemoveFirst.m3177e(134217728)) {
                    o10.m3176a(134217728);
                }
                long j10 = iRemoveFirst.f6120f;
                synchronized (this.f6126b) {
                    long j11 = this.f6137m;
                    z10 = j11 == C16311C.TIME_UNSET || j10 >= j11;
                }
                if (!z10) {
                    o10.f6124c = true;
                }
                try {
                    e10 = (E) mo3189f(iRemoveFirst, o10, z11);
                } catch (OutOfMemoryError e11) {
                    e10 = (E) mo3188e(e11);
                } catch (RuntimeException e12) {
                    e10 = (E) mo3188e(e12);
                }
                if (e10 != null) {
                    synchronized (this.f6126b) {
                        this.f6134j = e10;
                    }
                    return false;
                }
            }
            synchronized (this.f6126b) {
                try {
                    if (this.f6135k || o10.f6124c) {
                        o10.mo3185n();
                    } else {
                        this.f6128d.addLast(o10);
                    }
                    iRemoveFirst.mo3180g();
                    int i11 = this.f6131g;
                    this.f6131g = i11 + 1;
                    this.f6129e[i11] = iRemoveFirst;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return true;
        }
    }

    @Override // p154H3.InterfaceC1888d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final O dequeueOutputBuffer() throws C1889e {
        synchronized (this.f6126b) {
            try {
                E e10 = this.f6134j;
                if (e10 != null) {
                    throw e10;
                }
                if (this.f6128d.isEmpty()) {
                    return null;
                }
                return this.f6128d.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p154H3.InterfaceC1888d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void mo3179b(I i10) throws C1889e {
        synchronized (this.f6126b) {
            try {
                E e10 = this.f6134j;
                if (e10 != null) {
                    throw e10;
                }
                C1255m.m2200n(i10 == this.f6133i);
                this.f6127c.addLast(i10);
                if (!this.f6127c.isEmpty() && this.f6132h > 0) {
                    this.f6126b.notify();
                }
                this.f6133i = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m3193j(O o10) {
        synchronized (this.f6126b) {
            o10.mo3184g();
            int i10 = this.f6132h;
            this.f6132h = i10 + 1;
            this.f6130f[i10] = o10;
            if (!this.f6127c.isEmpty() && this.f6132h > 0) {
                this.f6126b.notify();
            }
        }
    }

    @Override // p154H3.InterfaceC1888d
    public final void release() {
        synchronized (this.f6126b) {
            this.f6136l = true;
            this.f6126b.notify();
        }
        try {
            this.f6125a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
