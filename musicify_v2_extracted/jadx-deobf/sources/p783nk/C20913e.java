package p783nk;

import bi.C10080s;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import lk.C20411a;
import mk.C20710c;
import p234L0.C3408a;
import p399T1.C6263a;
import p721jk.AbstractC19595p;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19593n;
import p721jk.C19604y;
import p721jk.InterfaceC19584e;
import p721jk.InterfaceC19585f;
import p739kk.C19958b;
import p805ok.C21254a;
import p805ok.C21255b;
import p805ok.C21259f;
import p805ok.C21261h;
import sk.C23242h;

/* JADX INFO: renamed from: nk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20913e implements InterfaceC19584e {

    /* JADX INFO: renamed from: H */
    public volatile boolean f67845H;

    /* JADX INFO: renamed from: L */
    public volatile C20911c f67846L;

    /* JADX INFO: renamed from: M */
    public volatile C20915g f67847M;

    /* JADX INFO: renamed from: a */
    public final C19604y f67848a;

    /* JADX INFO: renamed from: b */
    public final C19572A f67849b;

    /* JADX INFO: renamed from: c */
    public final C20919k f67850c;

    /* JADX INFO: renamed from: d */
    public final AbstractC19595p f67851d;

    /* JADX INFO: renamed from: e */
    public final C20914f f67852e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f67853f;

    /* JADX INFO: renamed from: g */
    public Throwable f67854g;

    /* JADX INFO: renamed from: h */
    public C20912d f67855h;

    /* JADX INFO: renamed from: j */
    public C20915g f67856j;

    /* JADX INFO: renamed from: k */
    public C20911c f67857k;

    /* JADX INFO: renamed from: l */
    public boolean f67858l;

    /* JADX INFO: renamed from: x */
    public boolean f67859x;

    /* JADX INFO: renamed from: y */
    public boolean f67860y;

    /* JADX INFO: renamed from: nk.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final InterfaceC19585f f67861a;

        /* JADX INFO: renamed from: b */
        public volatile AtomicInteger f67862b = new AtomicInteger(0);

        public a(InterfaceC19585f interfaceC19585f) {
            this.f67861a = interfaceC19585f;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C19593n c19593n;
            String strConcat = "OkHttp ".concat(C20913e.this.f67849b.f62867a.m26045h());
            C20913e c20913e = C20913e.this;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(strConcat);
            try {
                c20913e.f67852e.m30778h();
                boolean z10 = false;
                try {
                    try {
                        try {
                            this.f67861a.onResponse(c20913e, c20913e.m27480f());
                            c19593n = c20913e.f67848a.f63098a;
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            if (z10) {
                                C23242h c23242h = C23242h.f77556a;
                                C23242h c23242h2 = C23242h.f77556a;
                                StringBuilder sb2 = new StringBuilder("Callback failure for ");
                                StringBuilder sb3 = new StringBuilder();
                                C6263a.m8587a(sb3, c20913e.f67845H ? "canceled " : "", "call", " to ");
                                sb3.append(c20913e.f67849b.f62867a.m26045h());
                                sb2.append(sb3.toString());
                                String string = sb2.toString();
                                c23242h2.getClass();
                                C23242h.m29543g(4, string, e);
                            } else {
                                this.f67861a.onFailure(c20913e, e);
                            }
                            c19593n = c20913e.f67848a.f63098a;
                        } catch (Throwable th2) {
                            th = th2;
                            z10 = true;
                            c20913e.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th);
                                C3408a.m5302g(iOException, th);
                                this.f67861a.onFailure(c20913e, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        c20913e.f67848a.f63098a.m26017c(this);
                        throw th3;
                    }
                } catch (IOException e11) {
                    e = e11;
                } catch (Throwable th4) {
                    th = th4;
                }
                c19593n.m26017c(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: nk.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends WeakReference<C20913e> {

        /* JADX INFO: renamed from: a */
        public final Throwable f67864a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C20913e referent, Throwable th2) {
            super(referent);
            C19981l.m26525g(referent, "referent");
            this.f67864a = th2;
        }
    }

    public C20913e(C19604y client, C19572A originalRequest) {
        C19981l.m26525g(client, "client");
        C19981l.m26525g(originalRequest, "originalRequest");
        this.f67848a = client;
        this.f67849b = originalRequest;
        this.f67850c = (C20919k) client.f63100b.f6857a;
        AbstractC19595p this_asFactory = (AbstractC19595p) client.f63106e.f8346a;
        C19981l.m26525g(this_asFactory, "$this_asFactory");
        this.f67851d = this_asFactory;
        C20914f c20914f = new C20914f(this);
        long j10 = client.f63097Z;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c20914f.mo30777g(j10);
        this.f67852e = c20914f;
        this.f67853f = new AtomicBoolean();
        this.f67860y = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m27476a(C20915g c20915g) {
        byte[] bArr = C19958b.f64575a;
        if (this.f67856j != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f67856j = c20915g;
        c20915g.f67880p.add(new b(this, this.f67854g));
    }

    /* JADX INFO: renamed from: b */
    public final <E extends IOException> E m27477b(E e10) {
        E interruptedIOException;
        Socket socketM27483i;
        byte[] bArr = C19958b.f64575a;
        C20915g c20915g = this.f67856j;
        if (c20915g != null) {
            synchronized (c20915g) {
                socketM27483i = m27483i();
            }
            if (this.f67856j == null) {
                if (socketM27483i != null) {
                    C19958b.m26463e(socketM27483i);
                }
                this.f67851d.connectionReleased(this, c20915g);
            } else if (socketM27483i != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (this.f67852e.m30779i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (e10 != null) {
                interruptedIOException.initCause(e10);
            }
        } else {
            interruptedIOException = e10;
        }
        if (e10 == null) {
            this.f67851d.callEnd(this);
            return interruptedIOException;
        }
        AbstractC19595p abstractC19595p = this.f67851d;
        C19981l.m26522d(interruptedIOException);
        abstractC19595p.callFailed(this, interruptedIOException);
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: c */
    public final void m27478c() {
        C23242h c23242h = C23242h.f77556a;
        C23242h.f77556a.getClass();
        this.f67854g = C23242h.f77557b.isLoggable(Level.FINE) ? new Throwable("response.body().close()") : null;
        this.f67851d.callStart(this);
    }

    @Override // p721jk.InterfaceC19584e
    public final void cancel() {
        Socket socket;
        if (this.f67845H) {
            return;
        }
        this.f67845H = true;
        C20911c c20911c = this.f67846L;
        if (c20911c != null) {
            c20911c.f67821d.cancel();
        }
        C20915g c20915g = this.f67847M;
        if (c20915g != null && (socket = c20915g.f67867c) != null) {
            C19958b.m26463e(socket);
        }
        this.f67851d.canceled(this);
    }

    public final Object clone() {
        return new C20913e(this.f67848a, this.f67849b);
    }

    @Override // p721jk.InterfaceC19584e
    /* JADX INFO: renamed from: d */
    public final C19575D mo25995d() {
        if (!this.f67853f.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f67852e.m30778h();
        m27478c();
        try {
            C19593n c19593n = this.f67848a.f63098a;
            synchronized (c19593n) {
                c19593n.f63030d.add(this);
            }
            C19575D c19575dM27480f = m27480f();
            C19593n c19593n2 = this.f67848a.f63098a;
            c19593n2.getClass();
            c19593n2.m26016b(c19593n2.f63030d, this);
            return c19575dM27480f;
        } catch (Throwable th2) {
            C19593n c19593n3 = this.f67848a.f63098a;
            c19593n3.getClass();
            c19593n3.m26016b(c19593n3.f63030d, this);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m27479e(boolean z10) {
        C20911c c20911c;
        synchronized (this) {
            if (!this.f67860y) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.f64582a;
        }
        if (z10 && (c20911c = this.f67846L) != null) {
            c20911c.f67821d.cancel();
            c20911c.f67818a.m27481g(c20911c, true, true, null);
        }
        this.f67857k = null;
    }

    /* JADX INFO: renamed from: f */
    public final C19575D m27480f() throws IOException {
        ArrayList arrayList = new ArrayList();
        C10080s.m14400D(this.f67848a.f63102c, arrayList);
        arrayList.add(new C21261h(this.f67848a));
        arrayList.add(new C21254a(this.f67848a.f63112k));
        arrayList.add(new C20411a(this.f67848a.f63113l));
        arrayList.add(C20909a.f67813a);
        C10080s.m14400D(this.f67848a.f63104d, arrayList);
        arrayList.add(new C21255b());
        C19572A c19572a = this.f67849b;
        C19604y c19604y = this.f67848a;
        try {
            try {
                C19575D c19575dMo26058b = new C21259f(this, arrayList, 0, null, c19572a, c19604y.f63099a0, c19604y.f63101b0, c19604y.f63103c0).mo26058b(this.f67849b);
                if (this.f67845H) {
                    C19958b.m26462d(c19575dMo26058b);
                    throw new IOException("Canceled");
                }
                m27482h(null);
                return c19575dMo26058b;
            } catch (IOException e10) {
                IOException iOExceptionM27482h = m27482h(e10);
                C19981l.m26523e(iOExceptionM27482h, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionM27482h;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                m27482h(null);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001c), top: B:54:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001c), top: B:54:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    /* JADX INFO: renamed from: g */
    public final <E extends IOException> E m27481g(C20911c exchange, boolean z10, boolean z11, E e10) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        C19981l.m26525g(exchange, "exchange");
        if (exchange.equals(this.f67846L)) {
            synchronized (this) {
                z12 = false;
                if (z10) {
                    try {
                        if (this.f67858l) {
                            if (z10) {
                                this.f67858l = false;
                            }
                            if (z11) {
                                this.f67859x = false;
                            }
                            z14 = this.f67858l;
                            if (z14) {
                                z15 = false;
                            } else {
                                z15 = false;
                            }
                            if (!z14) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        } else if (z11 || !this.f67859x) {
                            z13 = false;
                        } else {
                            if (z10) {
                                this.f67858l = false;
                            }
                            if (z11) {
                                this.f67859x = false;
                            }
                            z14 = this.f67858l;
                            if (z14 || this.f67859x) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 && !this.f67859x && !this.f67860y) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        }
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    if (z11) {
                    }
                    z13 = false;
                    Unit unit2 = Unit.f64582a;
                }
            }
            if (z12) {
                this.f67846L = null;
                C20915g c20915g = this.f67856j;
                if (c20915g != null) {
                    synchronized (c20915g) {
                        c20915g.f67877m++;
                    }
                }
            }
            if (z13) {
                return (E) m27477b(e10);
            }
        }
        return e10;
    }

    /* JADX INFO: renamed from: h */
    public final IOException m27482h(IOException iOException) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.f67860y) {
                    this.f67860y = false;
                    if (!this.f67858l && !this.f67859x) {
                        z10 = true;
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10 ? m27477b(iOException) : iOException;
    }

    /* JADX INFO: renamed from: i */
    public final Socket m27483i() {
        C20915g c20915g = this.f67856j;
        C19981l.m26522d(c20915g);
        byte[] bArr = C19958b.f64575a;
        ArrayList arrayList = c20915g.f67880p;
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (C19981l.m26521c(((Reference) it.next()).get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i10);
        this.f67856j = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        c20915g.f67881q = System.nanoTime();
        C20919k c20919k = this.f67850c;
        c20919k.getClass();
        byte[] bArr2 = C19958b.f64575a;
        boolean z10 = c20915g.f67874j;
        C20710c c20710c = c20919k.f67890c;
        if (!z10 && c20919k.f67888a != 0) {
            c20710c.m27270c(c20919k.f67891d, 0L);
            return null;
        }
        c20915g.f67874j = true;
        ConcurrentLinkedQueue<C20915g> concurrentLinkedQueue = c20919k.f67892e;
        concurrentLinkedQueue.remove(c20915g);
        if (concurrentLinkedQueue.isEmpty()) {
            c20710c.m27268a();
        }
        Socket socket = c20915g.f67868d;
        C19981l.m26522d(socket);
        return socket;
    }

    @Override // p721jk.InterfaceC19584e
    public final boolean isCanceled() {
        return this.f67845H;
    }

    @Override // p721jk.InterfaceC19584e
    /* JADX INFO: renamed from: u */
    public final C19572A mo25996u() {
        return this.f67849b;
    }

    @Override // p721jk.InterfaceC19584e
    /* JADX INFO: renamed from: z0 */
    public final void mo25997z0(InterfaceC19585f interfaceC19585f) {
        a next;
        if (!this.f67853f.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        m27478c();
        C19593n c19593n = this.f67848a.f63098a;
        a aVar = new a(interfaceC19585f);
        c19593n.getClass();
        synchronized (c19593n) {
            c19593n.f63028b.add(aVar);
            String str = this.f67849b.f62867a.f63050d;
            Iterator<a> it = c19593n.f63029c.iterator();
            do {
                if (!it.hasNext()) {
                    Iterator<a> it2 = c19593n.f63028b.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!C19981l.m26521c(C20913e.this.f67849b.f62867a.f63050d, str));
                } else {
                    next = it.next();
                }
            } while (!C19981l.m26521c(C20913e.this.f67849b.f62867a.f63050d, str));
            if (next != null) {
                aVar.f67862b = next.f67862b;
            }
            Unit unit = Unit.f64582a;
        }
        c19593n.m26018d();
    }
}
