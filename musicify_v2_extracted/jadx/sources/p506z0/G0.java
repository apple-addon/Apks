package p506z0;

import F.L;
import F.M;
import F.X;
import F.Y;
import H0.o;
import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.h;
import p020ai.n;
import p308oi.p;
import p310p.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G0 implements F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f85874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC7007x f85875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6994q f85876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p<InterfaceC6988n, Integer, Unit> f85877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f85878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f85879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f85880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference<H0> f85881h = new AtomicReference<>(H0.InitialPending);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f85882i = F2.a.e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public X<S0> f85883j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f85884k;
    public final Z0<Object> l;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85885a;

        static {
            int[] iArr = new int[H0.values().length];
            try {
                iArr[H0.InitialPending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H0.RecomposePending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[H0.Recomposing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[H0.ApplyPending.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[H0.Applied.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[H0.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[H0.Invalid.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f85885a = iArr;
        }
    }

    public G0(A a10, AbstractC7007x abstractC7007x, C6994q c6994q, M m10, p pVar, boolean z10, b bVar, Object obj) {
        this.f85874a = a10;
        this.f85875b = abstractC7007x;
        this.f85876c = c6994q;
        this.f85877d = pVar;
        this.f85878e = z10;
        this.f85879f = bVar;
        this.f85880g = obj;
        L<Object> l = Y.f3559a;
        l.e(l, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
        this.f85883j = l;
        o oVar = new o();
        oVar.g(m10, c6994q.h0());
        this.f85884k = oVar;
        this.l = new Z0<>(bVar.f67475c);
    }

    @Override // p506z0.F0
    public final boolean a() {
        return this.f85881h.get().compareTo(H0.ApplyPending) >= 0;
    }

    @Override // p506z0.F0
    public final void apply() throws Exception {
        AtomicReference<H0> atomicReference = this.f85881h;
        try {
            switch (a.f85885a[atomicReference.get().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 4:
                    c();
                    H0 h3 = H0.ApplyPending;
                    H0 h10 = H0.Applied;
                    while (!atomicReference.compareAndSet(h3, h10)) {
                        if (atomicReference.get() != h3) {
                            K0.b("Unexpected state change from: " + h3 + " to: " + h10 + '.');
                            return;
                        }
                    }
                    return;
                case 5:
                    throw new IllegalStateException("The paused composition has already been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new n();
            }
        } catch (Exception e10) {
            atomicReference.set(H0.Invalid);
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009a A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:51:0x0100, B:54:0x010f, B:55:0x0112, B:56:0x0116, B:62:0x013e, B:64:0x0146, B:59:0x011d, B:61:0x0123, B:69:0x0151, B:70:0x0154, B:28:0x007f, B:52:0x0105), top: B:75:0x0002, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:51:0x0100, B:54:0x010f, B:55:0x0112, B:56:0x0116, B:62:0x013e, B:64:0x0146, B:59:0x011d, B:61:0x0123, B:69:0x0151, B:70:0x0154, B:28:0x007f, B:52:0x0105), top: B:75:0x0002, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0146 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:51:0x0100, B:54:0x010f, B:55:0x0112, B:56:0x0116, B:62:0x013e, B:64:0x0146, B:59:0x011d, B:61:0x0123, B:69:0x0151, B:70:0x0154, B:28:0x007f, B:52:0x0105), top: B:75:0x0002, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[LOOP:1: B:30:0x0093->B:83:?, LOOP_END, SYNTHETIC] */
    @Override // p506z0.F0
    public final boolean b(InterfaceC6979i1 interfaceC6979i1) throws Exception {
        long j10;
        H0 h3;
        H0 h10;
        AtomicReference<H0> atomicReference = this.f85881h;
        try {
            int i10 = a.f85885a[atomicReference.get().ordinal()];
            A a10 = this.f85874a;
            AbstractC7007x abstractC7007x = this.f85875b;
            switch (i10) {
                case 1:
                    C6994q c6994q = this.f85876c;
                    boolean z10 = this.f85878e;
                    if (z10) {
                        c6994q.f86165z = 100;
                        c6994q.f86164y = true;
                    }
                    try {
                        this.f85883j = abstractC7007x.b(a10, interfaceC6979i1, this.f85877d);
                        if (z10) {
                            c6994q.b0();
                        }
                        H0 h11 = H0.InitialPending;
                        H0 h12 = H0.RecomposePending;
                        while (!atomicReference.compareAndSet(h11, h12)) {
                            if (atomicReference.get() != h11) {
                                K0.b("Unexpected state change from: " + h11 + " to: " + h12 + '.');
                                if (this.f85883j.b()) {
                                    d();
                                }
                                return a();
                            }
                        }
                        if (this.f85883j.b()) {
                            d();
                        }
                        return a();
                    } catch (Throwable th2) {
                        if (z10) {
                            c6994q.b0();
                        }
                        throw th2;
                    }
                case 2:
                    H0 h13 = H0.RecomposePending;
                    H0 h14 = H0.Recomposing;
                    try {
                        while (!atomicReference.compareAndSet(h13, h14)) {
                            if (atomicReference.get() != h13) {
                                K0.b("Unexpected state change from: " + h13 + " to: " + h14 + '.');
                                j10 = this.f85882i;
                                this.f85882i = F2.a.e();
                                this.f85883j = abstractC7007x.p(a10, interfaceC6979i1, this.f85883j);
                                this.f85882i = j10;
                                h3 = H0.Recomposing;
                                h10 = H0.RecomposePending;
                                while (!atomicReference.compareAndSet(h3, h10)) {
                                    if (atomicReference.get() != h3) {
                                        K0.b("Unexpected state change from: " + h3 + " to: " + h10 + '.');
                                        if (this.f85883j.b()) {
                                            d();
                                        }
                                        return a();
                                    }
                                }
                                if (this.f85883j.b()) {
                                    d();
                                }
                                return a();
                            }
                        }
                        this.f85882i = F2.a.e();
                        this.f85883j = abstractC7007x.p(a10, interfaceC6979i1, this.f85883j);
                        this.f85882i = j10;
                        h3 = H0.Recomposing;
                        h10 = H0.RecomposePending;
                        while (!atomicReference.compareAndSet(h3, h10)) {
                            if (atomicReference.get() != h3) {
                                K0.b("Unexpected state change from: " + h3 + " to: " + h10 + '.');
                                if (this.f85883j.b()) {
                                    d();
                                }
                                return a();
                            }
                        }
                        if (this.f85883j.b()) {
                            d();
                        }
                        return a();
                    } catch (Throwable th3) {
                        this.f85882i = j10;
                        H0 h15 = H0.Recomposing;
                        H0 h16 = H0.RecomposePending;
                        while (!atomicReference.compareAndSet(h15, h16)) {
                            if (atomicReference.get() != h15) {
                                K0.b("Unexpected state change from: " + h15 + " to: " + h16 + '.');
                                throw th3;
                            }
                        }
                        throw th3;
                    }
                    j10 = this.f85882i;
                case 3:
                    C7003v.b("Recursive call to resume()");
                    throw new h();
                case 4:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new n();
            }
        } catch (Exception e10) {
            atomicReference.set(H0.Invalid);
            throw e10;
        }
    }

    public final void c() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.f85880g) {
                try {
                    Z0<Object> z10 = this.l;
                    b bVar = this.f85879f;
                    l.e(bVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                    z10.f(bVar, this.f85884k);
                    this.f85884k.c();
                    this.f85884k.d();
                    this.f85884k.b();
                    this.f85874a.f85821Q = null;
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    this.f85884k.b();
                    this.f85874a.f85821Q = null;
                    throw th2;
                }
            }
            Trace.endSection();
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    @Override // p506z0.F0
    public final void cancel() {
        L<C6964d1> l;
        this.f85881h.set(H0.Cancelled);
        o oVar = this.f85884k;
        if (oVar.f5956d.c()) {
            l = oVar.f5956d;
            oVar.f5956d = Y.a();
            oVar.f5955c.o();
        } else {
            l = null;
        }
        oVar.b();
        A a10 = this.f85874a;
        a10.f85821Q = null;
        if (l != null) {
            a10.f85825W.f5963k = l;
            a10.f85827Y = 2;
        }
    }

    public final void d() {
        boolean z10;
        H0 h3 = H0.RecomposePending;
        H0 h10 = H0.ApplyPending;
        AtomicReference<H0> atomicReference = this.f85881h;
        while (true) {
            if (atomicReference.compareAndSet(h3, h10)) {
                z10 = true;
                break;
            } else if (atomicReference.get() != h3) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            return;
        }
        K0.b("Unexpected state change from: " + h3 + " to: " + h10 + '.');
    }
}
