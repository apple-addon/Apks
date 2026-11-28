package p293O;

import ai.C8537n;
import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13018p;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p025B3.C0236h;
import p210Ji.C2933e;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p335Q.C4699a;
import p335Q.C4700b;
import p335Q.C4701c;
import p335Q.InterfaceC4709k;
import p419U0.C6543c;
import p476Wi.C7508v;
import p630f1.C18354a;
import p630f1.C18355b;
import p630f1.C18356c;
import p630f1.InterfaceC18357d;
import p683i1.C19047I;
import p683i1.C19072o;
import p683i1.C19080w;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p703j1.C19258a;
import p703j1.C19259b;
import p703j1.C19261d;
import p786o1.AbstractC21012m;
import p786o1.C21004i;
import p786o1.C21008k;
import p786o1.InterfaceC20955D0;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p808p1.InterfaceC21475p1;

/* JADX INFO: renamed from: O.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4180T extends AbstractC21012m implements InterfaceC20955D0, InterfaceC18357d, InterfaceC21002h {

    /* JADX INFO: renamed from: Q */
    public EnumC4150D0 f14031Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC21233l<? super C19047I, Boolean> f14032T;

    /* JADX INFO: renamed from: U */
    public boolean f14033U;

    /* JADX INFO: renamed from: V */
    public InterfaceC4709k f14034V;

    /* JADX INFO: renamed from: W */
    public C4677c f14035W;

    /* JADX INFO: renamed from: X */
    public C4700b f14036X;

    /* JADX INFO: renamed from: Y */
    public boolean f14037Y;

    /* JADX INFO: renamed from: Z */
    public boolean f14038Z;

    /* JADX INFO: renamed from: a0 */
    public AbstractC4151E.a f14039a0;

    /* JADX INFO: renamed from: b0 */
    public AbstractC4151E.d f14040b0;

    /* JADX INFO: renamed from: c0 */
    public AbstractC4151E.c f14041c0;

    /* JADX INFO: renamed from: d0 */
    public AbstractC4151E.b f14042d0;

    /* JADX INFO: renamed from: e0 */
    public AbstractC4151E f14043e0;

    /* JADX INFO: renamed from: f0 */
    public C7508v f14044f0;

    /* JADX INFO: renamed from: h0 */
    public C4265x1 f14046h0;

    /* JADX INFO: renamed from: i0 */
    public C4222j0 f14047i0;

    /* JADX INFO: renamed from: g0 */
    public long f14045g0 = 9205357640488583168L;

    /* JADX INFO: renamed from: j0 */
    public long f14048j0 = 0;

    /* JADX INFO: renamed from: O.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14049a;

        static {
            int[] iArr = new int[AbstractC4151E.a.EnumC25992a.values().length];
            try {
                iArr[AbstractC4151E.a.EnumC25992a.NotInitialized.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14049a = iArr;
        }
    }

    /* JADX INFO: renamed from: O.T$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1", m24904f = "Draggable.kt", m24905l = {499, 501, 503, 510, 512, 515}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19964F f14050a;

        /* JADX INFO: renamed from: b */
        public C19964F f14051b;

        /* JADX INFO: renamed from: c */
        public int f14052c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f14053d;

        /* JADX INFO: renamed from: O.T$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.DragGestureNode$startListeningForEvents$1$1", m24904f = "Draggable.kt", m24905l = {506}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC21233l<? super AbstractC4153F.b, ? extends Unit>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public C19964F f14055a;

            /* JADX INFO: renamed from: b */
            public int f14056b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f14057c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C19964F<AbstractC4153F> f14058d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractC4180T f14059e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C19964F<AbstractC4153F> c19964f, AbstractC4180T abstractC4180T, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14058d = c19964f;
                this.f14059e = abstractC4180T;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f14058d, this.f14059e, continuation);
                aVar.f14057c = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC21233l<? super AbstractC4153F.b, ? extends Unit> interfaceC21233l, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC21233l, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002b  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0041 -> B:25:0x0053). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC21233l interfaceC21233l;
                C19964F<AbstractC4153F> c19964f;
                AbstractC4153F abstractC4153F;
                T t9;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f14056b;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    interfaceC21233l = (InterfaceC21233l) this.f14057c;
                    c19964f = this.f14058d;
                    abstractC4153F = c19964f.f64587a;
                    if (!(abstractC4153F instanceof AbstractC4153F.d) || (abstractC4153F instanceof AbstractC4153F.a)) {
                        return Unit.f64582a;
                    }
                    t9 = 0;
                    AbstractC4153F.b bVar = abstractC4153F instanceof AbstractC4153F.b ? (AbstractC4153F.b) abstractC4153F : null;
                    if (bVar != null) {
                        interfaceC21233l.invoke(bVar);
                    }
                    C4677c c4677c = this.f14059e.f14035W;
                    if (c4677c != null) {
                        this.f14057c = interfaceC21233l;
                        this.f14055a = c19964f;
                        this.f14056b = 1;
                        obj = c4677c.mo6939F(this);
                        if (obj == enumC18475a) {
                            return enumC18475a;
                        }
                    }
                    c19964f.f64587a = t9;
                    c19964f = this.f14058d;
                    abstractC4153F = c19964f.f64587a;
                    if (abstractC4153F instanceof AbstractC4153F.d) {
                    }
                    return Unit.f64582a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19964f = this.f14055a;
                interfaceC21233l = (InterfaceC21233l) this.f14057c;
                C8541r.m11034b(obj);
                t9 = (AbstractC4153F) obj;
                c19964f.f64587a = t9;
                c19964f = this.f14058d;
                abstractC4153F = c19964f.f64587a;
                if (abstractC4153F instanceof AbstractC4153F.d) {
                }
                return Unit.f64582a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = AbstractC4180T.this.new b(continuation);
            bVar.f14053d = obj;
            return bVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0032 A[PHI: r1 r4
          0x0032: PHI (r1v11 kotlin.jvm.internal.F) = (r1v3 kotlin.jvm.internal.F), (r1v16 kotlin.jvm.internal.F) binds: [B:13:0x002f, B:36:0x00a8] A[DONT_GENERATE, DONT_INLINE]
          0x0032: PHI (r4v6 Nj.G) = (r4v4 Nj.G), (r4v7 Nj.G) binds: [B:13:0x002f, B:36:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:19:0x0056 A[PHI: r5
          0x0056: PHI (r5v7 Nj.G) = (r5v0 Nj.G), (r5v3 Nj.G), (r5v3 Nj.G), (r5v3 Nj.G), (r5v5 Nj.G), (r5v8 Nj.G) binds: [B:18:0x004e, B:45:0x00ca, B:47:0x00d7, B:41:0x00c3, B:30:0x0082, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:21:0x005c  */
        /* JADX WARN: Code duplicated, block: B:23:0x0065  */
        /* JADX WARN: Code duplicated, block: B:26:0x0076  */
        /* JADX WARN: Code duplicated, block: B:31:0x0084  */
        /* JADX WARN: Code duplicated, block: B:34:0x0096  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c8 A[Catch: CancellationException -> 0x00c6, TryCatch #2 {CancellationException -> 0x00c6, blocks: (B:38:0x00ab, B:40:0x00b1, B:44:0x00c8, B:46:0x00cc), top: B:59:0x00ab }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00cc A[Catch: CancellationException -> 0x00c6, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00c6, blocks: (B:38:0x00ab, B:40:0x00b1, B:44:0x00c8, B:46:0x00cc), top: B:59:0x00ab }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0082 -> B:19:0x0056). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00c3 -> B:19:0x0056). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ca -> B:19:0x0056). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00d7 -> B:19:0x0056). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00e5 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p293O.AbstractC4180T.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AbstractC4180T(InterfaceC21233l<? super C19047I, Boolean> interfaceC21233l, boolean z10, InterfaceC4709k interfaceC4709k, EnumC4150D0 enumC4150D0) {
        this.f14031Q = enumC4150D0;
        this.f14032T = interfaceC21233l;
        this.f14033U = z10;
        this.f14034V = interfaceC4709k;
    }

    /* JADX INFO: renamed from: B2 */
    public static void m6338B2(AbstractC4180T abstractC4180T, C19081x c19081x, long j10, long j11, int i10) {
        if ((i10 & 4) != 0) {
            j11 = 0;
        }
        AbstractC4151E.c cVar = abstractC4180T.f14041c0;
        if (cVar == null) {
            cVar = new AbstractC4151E.c();
            cVar.f13910a = null;
            cVar.f13911b = Long.MAX_VALUE;
            cVar.f13912c = false;
            abstractC4180T.f14041c0 = cVar;
        }
        cVar.f13910a = c19081x;
        cVar.f13911b = j10;
        C4265x1 c4265x1 = abstractC4180T.f14046h0;
        if (c4265x1 == null) {
            abstractC4180T.f14046h0 = new C4265x1(abstractC4180T.f14031Q);
        } else {
            c4265x1.f14494a = abstractC4180T.f14031Q;
            c4265x1.f14495b = j11;
        }
        cVar.f13912c = false;
        abstractC4180T.f14043e0 = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: u2 */
    public static final Object m6339u2(AbstractC4180T abstractC4180T, AbstractC18775c abstractC18775c) {
        C4182U c4182u;
        abstractC4180T.getClass();
        if (abstractC18775c instanceof C4182U) {
            c4182u = (C4182U) abstractC18775c;
            int i10 = c4182u.f14066c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4182u.f14066c = i10 - Integer.MIN_VALUE;
            } else {
                c4182u = new C4182U(abstractC4180T, abstractC18775c);
            }
        } else {
            c4182u = new C4182U(abstractC4180T, abstractC18775c);
        }
        Object obj = c4182u.f14064a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4182u.f14066c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C4700b c4700b = abstractC4180T.f14036X;
            if (c4700b != null) {
                InterfaceC4709k interfaceC4709k = abstractC4180T.f14034V;
                if (interfaceC4709k != null) {
                    C4699a c4699a = new C4699a(c4700b);
                    c4182u.f14066c = 1;
                    if (interfaceC4709k.mo6986b(c4699a, c4182u) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            abstractC4180T.mo6345E2(new AbstractC4153F.d(0L, false));
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        abstractC4180T.f14036X = null;
        abstractC4180T.mo6345E2(new AbstractC4153F.d(0L, false));
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: v2 */
    public static final Object m6340v2(AbstractC4180T abstractC4180T, AbstractC4153F.c cVar, AbstractC18775c abstractC18775c) {
        C4184V c4184v;
        InterfaceC4709k interfaceC4709k;
        C4700b c4700b;
        AbstractC4153F.c cVar2;
        C4700b c4700b2;
        abstractC4180T.getClass();
        if (abstractC18775c instanceof C4184V) {
            c4184v = (C4184V) abstractC18775c;
            int i10 = c4184v.f14076e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4184v.f14076e = i10 - Integer.MIN_VALUE;
            } else {
                c4184v = new C4184V(abstractC4180T, abstractC18775c);
            }
        } else {
            c4184v = new C4184V(abstractC4180T, abstractC18775c);
        }
        Object obj = c4184v.f14074c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4184v.f14076e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C4700b c4700b3 = abstractC4180T.f14036X;
            if (c4700b3 != null && (interfaceC4709k = abstractC4180T.f14034V) != null) {
                C4699a c4699a = new C4699a(c4700b3);
                c4184v.f14072a = cVar;
                c4184v.f14076e = 1;
                if (interfaceC4709k.mo6986b(c4699a, c4184v) != enumC18475a) {
                }
                return enumC18475a;
            }
            abstractC4180T.f14036X = c4700b;
            abstractC4180T.mo6344D2(cVar.f13917a);
            return Unit.f64582a;
        }
        if (i11 == 1) {
            cVar = c4184v.f14072a;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4700b2 = c4184v.f14073b;
            cVar2 = c4184v.f14072a;
            C8541r.m11034b(obj);
        }
        c4700b = c4700b2;
        cVar = cVar2;
        abstractC4180T.f14036X = c4700b;
        abstractC4180T.mo6344D2(cVar.f13917a);
        return Unit.f64582a;
        c4700b = new C4700b();
        InterfaceC4709k interfaceC4709k2 = abstractC4180T.f14034V;
        if (interfaceC4709k2 != null) {
            c4184v.f14072a = cVar;
            c4184v.f14073b = c4700b;
            c4184v.f14076e = 2;
            if (interfaceC4709k2.mo6986b(c4700b, c4184v) != enumC18475a) {
                cVar2 = cVar;
                c4700b2 = c4700b;
                c4700b = c4700b2;
                cVar = cVar2;
            }
            return enumC18475a;
        }
        abstractC4180T.f14036X = c4700b;
        abstractC4180T.mo6344D2(cVar.f13917a);
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: w2 */
    public static final Object m6341w2(AbstractC4180T abstractC4180T, AbstractC4153F.d dVar, AbstractC18775c abstractC18775c) {
        C4186W c4186w;
        abstractC4180T.getClass();
        if (abstractC18775c instanceof C4186W) {
            c4186w = (C4186W) abstractC18775c;
            int i10 = c4186w.f14086d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4186w.f14086d = i10 - Integer.MIN_VALUE;
            } else {
                c4186w = new C4186W(abstractC4180T, abstractC18775c);
            }
        } else {
            c4186w = new C4186W(abstractC4180T, abstractC18775c);
        }
        Object obj = c4186w.f14084b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4186w.f14086d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C4700b c4700b = abstractC4180T.f14036X;
            if (c4700b != null) {
                InterfaceC4709k interfaceC4709k = abstractC4180T.f14034V;
                if (interfaceC4709k != null) {
                    C4701c c4701c = new C4701c(c4700b);
                    c4186w.f14083a = dVar;
                    c4186w.f14086d = 1;
                    if (interfaceC4709k.mo6986b(c4701c, c4186w) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            abstractC4180T.mo6345E2(dVar);
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = c4186w.f14083a;
        C8541r.m11034b(obj);
        abstractC4180T.f14036X = null;
        abstractC4180T.mo6345E2(dVar);
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: A2 */
    public final void m6342A2(C19081x c19081x, long j10, C4265x1 c4265x1) {
        AbstractC4151E.b bVar = this.f14042d0;
        if (bVar == null) {
            bVar = new AbstractC4151E.b();
            bVar.f13908a = null;
            bVar.f13909b = Long.MAX_VALUE;
            this.f14042d0 = bVar;
        }
        bVar.f13908a = c19081x;
        bVar.f13909b = j10;
        c4265x1.f14495b = 0L;
        this.f14043e0 = bVar;
    }

    @Override // p630f1.InterfaceC18357d
    /* JADX INFO: renamed from: C1 */
    public final void mo4824C1() {
        C4222j0 c4222j0 = this.f14047i0;
        if (c4222j0 != null) {
            c4222j0.m6375a();
            AbstractC4180T abstractC4180T = c4222j0.f14225a;
            if (abstractC4180T.f14037Y) {
                abstractC4180T.m6343C2(AbstractC4153F.a.f13914a);
            }
            c4222j0.f14231g = null;
            C4148C0 c4148c0 = c4222j0.f14235k;
            c4148c0.f13888a = 0;
            c4148c0.f13889b.clear();
        }
    }

    /* JADX INFO: renamed from: C2 */
    public final void m6343C2(AbstractC4153F abstractC4153F) {
        if ((abstractC4153F instanceof AbstractC4153F.c) && !this.f14037Y) {
            this.f14037Y = true;
            m6351K2();
        }
        m6346F2().mo6950e(abstractC4153F);
    }

    /* JADX INFO: renamed from: D2 */
    public abstract void mo6344D2(long j10);

    /* JADX INFO: renamed from: E2 */
    public abstract void mo6345E2(AbstractC4153F.d dVar);

    /* JADX INFO: renamed from: F2 */
    public final InterfaceC4682h<AbstractC4153F> m6346F2() {
        C4677c c4677c = this.f14035W;
        if (c4677c != null) {
            return c4677c;
        }
        throw new IllegalArgumentException("Events channel not initialized.");
    }

    /* JADX INFO: renamed from: G2 */
    public final C7508v m6347G2() {
        C7508v c7508v = this.f14044f0;
        if (c7508v != null) {
            return c7508v;
        }
        throw new IllegalArgumentException("Velocity Tracker not initialized.");
    }

    /* JADX INFO: renamed from: H2 */
    public final void m6348H2(C19081x c19081x, long j10) {
        long jMo27004y = C21008k.m27769f(this.f14549a).mo27004y(0L);
        if (!C6543c.m8812b(this.f14045g0, 9205357640488583168L) && !C6543c.m8812b(jMo27004y, this.f14045g0)) {
            this.f14048j0 = C6543c.m8816f(this.f14048j0, C6543c.m8815e(jMo27004y, this.f14045g0));
        }
        this.f14045g0 = jMo27004y;
        C13018p.m16740c(m6347G2(), c19081x, this.f14048j0);
        m6346F2().mo6950e(new AbstractC4153F.b(j10, false));
    }

    /* JADX INFO: renamed from: I2 */
    public final void m6349I2(C19081x c19081x, C19081x c19081x2, long j10) {
        if (this.f14044f0 == null) {
            this.f14044f0 = new C7508v(1);
        }
        C13018p.m16740c(m6347G2(), c19081x, 0L);
        long jM8815e = C6543c.m8815e(c19081x2.f61095c, j10);
        this.f14048j0 = 0L;
        if (this.f14032T.invoke(new C19047I(c19081x.f61101i)).booleanValue()) {
            if (!this.f14037Y) {
                if (this.f14035W == null) {
                    this.f14035W = C4685k.m6971a(Log.LOG_LEVEL_OFF, 6, null);
                }
                m6351K2();
            }
            this.f14045g0 = C21008k.m27769f(this).mo27004y(0L);
            m6346F2().mo6950e(new AbstractC4153F.c(jM8815e));
        }
    }

    /* JADX INFO: renamed from: J2 */
    public abstract boolean mo6350J2();

    /* JADX INFO: renamed from: K2 */
    public final void m6351K2() {
        this.f14037Y = true;
        if (this.f14035W == null) {
            this.f14035W = C4685k.m6971a(Log.LOG_LEVEL_OFF, 6, null);
        }
        C4101g.m6221c(m6437f2(), null, null, new b(null), 3);
    }

    /* JADX INFO: renamed from: L2 */
    public final void m6352L2(InterfaceC21233l<? super C19047I, Boolean> interfaceC21233l, boolean z10, InterfaceC4709k interfaceC4709k, EnumC4150D0 enumC4150D0, boolean z11) {
        this.f14032T = interfaceC21233l;
        boolean z12 = true;
        if (this.f14033U != z10) {
            this.f14033U = z10;
            if (!z10) {
                m6353x2();
                this.f14047i0 = null;
            }
            z11 = true;
        }
        if (!C19981l.m26521c(this.f14034V, interfaceC4709k)) {
            m6353x2();
            this.f14034V = interfaceC4709k;
        }
        if (this.f14031Q != enumC4150D0) {
            this.f14031Q = enumC4150D0;
        } else {
            z12 = z11;
        }
        if (z12) {
            if (this.f14038Z) {
                m6355z2();
                if (this.f14037Y) {
                    m6346F2().mo6950e(AbstractC4153F.a.f13914a);
                }
                this.f14044f0 = null;
            }
            C4222j0 c4222j0 = this.f14047i0;
            if (c4222j0 != null) {
                c4222j0.m6375a();
                AbstractC4180T abstractC4180T = c4222j0.f14225a;
                if (abstractC4180T.f14037Y) {
                    abstractC4180T.m6343C2(AbstractC4153F.a.f13914a);
                }
                c4222j0.f14231g = null;
                C4148C0 c4148c0 = c4222j0.f14235k;
                c4148c0.f13888a = 0;
                c4148c0.f13889b.clear();
            }
        }
    }

    @Override // p630f1.InterfaceC18357d
    /* JADX INFO: renamed from: V0 */
    public final void mo4827V0(C18354a c18354a, EnumC19073p enumC19073p) {
        Object obj;
        Object obj2;
        boolean z10;
        float f10;
        Object obj3;
        C18356c c18356c;
        long j10;
        float fIntBitsToFloat;
        Object obj4;
        Object obj5;
        C4222j0.a.C25994a.EnumC25995a enumC25995a;
        if (this.f14033U) {
            if (this.f14047i0 == null) {
                this.f14047i0 = new C4222j0(this);
            }
            C4222j0 c4222j0 = this.f14047i0;
            if (c4222j0 != null) {
                int i10 = 0;
                if (c4222j0.f14230f == null) {
                    C4222j0.a.C25994a c25994a = c4222j0.f14226b;
                    if (c25994a == null) {
                        c25994a = new C4222j0.a.C25994a(0);
                        c4222j0.f14226b = c25994a;
                    }
                    c4222j0.f14230f = c25994a;
                }
                C4222j0.a aVar = c4222j0.f14230f;
                if (aVar == null) {
                    throw new IllegalArgumentException("currentDragState should not be null");
                }
                boolean z11 = aVar instanceof C4222j0.a.C25994a;
                int i11 = c18354a.f58994b;
                ArrayList arrayList = c18354a.f58993a;
                AbstractC4180T abstractC4180T = c4222j0.f14225a;
                if (z11) {
                    C4222j0.a.C25994a c25994a2 = (C4222j0.a.C25994a) aVar;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    int size = arrayList.size();
                    while (i10 < size) {
                        C18356c c18356c2 = (C18356c) arrayList.get(i10);
                        if (c18356c2.f59004h || !c18356c2.f59000d) {
                            return;
                        } else {
                            i10++;
                        }
                    }
                    C18356c c18356c3 = (C18356c) C10083v.m14446b0(arrayList);
                    if (C4222j0.b.f14246a[c25994a2.f14237a.ordinal()] == 1) {
                        enumC25995a = !abstractC4180T.mo6350J2() ? C4222j0.a.C25994a.EnumC25995a.Yes : C4222j0.a.C25994a.EnumC25995a.f14239No;
                    } else {
                        enumC25995a = c25994a2.f14237a;
                    }
                    c25994a2.f14237a = enumC25995a;
                    if (enumC19073p == EnumC19073p.Initial && enumC25995a == C4222j0.a.C25994a.EnumC25995a.f14239No) {
                        c18356c3.f59005i = true;
                        c25994a2.f14238b = true;
                    }
                    if (enumC19073p == EnumC19073p.Main) {
                        if (enumC25995a == C4222j0.a.C25994a.EnumC25995a.Yes) {
                            C4222j0.m6374c(c4222j0, c18356c3, c18356c3.f58997a, 0L, 12);
                            return;
                        }
                        if (c25994a2.f14238b) {
                            c4222j0.m6379f(c18356c3, c18356c3, new C18355b(i11), 0L);
                            c4222j0.m6378e(c18356c3, new C18355b(i11), 0L);
                            C4222j0.a.d dVar = c4222j0.f14227c;
                            if (dVar == null) {
                                dVar = new C4222j0.a.d();
                                dVar.f14245a = Long.MAX_VALUE;
                                c4222j0.f14227c = dVar;
                            }
                            dVar.f14245a = c18356c3.f58997a;
                            c4222j0.f14230f = dVar;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!(aVar instanceof C4222j0.a.c)) {
                    if (aVar instanceof C4222j0.a.b) {
                        C4222j0.a.b bVar = (C4222j0.a.b) aVar;
                        if (enumC19073p != EnumC19073p.Final) {
                            return;
                        }
                        int size2 = arrayList.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size2) {
                                z10 = true;
                                break;
                            } else {
                                if (((C18356c) arrayList.get(i12)).f59005i) {
                                    z10 = false;
                                    break;
                                }
                                i12++;
                            }
                        }
                        int size3 = arrayList.size();
                        while (i10 < size3) {
                            if (((C18356c) arrayList.get(i10)).f59000d) {
                                if (arrayList.isEmpty()) {
                                    break;
                                }
                                if (z10) {
                                    long jM494o = C0236h.m494o((C18356c) C10083v.m14446b0(arrayList), abstractC4180T.f14031Q, new C18355b(i11));
                                    C18356c c18356c4 = bVar.f14240a;
                                    C19981l.m26522d(c18356c4);
                                    long jM8815e = C6543c.m8815e(jM494o, C0236h.m494o(c18356c4, abstractC4180T.f14031Q, new C18355b(i11)));
                                    C18356c c18356c5 = bVar.f14240a;
                                    if (c18356c5 == null) {
                                        throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                                    }
                                    C4222j0.m6374c(c4222j0, c18356c5, bVar.f14241b, jM8815e, 8);
                                    return;
                                }
                                return;
                            }
                            i10++;
                        }
                        c4222j0.m6375a();
                        return;
                    }
                    if (!(aVar instanceof C4222j0.a.d)) {
                        throw new C8537n();
                    }
                    C4222j0.a.d dVar2 = (C4222j0.a.d) aVar;
                    if (enumC19073p != EnumC19073p.Main) {
                        return;
                    }
                    long j11 = dVar2.f14245a;
                    int size4 = arrayList.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size4) {
                            obj = null;
                            break;
                        }
                        obj = arrayList.get(i13);
                        if (C19080w.m25295a(((C18356c) obj).f58997a, j11)) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    C18356c c18356c6 = (C18356c) obj;
                    if (c18356c6 == null) {
                        return;
                    }
                    if (!C0236h.m483d(c18356c6)) {
                        if (c18356c6.f59005i) {
                            abstractC4180T.m6343C2(AbstractC4153F.a.f13914a);
                            return;
                        }
                        EnumC4150D0 enumC4150D0 = abstractC4180T.f14031Q;
                        C18355b c18355b = new C18355b(i11);
                        if (C6543c.m8813c(C6543c.m8815e(C0236h.m494o(c18356c6, enumC4150D0, c18355b), C0236h.m495p(c18356c6, enumC4150D0, c18355b))) == 0.0f) {
                            return;
                        }
                        EnumC4150D0 enumC4150D1 = abstractC4180T.f14031Q;
                        C18355b c18355b2 = new C18355b(i11);
                        c4222j0.m6378e(c18356c6, new C18355b(i11), c18356c6.f59005i ? 0L : C6543c.m8815e(C0236h.m494o(c18356c6, enumC4150D1, c18355b2), C0236h.m495p(c18356c6, enumC4150D1, c18355b2)));
                        c18356c6.f59005i = true;
                        return;
                    }
                    int size5 = arrayList.size();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size5) {
                            obj2 = null;
                            break;
                        }
                        obj2 = arrayList.get(i14);
                        if (((C18356c) obj2).f59000d) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                    C18356c c18356c7 = (C18356c) obj2;
                    if (c18356c7 != null) {
                        dVar2.f14245a = c18356c7.f58997a;
                        return;
                    }
                    if (c18356c6.f59005i || !C0236h.m483d(c18356c6)) {
                        abstractC4180T.m6343C2(AbstractC4153F.a.f13914a);
                    } else {
                        C0236h.m482c(c4222j0.m6377d(), c18356c6, abstractC4180T.f14031Q, new C18355b(i11), c4222j0.f14234j, c4222j0.f14236l);
                        float fMo28161f = ((InterfaceC21475p1) C21004i.m27763a(abstractC4180T, C21471o0.f69662s)).mo28161f();
                        long jM9959c = c4222j0.m6377d().m9959c(C2933e.m4756b(fMo28161f, fMo28161f));
                        C19259b c19259b = (C19259b) c4222j0.m6377d().f25487c;
                        C19261d c19261d = c19259b.f61552a;
                        C19258a[] c19258aArr = c19261d.f61560d;
                        C20236f0.m26740v(c19258aArr, null, 0, c19258aArr.length);
                        c19261d.f61561e = 0;
                        C19261d c19261d2 = c19259b.f61553b;
                        C19258a[] c19258aArr2 = c19261d2.f61560d;
                        C20236f0.m26740v(c19258aArr2, null, 0, c19258aArr2.length);
                        c19261d2.f61561e = 0;
                        c19259b.f61554c = 0L;
                        abstractC4180T.m6343C2(new AbstractC4153F.d(C4195a0.m6366b(jM9959c), true));
                    }
                    c4222j0.m6375a();
                    return;
                }
                C4222j0.a.c cVar = (C4222j0.a.c) aVar;
                if (enumC19073p == EnumC19073p.Initial) {
                    return;
                }
                int size6 = arrayList.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size6) {
                        f10 = 0.0f;
                        obj3 = null;
                        break;
                    } else {
                        obj3 = arrayList.get(i15);
                        f10 = 0.0f;
                        if (C19080w.m25295a(((C18356c) obj3).f58997a, cVar.f14243b)) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
                C18356c c18356c8 = (C18356c) obj3;
                if (c18356c8 == null) {
                    int size7 = arrayList.size();
                    int i16 = 0;
                    while (true) {
                        if (i16 >= size7) {
                            obj5 = null;
                            break;
                        }
                        obj5 = arrayList.get(i16);
                        if (((C18356c) obj5).f59000d) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                    c18356c8 = (C18356c) obj5;
                    if (c18356c8 == null) {
                        c4222j0.m6375a();
                        return;
                    }
                    cVar.f14243b = c18356c8.f58997a;
                }
                if (enumC19073p != EnumC19073p.Main) {
                    c18356c = c18356c8;
                } else if (c18356c8.f59005i) {
                    c18356c = c18356c8;
                    C18356c c18356c9 = cVar.f14242a;
                    if (c18356c9 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                    }
                    long j12 = cVar.f14243b;
                    C4265x1 c4265x1 = c4222j0.f14233i;
                    if (c4265x1 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                    c4222j0.m6376b(c18356c9, j12, c4265x1);
                } else if (C0236h.m483d(c18356c8)) {
                    int size8 = arrayList.size();
                    int i17 = 0;
                    while (true) {
                        if (i17 >= size8) {
                            obj4 = null;
                            break;
                        }
                        Object obj6 = arrayList.get(i17);
                        if (((C18356c) obj6).f59000d) {
                            obj4 = obj6;
                            break;
                        }
                        i17++;
                    }
                    C18356c c18356c10 = (C18356c) obj4;
                    if (c18356c10 == null) {
                        c4222j0.m6375a();
                    } else {
                        cVar.f14243b = c18356c10.f58997a;
                    }
                    c18356c = c18356c8;
                } else {
                    InterfaceC21475p1 interfaceC21475p1 = (InterfaceC21475p1) C21004i.m27763a(abstractC4180T, C21471o0.f69662s);
                    float f11 = C4178S.f14026a;
                    float fMo27613g = interfaceC21475p1.mo27613g();
                    C4265x1 c4265x2 = c4222j0.f14233i;
                    if (c4265x2 == null) {
                        throw new IllegalArgumentException("Touch slop detector not initialized.");
                    }
                    long jM494o2 = C0236h.m494o(c18356c8, abstractC4180T.f14031Q, new C18355b(i11));
                    EnumC4150D0 enumC4150D2 = abstractC4180T.f14031Q;
                    long jFloatToRawIntBits = c18356c8.f59003g;
                    if (enumC4150D2 != null) {
                        if (i11 == 1) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                            j10 = 4294967295L;
                        } else {
                            j10 = 4294967295L;
                            if (i11 == 2) {
                                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                            }
                        }
                        if (enumC4150D2 == EnumC4150D0.Horizontal) {
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(f10)) & j10);
                        } else {
                            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j10);
                        }
                    }
                    long jM6426a = c4265x2.m6426a(jM494o2, jFloatToRawIntBits, fMo27613g);
                    if ((9223372034707292159L & jM6426a) != 9205357640488583168L) {
                        c18356c8.f59005i = true;
                        C18356c c18356c11 = cVar.f14242a;
                        C19981l.m26522d(c18356c11);
                        c18356c = c18356c8;
                        c4222j0.m6379f(c18356c11, c18356c, new C18355b(i11), jM6426a);
                        c4222j0.m6378e(c18356c, new C18355b(i11), jM6426a);
                        C4222j0.a.d dVar3 = c4222j0.f14227c;
                        if (dVar3 == null) {
                            dVar3 = new C4222j0.a.d();
                            dVar3.f14245a = Long.MAX_VALUE;
                            c4222j0.f14227c = dVar3;
                        }
                        dVar3.f14245a = c18356c.f58997a;
                        c4222j0.f14230f = dVar3;
                    } else {
                        c18356c = c18356c8;
                        cVar.f14244c = true;
                    }
                }
                if (enumC19073p == EnumC19073p.Final && cVar.f14244c) {
                    if (!c18356c.f59005i) {
                        cVar.f14244c = false;
                        return;
                    }
                    C18356c c18356c12 = cVar.f14242a;
                    if (c18356c12 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                    }
                    long j13 = cVar.f14243b;
                    C4265x1 c4265x3 = c4222j0.f14233i;
                    if (c4265x3 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                    c4222j0.m6376b(c18356c12, j13, c4265x3);
                }
            }
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        this.f14037Y = false;
        m6353x2();
        this.f14048j0 = 0L;
    }

    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: m1 */
    public final void mo4807m1() {
        if (this.f14038Z) {
            m6355z2();
            if (this.f14037Y) {
                m6346F2().mo6950e(AbstractC4153F.a.f13914a);
            }
            this.f14044f0 = null;
        }
        this.f14038Z = false;
    }

    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v41, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.lang.Object, java.util.List] */
    @Override // p786o1.InterfaceC20955D0
    /* JADX INFO: renamed from: p0 */
    public void mo4808p0(C19072o c19072o, EnumC19073p enumC19073p, long j10) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean z10 = true;
        this.f14038Z = true;
        if (this.f14033U) {
            if (this.f14043e0 == null) {
                AbstractC4151E.a aVar = this.f14039a0;
                if (aVar == null) {
                    aVar = new AbstractC4151E.a(0);
                    this.f14039a0 = aVar;
                }
                this.f14043e0 = aVar;
            }
            AbstractC4151E abstractC4151E = this.f14043e0;
            if (abstractC4151E == null) {
                throw new IllegalArgumentException("currentDragState should not be null");
            }
            if (abstractC4151E instanceof AbstractC4151E.a) {
                AbstractC4151E.a aVar2 = (AbstractC4151E.a) abstractC4151E;
                if (!c19072o.f61080a.isEmpty() && C4235n1.m6400f(c19072o, false)) {
                    C19081x c19081x = (C19081x) C10083v.m14446b0(c19072o.f61080a);
                    AbstractC4151E.a.EnumC25992a enumC25992a = a.f14049a[aVar2.f13905a.ordinal()] == 1 ? !mo6350J2() ? AbstractC4151E.a.EnumC25992a.Yes : AbstractC4151E.a.EnumC25992a.f13907No : aVar2.f13905a;
                    aVar2.f13905a = enumC25992a;
                    if (enumC19073p == EnumC19073p.Initial && enumC25992a == AbstractC4151E.a.EnumC25992a.f13907No) {
                        c19081x.m25297a();
                        aVar2.f13906b = true;
                    }
                    if (enumC19073p == EnumC19073p.Main) {
                        if (enumC25992a == AbstractC4151E.a.EnumC25992a.Yes) {
                            m6338B2(this, c19081x, c19081x.f61093a, 0L, 12);
                            return;
                        }
                        if (aVar2.f13906b) {
                            m6349I2(c19081x, c19081x, 0L);
                            m6348H2(c19081x, 0L);
                            AbstractC4151E.d dVar = this.f14040b0;
                            if (dVar == null) {
                                dVar = new AbstractC4151E.d();
                                dVar.f13913a = Long.MAX_VALUE;
                                this.f14040b0 = dVar;
                            }
                            dVar.f13913a = c19081x.f61093a;
                            this.f14043e0 = dVar;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (abstractC4151E instanceof AbstractC4151E.c) {
                AbstractC4151E.c cVar = (AbstractC4151E.c) abstractC4151E;
                if (enumC19073p == EnumC19073p.Initial) {
                    return;
                }
                ?? r10 = c19072o.f61080a;
                int size = ((Collection) r10).size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        obj3 = null;
                        break;
                    }
                    Object obj6 = r10.get(i10);
                    if (C19080w.m25295a(((C19081x) obj6).f61093a, cVar.f13911b)) {
                        obj3 = obj6;
                        break;
                    }
                    i10++;
                }
                C19081x c19081x2 = (C19081x) obj3;
                ?? r11 = c19072o.f61080a;
                if (c19081x2 == null) {
                    int size2 = ((Collection) r11).size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size2) {
                            obj5 = null;
                            break;
                        }
                        obj5 = r11.get(i11);
                        if (((C19081x) obj5).f61096d) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    c19081x2 = (C19081x) obj5;
                    if (c19081x2 == null) {
                        m6355z2();
                        return;
                    }
                    cVar.f13911b = c19081x2.f61093a;
                }
                if (enumC19073p == EnumC19073p.Main) {
                    if (c19081x2.m25298b()) {
                        C19081x c19081x3 = cVar.f13910a;
                        if (c19081x3 == null) {
                            throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                        }
                        long j11 = cVar.f13911b;
                        C4265x1 c4265x1 = this.f14046h0;
                        if (c4265x1 == null) {
                            throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                        }
                        m6342A2(c19081x3, j11, c4265x1);
                    } else if (C4446c.m6769g(c19081x2)) {
                        int size3 = ((Collection) r11).size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size3) {
                                obj4 = null;
                                break;
                            }
                            Object obj7 = r11.get(i12);
                            if (((C19081x) obj7).f61096d) {
                                obj4 = obj7;
                                break;
                            }
                            i12++;
                        }
                        C19081x c19081x4 = (C19081x) obj4;
                        if (c19081x4 == null) {
                            m6355z2();
                        } else {
                            cVar.f13911b = c19081x4.f61093a;
                        }
                    } else {
                        float fM6337i = C4178S.m6337i((InterfaceC21475p1) C21004i.m27763a(this, C21471o0.f69662s), c19081x2.f61101i);
                        C4265x1 c4265x2 = this.f14046h0;
                        if (c4265x2 == null) {
                            throw new IllegalArgumentException("Touch slop detector not initialized.");
                        }
                        long jM6426a = c4265x2.m6426a(c19081x2.f61095c, c19081x2.f61099g, fM6337i);
                        if ((9223372034707292159L & jM6426a) != 9205357640488583168L) {
                            c19081x2.m25297a();
                            C19081x c19081x5 = cVar.f13910a;
                            C19981l.m26522d(c19081x5);
                            m6349I2(c19081x5, c19081x2, jM6426a);
                            m6348H2(c19081x2, jM6426a);
                            AbstractC4151E.d dVar2 = this.f14040b0;
                            if (dVar2 == null) {
                                dVar2 = new AbstractC4151E.d();
                                dVar2.f13913a = Long.MAX_VALUE;
                                this.f14040b0 = dVar2;
                            }
                            dVar2.f13913a = c19081x2.f61093a;
                            this.f14043e0 = dVar2;
                        } else {
                            cVar.f13912c = true;
                        }
                    }
                }
                if (enumC19073p == EnumC19073p.Final && cVar.f13912c) {
                    if (!c19081x2.m25298b()) {
                        cVar.f13912c = false;
                        return;
                    }
                    C19081x c19081x6 = cVar.f13910a;
                    if (c19081x6 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.initialDown was not initialized");
                    }
                    long j12 = cVar.f13911b;
                    C4265x1 c4265x3 = this.f14046h0;
                    if (c4265x3 == null) {
                        throw new IllegalArgumentException("AwaitTouchSlop.touchSlopDetector was not initialized");
                    }
                    m6342A2(c19081x6, j12, c4265x3);
                    return;
                }
                return;
            }
            if (abstractC4151E instanceof AbstractC4151E.b) {
                AbstractC4151E.b bVar = (AbstractC4151E.b) abstractC4151E;
                if (enumC19073p != EnumC19073p.Final) {
                    return;
                }
                ?? r12 = c19072o.f61080a;
                int size4 = ((Collection) r12).size();
                for (int i13 = 0; i13 < size4; i13++) {
                    if (((C19081x) r12.get(i13)).m25298b()) {
                        z10 = false;
                        break;
                    }
                }
                ?? r13 = c19072o.f61080a;
                int size5 = ((Collection) r13).size();
                for (int i14 = 0; i14 < size5; i14++) {
                    if (((C19081x) r13.get(i14)).f61096d) {
                        if (r13.isEmpty()) {
                            break;
                        }
                        if (z10) {
                            long j13 = ((C19081x) C10083v.m14446b0(r13)).f61095c;
                            C19081x c19081x7 = bVar.f13908a;
                            C19981l.m26522d(c19081x7);
                            long jM8815e = C6543c.m8815e(j13, c19081x7.f61095c);
                            C19081x c19081x8 = bVar.f13908a;
                            if (c19081x8 == null) {
                                throw new IllegalArgumentException("AwaitGesturePickup.initialDown was not initialized.");
                            }
                            m6338B2(this, c19081x8, bVar.f13909b, jM8815e, 8);
                            return;
                        }
                        return;
                    }
                }
                m6355z2();
                return;
            }
            if (!(abstractC4151E instanceof AbstractC4151E.d)) {
                throw new C8537n();
            }
            AbstractC4151E.d dVar3 = (AbstractC4151E.d) abstractC4151E;
            if (enumC19073p != EnumC19073p.Main) {
                return;
            }
            long j14 = dVar3.f13913a;
            ?? r14 = c19072o.f61080a;
            int size6 = ((Collection) r14).size();
            int i15 = 0;
            while (true) {
                if (i15 >= size6) {
                    obj = null;
                    break;
                }
                obj = r14.get(i15);
                if (C19080w.m25295a(((C19081x) obj).f61093a, j14)) {
                    break;
                } else {
                    i15++;
                }
            }
            C19081x c19081x9 = (C19081x) obj;
            if (c19081x9 == null) {
                return;
            }
            if (!C4446c.m6769g(c19081x9)) {
                if (c19081x9.m25298b()) {
                    m6346F2().mo6950e(AbstractC4153F.a.f13914a);
                    return;
                } else {
                    if (C6543c.m8813c(C4446c.m6775m(c19081x9, true)) == 0.0f) {
                        return;
                    }
                    m6348H2(c19081x9, C4446c.m6775m(c19081x9, false));
                    c19081x9.m25297a();
                    return;
                }
            }
            ?? r15 = c19072o.f61080a;
            int size7 = ((Collection) r15).size();
            int i16 = 0;
            while (true) {
                if (i16 >= size7) {
                    obj2 = null;
                    break;
                }
                obj2 = r15.get(i16);
                if (((C19081x) obj2).f61096d) {
                    break;
                } else {
                    i16++;
                }
            }
            C19081x c19081x10 = (C19081x) obj2;
            if (c19081x10 != null) {
                dVar3.f13913a = c19081x10.f61093a;
                return;
            }
            if (c19081x9.m25298b() || !C4446c.m6769g(c19081x9)) {
                m6346F2().mo6950e(AbstractC4153F.a.f13914a);
            } else {
                C13018p.m16740c(m6347G2(), c19081x9, 0L);
                float fMo28161f = ((InterfaceC21475p1) C21004i.m27763a(this, C21471o0.f69662s)).mo28161f();
                long jM9959c = m6347G2().m9959c(C2933e.m4756b(fMo28161f, fMo28161f));
                C19259b c19259b = (C19259b) m6347G2().f25487c;
                C19261d c19261d = c19259b.f61552a;
                C19258a[] c19258aArr = c19261d.f61560d;
                C20236f0.m26740v(c19258aArr, null, 0, c19258aArr.length);
                c19261d.f61561e = 0;
                C19261d c19261d2 = c19259b.f61553b;
                C19258a[] c19258aArr2 = c19261d2.f61560d;
                C20236f0.m26740v(c19258aArr2, null, 0, c19258aArr2.length);
                c19261d2.f61561e = 0;
                c19259b.f61554c = 0L;
                m6346F2().mo6950e(new AbstractC4153F.d(C4195a0.m6366b(jM9959c), false));
                this.f14038Z = false;
            }
            m6355z2();
        }
    }

    /* JADX INFO: renamed from: x2 */
    public final void m6353x2() {
        C4700b c4700b = this.f14036X;
        if (c4700b != null) {
            InterfaceC4709k interfaceC4709k = this.f14034V;
            if (interfaceC4709k != null) {
                interfaceC4709k.mo6985a(new C4699a(c4700b));
            }
            this.f14036X = null;
        }
    }

    /* JADX INFO: renamed from: y2 */
    public abstract Object mo6354y2(b.a aVar, b bVar);

    /* JADX INFO: renamed from: z2 */
    public final void m6355z2() {
        AbstractC4151E.a aVar = this.f14039a0;
        if (aVar == null) {
            aVar = new AbstractC4151E.a(0);
            this.f14039a0 = aVar;
        }
        aVar.f13905a = AbstractC4151E.a.EnumC25992a.NotInitialized;
        aVar.f13906b = false;
        this.f14043e0 = aVar;
    }
}
