package p402T4;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.InterfaceC4124r0;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: T4.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6342r0 {

    /* JADX INFO: renamed from: a */
    public final b f21325a = new b(this, true);

    /* JADX INFO: renamed from: T4.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends CancellationException {

        /* JADX INFO: renamed from: a */
        public final C6342r0 f21326a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6342r0 runner) {
            super("Cancelled isolated runner");
            C19981l.m26525g(runner, "runner");
            this.f21326a = runner;
        }
    }

    /* JADX INFO: renamed from: T4.r0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C6342r0 f21327a;

        /* JADX INFO: renamed from: b */
        public final boolean f21328b;

        /* JADX INFO: renamed from: c */
        public final C8348c f21329c;

        /* JADX INFO: renamed from: d */
        public InterfaceC4124r0 f21330d;

        /* JADX INFO: renamed from: e */
        public int f21331e;

        public b(C6342r0 singleRunner, boolean z10) {
            C19981l.m26525g(singleRunner, "singleRunner");
            this.f21327a = singleRunner;
            this.f21328b = z10;
            this.f21329c = C8349d.m10877a();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: a */
        public final Object m8643a(InterfaceC4124r0 interfaceC4124r0, AbstractC18775c abstractC18775c) {
            C6344s0 c6344s0;
            C8348c c8348c;
            if (abstractC18775c instanceof C6344s0) {
                c6344s0 = (C6344s0) abstractC18775c;
                int i10 = c6344s0.f21342f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c6344s0.f21342f = i10 - Integer.MIN_VALUE;
                } else {
                    c6344s0 = new C6344s0(this, abstractC18775c);
                }
            } else {
                c6344s0 = new C6344s0(this, abstractC18775c);
            }
            Object obj = c6344s0.f21340d;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c6344s0.f21342f;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                c6344s0.f21337a = this;
                c6344s0.f21338b = interfaceC4124r0;
                c8348c = this.f21329c;
                c6344s0.f21339c = c8348c;
                c6344s0.f21342f = 1;
                if (c8348c.mo10873a(c6344s0) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8348c c8348c2 = c6344s0.f21339c;
                interfaceC4124r0 = c6344s0.f21338b;
                b bVar = c6344s0.f21337a;
                C8541r.m11034b(obj);
                c8348c = c8348c2;
                this = bVar;
            }
            try {
                if (interfaceC4124r0 == this.f21330d) {
                    this.f21330d = null;
                }
                Unit unit = Unit.f64582a;
                return Unit.f64582a;
            } finally {
                c8348c.mo10874b(null);
            }
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: b */
        public final Object m8644b(int i10, InterfaceC4124r0 interfaceC4124r0, AbstractC18775c abstractC18775c) {
            C6346t0 c6346t0;
            InterfaceC8346a interfaceC8346a;
            b bVar;
            int i11;
            InterfaceC8346a interfaceC8346a2;
            int i12;
            if (abstractC18775c instanceof C6346t0) {
                c6346t0 = (C6346t0) abstractC18775c;
                int i13 = c6346t0.f21355g;
                if ((i13 & Integer.MIN_VALUE) != 0) {
                    c6346t0.f21355g = i13 - Integer.MIN_VALUE;
                } else {
                    c6346t0 = new C6346t0(this, abstractC18775c);
                }
            } else {
                c6346t0 = new C6346t0(this, abstractC18775c);
            }
            Object obj = c6346t0.f21353e;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i14 = c6346t0.f21355g;
            boolean z10 = true;
            try {
                if (i14 == 0) {
                    C8541r.m11034b(obj);
                    c6346t0.f21349a = this;
                    c6346t0.f21350b = interfaceC4124r0;
                    interfaceC8346a = this.f21329c;
                    c6346t0.f21351c = interfaceC8346a;
                    c6346t0.f21352d = i10;
                    c6346t0.f21355g = 1;
                    if (interfaceC8346a.mo10873a(c6346t0) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i14 != 1) {
                    if (i14 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = c6346t0.f21352d;
                    interfaceC8346a2 = c6346t0.f21351c;
                    interfaceC4124r0 = c6346t0.f21350b;
                    bVar = c6346t0.f21349a;
                    try {
                        C8541r.m11034b(obj);
                        interfaceC8346a = interfaceC8346a2;
                        i10 = i11;
                        this = bVar;
                        this.f21330d = interfaceC4124r0;
                        this.f21331e = i10;
                        interfaceC8346a2 = interfaceC8346a;
                        Boolean boolValueOf = Boolean.valueOf(z10);
                        interfaceC8346a2.mo10874b(null);
                        return boolValueOf;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC8346a2.mo10874b(null);
                        throw th;
                    }
                }
                i10 = c6346t0.f21352d;
                InterfaceC8346a interfaceC8346a3 = c6346t0.f21351c;
                interfaceC4124r0 = c6346t0.f21350b;
                b bVar2 = c6346t0.f21349a;
                C8541r.m11034b(obj);
                interfaceC8346a = interfaceC8346a3;
                this = bVar2;
                InterfaceC4124r0 interfaceC4124r1 = this.f21330d;
                if (interfaceC4124r1 == null || !interfaceC4124r1.isActive() || (i12 = this.f21331e) < i10 || (i12 == i10 && this.f21328b)) {
                    if (interfaceC4124r1 != null) {
                        interfaceC4124r1.mo6132a(new a(this.f21327a));
                    }
                    if (interfaceC4124r1 != null) {
                        c6346t0.f21349a = this;
                        c6346t0.f21350b = interfaceC4124r0;
                        c6346t0.f21351c = interfaceC8346a;
                        c6346t0.f21352d = i10;
                        c6346t0.f21355g = 2;
                        if (interfaceC4124r1.mo6130L(c6346t0) != enumC18475a) {
                            bVar = this;
                            i11 = i10;
                            interfaceC8346a2 = interfaceC8346a;
                            interfaceC8346a = interfaceC8346a2;
                            i10 = i11;
                            this = bVar;
                        }
                        return enumC18475a;
                    }
                    this.f21330d = interfaceC4124r0;
                    this.f21331e = i10;
                } else {
                    z10 = false;
                }
                interfaceC8346a2 = interfaceC8346a;
                Boolean boolValueOf2 = Boolean.valueOf(z10);
                interfaceC8346a2.mo10874b(null);
                return boolValueOf2;
            } catch (Throwable th3) {
                th = th3;
                interfaceC8346a2 = interfaceC8346a;
                interfaceC8346a2.mo10874b(null);
                throw th;
            }
        }
    }

    public C6342r0(int i10) {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T4.r0] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX INFO: renamed from: a */
    public final Object m8642a(int i10, InterfaceC21233l interfaceC21233l, AbstractC18775c abstractC18775c) {
        C6348u0 c6348u0;
        if (abstractC18775c instanceof C6348u0) {
            c6348u0 = (C6348u0) abstractC18775c;
            int i11 = c6348u0.f21371d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6348u0.f21371d = i11 - Integer.MIN_VALUE;
            } else {
                c6348u0 = new C6348u0(this, abstractC18775c);
            }
        } else {
            c6348u0 = new C6348u0(this, abstractC18775c);
        }
        Object obj = c6348u0.f21369b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c6348u0.f21371d;
        try {
            if (i12 == 0) {
                C8541r.m11034b(obj);
                C6350v0 c6350v0 = new C6350v0(this, i10, interfaceC21233l, null);
                c6348u0.f21368a = this;
                c6348u0.f21371d = 1;
                Object objM6146e = C4054H.m6146e(c6350v0, c6348u0);
                this = objM6146e;
                if (objM6146e == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C6342r0 c6342r0 = c6348u0.f21368a;
                C8541r.m11034b(obj);
                this = c6342r0;
            }
        } catch (a e10) {
            if (e10.f21326a != this) {
                throw e10;
            }
        }
        return Unit.f64582a;
    }
}
