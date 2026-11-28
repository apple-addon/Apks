package p293O;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18773a;
import gi.AbstractC18775c;
import gi.AbstractC18780h;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p064Ck.C0699k0;
import p195J3.C2535y;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p306Oc.C4446c;
import p419U0.C6543c;
import p683i1.C19072o;
import p683i1.C19074q;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23939K4;

/* JADX INFO: renamed from: O.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4235n1 {

    /* JADX INFO: renamed from: a */
    public static final a f14293a = new a(3, null);

    /* JADX INFO: renamed from: O.n1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", m24904f = "TapGestureDetector.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> {
        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4152E0 interfaceC4152E0, C6543c c6543c, Continuation<? super Unit> continuation) {
            long j10 = c6543c.f22019a;
            return new a(3, continuation).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: O.n1$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", m24904f = "TapGestureDetector.kt", m24905l = {C13449BR.message}, m24906m = "awaitFirstDown", m24907v = 1)
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public InterfaceC19060c f14294a;

        /* JADX INFO: renamed from: b */
        public EnumC19073p f14295b;

        /* JADX INFO: renamed from: c */
        public boolean f14296c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f14297d;

        /* JADX INFO: renamed from: e */
        public int f14298e;

        public b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f14297d = obj;
            this.f14298e |= Integer.MIN_VALUE;
            return C4235n1.m6396b(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: O.n1$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", m24904f = "TapGestureDetector.kt", m24905l = {C13449BR.isPreviewPlaying}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f14299a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f14300b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC19043E f14301c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC18781i f14302d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f14303e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C4158H0 f14304f;

        /* JADX INFO: renamed from: O.n1$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", m24904f = "TapGestureDetector.kt", m24905l = {C13449BR.isSeeAllVisible, C13449BR.isSwipingActionSupported}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public C4059J0 f14305a;

            /* JADX INFO: renamed from: b */
            public int f14306b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f14307c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC4052G f14308d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractC18781i f14309e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f14310f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C4158H0 f14311g;

            /* JADX INFO: renamed from: O.n1$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", m24904f = "TapGestureDetector.kt", m24905l = {C13449BR.isShowOffYourPlaylistMode}, m24906m = "invokeSuspend", m24907v = 1)
            public static final class C25996a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f14312a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ AbstractC18781i f14313b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C4158H0 f14314c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C19081x f14315d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C25996a(InterfaceC21238q<? super InterfaceC4152E0, ? super C6543c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, C4158H0 c4158h0, C19081x c19081x, Continuation<? super C25996a> continuation) {
                    super(2, continuation);
                    this.f14313b = (AbstractC18781i) interfaceC21238q;
                    this.f14314c = c4158h0;
                    this.f14315d = c19081x;
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C25996a(this.f14313b, this.f14314c, this.f14315d, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C25996a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.q] */
                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f14312a;
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        C6543c c6543c = new C6543c(this.f14315d.f61095c);
                        this.f14312a = 1;
                        if (this.f14313b.invoke(this.f14314c, c6543c, this) == enumC18475a) {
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

            /* JADX INFO: renamed from: O.n1$c$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", m24904f = "TapGestureDetector.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
            public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C4158H0 f14316a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C4158H0 c4158h0, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f14316a = c4158h0;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f14316a, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    C8541r.m11034b(obj);
                    this.f14316a.m6319b();
                    return Unit.f64582a;
                }
            }

            /* JADX INFO: renamed from: O.n1$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", m24904f = "TapGestureDetector.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
            public static final class C25997c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C4158H0 f14317a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C25997c(C4158H0 c4158h0, Continuation<? super C25997c> continuation) {
                    super(2, continuation);
                    this.f14317a = c4158h0;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C25997c(this.f14317a, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C25997c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    C8541r.m11034b(obj);
                    this.f14317a.m6320d();
                    return Unit.f64582a;
                }
            }

            /* JADX INFO: renamed from: O.n1$c$a$d */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$resetJob$1", m24904f = "TapGestureDetector.kt", m24905l = {C13449BR.isPronunciationRtl}, m24906m = "invokeSuspend", m24907v = 1)
            public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f14318a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C4158H0 f14319b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(C4158H0 c4158h0, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f14319b = c4158h0;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f14319b, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f14318a;
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        this.f14318a = 1;
                        if (this.f14319b.m6321f(this) == enumC18475a) {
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
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC4052G interfaceC4052G, InterfaceC21238q<? super InterfaceC4152E0, ? super C6543c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, InterfaceC21233l<? super C6543c, Unit> interfaceC21233l, C4158H0 c4158h0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14308d = interfaceC4052G;
                this.f14309e = (AbstractC18781i) interfaceC21238q;
                this.f14310f = interfaceC21233l;
                this.f14311g = c4158h0;
            }

            /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.q] */
            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                InterfaceC21233l<C6543c, Unit> interfaceC21233l = this.f14310f;
                C4158H0 c4158h0 = this.f14311g;
                a aVar = new a(this.f14308d, this.f14309e, interfaceC21233l, c4158h0, continuation);
                aVar.f14307c = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0077  */
            /* JADX WARN: Code duplicated, block: B:24:0x0080  */
            /* JADX WARN: Type inference failed for: r8v0, types: [gi.i, oi.q] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                C4059J0 c4059j0M6221c;
                InterfaceC19060c interfaceC19060c;
                InterfaceC4124r0 interfaceC4124r0;
                C19081x c19081x;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f14306b;
                C4158H0 c4158h0 = this.f14311g;
                InterfaceC4052G interfaceC4052G = this.f14308d;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC19060c interfaceC19060c2 = (InterfaceC19060c) this.f14307c;
                    a aVar = C4235n1.f14293a;
                    c4059j0M6221c = C4101g.m6221c(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new d(c4158h0, null), 1);
                    this.f14307c = interfaceC19060c2;
                    this.f14305a = c4059j0M6221c;
                    this.f14306b = 1;
                    Object objM6397c = C4235n1.m6397c(interfaceC19060c2, null, this, 3);
                    if (objM6397c != enumC18475a) {
                        interfaceC19060c = interfaceC19060c2;
                        obj = objM6397c;
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    c4059j0M6221c = this.f14305a;
                    interfaceC19060c = (InterfaceC19060c) this.f14307c;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4124r0 = (InterfaceC4124r0) this.f14307c;
                    C8541r.m11034b(obj);
                }
                c19081x = (C19081x) obj;
                if (c19081x == null) {
                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r0, new b(c4158h0, null));
                } else {
                    c19081x.m25297a();
                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r0, new C25997c(c4158h0, null));
                    this.f14310f.invoke(new C6543c(c19081x.f61095c));
                }
                return Unit.f64582a;
                C19081x c19081x2 = (C19081x) obj;
                c19081x2.m25297a();
                a aVar2 = C4235n1.f14293a;
                ?? r10 = this.f14309e;
                if (r10 != aVar2) {
                    C4235n1.m6401g(interfaceC4052G, c4059j0M6221c, new C25996a(r10, c4158h0, c19081x2, null));
                }
                this.f14307c = c4059j0M6221c;
                this.f14305a = null;
                this.f14306b = 2;
                obj = C4235n1.m6403i(interfaceC19060c, EnumC19073p.Main, this);
                if (obj != enumC18475a) {
                    interfaceC4124r0 = c4059j0M6221c;
                    c19081x = (C19081x) obj;
                    if (c19081x == null) {
                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r0, new b(c4158h0, null));
                    } else {
                        c19081x.m25297a();
                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r0, new C25997c(c4158h0, null));
                        this.f14310f.invoke(new C6543c(c19081x.f61095c));
                    }
                    return Unit.f64582a;
                }
                return enumC18475a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC19043E interfaceC19043E, InterfaceC21238q<? super InterfaceC4152E0, ? super C6543c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, InterfaceC21233l<? super C6543c, Unit> interfaceC21233l, C4158H0 c4158h0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f14301c = interfaceC19043E;
            this.f14302d = (AbstractC18781i) interfaceC21238q;
            this.f14303e = interfaceC21233l;
            this.f14304f = c4158h0;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.q] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            InterfaceC21233l<C6543c, Unit> interfaceC21233l = this.f14303e;
            C4158H0 c4158h0 = this.f14304f;
            c cVar = new c(this.f14301c, this.f14302d, interfaceC21233l, c4158h0, continuation);
            cVar.f14300b = obj;
            return cVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.q] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f14299a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                a aVar = new a((InterfaceC4052G) this.f14300b, this.f14302d, this.f14303e, this.f14304f, null);
                this.f14299a = 1;
                if (C4219i0.m6373b(this.f14301c, aVar, this) == enumC18475a) {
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

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[LOOP:0: B:19:0x004e->B:20:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[LOOP:1: B:22:0x0065->B:26:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0034 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003e -> B:18:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0067
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m6395a(p683i1.InterfaceC19060c r8, gi.AbstractC18773a r9) {
        /*
            boolean r0 = r9 instanceof p293O.C4241p1
            if (r0 == 0) goto L13
            r0 = r9
            O.p1 r0 = (p293O.C4241p1) r0
            int r1 = r0.f14356c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14356c = r1
            goto L18
        L13:
            O.p1 r0 = new O.p1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f14355b
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f14356c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            i1.c r8 = r0.f14354a
            ai.C8541r.m11034b(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            ai.C8541r.m11034b(r9)
        L34:
            r0.f14354a = r8
            r0.f14356c = r3
            i1.p r9 = p683i1.EnumC19073p.Main
            java.lang.Object r9 = r8.mo25269H1(r9, r0)
            if (r9 != r1) goto L41
            return r1
        L41:
            i1.o r9 = (p683i1.C19072o) r9
            java.lang.Object r2 = r9.f61080a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r6 = r5
        L4e:
            if (r6 >= r4) goto L5c
            java.lang.Object r7 = r2.get(r6)
            i1.x r7 = (p683i1.C19081x) r7
            r7.m25297a()
            int r6 = r6 + 1
            goto L4e
        L5c:
            java.lang.Object r9 = r9.f61080a
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
        L65:
            if (r5 >= r2) goto L75
            java.lang.Object r4 = r9.get(r5)
            i1.x r4 = (p683i1.C19081x) r4
            boolean r4 = r4.f61096d
            if (r4 == 0) goto L72
            goto L34
        L72:
            int r5 = r5 + 1
            goto L65
        L75:
            kotlin.Unit r8 = kotlin.Unit.f64582a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4235n1.m6395a(i1.c, gi.a):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0048 -> B:18:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public static final java.lang.Object m6396b(p683i1.InterfaceC19060c r5, boolean r6, p683i1.EnumC19073p r7, kotlin.coroutines.Continuation<? super p683i1.C19081x> r8) {
        /*
            boolean r0 = r8 instanceof p293O.C4235n1.b
            if (r0 == 0) goto L13
            r0 = r8
            O.n1$b r0 = (p293O.C4235n1.b) r0
            int r1 = r0.f14298e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14298e = r1
            goto L18
        L13:
            O.n1$b r0 = new O.n1$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f14297d
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f14298e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            boolean r5 = r0.f14296c
            i1.p r6 = r0.f14295b
            i1.c r7 = r0.f14294a
            ai.C8541r.m11034b(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4b
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            ai.C8541r.m11034b(r8)
        L3c:
            r0.f14294a = r5
            r0.f14295b = r7
            r0.f14296c = r6
            r0.f14298e = r3
            java.lang.Object r8 = r5.mo25269H1(r7, r0)
            if (r8 != r1) goto L4b
            return r1
        L4b:
            i1.o r8 = (p683i1.C19072o) r8
            boolean r2 = m6400f(r8, r6)
            if (r2 == 0) goto L3c
            java.lang.Object r5 = r8.f61080a
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4235n1.m6396b(i1.c, boolean, i1.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m6397c(InterfaceC19060c interfaceC19060c, EnumC19073p enumC19073p, Continuation continuation, int i10) {
        boolean z10 = (i10 & 1) != 0;
        if ((i10 & 2) != 0) {
            enumC19073p = EnumC19073p.Main;
        }
        return m6396b(interfaceC19060c, z10, enumC19073p, continuation);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m6398d(InterfaceC19043E interfaceC19043E, InterfaceC21238q<? super InterfaceC4152E0, ? super C6543c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, InterfaceC21233l<? super C6543c, Unit> interfaceC21233l, Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(new c(interfaceC19043E, interfaceC21238q, interfaceC21233l, new C4158H0(interfaceC19043E), null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }

    /* JADX INFO: renamed from: e */
    public static Object m6399e(InterfaceC19043E interfaceC19043E, C0699k0 c0699k0, C23939K4.a aVar, InterfaceC21233l interfaceC21233l, Continuation continuation, int i10) {
        if ((i10 & 2) != 0) {
            c0699k0 = null;
        }
        C0699k0 c0699k1 = c0699k0;
        InterfaceC21238q interfaceC21238q = aVar;
        if ((i10 & 4) != 0) {
            interfaceC21238q = f14293a;
        }
        Object objM6146e = C4054H.m6146e(new C4244q1(interfaceC19043E, interfaceC21238q, c0699k1, null, interfaceC21233l, null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: f */
    public static boolean m6400f(C19072o c19072o, boolean z10) {
        ?? r10 = c19072o.f61080a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            C19081x c19081x = (C19081x) r10.get(i10);
            if (!(z10 ? C4446c.m6766d(c19081x) : C4446c.m6767e(c19081x))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static C4059J0 m6401g(InterfaceC4052G interfaceC4052G, InterfaceC4124r0 interfaceC4124r0, InterfaceC21237p interfaceC21237p) {
        return C4101g.m6221c(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new C4247r1(interfaceC4124r0, interfaceC21237p, null), 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [O.l0$a, T] */
    /* JADX INFO: renamed from: h */
    public static final Object m6402h(InterfaceC19060c interfaceC19060c, EnumC19073p enumC19073p, AbstractC18773a abstractC18773a) {
        C4250s1 c4250s1;
        C19964F c19964f;
        if (abstractC18773a instanceof C4250s1) {
            c4250s1 = (C4250s1) abstractC18773a;
            int i10 = c4250s1.f14420c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4250s1.f14420c = i10 - Integer.MIN_VALUE;
            } else {
                c4250s1 = new C4250s1(abstractC18773a);
            }
        } else {
            c4250s1 = new C4250s1(abstractC18773a);
        }
        Object obj = c4250s1.f14419b;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4250s1.f14420c;
        try {
            if (i11 == 0) {
                C19964F c19964fM4050a = C2535y.m4050a(obj);
                c19964fM4050a.f64587a = AbstractC4228l0.a.f14256a;
                long jMo27611b = interfaceC19060c.getViewConfiguration().mo27611b();
                InterfaceC21237p c4253t1 = new C4253t1(enumC19073p, c19964fM4050a, null);
                c4250s1.f14418a = c19964fM4050a;
                c4250s1.f14420c = 1;
                if (interfaceC19060c.mo25273c1(jMo27611b, c4253t1, c4250s1) == obj2) {
                    return obj2;
                }
                c19964f = c19964fM4050a;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19964f = c4250s1.f14418a;
                C8541r.m11034b(obj);
            }
            return c19964f.f64587a;
        } catch (C19074q unused) {
            return AbstractC4228l0.c.f14258a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x00db A[LOOP:1: B:23:0x0072->B:46:0x00db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b6 -> B:13:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:25:0x0076
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: i */
    public static final java.lang.Object m6403i(p683i1.InterfaceC19060c r17, p683i1.EnumC19073p r18, gi.AbstractC18773a r19) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p293O.C4235n1.m6403i(i1.c, i1.p, gi.a):java.lang.Object");
    }
}
