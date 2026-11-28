package p984z0;

import ai.C8531h;
import ai.C8537n;
import android.os.Trace;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p108F.AbstractC1196X;
import p108F.C1185L;
import p108F.C1186M;
import p108F.C1197Y;
import p111F2.C1236a;
import p151H0.C1859o;
import p803oi.InterfaceC21237p;
import p806p.AbstractC21289b;

/* JADX INFO: renamed from: z0.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25524G0 implements InterfaceC25521F0 {

    /* JADX INFO: renamed from: a */
    public final C25505A f87779a;

    /* JADX INFO: renamed from: b */
    public final AbstractC25634x f87780b;

    /* JADX INFO: renamed from: c */
    public final C25613q f87781c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> f87782d;

    /* JADX INFO: renamed from: e */
    public final boolean f87783e;

    /* JADX INFO: renamed from: f */
    public final AbstractC21289b f87784f;

    /* JADX INFO: renamed from: g */
    public final Object f87785g;

    /* JADX INFO: renamed from: h */
    public final AtomicReference<EnumC25527H0> f87786h = new AtomicReference<>(EnumC25527H0.InitialPending);

    /* JADX INFO: renamed from: i */
    public long f87787i = C1236a.m2153e();

    /* JADX INFO: renamed from: j */
    public AbstractC1196X<C25550S0> f87788j;

    /* JADX INFO: renamed from: k */
    public final C1859o f87789k;

    /* JADX INFO: renamed from: l */
    public final C25564Z0<Object> f87790l;

    /* JADX INFO: renamed from: z0.G0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87791a;

        static {
            int[] iArr = new int[EnumC25527H0.values().length];
            try {
                iArr[EnumC25527H0.InitialPending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25527H0.RecomposePending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25527H0.Recomposing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC25527H0.ApplyPending.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC25527H0.Applied.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC25527H0.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC25527H0.Invalid.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f87791a = iArr;
        }
    }

    public C25524G0(C25505A c25505a, AbstractC25634x abstractC25634x, C25613q c25613q, C1186M c1186m, InterfaceC21237p interfaceC21237p, boolean z10, AbstractC21289b abstractC21289b, Object obj) {
        this.f87779a = c25505a;
        this.f87780b = abstractC25634x;
        this.f87781c = c25613q;
        this.f87782d = interfaceC21237p;
        this.f87783e = z10;
        this.f87784f = abstractC21289b;
        this.f87785g = obj;
        C1185L<Object> c1185l = C1197Y.f3569a;
        C19981l.m26523e(c1185l, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
        this.f87788j = c1185l;
        C1859o c1859o = new C1859o();
        c1859o.m3085g(c1186m, c25613q.m31926h0());
        this.f87789k = c1859o;
        this.f87790l = new C25564Z0<>(abstractC21289b.f69155c);
    }

    @Override // p984z0.InterfaceC25521F0
    /* JADX INFO: renamed from: a */
    public final boolean mo31683a() {
        return this.f87786h.get().compareTo(EnumC25527H0.ApplyPending) >= 0;
    }

    @Override // p984z0.InterfaceC25521F0
    public final void apply() throws Exception {
        AtomicReference<EnumC25527H0> atomicReference = this.f87786h;
        try {
            switch (a.f87791a[atomicReference.get().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 4:
                    m31686c();
                    EnumC25527H0 enumC25527H0 = EnumC25527H0.ApplyPending;
                    EnumC25527H0 enumC25527H1 = EnumC25527H0.Applied;
                    while (!atomicReference.compareAndSet(enumC25527H0, enumC25527H1)) {
                        if (atomicReference.get() != enumC25527H0) {
                            C25535K0.m31695b("Unexpected state change from: " + enumC25527H0 + " to: " + enumC25527H1 + '.');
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
                    throw new C8537n();
            }
        } catch (Exception e10) {
            atomicReference.set(EnumC25527H0.Invalid);
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009a A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:51:0x0100, B:54:0x010f, B:55:0x0112, B:56:0x0116, B:62:0x013e, B:64:0x0146, B:59:0x011d, B:61:0x0123, B:69:0x0151, B:70:0x0154, B:28:0x007f, B:52:0x0105), top: B:75:0x0002, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[Catch: Exception -> 0x0023, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:51:0x0100, B:54:0x010f, B:55:0x0112, B:56:0x0116, B:62:0x013e, B:64:0x0146, B:59:0x011d, B:61:0x0123, B:69:0x0151, B:70:0x0154, B:28:0x007f, B:52:0x0105), top: B:75:0x0002, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0146 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #1 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:51:0x0100, B:54:0x010f, B:55:0x0112, B:56:0x0116, B:62:0x013e, B:64:0x0146, B:59:0x011d, B:61:0x0123, B:69:0x0151, B:70:0x0154, B:28:0x007f, B:52:0x0105), top: B:75:0x0002, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[LOOP:1: B:30:0x0093->B:83:?, LOOP_END, SYNTHETIC] */
    @Override // p984z0.InterfaceC25521F0
    /* JADX INFO: renamed from: b */
    public final boolean mo31684b(InterfaceC25591i1 interfaceC25591i1) throws Exception {
        long j10;
        EnumC25527H0 enumC25527H0;
        EnumC25527H0 enumC25527H1;
        AtomicReference<EnumC25527H0> atomicReference = this.f87786h;
        try {
            int i10 = a.f87791a[atomicReference.get().ordinal()];
            C25505A c25505a = this.f87779a;
            AbstractC25634x abstractC25634x = this.f87780b;
            switch (i10) {
                case 1:
                    C25613q c25613q = this.f87781c;
                    boolean z10 = this.f87783e;
                    if (z10) {
                        c25613q.f88080z = 100;
                        c25613q.f88079y = true;
                    }
                    try {
                        this.f87788j = abstractC25634x.mo31729b(c25505a, interfaceC25591i1, this.f87782d);
                        if (z10) {
                            c25613q.m31920b0();
                        }
                        EnumC25527H0 enumC25527H2 = EnumC25527H0.InitialPending;
                        EnumC25527H0 enumC25527H3 = EnumC25527H0.RecomposePending;
                        while (!atomicReference.compareAndSet(enumC25527H2, enumC25527H3)) {
                            if (atomicReference.get() != enumC25527H2) {
                                C25535K0.m31695b("Unexpected state change from: " + enumC25527H2 + " to: " + enumC25527H3 + '.');
                                if (this.f87788j.m2081b()) {
                                    m31687d();
                                }
                                return mo31683a();
                            }
                        }
                        if (this.f87788j.m2081b()) {
                            m31687d();
                        }
                        return mo31683a();
                    } catch (Throwable th2) {
                        if (z10) {
                            c25613q.m31920b0();
                        }
                        throw th2;
                    }
                case 2:
                    EnumC25527H0 enumC25527H4 = EnumC25527H0.RecomposePending;
                    EnumC25527H0 enumC25527H5 = EnumC25527H0.Recomposing;
                    try {
                        while (!atomicReference.compareAndSet(enumC25527H4, enumC25527H5)) {
                            if (atomicReference.get() != enumC25527H4) {
                                C25535K0.m31695b("Unexpected state change from: " + enumC25527H4 + " to: " + enumC25527H5 + '.');
                                j10 = this.f87787i;
                                this.f87787i = C1236a.m2153e();
                                this.f87788j = abstractC25634x.mo31741p(c25505a, interfaceC25591i1, this.f87788j);
                                this.f87787i = j10;
                                enumC25527H0 = EnumC25527H0.Recomposing;
                                enumC25527H1 = EnumC25527H0.RecomposePending;
                                while (!atomicReference.compareAndSet(enumC25527H0, enumC25527H1)) {
                                    if (atomicReference.get() != enumC25527H0) {
                                        C25535K0.m31695b("Unexpected state change from: " + enumC25527H0 + " to: " + enumC25527H1 + '.');
                                        if (this.f87788j.m2081b()) {
                                            m31687d();
                                        }
                                        return mo31683a();
                                    }
                                }
                                if (this.f87788j.m2081b()) {
                                    m31687d();
                                }
                                return mo31683a();
                            }
                        }
                        this.f87787i = C1236a.m2153e();
                        this.f87788j = abstractC25634x.mo31741p(c25505a, interfaceC25591i1, this.f87788j);
                        this.f87787i = j10;
                        enumC25527H0 = EnumC25527H0.Recomposing;
                        enumC25527H1 = EnumC25527H0.RecomposePending;
                        while (!atomicReference.compareAndSet(enumC25527H0, enumC25527H1)) {
                            if (atomicReference.get() != enumC25527H0) {
                                C25535K0.m31695b("Unexpected state change from: " + enumC25527H0 + " to: " + enumC25527H1 + '.');
                                if (this.f87788j.m2081b()) {
                                    m31687d();
                                }
                                return mo31683a();
                            }
                        }
                        if (this.f87788j.m2081b()) {
                            m31687d();
                        }
                        return mo31683a();
                    } catch (Throwable th3) {
                        this.f87787i = j10;
                        EnumC25527H0 enumC25527H6 = EnumC25527H0.Recomposing;
                        EnumC25527H0 enumC25527H7 = EnumC25527H0.RecomposePending;
                        while (!atomicReference.compareAndSet(enumC25527H6, enumC25527H7)) {
                            if (atomicReference.get() != enumC25527H6) {
                                C25535K0.m31695b("Unexpected state change from: " + enumC25527H6 + " to: " + enumC25527H7 + '.');
                                throw th3;
                            }
                        }
                        throw th3;
                    }
                    j10 = this.f87787i;
                case 3:
                    C25628v.m31961b("Recursive call to resume()");
                    throw new C8531h();
                case 4:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new C8537n();
            }
        } catch (Exception e10) {
            atomicReference.set(EnumC25527H0.Invalid);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m31686c() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.f87785g) {
                try {
                    C25564Z0<Object> c25564z0 = this.f87790l;
                    AbstractC21289b abstractC21289b = this.f87784f;
                    C19981l.m26523e(abstractC21289b, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                    c25564z0.m31760f(abstractC21289b, this.f87789k);
                    this.f87789k.m3082c();
                    this.f87789k.m3083d();
                    this.f87789k.m3081b();
                    this.f87779a.f87725Q = null;
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    this.f87789k.m3081b();
                    this.f87779a.f87725Q = null;
                    throw th2;
                }
            }
            Trace.endSection();
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    @Override // p984z0.InterfaceC25521F0
    public final void cancel() {
        C1185L<C25576d1> c1185l;
        this.f87786h.set(EnumC25527H0.Cancelled);
        C1859o c1859o = this.f87789k;
        if (c1859o.f6002d.m2082c()) {
            c1185l = c1859o.f6002d;
            c1859o.f6002d = C1197Y.m2083a();
            c1859o.f6001c.m408o();
        } else {
            c1185l = null;
        }
        c1859o.m3081b();
        C25505A c25505a = this.f87779a;
        c25505a.f87725Q = null;
        if (c1185l != null) {
            c25505a.f87729W.f6009k = c1185l;
            c25505a.f87731Y = 2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m31687d() {
        boolean z10;
        EnumC25527H0 enumC25527H0 = EnumC25527H0.RecomposePending;
        EnumC25527H0 enumC25527H1 = EnumC25527H0.ApplyPending;
        AtomicReference<EnumC25527H0> atomicReference = this.f87786h;
        while (true) {
            if (atomicReference.compareAndSet(enumC25527H0, enumC25527H1)) {
                z10 = true;
                break;
            } else if (atomicReference.get() != enumC25527H0) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            return;
        }
        C25535K0.m31695b("Unexpected state change from: " + enumC25527H0 + " to: " + enumC25527H1 + '.');
    }
}
