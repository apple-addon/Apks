package nk;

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
import jk.A;
import jk.D;
import jk.InterfaceC5166e;
import jk.InterfaceC5167f;
import jk.n;
import jk.p;
import jk.y;
import kotlin.Unit;
import p042bi.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements InterfaceC5166e {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public volatile boolean f66184H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public volatile c f66185L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public volatile g f66186M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f66187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f66188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f66189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f66190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f66191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f66192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f66193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f66194h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g f66195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f66196k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f66197x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f66198y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC5167f f66199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile AtomicInteger f66200b = new AtomicInteger(0);

        public a(InterfaceC5167f interfaceC5167f) {
            this.f66199a = interfaceC5167f;
        }

        @Override // java.lang.Runnable
        public final void run() {
            n nVar;
            String strConcat = "OkHttp ".concat(e.this.f66188b.f61278a.h());
            e eVar = e.this;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(strConcat);
            try {
                eVar.f66191e.h();
                boolean z10 = false;
                try {
                    try {
                        try {
                            this.f66199a.onResponse(eVar, eVar.f());
                            nVar = eVar.f66187a.f61503a;
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            if (z10) {
                                sk.h hVar = sk.h.f75819a;
                                sk.h hVar2 = sk.h.f75819a;
                                StringBuilder sb2 = new StringBuilder("Callback failure for ");
                                StringBuilder sb3 = new StringBuilder();
                                T1.a.a(sb3, eVar.f66184H ? "canceled " : "", "call", " to ");
                                sb3.append(eVar.f66188b.f61278a.h());
                                sb2.append(sb3.toString());
                                String string = sb2.toString();
                                hVar2.getClass();
                                sk.h.g(4, string, e);
                            } else {
                                this.f66199a.onFailure(eVar, e);
                            }
                            nVar = eVar.f66187a.f61503a;
                        } catch (Throwable th2) {
                            th = th2;
                            z10 = true;
                            eVar.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th);
                                L0.a.g(iOException, th);
                                this.f66199a.onFailure(eVar, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        eVar.f66187a.f61503a.c(this);
                        throw th3;
                    }
                } catch (IOException e11) {
                    e = e11;
                } catch (Throwable th4) {
                    th = th4;
                }
                nVar.c(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends WeakReference<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f66202a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e referent, Throwable th2) {
            super(referent);
            kotlin.jvm.internal.l.g(referent, "referent");
            this.f66202a = th2;
        }
    }

    public e(y client, A originalRequest) {
        kotlin.jvm.internal.l.g(client, "client");
        kotlin.jvm.internal.l.g(originalRequest, "originalRequest");
        this.f66187a = client;
        this.f66188b = originalRequest;
        this.f66189c = (k) client.f61505b.f6792a;
        p this_asFactory = (p) client.f61511e.f8253a;
        kotlin.jvm.internal.l.g(this_asFactory, "$this_asFactory");
        this.f66190d = this_asFactory;
        f fVar = new f(this);
        long j10 = client.f61502Z;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        fVar.g(j10);
        this.f66191e = fVar;
        this.f66192f = new AtomicBoolean();
        this.f66198y = true;
    }

    public final void a(g gVar) {
        byte[] bArr = kk.b.f62957a;
        if (this.f66195j != null) {
            throw new IllegalStateException("Check failed.");
        }
        this.f66195j = gVar;
        gVar.f66217p.add(new b(this, this.f66193g));
    }

    public final <E extends IOException> E b(E e10) {
        E interruptedIOException;
        Socket socketI;
        byte[] bArr = kk.b.f62957a;
        g gVar = this.f66195j;
        if (gVar != null) {
            synchronized (gVar) {
                socketI = i();
            }
            if (this.f66195j == null) {
                if (socketI != null) {
                    kk.b.e(socketI);
                }
                this.f66190d.connectionReleased(this, gVar);
            } else if (socketI != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (this.f66191e.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (e10 != null) {
                interruptedIOException.initCause(e10);
            }
        } else {
            interruptedIOException = e10;
        }
        if (e10 == null) {
            this.f66190d.callEnd(this);
            return interruptedIOException;
        }
        p pVar = this.f66190d;
        kotlin.jvm.internal.l.d(interruptedIOException);
        pVar.callFailed(this, interruptedIOException);
        return interruptedIOException;
    }

    public final void c() {
        sk.h hVar = sk.h.f75819a;
        sk.h.f75819a.getClass();
        this.f66193g = sk.h.f75820b.isLoggable(Level.FINE) ? new Throwable("response.body().close()") : null;
        this.f66190d.callStart(this);
    }

    @Override // jk.InterfaceC5166e
    public final void cancel() {
        Socket socket;
        if (this.f66184H) {
            return;
        }
        this.f66184H = true;
        c cVar = this.f66185L;
        if (cVar != null) {
            cVar.f66160d.cancel();
        }
        g gVar = this.f66186M;
        if (gVar != null && (socket = gVar.f66205c) != null) {
            kk.b.e(socket);
        }
        this.f66190d.canceled(this);
    }

    public final Object clone() {
        return new e(this.f66187a, this.f66188b);
    }

    @Override // jk.InterfaceC5166e
    public final D d() {
        if (!this.f66192f.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f66191e.h();
        c();
        try {
            n nVar = this.f66187a.f61503a;
            synchronized (nVar) {
                nVar.f61435d.add(this);
            }
            D dF = f();
            n nVar2 = this.f66187a.f61503a;
            nVar2.getClass();
            nVar2.b(nVar2.f61435d, this);
            return dF;
        } catch (Throwable th2) {
            n nVar3 = this.f66187a.f61503a;
            nVar3.getClass();
            nVar3.b(nVar3.f61435d, this);
            throw th2;
        }
    }

    public final void e(boolean z10) {
        c cVar;
        synchronized (this) {
            if (!this.f66198y) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.f62964a;
        }
        if (z10 && (cVar = this.f66185L) != null) {
            cVar.f66160d.cancel();
            cVar.f66157a.g(cVar, true, true, null);
        }
        this.f66196k = null;
    }

    public final D f() throws IOException {
        ArrayList arrayList = new ArrayList();
        s.D(this.f66187a.f61507c, arrayList);
        arrayList.add(new ok.h(this.f66187a));
        arrayList.add(new ok.a(this.f66187a.f61517k));
        arrayList.add(new lk.a(this.f66187a.l));
        arrayList.add(nk.a.f66152a);
        s.D(this.f66187a.f61509d, arrayList);
        arrayList.add(new ok.b());
        A a10 = this.f66188b;
        y yVar = this.f66187a;
        try {
            try {
                D dB = new ok.f(this, arrayList, 0, null, a10, yVar.f61504a0, yVar.f61506b0, yVar.f61508c0).b(this.f66188b);
                if (this.f66184H) {
                    kk.b.d(dB);
                    throw new IOException("Canceled");
                }
                h(null);
                return dB;
            } catch (IOException e10) {
                IOException iOExceptionH = h(e10);
                kotlin.jvm.internal.l.e(iOExceptionH, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionH;
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                h(null);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001c), top: B:54:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x0013, B:17:0x0022, B:19:0x0026, B:20:0x0028, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001c), top: B:54:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final <E extends IOException> E g(c exchange, boolean z10, boolean z11, E e10) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        kotlin.jvm.internal.l.g(exchange, "exchange");
        if (exchange.equals(this.f66185L)) {
            synchronized (this) {
                z12 = false;
                if (z10) {
                    try {
                        if (this.l) {
                            if (z10) {
                                this.l = false;
                            }
                            if (z11) {
                                this.f66197x = false;
                            }
                            z14 = this.l;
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
                        } else if (z11 || !this.f66197x) {
                            z13 = false;
                        } else {
                            if (z10) {
                                this.l = false;
                            }
                            if (z11) {
                                this.f66197x = false;
                            }
                            z14 = this.l;
                            if (z14 || this.f66197x) {
                                z15 = false;
                            } else {
                                z15 = true;
                            }
                            if (!z14 && !this.f66197x && !this.f66198y) {
                                z12 = true;
                            }
                            z13 = z12;
                            z12 = z15;
                        }
                        Unit unit = Unit.f62964a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    if (z11) {
                    }
                    z13 = false;
                    Unit unit2 = Unit.f62964a;
                }
            }
            if (z12) {
                this.f66185L = null;
                g gVar = this.f66195j;
                if (gVar != null) {
                    synchronized (gVar) {
                        gVar.f66214m++;
                    }
                }
            }
            if (z13) {
                return (E) b(e10);
            }
        }
        return e10;
    }

    public final IOException h(IOException iOException) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.f66198y) {
                    this.f66198y = false;
                    if (!this.l && !this.f66197x) {
                        z10 = true;
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10 ? b(iOException) : iOException;
    }

    public final Socket i() {
        g gVar = this.f66195j;
        kotlin.jvm.internal.l.d(gVar);
        byte[] bArr = kk.b.f62957a;
        ArrayList arrayList = gVar.f66217p;
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (kotlin.jvm.internal.l.c(((Reference) it.next()).get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        arrayList.remove(i10);
        this.f66195j = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        gVar.f66218q = System.nanoTime();
        k kVar = this.f66189c;
        kVar.getClass();
        byte[] bArr2 = kk.b.f62957a;
        boolean z10 = gVar.f66212j;
        mk.c cVar = kVar.f66227c;
        if (!z10 && kVar.f66225a != 0) {
            cVar.c(kVar.f66228d, 0L);
            return null;
        }
        gVar.f66212j = true;
        ConcurrentLinkedQueue<g> concurrentLinkedQueue = kVar.f66229e;
        concurrentLinkedQueue.remove(gVar);
        if (concurrentLinkedQueue.isEmpty()) {
            cVar.a();
        }
        Socket socket = gVar.f66206d;
        kotlin.jvm.internal.l.d(socket);
        return socket;
    }

    @Override // jk.InterfaceC5166e
    public final boolean isCanceled() {
        return this.f66184H;
    }

    @Override // jk.InterfaceC5166e
    public final A u() {
        return this.f66188b;
    }

    @Override // jk.InterfaceC5166e
    public final void z0(InterfaceC5167f interfaceC5167f) {
        a next;
        if (!this.f66192f.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        c();
        n nVar = this.f66187a.f61503a;
        a aVar = new a(interfaceC5167f);
        nVar.getClass();
        synchronized (nVar) {
            nVar.f61433b.add(aVar);
            String str = this.f66188b.f61278a.f61455d;
            Iterator<a> it = nVar.f61434c.iterator();
            do {
                if (!it.hasNext()) {
                    Iterator<a> it2 = nVar.f61433b.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!kotlin.jvm.internal.l.c(e.this.f66188b.f61278a.f61455d, str));
                } else {
                    next = it.next();
                }
            } while (!kotlin.jvm.internal.l.c(e.this.f66188b.f61278a.f61455d, str));
            if (next != null) {
                aVar.f66200b = next.f66200b;
            }
            Unit unit = Unit.f62964a;
        }
        nVar.d();
    }
}
