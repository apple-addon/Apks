package p984z0;

import ai.C8541r;
import bi.C10083v;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p044C0.InterfaceC0461b;
import p109F0.C1233b;
import p196J4.C2756o3;
import p253M0.C3581n;
import p292Nj.C4054H;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4901y0;
import p389Sb.C6101n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", m24904f = "Recomposer.kt", m24905l = {1173}, m24906m = "invokeSuspend", m24907v = 1)
public final class C25558W0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C2756o3 f87864a;

    /* JADX INFO: renamed from: b */
    public int f87865b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f87866c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C25554U0 f87867d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25562Y0 f87868e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25596k0 f87869f;

    /* JADX INFO: renamed from: z0.W0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$2", m24904f = "Recomposer.kt", m24905l = {1173}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f87870a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f87871b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C25562Y0 f87872c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25596k0 f87873d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C25562Y0 c25562y0, InterfaceC25596k0 interfaceC25596k0, Continuation continuation) {
            super(2, continuation);
            this.f87872c = c25562y0;
            this.f87873d = interfaceC25596k0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f87872c, this.f87873d, continuation);
            aVar.f87871b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f87870a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f87871b;
                this.f87870a = 1;
                if (this.f87872c.invoke(interfaceC4052G, this.f87873d, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25558W0(C25554U0 c25554u0, C25562Y0 c25562y0, InterfaceC25596k0 interfaceC25596k0, Continuation continuation) {
        super(2, continuation);
        this.f87867d = c25554u0;
        this.f87868e = c25562y0;
        this.f87869f = interfaceC25596k0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C25558W0 c25558w0 = new C25558W0(this.f87867d, this.f87868e, this.f87869f, continuation);
        c25558w0.f87866c = obj;
        return c25558w0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25558W0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00f9 A[EDGE_INSN: B:107:0x00f9->B:58:0x00f9 BREAK  A[LOOP:0: B:54:0x00e5->B:109:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0131 A[EDGE_INSN: B:110:0x0131->B:80:0x0131 BREAK  A[LOOP:1: B:75:0x011c->B:112:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6 A[Catch: all -> 0x00d9, TryCatch #4 {all -> 0x00d9, blocks: (B:46:0x00d2, B:48:0x00d6, B:51:0x00db), top: B:102:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d A[Catch: all -> 0x0110, TryCatch #0 {all -> 0x0110, blocks: (B:67:0x0109, B:69:0x010d, B:72:0x0112), top: B:95:0x0109 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C4901y0 c4901y0;
        InterfaceC0461b interfaceC0461b;
        C1233b c1233bAdd;
        InterfaceC4124r0 interfaceC4124r0;
        Throwable th2;
        C2756o3 c2756o3;
        List<InterfaceC25536L> listM31719G;
        C25554U0 c25554u0;
        C25554U0.c cVar;
        C4901y0 c4901y1;
        InterfaceC0461b interfaceC0461b2;
        C1233b c1233bMo823o0;
        C25554U0 c25554u1;
        C25554U0.c cVar2;
        C4901y0 c4901y2;
        InterfaceC0461b interfaceC0461b3;
        C1233b c1233bMo823o1;
        int i10 = 1;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f87865b;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2756o3 = this.f87864a;
            interfaceC4124r0 = (InterfaceC4124r0) this.f87866c;
            try {
                C8541r.m11034b(obj);
                c2756o3.dispose();
                c25554u1 = this.f87867d;
                synchronized (c25554u1.f87838d) {
                    try {
                        if (c25554u1.f87839e == interfaceC4124r0) {
                            c25554u1.f87839e = null;
                        }
                        c25554u1.m31714B();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                C4901y0 c4901y3 = C25554U0.f87833A;
                cVar2 = this.f87867d.f87860z;
                do {
                    c4901y2 = C25554U0.f87833A;
                    interfaceC0461b3 = (InterfaceC0461b) c4901y2.getValue();
                    c1233bMo823o1 = interfaceC0461b3.mo823o0(cVar2);
                    if (interfaceC0461b3 != c1233bMo823o1) {
                        break;
                    }
                } while (!c4901y2.compareAndSet(interfaceC0461b3, c1233bMo823o1));
                return Unit.f64582a;
            } catch (Throwable th4) {
                th2 = th4;
                c2756o3.dispose();
                c25554u0 = this.f87867d;
                synchronized (c25554u0.f87838d) {
                    try {
                        if (c25554u0.f87839e == interfaceC4124r0) {
                            c25554u0.f87839e = null;
                        }
                        c25554u0.m31714B();
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                C4901y0 c4901y4 = C25554U0.f87833A;
                cVar = this.f87867d.f87860z;
                do {
                    c4901y1 = C25554U0.f87833A;
                    interfaceC0461b2 = (InterfaceC0461b) c4901y1.getValue();
                    c1233bMo823o0 = interfaceC0461b2.mo823o0(cVar);
                    if (interfaceC0461b2 != c1233bMo823o0) {
                        break;
                    }
                } while (!c4901y1.compareAndSet(interfaceC0461b2, c1233bMo823o0));
                throw th2;
            }
        }
        C8541r.m11034b(obj);
        InterfaceC4124r0 interfaceC4124r0M6267k = C4130u0.m6267k(((InterfaceC4052G) this.f87866c).getCoroutineContext());
        C25554U0 c25554u2 = this.f87867d;
        synchronized (c25554u2.f87838d) {
            Throwable th6 = c25554u2.f87840f;
            if (th6 != null) {
                throw th6;
            }
            if (((C25554U0.d) c25554u2.f87856v.getValue()).compareTo(C25554U0.d.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (c25554u2.f87839e != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            c25554u2.f87839e = interfaceC4124r0M6267k;
            c25554u2.m31714B();
        }
        C6101n c6101n = new C6101n(this.f87867d, 4);
        C3581n.m5532e(C3581n.f12046a);
        synchronized (C3581n.f12048c) {
            C3581n.f12053h = C10083v.m14466v0(c6101n, (Collection) C3581n.f12053h);
            Unit unit = Unit.f64582a;
        }
        C2756o3 c2756o4 = new C2756o3(c6101n, i10);
        C4901y0 c4901y5 = C25554U0.f87833A;
        C25554U0.c cVar3 = this.f87867d.f87860z;
        do {
            c4901y0 = C25554U0.f87833A;
            interfaceC0461b = (InterfaceC0461b) c4901y0.getValue();
            c1233bAdd = interfaceC0461b.add((Object) cVar3);
            if (interfaceC0461b == c1233bAdd) {
                break;
            }
        } while (!c4901y0.compareAndSet(interfaceC0461b, c1233bAdd));
        try {
            C25554U0 c25554u3 = this.f87867d;
            synchronized (c25554u3.f87838d) {
                listM31719G = c25554u3.m31719G();
            }
            int size = listM31719G.size();
            for (int i12 = 0; i12 < size; i12++) {
                listM31719G.get(i12).mo31640A();
            }
            a aVar = new a(this.f87868e, this.f87869f, null);
            this.f87866c = interfaceC4124r0M6267k;
            this.f87864a = c2756o4;
            this.f87865b = 1;
            if (C4054H.m6146e(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
            interfaceC4124r0 = interfaceC4124r0M6267k;
            c2756o3 = c2756o4;
            c2756o3.dispose();
            c25554u1 = this.f87867d;
            synchronized (c25554u1.f87838d) {
                if (c25554u1.f87839e == interfaceC4124r0) {
                    c25554u1.f87839e = null;
                }
                c25554u1.m31714B();
                C4901y0 c4901y6 = C25554U0.f87833A;
                cVar2 = this.f87867d.f87860z;
                do {
                    c4901y2 = C25554U0.f87833A;
                    interfaceC0461b3 = (InterfaceC0461b) c4901y2.getValue();
                    c1233bMo823o1 = interfaceC0461b3.mo823o0(cVar2);
                    if (interfaceC0461b3 != c1233bMo823o1) {
                        break;
                        break;
                    }
                } while (!c4901y2.compareAndSet(interfaceC0461b3, c1233bMo823o1));
                return Unit.f64582a;
            }
        } catch (Throwable th7) {
            interfaceC4124r0 = interfaceC4124r0M6267k;
            th2 = th7;
            c2756o3 = c2756o4;
            c2756o3.dispose();
            c25554u0 = this.f87867d;
            synchronized (c25554u0.f87838d) {
                if (c25554u0.f87839e == interfaceC4124r0) {
                    c25554u0.f87839e = null;
                }
                c25554u0.m31714B();
                C4901y0 c4901y7 = C25554U0.f87833A;
                cVar = this.f87867d.f87860z;
                do {
                    c4901y1 = C25554U0.f87833A;
                    interfaceC0461b2 = (InterfaceC0461b) c4901y1.getValue();
                    c1233bMo823o0 = interfaceC0461b2.mo823o0(cVar);
                    if (interfaceC0461b2 != c1233bMo823o0) {
                        break;
                        break;
                    }
                } while (!c4901y1.compareAndSet(interfaceC0461b2, c1233bMo823o0));
                throw th2;
            }
        }
    }
}
