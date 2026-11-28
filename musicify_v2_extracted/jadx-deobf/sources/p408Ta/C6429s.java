package p408Ta;

import ai.C8537n;
import ai.C8541r;
import bi.C10077p;
import bi.C10080s;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0331q;
import p064Ck.C0693h0;
import p129G.C1477b;
import p170I.C2081U0;
import p292Nj.C4075S;
import p292Nj.C4076S0;
import p292Nj.C4101g;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p389Sb.C6166w1;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6429s {

    /* JADX INFO: renamed from: a */
    public static final C6429s f21652a = new C6429s();

    /* JADX INFO: renamed from: b */
    public static final String f21653b = C6429s.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public static final C4901y0 f21654c;

    /* JADX INFO: renamed from: d */
    public static final C4875l0 f21655d;

    /* JADX INFO: renamed from: e */
    public static final ConcurrentLinkedQueue<Pair<EnumC6409g, InterfaceC4124r0>> f21656e;

    /* JADX INFO: renamed from: f */
    public static final C8348c f21657f;

    /* JADX INFO: renamed from: g */
    public static final C4901y0 f21658g;

    /* JADX INFO: renamed from: h */
    public static final C4875l0 f21659h;

    /* JADX INFO: renamed from: i */
    public static EnumC11156j f21660i;

    /* JADX INFO: renamed from: j */
    public static C4125s f21661j;

    /* JADX INFO: renamed from: Ta.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21662a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f21663b;

        static {
            int[] iArr = new int[EnumC11156j.values().length];
            try {
                iArr[EnumC11156j.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11156j.PRE_INPUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11156j.INPUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11156j.GENERATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC11156j.GENERATED_TRACKS_LOADED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC11156j.LOADED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC11156j.REFINING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC11156j.ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f21662a = iArr;
            int[] iArr2 = new int[EnumC6403d.values().length];
            try {
                iArr2[EnumC6403d.FINISH_CURRENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC6403d.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            f21663b = iArr2;
        }
    }

    /* JADX INFO: renamed from: Ta.s$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager$pauseBgDuringTransition$1", m24904f = "MetalShaderAnimationManager.kt", m24905l = {C13449BR.subImageUrl}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f21664a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f21665b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f21665b = j10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f21665b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f21664a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C6429s c6429s = C6429s.f21652a;
                this.f21664a = 1;
                if (C6429s.m8669a(c6429s, this.f21665b, this) == enumC18475a) {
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

    static {
        EnumC6409g enumC6409g = EnumC6409g.NONE;
        EnumC6401c enumC6401c = EnumC6401c.RUNNING;
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C6397a(enumC6409g, enumC6401c));
        f21654c = c4901y0M7132a;
        f21655d = C12947Q0.m16676f(c4901y0M7132a);
        f21656e = new ConcurrentLinkedQueue<>();
        f21657f = C8349d.m10877a();
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(new C6397a(EnumC6405e.TRACK, enumC6401c));
        f21658g = c4901y0M7132a2;
        f21659h = C12947Q0.m16676f(c4901y0M7132a2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final Object m8669a(C6429s c6429s, long j10, AbstractC18775c abstractC18775c) {
        C6435y c6435y;
        c6429s.getClass();
        if (abstractC18775c instanceof C6435y) {
            c6435y = (C6435y) abstractC18775c;
            int i10 = c6435y.f21691d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6435y.f21691d = i10 - Integer.MIN_VALUE;
            } else {
                c6435y = new C6435y(c6429s, abstractC18775c);
            }
        } else {
            c6435y = new C6435y(c6429s, abstractC18775c);
        }
        Object obj = c6435y.f21689b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6435y.f21691d;
        String str = f21653b;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            m8673j(EnumC6403d.IMMEDIATE);
            Log.m20250d(str, "pauseBgDuringNavigation() - PAUSED background animation");
            c6435y.f21688a = c6429s;
            c6435y.f21691d = 1;
            if (C4075S.m6178b(j10, c6435y) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c6429s = c6435y.f21688a;
            C8541r.m11034b(obj);
        }
        EnumC6405e enumC6405e = (EnumC6405e) ((C6397a) f21659h.f16334a.getValue()).f21521a;
        EnumC6401c enumC6401c = EnumC6401c.RUNNING;
        c6429s.getClass();
        m8671h(enumC6405e, enumC6401c);
        Log.m20250d(str, "pauseBgDuringNavigation() - RESUMED background animation");
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: g */
    public static void m8670g(InterfaceC4052G scope, long j10) {
        C19981l.m26525g(scope, "scope");
        C4101g.m6221c(scope, null, null, new b(j10, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static void m8671h(EnumC6405e enumC6405e, EnumC6401c enumC6401c) {
        C4901y0 c4901y0 = f21658g;
        C6397a c6397a = new C6397a(enumC6405e, enumC6401c);
        c4901y0.getClass();
        c4901y0.m7131j(null, c6397a);
        C4875l0 c4875l0 = f21659h;
        Log.m20250d(f21653b, "startBgAnimation() - state: " + ((C6397a) c4875l0.f16334a.getValue()).f21521a + ", status: " + ((C6397a) c4875l0.f16334a.getValue()).f21522b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public static void m8672i(EnumC6409g state, EnumC6401c status) {
        C19981l.m26525g(state, "state");
        C19981l.m26525g(status, "status");
        C4901y0 c4901y0 = f21654c;
        C6397a c6397a = new C6397a(state, status);
        c4901y0.getClass();
        c4901y0.m7131j(null, c6397a);
        C4875l0 c4875l0 = f21655d;
        Log.m20250d(f21653b, "startBubbleAnimation() - state: " + ((C6397a) c4875l0.f16334a.getValue()).f21521a + ", status: " + ((C6397a) c4875l0.f16334a.getValue()).f21522b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static void m8673j(EnumC6403d enumC6403d) {
        C4901y0 c4901y0 = f21658g;
        C6397a c6397a = new C6397a(((C6397a) c4901y0.getValue()).f21521a, EnumC6401c.STOPPED);
        c4901y0.getClass();
        c4901y0.m7131j(null, c6397a);
        C4875l0 c4875l0 = f21659h;
        Log.m20250d(f21653b, "stopBgAnimation() - mode: " + enumC6403d + ", state: " + ((C6397a) c4875l0.f16334a.getValue()).f21521a + ", status: " + ((C6397a) c4875l0.f16334a.getValue()).f21522b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static void m8674k(C6429s c6429s, EnumC6405e enumC6405e, EnumC6401c enumC6401c) {
        EnumC6403d enumC6403d = EnumC6403d.IMMEDIATE;
        c6429s.getClass();
        EnumC6405e enumC6405e2 = (EnumC6405e) ((C6397a) f21659h.f16334a.getValue()).f21521a;
        m8673j(enumC6403d);
        m8671h(enumC6405e, enumC6401c);
        Log.m20250d(f21653b, "transitionBgState() - from: " + enumC6405e2 + " to: " + enumC6405e + ", status: " + enumC6401c + ", mode: " + enumC6403d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m8675b(EnumC6409g enumC6409g, List list, AbstractC18775c abstractC18775c) {
        C6430t c6430t;
        EnumC6409g enumC6409g2;
        C8348c c8348c;
        if (abstractC18775c instanceof C6430t) {
            c6430t = (C6430t) abstractC18775c;
            int i10 = c6430t.f21671f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6430t.f21671f = i10 - Integer.MIN_VALUE;
            } else {
                c6430t = new C6430t(this, abstractC18775c);
            }
        } else {
            c6430t = new C6430t(this, abstractC18775c);
        }
        Object obj = c6430t.f21669d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6430t.f21671f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            c6430t.f21666a = enumC6409g;
            c6430t.f21667b = list;
            C8348c c8348c2 = f21657f;
            c6430t.f21668c = c8348c2;
            c6430t.f21671f = 1;
            if (c8348c2.mo10873a(c6430t) == enumC18475a) {
                return enumC18475a;
            }
            enumC6409g2 = enumC6409g;
            c8348c = c8348c2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8348c = c6430t.f21668c;
            list = c6430t.f21667b;
            enumC6409g2 = c6430t.f21666a;
            C8541r.m11034b(obj);
        }
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f21656e.add(new Pair<>(enumC6409g2, (InterfaceC4124r0) it.next()));
            }
            Unit unit = Unit.f64582a;
            return Unit.f64582a;
        } finally {
            c8348c.mo10874b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m8676c(AbstractC18775c abstractC18775c) {
        C6431u c6431u;
        C8348c c8348c;
        if (abstractC18775c instanceof C6431u) {
            c6431u = (C6431u) abstractC18775c;
            int i10 = c6431u.f21675d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6431u.f21675d = i10 - Integer.MIN_VALUE;
            } else {
                c6431u = new C6431u(this, abstractC18775c);
            }
        } else {
            c6431u = new C6431u(this, abstractC18775c);
        }
        Object obj = c6431u.f21673b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6431u.f21675d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C8348c c8348c2 = f21657f;
            c6431u.f21672a = c8348c2;
            c6431u.f21675d = 1;
            if (c8348c2.mo10873a(c6431u) == enumC18475a) {
                return enumC18475a;
            }
            c8348c = c8348c2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8348c = c6431u.f21672a;
            C8541r.m11034b(obj);
        }
        try {
            C10080s.m14406J(f21656e, new C2081U0(1));
            return Unit.f64582a;
        } finally {
            c8348c.mo10874b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (r6.m8683o(r7, r0) == r1) goto L23;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8677d(C0693h0 c0693h0, AbstractC18775c abstractC18775c) {
        C6432v c6432v;
        if (abstractC18775c instanceof C6432v) {
            c6432v = (C6432v) abstractC18775c;
            int i10 = c6432v.f21679d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6432v.f21679d = i10 - Integer.MIN_VALUE;
            } else {
                c6432v = new C6432v(this, abstractC18775c);
            }
        } else {
            c6432v = new C6432v(this, abstractC18775c);
        }
        Object obj = c6432v.f21677b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6432v.f21679d;
        if (i11 != 0) {
            if (i11 == 1) {
                this = c6432v.f21676a;
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        EnumC6409g enumC6409g = EnumC6409g.CANCEL;
        f21661j = new C4125s();
        m8672i(enumC6409g, EnumC6401c.RUNNING);
        if (!((Boolean) c0693h0.invoke()).booleanValue()) {
            Log.m20250d(f21653b, "Skipping cancel animation wait (fallback shader)");
            return Unit.f64582a;
        }
        C4125s c4125s = f21661j;
        c6432v.f21676a = this;
        c6432v.f21679d = 1;
        if (m8682n(2350L, c4125s, c6432v) != enumC18475a) {
        }
        return enumC18475a;
        EnumC6409g enumC6409g2 = EnumC6409g.CANCEL;
        c6432v.f21676a = null;
        c6432v.f21679d = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final Object m8678e(C6166w1 c6166w1, AbstractC18775c abstractC18775c) {
        C6433w c6433w;
        if (abstractC18775c instanceof C6433w) {
            c6433w = (C6433w) abstractC18775c;
            int i10 = c6433w.f21683d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6433w.f21683d = i10 - Integer.MIN_VALUE;
            } else {
                c6433w = new C6433w(this, abstractC18775c);
            }
        } else {
            c6433w = new C6433w(this, abstractC18775c);
        }
        Object obj = c6433w.f21681b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6433w.f21683d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            EnumC6409g enumC6409g = (EnumC6409g) ((C6397a) f21655d.f16334a.getValue()).f21521a;
            if (enumC6409g == EnumC6409g.WAIT || enumC6409g == EnumC6409g.ENTRY) {
                m8672i(EnumC6409g.EXIT, EnumC6401c.RUNNING);
                Log.m20250d(f21653b, "Exit animation started for GENERATED_TRACKS_LOADED (non-blocking)");
            }
            if (((Boolean) c6166w1.invoke()).booleanValue()) {
                c6433w.f21680a = this;
                c6433w.f21683d = 1;
                if (C4075S.m6178b(4500L, c6433w) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c6433w.f21680a;
            C8541r.m11034b(obj);
        }
        m8674k(this, EnumC6405e.TRACK, EnumC6401c.RUNNING);
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final Object m8679f(AbstractC18775c abstractC18775c) {
        C6434x c6434x;
        if (abstractC18775c instanceof C6434x) {
            c6434x = (C6434x) abstractC18775c;
            int i10 = c6434x.f21687d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6434x.f21687d = i10 - Integer.MIN_VALUE;
            } else {
                c6434x = new C6434x(this, abstractC18775c);
            }
        } else {
            c6434x = new C6434x(this, abstractC18775c);
        }
        Object obj = c6434x.f21685b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6434x.f21687d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            EnumC6409g enumC6409g = (EnumC6409g) ((C6397a) f21655d.f16334a.getValue()).f21521a;
            EnumC6409g enumC6409g2 = EnumC6409g.EXIT;
            String str = f21653b;
            if (enumC6409g == enumC6409g2) {
                Log.m20250d(str, "handleLoadedTransition() - exit animation in progress, skipping");
                return Unit.f64582a;
            }
            EnumC6409g enumC6409g3 = f21660i == EnumC11156j.REFINING ? EnumC6409g.REFINEMENT : EnumC6409g.NONE;
            Log.m20254i(str, "handleLoadedTransition() - previous: " + f21660i + ", target bubble: " + enumC6409g3);
            EnumC6403d enumC6403d = EnumC6403d.FINISH_CURRENT;
            c6434x.f21684a = this;
            c6434x.f21687d = 1;
            if (m8680l(enumC6409g3, enumC6403d, c6434x) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c6434x.f21684a;
            C8541r.m11034b(obj);
        }
        m8674k(this, EnumC6405e.TRACK, EnumC6401c.RUNNING);
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x016b A[Catch: all -> 0x017b, LOOP:1: B:44:0x0165->B:46:0x016b, LOOP_END, TryCatch #1 {all -> 0x017b, blocks: (B:43:0x0156, B:44:0x0165, B:46:0x016b, B:49:0x017e), top: B:61:0x0156 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0191  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f5, code lost:
    
        if (r10.mo10873a(r5) == r6) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8680l(EnumC6409g enumC6409g, EnumC6403d enumC6403d, AbstractC18775c abstractC18775c) throws Throwable {
        C6436z c6436z;
        EnumC6409g enumC6409g2;
        InterfaceC8346a interfaceC8346a;
        InterfaceC8346a interfaceC8346a2;
        ArrayList arrayList;
        Iterator<Pair<EnumC6409g, InterfaceC4124r0>> it;
        C6429s c6429s;
        EnumC6409g enumC6409g3;
        EnumC6409g enumC6409g4;
        C6429s c6429s2 = this;
        EnumC6409g enumC6409g5 = enumC6409g;
        EnumC6403d enumC6403d2 = enumC6403d;
        int i10 = 1;
        if (abstractC18775c instanceof C6436z) {
            c6436z = (C6436z) abstractC18775c;
            int i11 = c6436z.f21699h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6436z.f21699h = i11 - Integer.MIN_VALUE;
            } else {
                c6436z = new C6436z(c6429s2, abstractC18775c);
            }
        } else {
            c6436z = new C6436z(c6429s2, abstractC18775c);
        }
        Object obj = c6436z.f21697f;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c6436z.f21699h;
        ConcurrentLinkedQueue<Pair<EnumC6409g, InterfaceC4124r0>> concurrentLinkedQueue = f21656e;
        String str = f21653b;
        if (i12 == 0) {
            C8541r.m11034b(obj);
            C4875l0 c4875l0 = f21655d;
            enumC6409g2 = (EnumC6409g) ((C6397a) c4875l0.f16334a.getValue()).f21521a;
            C4901y0 c4901y0 = f21654c;
            c4901y0.m7131j(null, new C6397a(((C6397a) c4901y0.getValue()).f21521a, EnumC6401c.STOPPED));
            Log.m20250d(str, "stopBubbleAnimation() - mode: " + enumC6403d2 + ", state: " + ((C6397a) c4875l0.f16334a.getValue()).f21521a + ", status: " + ((C6397a) c4875l0.f16334a.getValue()).f21522b);
            int i13 = a.f21663b[enumC6403d2.ordinal()];
            interfaceC8346a = f21657f;
            if (i13 == 1) {
                c6436z.f21692a = c6429s2;
                c6436z.f21693b = enumC6409g5;
                c6436z.f21694c = enumC6403d2;
                c6436z.f21695d = enumC6409g2;
                c6436z.f21696e = interfaceC8346a;
                c6436z.f21699h = 1;
                if (interfaceC8346a.mo10873a(c6436z) != enumC18475a) {
                    arrayList = new ArrayList(C10077p.m14397A(concurrentLinkedQueue, 10));
                    it = concurrentLinkedQueue.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getSecond());
                    }
                    c6436z.f21692a = c6429s2;
                    c6436z.f21693b = enumC6409g5;
                    c6436z.f21694c = enumC6403d2;
                    c6436z.f21695d = enumC6409g2;
                    c6436z.f21696e = interfaceC8346a;
                    c6436z.f21699h = 2;
                    if (C1477b.m2538l(arrayList, c6436z) != enumC18475a) {
                        c6429s = c6429s2;
                        enumC6409g3 = enumC6409g5;
                        enumC6409g4 = enumC6409g2;
                        interfaceC8346a2 = interfaceC8346a;
                        C10080s.m14406J(concurrentLinkedQueue, new C0331q(i10));
                        interfaceC8346a2.mo10874b(null);
                        enumC6409g2 = enumC6409g4;
                        c6429s2 = c6429s;
                        enumC6409g5 = enumC6409g3;
                    }
                }
            } else {
                if (i13 != 2) {
                    throw new C8537n();
                }
                c6436z.f21692a = c6429s2;
                c6436z.f21693b = enumC6409g5;
                c6436z.f21694c = enumC6403d2;
                c6436z.f21695d = enumC6409g2;
                c6436z.f21696e = interfaceC8346a;
                c6436z.f21699h = 3;
            }
            return enumC18475a;
        }
        if (i12 == 1) {
            InterfaceC8346a interfaceC8346a3 = c6436z.f21696e;
            EnumC6409g enumC6409g6 = c6436z.f21695d;
            enumC6403d2 = c6436z.f21694c;
            EnumC6409g enumC6409g7 = c6436z.f21693b;
            C6429s c6429s3 = c6436z.f21692a;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a3;
            c6429s2 = c6429s3;
            enumC6409g2 = enumC6409g6;
            enumC6409g5 = enumC6409g7;
            try {
                arrayList = new ArrayList(C10077p.m14397A(concurrentLinkedQueue, 10));
                it = concurrentLinkedQueue.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getSecond());
                }
                c6436z.f21692a = c6429s2;
                c6436z.f21693b = enumC6409g5;
                c6436z.f21694c = enumC6403d2;
                c6436z.f21695d = enumC6409g2;
                c6436z.f21696e = interfaceC8346a;
                c6436z.f21699h = 2;
                if (C1477b.m2538l(arrayList, c6436z) != enumC18475a) {
                    c6429s = c6429s2;
                    enumC6409g3 = enumC6409g5;
                    enumC6409g4 = enumC6409g2;
                    interfaceC8346a2 = interfaceC8346a;
                    C10080s.m14406J(concurrentLinkedQueue, new C0331q(i10));
                    interfaceC8346a2.mo10874b(null);
                    enumC6409g2 = enumC6409g4;
                    c6429s2 = c6429s;
                    enumC6409g5 = enumC6409g3;
                }
                return enumC18475a;
            } catch (Throwable th2) {
                th = th2;
                interfaceC8346a2 = interfaceC8346a;
                interfaceC8346a2.mo10874b(null);
                throw th;
            }
        }
        if (i12 == 2) {
            interfaceC8346a2 = c6436z.f21696e;
            enumC6409g4 = c6436z.f21695d;
            enumC6403d2 = c6436z.f21694c;
            enumC6409g3 = c6436z.f21693b;
            c6429s = c6436z.f21692a;
            try {
                C8541r.m11034b(obj);
                C10080s.m14406J(concurrentLinkedQueue, new C0331q(i10));
                interfaceC8346a2.mo10874b(null);
                enumC6409g2 = enumC6409g4;
                c6429s2 = c6429s;
                enumC6409g5 = enumC6409g3;
            } catch (Throwable th3) {
                th = th3;
                interfaceC8346a2.mo10874b(null);
                throw th;
            }
        } else {
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC8346a interfaceC8346a4 = c6436z.f21696e;
            EnumC6409g enumC6409g8 = c6436z.f21695d;
            enumC6403d2 = c6436z.f21694c;
            EnumC6409g enumC6409g9 = c6436z.f21693b;
            C6429s c6429s4 = c6436z.f21692a;
            C8541r.m11034b(obj);
            interfaceC8346a = interfaceC8346a4;
            enumC6409g2 = enumC6409g8;
            enumC6409g5 = enumC6409g9;
            c6429s2 = c6429s4;
            try {
                for (Pair<EnumC6409g, InterfaceC4124r0> pair : concurrentLinkedQueue) {
                    EnumC6409g enumC6409gComponent1 = pair.component1();
                    pair.component2().mo6132a(null);
                    Log.m20250d(str, "Cancelled animation for state: " + enumC6409gComponent1);
                }
                concurrentLinkedQueue.clear();
                Unit unit = Unit.f64582a;
                interfaceC8346a.mo10874b(null);
            } catch (Throwable th4) {
                interfaceC8346a.mo10874b(null);
                throw th4;
            }
        }
        EnumC6401c enumC6401c = EnumC6401c.RUNNING;
        c6429s2.getClass();
        m8672i(enumC6409g5, enumC6401c);
        Log.m20250d(str, "transitionBubbleState() - from: " + enumC6409g2 + " to: " + enumC6409g5 + ", mode: " + enumC6403d2);
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b2, code lost:
    
        if (m8680l(r6, r7, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00cf, code lost:
    
        if (m8680l(r6, r7, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e7, code lost:
    
        if (m8679f(r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f6, code lost:
    
        if (m8678e(r6, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x010b, code lost:
    
        if (m8680l(r7, r2, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x013b, code lost:
    
        if (m8680l(r7, r2, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0169, code lost:
    
        if (m8680l(r7, r2, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0195, code lost:
    
        if (m8680l(r6, r7, r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0197, code lost:
    
        return r1;
     */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8681m(EnumC11156j enumC11156j, C6166w1 c6166w1, AbstractC18775c abstractC18775c) {
        C6372A c6372a;
        InterfaceC21222a interfaceC21222a;
        InterfaceC21222a interfaceC21222a2;
        InterfaceC21222a interfaceC21222a3;
        if (abstractC18775c instanceof C6372A) {
            c6372a = (C6372A) abstractC18775c;
            int i10 = c6372a.f21439f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6372a.f21439f = i10 - Integer.MIN_VALUE;
            } else {
                c6372a = new C6372A(this, abstractC18775c);
            }
        } else {
            c6372a = new C6372A(this, abstractC18775c);
        }
        Object obj = c6372a.f21437d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        switch (c6372a.f21439f) {
            case 0:
                C8541r.m11034b(obj);
                Log.m20254i(f21653b, "Transitioning to edit state: " + enumC11156j + " (from: " + f21660i + ")");
                switch (a.f21662a[enumC11156j.ordinal()]) {
                    case 1:
                        EnumC6409g enumC6409g = EnumC6409g.NONE;
                        EnumC6403d enumC6403d = EnumC6403d.IMMEDIATE;
                        c6372a.f21434a = this;
                        c6372a.f21435b = enumC11156j;
                        c6372a.f21439f = 1;
                        break;
                    case 2:
                        EnumC6409g enumC6409g2 = EnumC6409g.PRE_INPUT;
                        EnumC6403d enumC6403d2 = EnumC6403d.FINISH_CURRENT;
                        c6372a.f21434a = this;
                        c6372a.f21435b = enumC11156j;
                        c6372a.f21436c = c6166w1;
                        c6372a.f21439f = 2;
                        interfaceC21222a = c6166w1;
                        break;
                    case 3:
                        EnumC6409g enumC6409g3 = EnumC6409g.INPUT;
                        EnumC6403d enumC6403d3 = EnumC6403d.FINISH_CURRENT;
                        c6372a.f21434a = this;
                        c6372a.f21435b = enumC11156j;
                        c6372a.f21436c = c6166w1;
                        c6372a.f21439f = 3;
                        interfaceC21222a2 = c6166w1;
                        break;
                    case 4:
                        EnumC6409g enumC6409g4 = EnumC6409g.ENTRY;
                        EnumC6403d enumC6403d4 = EnumC6403d.FINISH_CURRENT;
                        c6372a.f21434a = this;
                        c6372a.f21435b = enumC11156j;
                        c6372a.f21436c = c6166w1;
                        c6372a.f21439f = 4;
                        interfaceC21222a3 = c6166w1;
                        break;
                    case 5:
                        c6372a.f21434a = this;
                        c6372a.f21435b = enumC11156j;
                        c6372a.f21439f = 5;
                        break;
                    case 6:
                        c6372a.f21434a = this;
                        c6372a.f21435b = enumC11156j;
                        c6372a.f21439f = 6;
                        break;
                    case 7:
                        EnumC6409g enumC6409g5 = EnumC6409g.NONE;
                        EnumC6403d enumC6403d5 = EnumC6403d.FINISH_CURRENT;
                        c6372a.f21434a = this;
                        c6372a.f21435b = enumC11156j;
                        c6372a.f21439f = 7;
                        break;
                    case 8:
                        EnumC6409g enumC6409g6 = EnumC6409g.NONE;
                        EnumC6403d enumC6403d6 = EnumC6403d.IMMEDIATE;
                        c6372a.f21434a = this;
                        c6372a.f21435b = enumC11156j;
                        c6372a.f21439f = 8;
                        break;
                    default:
                        throw new C8537n();
                }
                break;
            case 1:
                enumC11156j = c6372a.f21435b;
                this = c6372a.f21434a;
                C8541r.m11034b(obj);
                m8674k(this, EnumC6405e.IDLE, EnumC6401c.RUNNING);
                f21660i = enumC11156j;
                return Unit.f64582a;
            case 2:
                InterfaceC21222a interfaceC21222a4 = c6372a.f21436c;
                enumC11156j = c6372a.f21435b;
                this = c6372a.f21434a;
                C8541r.m11034b(obj);
                interfaceC21222a = interfaceC21222a4;
                EnumC6405e enumC6405e = EnumC6405e.PRE_INPUT_INPUT;
                this.getClass();
                m8674k(this, enumC6405e, ((Boolean) interfaceC21222a.invoke()).booleanValue() ? EnumC6401c.STOPPED : EnumC6401c.RUNNING);
                f21660i = enumC11156j;
                return Unit.f64582a;
            case 3:
                InterfaceC21222a interfaceC21222a5 = c6372a.f21436c;
                enumC11156j = c6372a.f21435b;
                this = c6372a.f21434a;
                C8541r.m11034b(obj);
                interfaceC21222a2 = interfaceC21222a5;
                EnumC6405e enumC6405e2 = EnumC6405e.PRE_INPUT_INPUT;
                this.getClass();
                m8674k(this, enumC6405e2, ((Boolean) interfaceC21222a2.invoke()).booleanValue() ? EnumC6401c.STOPPED : EnumC6401c.RUNNING);
                f21660i = enumC11156j;
                return Unit.f64582a;
            case 4:
                InterfaceC21222a interfaceC21222a6 = c6372a.f21436c;
                enumC11156j = c6372a.f21435b;
                this = c6372a.f21434a;
                C8541r.m11034b(obj);
                interfaceC21222a3 = interfaceC21222a6;
                EnumC6405e enumC6405e3 = EnumC6405e.GENERATION;
                this.getClass();
                m8674k(this, enumC6405e3, ((Boolean) interfaceC21222a3.invoke()).booleanValue() ? EnumC6401c.STOPPED : EnumC6401c.RUNNING);
                f21660i = enumC11156j;
                return Unit.f64582a;
            case 5:
            case 6:
                enumC11156j = c6372a.f21435b;
                C8541r.m11034b(obj);
                f21660i = enumC11156j;
                return Unit.f64582a;
            case 7:
                enumC11156j = c6372a.f21435b;
                this = c6372a.f21434a;
                C8541r.m11034b(obj);
                m8674k(this, EnumC6405e.TRACK, EnumC6401c.RUNNING);
                f21660i = enumC11156j;
                return Unit.f64582a;
            case 8:
                enumC11156j = c6372a.f21435b;
                this = c6372a.f21434a;
                C8541r.m11034b(obj);
                EnumC6403d enumC6403d7 = EnumC6403d.IMMEDIATE;
                this.getClass();
                m8673j(enumC6403d7);
                f21660i = enumC11156j;
                return Unit.f64582a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m8682n(long j10, C4125s c4125s, AbstractC18775c abstractC18775c) {
        C6373B c6373b;
        if (abstractC18775c instanceof C6373B) {
            c6373b = (C6373B) abstractC18775c;
            int i10 = c6373b.f21443d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6373b.f21443d = i10 - Integer.MIN_VALUE;
            } else {
                c6373b = new C6373B(this, abstractC18775c);
            }
        } else {
            c6373b = new C6373B(this, abstractC18775c);
        }
        Object objM6185d = c6373b.f21441b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6373b.f21443d;
        if (i11 == 0) {
            C8541r.m11034b(objM6185d);
            if (c4125s != null) {
                C6374C c6374c = new C6374C(c4125s, null);
                c6373b.f21440a = j10;
                c6373b.f21443d = 1;
                objM6185d = C4076S0.m6185d(j10, c6374c, c6373b);
                if (objM6185d == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j10 = c6373b.f21440a;
        C8541r.m11034b(objM6185d);
        Unit unit = (Unit) objM6185d;
        String str = f21653b;
        if (unit != null) {
            Log.m20250d(str, "waitForAnimationToLaunch() - animation launched");
        } else {
            Log.m20256w(str, "waitForAnimationToLaunch() - TIMEOUT after " + j10 + "ms");
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m8683o(EnumC6409g enumC6409g, AbstractC18775c abstractC18775c) throws Throwable {
        C6375D c6375d;
        C8348c c8348c;
        InterfaceC8346a interfaceC8346a;
        Throwable th2;
        if (abstractC18775c instanceof C6375D) {
            c6375d = (C6375D) abstractC18775c;
            int i10 = c6375d.f21450e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6375d.f21450e = i10 - Integer.MIN_VALUE;
            } else {
                c6375d = new C6375D(this, abstractC18775c);
            }
        } else {
            c6375d = new C6375D(this, abstractC18775c);
        }
        Object obj = c6375d.f21448c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6375d.f21450e;
        ConcurrentLinkedQueue<Pair<EnumC6409g, InterfaceC4124r0>> concurrentLinkedQueue = f21656e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                Log.m20250d(f21653b, "waitForBubbleAnimations(" + enumC6409g + ") - running: " + concurrentLinkedQueue);
                c6375d.f21446a = enumC6409g;
                c8348c = f21657f;
                c6375d.f21447b = c8348c;
                c6375d.f21450e = 1;
                if (c8348c.mo10873a(c6375d) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8346a = (InterfaceC8346a) c6375d.f21446a;
                try {
                    C8541r.m11034b(obj);
                    Unit unit = Unit.f64582a;
                    interfaceC8346a.mo10874b(null);
                    return Unit.f64582a;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC8346a.mo10874b(null);
                    throw th2;
                }
            }
            C8348c c8348c2 = c6375d.f21447b;
            EnumC6409g enumC6409g2 = (EnumC6409g) c6375d.f21446a;
            C8541r.m11034b(obj);
            c8348c = c8348c2;
            enumC6409g = enumC6409g2;
            ArrayList arrayList = new ArrayList();
            for (Pair<EnumC6409g, InterfaceC4124r0> pair : concurrentLinkedQueue) {
                if (pair.getFirst() == enumC6409g) {
                    arrayList.add(pair);
                }
            }
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((InterfaceC4124r0) ((Pair) it.next()).getSecond());
            }
            c6375d.f21446a = c8348c;
            c6375d.f21447b = null;
            c6375d.f21450e = 2;
            if (C1477b.m2538l(arrayList2, c6375d) != enumC18475a) {
                interfaceC8346a = c8348c;
                Unit unit2 = Unit.f64582a;
                interfaceC8346a.mo10874b(null);
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (Throwable th4) {
            interfaceC8346a = c8348c;
            th2 = th4;
            interfaceC8346a.mo10874b(null);
            throw th2;
        }
    }
}
