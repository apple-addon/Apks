package Ta;

import I.U0;
import Nj.C1699g;
import Nj.C1722s;
import Nj.InterfaceC1721r0;
import Nj.S0;
import Qj.y0;
import Qj.z0;
import Sb.C2307w1;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Ta.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2393s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2393s f21386a = new C2393s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f21387b = C2393s.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y0 f21388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Qj.l0 f21389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentLinkedQueue<Pair<EnumC2382g, InterfaceC1721r0>> f21390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Zj.c f21391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y0 f21392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Qj.l0 f21393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static com.apple.android.music.collection.mediaapi.viewmodel.j f21394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static C1722s f21395j;

    /* JADX INFO: renamed from: Ta.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f21397b;

        static {
            int[] iArr = new int[com.apple.android.music.collection.mediaapi.viewmodel.j.values().length];
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.j.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATED_TRACKS_LOADED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f21396a = iArr;
            int[] iArr2 = new int[EnumC2379d.values().length];
            try {
                iArr2[EnumC2379d.FINISH_CURRENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC2379d.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            f21397b = iArr2;
        }
    }

    /* JADX INFO: renamed from: Ta.s$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.shaders.MetalShaderAnimationManager$pauseBgDuringTransition$1", f = "MetalShaderAnimationManager.kt", l = {BR.subImageUrl}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f21399b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f21399b = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f21399b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f21398a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C2393s c2393s = C2393s.f21386a;
                this.f21398a = 1;
                if (C2393s.a(c2393s, this.f21399b, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    static {
        EnumC2382g enumC2382g = EnumC2382g.NONE;
        EnumC2378c enumC2378c = EnumC2378c.RUNNING;
        y0 y0VarA = z0.a(new C2376a(enumC2382g, enumC2378c));
        f21388c = y0VarA;
        f21389d = Q0.f(y0VarA);
        f21390e = new ConcurrentLinkedQueue<>();
        f21391f = Zj.d.a();
        y0 y0VarA2 = z0.a(new C2376a(EnumC2380e.TRACK, enumC2378c));
        f21392g = y0VarA2;
        f21393h = Q0.f(y0VarA2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(C2393s c2393s, long j10, p150gi.c cVar) {
        C2399y c2399y;
        c2393s.getClass();
        if (cVar instanceof C2399y) {
            c2399y = (C2399y) cVar;
            int i10 = c2399y.f21425d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2399y.f21425d = i10 - Integer.MIN_VALUE;
            } else {
                c2399y = new C2399y(c2393s, cVar);
            }
        } else {
            c2399y = new C2399y(c2393s, cVar);
        }
        Object obj = c2399y.f21423b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2399y.f21425d;
        String str = f21387b;
        if (i11 == 0) {
            p020ai.r.b(obj);
            j(EnumC2379d.IMMEDIATE);
            Log.d(str, "pauseBgDuringNavigation() - PAUSED background animation");
            c2399y.f21422a = c2393s;
            c2399y.f21425d = 1;
            if (Nj.S.b(j10, c2399y) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2393s = c2399y.f21422a;
            p020ai.r.b(obj);
        }
        EnumC2380e enumC2380e = (EnumC2380e) ((C2376a) f21393h.f16135a.getValue()).f21256a;
        EnumC2378c enumC2378c = EnumC2378c.RUNNING;
        c2393s.getClass();
        h(enumC2380e, enumC2378c);
        Log.d(str, "pauseBgDuringNavigation() - RESUMED background animation");
        return Unit.f62964a;
    }

    public static void g(Nj.G scope, long j10) {
        kotlin.jvm.internal.l.g(scope, "scope");
        C1699g.c(scope, null, null, new b(j10, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(EnumC2380e enumC2380e, EnumC2378c enumC2378c) {
        y0 y0Var = f21392g;
        C2376a c2376a = new C2376a(enumC2380e, enumC2378c);
        y0Var.getClass();
        y0Var.j(null, c2376a);
        Qj.l0 l0Var = f21393h;
        Log.d(f21387b, "startBgAnimation() - state: " + ((C2376a) l0Var.f16135a.getValue()).f21256a + ", status: " + ((C2376a) l0Var.f16135a.getValue()).f21257b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(EnumC2382g state, EnumC2378c status) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(status, "status");
        y0 y0Var = f21388c;
        C2376a c2376a = new C2376a(state, status);
        y0Var.getClass();
        y0Var.j(null, c2376a);
        Qj.l0 l0Var = f21389d;
        Log.d(f21387b, "startBubbleAnimation() - state: " + ((C2376a) l0Var.f16135a.getValue()).f21256a + ", status: " + ((C2376a) l0Var.f16135a.getValue()).f21257b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(EnumC2379d enumC2379d) {
        y0 y0Var = f21392g;
        C2376a c2376a = new C2376a(((C2376a) y0Var.getValue()).f21256a, EnumC2378c.STOPPED);
        y0Var.getClass();
        y0Var.j(null, c2376a);
        Qj.l0 l0Var = f21393h;
        Log.d(f21387b, "stopBgAnimation() - mode: " + enumC2379d + ", state: " + ((C2376a) l0Var.f16135a.getValue()).f21256a + ", status: " + ((C2376a) l0Var.f16135a.getValue()).f21257b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(C2393s c2393s, EnumC2380e enumC2380e, EnumC2378c enumC2378c) {
        EnumC2379d enumC2379d = EnumC2379d.IMMEDIATE;
        c2393s.getClass();
        EnumC2380e enumC2380e2 = (EnumC2380e) ((C2376a) f21393h.f16135a.getValue()).f21256a;
        j(enumC2379d);
        h(enumC2380e, enumC2378c);
        Log.d(f21387b, "transitionBgState() - from: " + enumC2380e2 + " to: " + enumC2380e + ", status: " + enumC2378c + ", mode: " + enumC2379d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(EnumC2382g enumC2382g, List list, p150gi.c cVar) {
        C2394t c2394t;
        EnumC2382g enumC2382g2;
        Zj.c cVar2;
        if (cVar instanceof C2394t) {
            c2394t = (C2394t) cVar;
            int i10 = c2394t.f21405f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2394t.f21405f = i10 - Integer.MIN_VALUE;
            } else {
                c2394t = new C2394t(this, cVar);
            }
        } else {
            c2394t = new C2394t(this, cVar);
        }
        Object obj = c2394t.f21403d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2394t.f21405f;
        if (i11 == 0) {
            p020ai.r.b(obj);
            c2394t.f21400a = enumC2382g;
            c2394t.f21401b = list;
            Zj.c cVar3 = f21391f;
            c2394t.f21402c = cVar3;
            c2394t.f21405f = 1;
            if (cVar3.a(c2394t) == aVar) {
                return aVar;
            }
            enumC2382g2 = enumC2382g;
            cVar2 = cVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = c2394t.f21402c;
            list = c2394t.f21401b;
            enumC2382g2 = c2394t.f21400a;
            p020ai.r.b(obj);
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f21390e.add(new Pair<>(enumC2382g2, (InterfaceC1721r0) it.next()));
            }
            Unit unit = Unit.f62964a;
            return Unit.f62964a;
        } finally {
            cVar2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(p150gi.c cVar) {
        C2395u c2395u;
        Zj.c cVar2;
        if (cVar instanceof C2395u) {
            c2395u = (C2395u) cVar;
            int i10 = c2395u.f21409d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2395u.f21409d = i10 - Integer.MIN_VALUE;
            } else {
                c2395u = new C2395u(this, cVar);
            }
        } else {
            c2395u = new C2395u(this, cVar);
        }
        Object obj = c2395u.f21407b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2395u.f21409d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            Zj.c cVar3 = f21391f;
            c2395u.f21406a = cVar3;
            c2395u.f21409d = 1;
            if (cVar3.a(c2395u) == aVar) {
                return aVar;
            }
            cVar2 = cVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = c2395u.f21406a;
            p020ai.r.b(obj);
        }
        try {
            p042bi.s.J(f21390e, new U0(1));
            return Unit.f62964a;
        } finally {
            cVar2.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (r6.o(r7, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(Ck.h0 r7, p150gi.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Ta.C2396v
            if (r0 == 0) goto L13
            r0 = r8
            Ta.v r0 = (Ta.C2396v) r0
            int r1 = r0.f21413d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21413d = r1
            goto L18
        L13:
            Ta.v r0 = new Ta.v
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f21411b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f21413d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L72
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            Ta.s r6 = r0.f21410a
            p020ai.r.b(r8)
            goto L64
        L38:
            p020ai.r.b(r8)
            Ta.g r8 = Ta.EnumC2382g.CANCEL
            Nj.s r2 = new Nj.s
            r2.<init>()
            Ta.C2393s.f21395j = r2
            Ta.c r2 = Ta.EnumC2378c.RUNNING
            i(r8, r2)
            java.lang.Object r7 = r7.invoke()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L75
            Nj.s r7 = Ta.C2393s.f21395j
            r0.f21410a = r6
            r0.f21413d = r4
            r4 = 2350(0x92e, double:1.161E-320)
            java.lang.Object r7 = r6.n(r4, r7, r0)
            if (r7 != r1) goto L64
            goto L71
        L64:
            Ta.g r7 = Ta.EnumC2382g.CANCEL
            r8 = 0
            r0.f21410a = r8
            r0.f21413d = r3
            java.lang.Object r6 = r6.o(r7, r0)
            if (r6 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L75:
            java.lang.String r6 = Ta.C2393s.f21387b
            java.lang.String r7 = "Skipping cancel animation wait (fallback shader)"
            com.google.android.exoplayer2.util.Log.d(r6, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Ta.C2393s.d(Ck.h0, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object e(C2307w1 c2307w1, p150gi.c cVar) {
        C2397w c2397w;
        if (cVar instanceof C2397w) {
            c2397w = (C2397w) cVar;
            int i10 = c2397w.f21417d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2397w.f21417d = i10 - Integer.MIN_VALUE;
            } else {
                c2397w = new C2397w(this, cVar);
            }
        } else {
            c2397w = new C2397w(this, cVar);
        }
        Object obj = c2397w.f21415b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2397w.f21417d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            EnumC2382g enumC2382g = (EnumC2382g) ((C2376a) f21389d.f16135a.getValue()).f21256a;
            if (enumC2382g == EnumC2382g.WAIT || enumC2382g == EnumC2382g.ENTRY) {
                i(EnumC2382g.EXIT, EnumC2378c.RUNNING);
                Log.d(f21387b, "Exit animation started for GENERATED_TRACKS_LOADED (non-blocking)");
            }
            if (((Boolean) c2307w1.invoke()).booleanValue()) {
                c2397w.f21414a = this;
                c2397w.f21417d = 1;
                if (Nj.S.b(4500L, c2397w) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c2397w.f21414a;
            p020ai.r.b(obj);
        }
        k(this, EnumC2380e.TRACK, EnumC2378c.RUNNING);
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object f(p150gi.c cVar) {
        C2398x c2398x;
        if (cVar instanceof C2398x) {
            c2398x = (C2398x) cVar;
            int i10 = c2398x.f21421d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2398x.f21421d = i10 - Integer.MIN_VALUE;
            } else {
                c2398x = new C2398x(this, cVar);
            }
        } else {
            c2398x = new C2398x(this, cVar);
        }
        Object obj = c2398x.f21419b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c2398x.f21421d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            EnumC2382g enumC2382g = (EnumC2382g) ((C2376a) f21389d.f16135a.getValue()).f21256a;
            EnumC2382g enumC2382g2 = EnumC2382g.EXIT;
            String str = f21387b;
            if (enumC2382g == enumC2382g2) {
                Log.d(str, "handleLoadedTransition() - exit animation in progress, skipping");
                return Unit.f62964a;
            }
            EnumC2382g enumC2382g3 = f21394i == com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING ? EnumC2382g.REFINEMENT : EnumC2382g.NONE;
            Log.i(str, "handleLoadedTransition() - previous: " + f21394i + ", target bubble: " + enumC2382g3);
            EnumC2379d enumC2379d = EnumC2379d.FINISH_CURRENT;
            c2398x.f21418a = this;
            c2398x.f21421d = 1;
            if (l(enumC2382g3, enumC2379d, c2398x) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c2398x.f21418a;
            p020ai.r.b(obj);
        }
        k(this, EnumC2380e.TRACK, EnumC2378c.RUNNING);
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x016b A[Catch: all -> 0x017b, LOOP:1: B:44:0x0165->B:46:0x016b, LOOP_END, TryCatch #1 {all -> 0x017b, blocks: (B:43:0x0156, B:44:0x0165, B:46:0x016b, B:49:0x017e), top: B:61:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0191  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f5, code lost:
    
        if (r10.a(r5) == r6) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(Ta.EnumC2382g r18, Ta.EnumC2379d r19, p150gi.c r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ta.C2393s.l(Ta.g, Ta.d, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        if (l(r6, r7, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00cf, code lost:
    
        if (l(r6, r7, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e7, code lost:
    
        if (f(r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f6, code lost:
    
        if (e(r6, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010b, code lost:
    
        if (l(r7, r2, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013b, code lost:
    
        if (l(r7, r2, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0169, code lost:
    
        if (l(r7, r2, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0195, code lost:
    
        if (l(r6, r7, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0197, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(com.apple.android.music.collection.mediaapi.viewmodel.j r5, Sb.C2307w1 r6, p150gi.c r7) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ta.C2393s.m(com.apple.android.music.collection.mediaapi.viewmodel.j, Sb.w1, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(long j10, C1722s c1722s, p150gi.c cVar) {
        B b10;
        if (cVar instanceof B) {
            b10 = (B) cVar;
            int i10 = b10.f21178d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                b10.f21178d = i10 - Integer.MIN_VALUE;
            } else {
                b10 = new B(this, cVar);
            }
        } else {
            b10 = new B(this, cVar);
        }
        Object objD = b10.f21176b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = b10.f21178d;
        if (i11 == 0) {
            p020ai.r.b(objD);
            if (c1722s != null) {
                C c10 = new C(c1722s, null);
                b10.f21175a = j10;
                b10.f21178d = 1;
                objD = S0.d(j10, c10, b10);
                if (objD == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j10 = b10.f21175a;
        p020ai.r.b(objD);
        Unit unit = (Unit) objD;
        String str = f21387b;
        if (unit != null) {
            Log.d(str, "waitForAnimationToLaunch() - animation launched");
        } else {
            Log.w(str, "waitForAnimationToLaunch() - TIMEOUT after " + j10 + "ms");
        }
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(EnumC2382g enumC2382g, p150gi.c cVar) throws Throwable {
        D d10;
        Zj.c cVar2;
        Zj.a aVar;
        Throwable th2;
        if (cVar instanceof D) {
            d10 = (D) cVar;
            int i10 = d10.f21185e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d10.f21185e = i10 - Integer.MIN_VALUE;
            } else {
                d10 = new D(this, cVar);
            }
        } else {
            d10 = new D(this, cVar);
        }
        Object obj = d10.f21183c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = d10.f21185e;
        ConcurrentLinkedQueue<Pair<EnumC2382g, InterfaceC1721r0>> concurrentLinkedQueue = f21390e;
        try {
            if (i11 == 0) {
                p020ai.r.b(obj);
                Log.d(f21387b, "waitForBubbleAnimations(" + enumC2382g + ") - running: " + concurrentLinkedQueue);
                d10.f21181a = enumC2382g;
                cVar2 = f21391f;
                d10.f21182b = cVar2;
                d10.f21185e = 1;
                if (cVar2.a(d10) != aVar2) {
                }
                return aVar2;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (Zj.a) d10.f21181a;
                try {
                    p020ai.r.b(obj);
                    Unit unit = Unit.f62964a;
                    aVar.b(null);
                    return Unit.f62964a;
                } catch (Throwable th3) {
                    th2 = th3;
                    aVar.b(null);
                    throw th2;
                }
            }
            Zj.c cVar3 = d10.f21182b;
            EnumC2382g enumC2382g2 = (EnumC2382g) d10.f21181a;
            p020ai.r.b(obj);
            cVar2 = cVar3;
            enumC2382g = enumC2382g2;
            ArrayList arrayList = new ArrayList();
            for (Pair<EnumC2382g, InterfaceC1721r0> pair : concurrentLinkedQueue) {
                if (pair.getFirst() == enumC2382g) {
                    arrayList.add(pair);
                }
            }
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((InterfaceC1721r0) ((Pair) it.next()).getSecond());
            }
            d10.f21181a = cVar2;
            d10.f21182b = null;
            d10.f21185e = 2;
            if (G.b.l(arrayList2, d10) != aVar2) {
                aVar = cVar2;
                Unit unit2 = Unit.f62964a;
                aVar.b(null);
                return Unit.f62964a;
            }
            return aVar2;
        } catch (Throwable th4) {
            aVar = cVar2;
            th2 = th4;
            aVar.b(null);
            throw th2;
        }
    }
}
