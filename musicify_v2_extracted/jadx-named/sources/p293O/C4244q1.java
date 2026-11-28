package p293O;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p212K.C2993a0;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p419U0.C6543c;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: O.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", m24904f = "TapGestureDetector.kt", m24905l = {104}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4244q1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14363a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14364b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC19043E f14365c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> f14366d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f14367e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f14368f;

    /* JADX INFO: renamed from: O.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", m24904f = "TapGestureDetector.kt", m24905l = {105, C13449BR.displayTextTitle, C13449BR.duration, 122, C13449BR.frequencyTxt, C13449BR.hiddenOnSocialProfile, C13449BR.hideDivider, C13449BR.horizontalMargin}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object f14369a;

        /* JADX INFO: renamed from: b */
        public Object f14370b;

        /* JADX INFO: renamed from: c */
        public C19081x f14371c;

        /* JADX INFO: renamed from: d */
        public int f14372d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f14373e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC4052G f14374f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> f14375g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f14376h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f14377j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C4158H0 f14378k;

        /* JADX INFO: renamed from: O.q1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", m24904f = "TapGestureDetector.kt", m24905l = {110}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C25998a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f14379a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> f14380b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C4158H0 f14381c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C19081x f14382d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C25998a(InterfaceC21238q<? super InterfaceC4152E0, ? super C6543c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, C4158H0 c4158h0, C19081x c19081x, Continuation<? super C25998a> continuation) {
                super(2, continuation);
                this.f14380b = interfaceC21238q;
                this.f14381c = c4158h0;
                this.f14382d = c19081x;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C25998a(this.f14380b, this.f14381c, this.f14382d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C25998a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f14379a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C6543c c6543c = new C6543c(this.f14382d.f61095c);
                    this.f14379a = 1;
                    if (this.f14380b.invoke(this.f14381c, c6543c, this) == enumC18475a) {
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

        /* JADX INFO: renamed from: O.q1$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", m24904f = "TapGestureDetector.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4158H0 f14383a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C4158H0 c4158h0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f14383a = c4158h0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f14383a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f14383a.m6320d();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: O.q1$a$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", m24904f = "TapGestureDetector.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4158H0 f14384a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C4158H0 c4158h0, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f14384a = c4158h0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f14384a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f14384a.m6319b();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: O.q1$a$d */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", m24904f = "TapGestureDetector.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4158H0 f14385a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C4158H0 c4158h0, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f14385a = c4158h0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f14385a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f14385a.m6320d();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: O.q1$a$e */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", m24904f = "TapGestureDetector.kt", m24905l = {C13449BR.hasOwnerRequestedToFollow, C13449BR.hasPrevious}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f14386a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC4124r0 f14387b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C4158H0 f14388c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(InterfaceC4124r0 interfaceC4124r0, C4158H0 c4158h0, Continuation<? super e> continuation) {
                super(2, continuation);
                this.f14387b = interfaceC4124r0;
                this.f14388c = c4158h0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(this.f14387b, this.f14388c, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
            
                if (r4.f14388c.m6321f(r4) == r0) goto L15;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f14386a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f14386a = 1;
                    if (this.f14387b.mo6130L(this) != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
                this.f14386a = 2;
            }
        }

        /* JADX INFO: renamed from: O.q1$a$f */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", m24904f = "TapGestureDetector.kt", m24905l = {C13449BR.height}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f14389a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> f14390b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C4158H0 f14391c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C19081x f14392d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public f(InterfaceC21238q<? super InterfaceC4152E0, ? super C6543c, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, C4158H0 c4158h0, C19081x c19081x, Continuation<? super f> continuation) {
                super(2, continuation);
                this.f14390b = interfaceC21238q;
                this.f14391c = c4158h0;
                this.f14392d = c19081x;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new f(this.f14390b, this.f14391c, this.f14392d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f14389a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C6543c c6543c = new C6543c(this.f14392d.f61095c);
                    this.f14389a = 1;
                    if (this.f14390b.invoke(this.f14391c, c6543c, this) == enumC18475a) {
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

        /* JADX INFO: renamed from: O.q1$a$g */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", m24904f = "TapGestureDetector.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4158H0 f14393a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(C4158H0 c4158h0, Continuation<? super g> continuation) {
                super(2, continuation);
                this.f14393a = c4158h0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new g(this.f14393a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f14393a.m6320d();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: O.q1$a$h */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", m24904f = "TapGestureDetector.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4158H0 f14394a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(C4158H0 c4158h0, Continuation<? super h> continuation) {
                super(2, continuation);
                this.f14394a = c4158h0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new h(this.f14394a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f14394a.m6319b();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: O.q1$a$i */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$resetJob$1", m24904f = "TapGestureDetector.kt", m24905l = {108}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f14395a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C4158H0 f14396b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(C4158H0 c4158h0, Continuation<? super i> continuation) {
                super(2, continuation);
                this.f14396b = c4158h0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new i(this.f14396b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f14395a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f14395a = 1;
                    if (this.f14396b.m6321f(this) == enumC18475a) {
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

        /* JADX INFO: renamed from: O.q1$a$j */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$secondUp$1", m24904f = "TapGestureDetector.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4158H0 f14397a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(C4158H0 c4158h0, Continuation<? super j> continuation) {
                super(2, continuation);
                this.f14397a = c4158h0;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new j(this.f14397a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f14397a.m6320d();
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4052G interfaceC4052G, InterfaceC21238q interfaceC21238q, InterfaceC21233l interfaceC21233l, C2993a0 c2993a0, InterfaceC21233l interfaceC21233l2, C4158H0 c4158h0, Continuation continuation) {
            super(2, continuation);
            this.f14374f = interfaceC4052G;
            this.f14375g = interfaceC21238q;
            this.f14376h = interfaceC21233l;
            this.f14377j = interfaceC21233l2;
            this.f14378k = c4158h0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            InterfaceC21233l<C6543c, Unit> interfaceC21233l = this.f14377j;
            C4158H0 c4158h0 = this.f14378k;
            a aVar = new a(this.f14374f, this.f14375g, this.f14376h, null, interfaceC21233l, c4158h0, continuation);
            aVar.f14373e = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00be  */
        /* JADX WARN: Code duplicated, block: B:30:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:33:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:37:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:39:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:41:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:42:0x010f  */
        /* JADX WARN: Code duplicated, block: B:44:0x011b  */
        /* JADX WARN: Code duplicated, block: B:56:0x017b  */
        /* JADX WARN: Code duplicated, block: B:58:0x0185  */
        /* JADX WARN: Code duplicated, block: B:61:0x0195  */
        /* JADX WARN: Code duplicated, block: B:63:0x0199  */
        /* JADX WARN: Code duplicated, block: B:66:0x01aa  */
        /* JADX WARN: Code duplicated, block: B:69:0x01ba  */
        /* JADX WARN: Code duplicated, block: B:72:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:75:0x01e0  */
        /* JADX WARN: Code duplicated, block: B:77:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:78:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:80:0x01ee  */
        /* JADX WARN: Code duplicated, block: B:83:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:84:0x01fb  */
        /* JADX WARN: Code duplicated, block: B:86:0x0208  */
        /* JADX WARN: Code duplicated, block: B:89:0x0215  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC19060c interfaceC19060c;
            C19081x c19081x;
            C4059J0 c4059j0M6221c;
            Object objM6402h;
            C19081x c19081x2;
            InterfaceC19060c interfaceC19060c2;
            InterfaceC4124r0 interfaceC4124r0;
            InterfaceC4124r0 interfaceC4124r1;
            C19081x c19081x3;
            AbstractC4228l0 abstractC4228l0;
            InterfaceC4124r0 interfaceC4124r2;
            InterfaceC4124r0 interfaceC4124r0M6221c;
            C19081x c19081x4;
            C19081x c19081x5;
            InterfaceC19060c interfaceC19060c3;
            InterfaceC4124r0 interfaceC4124r3;
            C19081x c19081x6;
            C19081x c19081x7;
            AbstractC4228l0 abstractC4228l1;
            InterfaceC4124r0 interfaceC4124r4;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f14372d;
            InterfaceC21233l<C6543c, Unit> interfaceC21233l = this.f14377j;
            C4158H0 c4158h0 = this.f14378k;
            InterfaceC4052G interfaceC4052G = this.f14374f;
            InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> interfaceC21238q = this.f14375g;
            InterfaceC21233l<C6543c, Unit> interfaceC21233l2 = this.f14376h;
            switch (i10) {
                case 0:
                    C8541r.m11034b(obj);
                    InterfaceC19060c interfaceC19060c4 = (InterfaceC19060c) this.f14373e;
                    this.f14373e = interfaceC19060c4;
                    this.f14372d = 1;
                    Object objM6397c = C4235n1.m6397c(interfaceC19060c4, null, this, 3);
                    if (objM6397c != enumC18475a) {
                        interfaceC19060c = interfaceC19060c4;
                        obj = objM6397c;
                        c19081x = (C19081x) obj;
                        c19081x.m25297a();
                        C4235n1.a aVar = C4235n1.f14293a;
                        c4059j0M6221c = C4101g.m6221c(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new i(c4158h0, null), 1);
                        if (interfaceC21238q != C4235n1.f14293a) {
                            C4235n1.m6401g(interfaceC4052G, c4059j0M6221c, new C25998a(interfaceC21238q, c4158h0, c19081x, null));
                        }
                        if (interfaceC21233l2 == null) {
                            this.f14373e = interfaceC19060c;
                            this.f14369a = c4059j0M6221c;
                            this.f14372d = 2;
                            obj = C4235n1.m6403i(interfaceC19060c, EnumC19073p.Main, this);
                            if (obj != enumC18475a) {
                                interfaceC4124r1 = c4059j0M6221c;
                                c19081x3 = (C19081x) obj;
                                if (c19081x3 == null) {
                                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new c(c4158h0, null));
                                } else {
                                    c19081x3.m25297a();
                                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new d(c4158h0, null));
                                }
                                if (c19081x3 != null) {
                                    interfaceC21233l.invoke(new C6543c(c19081x3.f61095c));
                                }
                                return Unit.f64582a;
                            }
                        } else {
                            this.f14373e = interfaceC19060c;
                            this.f14369a = c19081x;
                            this.f14370b = c4059j0M6221c;
                            this.f14372d = 3;
                            objM6402h = C4235n1.m6402h(interfaceC19060c, EnumC19073p.Main, this);
                            if (objM6402h != enumC18475a) {
                                c19081x2 = c19081x;
                                obj = objM6402h;
                                interfaceC19060c2 = interfaceC19060c;
                                interfaceC4124r0 = c4059j0M6221c;
                                abstractC4228l0 = (AbstractC4228l0) obj;
                                if (C19981l.m26521c(abstractC4228l0, AbstractC4228l0.c.f14258a)) {
                                    if (abstractC4228l0 instanceof AbstractC4228l0.b) {
                                        c19081x3 = ((AbstractC4228l0.b) abstractC4228l0).f14257a;
                                    } else {
                                        if (!(abstractC4228l0 instanceof AbstractC4228l0.a)) {
                                            throw new C8537n();
                                        }
                                        c19081x3 = null;
                                    }
                                    interfaceC4124r1 = interfaceC4124r0;
                                    if (c19081x3 == null) {
                                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new c(c4158h0, null));
                                    } else {
                                        c19081x3.m25297a();
                                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new d(c4158h0, null));
                                    }
                                    if (c19081x3 != null) {
                                        interfaceC21233l.invoke(new C6543c(c19081x3.f61095c));
                                    }
                                    return Unit.f64582a;
                                }
                                interfaceC21233l2.invoke(new C6543c(c19081x2.f61095c));
                                this.f14373e = interfaceC4124r0;
                                this.f14369a = null;
                                this.f14370b = null;
                                this.f14372d = 4;
                                if (C4235n1.m6395a(interfaceC19060c2, this) != enumC18475a) {
                                    interfaceC4124r2 = interfaceC4124r0;
                                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r2, new b(c4158h0, null));
                                    return Unit.f64582a;
                                }
                            }
                        }
                    }
                    return enumC18475a;
                case 1:
                    interfaceC19060c = (InterfaceC19060c) this.f14373e;
                    C8541r.m11034b(obj);
                    c19081x = (C19081x) obj;
                    c19081x.m25297a();
                    C4235n1.a aVar2 = C4235n1.f14293a;
                    c4059j0M6221c = C4101g.m6221c(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new i(c4158h0, null), 1);
                    if (interfaceC21238q != C4235n1.f14293a) {
                        C4235n1.m6401g(interfaceC4052G, c4059j0M6221c, new C25998a(interfaceC21238q, c4158h0, c19081x, null));
                    }
                    if (interfaceC21233l2 == null) {
                        this.f14373e = interfaceC19060c;
                        this.f14369a = c4059j0M6221c;
                        this.f14372d = 2;
                        obj = C4235n1.m6403i(interfaceC19060c, EnumC19073p.Main, this);
                        if (obj != enumC18475a) {
                            interfaceC4124r1 = c4059j0M6221c;
                            c19081x3 = (C19081x) obj;
                            if (c19081x3 == null) {
                                C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new c(c4158h0, null));
                            } else {
                                c19081x3.m25297a();
                                C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new d(c4158h0, null));
                            }
                            if (c19081x3 != null) {
                                interfaceC21233l.invoke(new C6543c(c19081x3.f61095c));
                            }
                            return Unit.f64582a;
                        }
                    } else {
                        this.f14373e = interfaceC19060c;
                        this.f14369a = c19081x;
                        this.f14370b = c4059j0M6221c;
                        this.f14372d = 3;
                        objM6402h = C4235n1.m6402h(interfaceC19060c, EnumC19073p.Main, this);
                        if (objM6402h != enumC18475a) {
                            c19081x2 = c19081x;
                            obj = objM6402h;
                            interfaceC19060c2 = interfaceC19060c;
                            interfaceC4124r0 = c4059j0M6221c;
                            abstractC4228l0 = (AbstractC4228l0) obj;
                            if (C19981l.m26521c(abstractC4228l0, AbstractC4228l0.c.f14258a)) {
                                if (abstractC4228l0 instanceof AbstractC4228l0.b) {
                                    c19081x3 = ((AbstractC4228l0.b) abstractC4228l0).f14257a;
                                } else {
                                    if (!(abstractC4228l0 instanceof AbstractC4228l0.a)) {
                                        throw new C8537n();
                                    }
                                    c19081x3 = null;
                                }
                                interfaceC4124r1 = interfaceC4124r0;
                                if (c19081x3 == null) {
                                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new c(c4158h0, null));
                                } else {
                                    c19081x3.m25297a();
                                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new d(c4158h0, null));
                                }
                                if (c19081x3 != null) {
                                    interfaceC21233l.invoke(new C6543c(c19081x3.f61095c));
                                }
                                return Unit.f64582a;
                            }
                            interfaceC21233l2.invoke(new C6543c(c19081x2.f61095c));
                            this.f14373e = interfaceC4124r0;
                            this.f14369a = null;
                            this.f14370b = null;
                            this.f14372d = 4;
                            if (C4235n1.m6395a(interfaceC19060c2, this) != enumC18475a) {
                                interfaceC4124r2 = interfaceC4124r0;
                                C4235n1.m6401g(interfaceC4052G, interfaceC4124r2, new b(c4158h0, null));
                                return Unit.f64582a;
                            }
                        }
                    }
                    return enumC18475a;
                case 2:
                    interfaceC4124r1 = (InterfaceC4124r0) this.f14369a;
                    C8541r.m11034b(obj);
                    c19081x3 = (C19081x) obj;
                    if (c19081x3 == null) {
                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new c(c4158h0, null));
                    } else {
                        c19081x3.m25297a();
                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new d(c4158h0, null));
                    }
                    if (c19081x3 != null) {
                        interfaceC21233l.invoke(new C6543c(c19081x3.f61095c));
                    }
                    return Unit.f64582a;
                case 3:
                    interfaceC4124r0 = (InterfaceC4124r0) this.f14370b;
                    c19081x2 = (C19081x) this.f14369a;
                    interfaceC19060c2 = (InterfaceC19060c) this.f14373e;
                    C8541r.m11034b(obj);
                    abstractC4228l0 = (AbstractC4228l0) obj;
                    if (C19981l.m26521c(abstractC4228l0, AbstractC4228l0.c.f14258a)) {
                        interfaceC21233l2.invoke(new C6543c(c19081x2.f61095c));
                        this.f14373e = interfaceC4124r0;
                        this.f14369a = null;
                        this.f14370b = null;
                        this.f14372d = 4;
                        if (C4235n1.m6395a(interfaceC19060c2, this) != enumC18475a) {
                            interfaceC4124r2 = interfaceC4124r0;
                            C4235n1.m6401g(interfaceC4052G, interfaceC4124r2, new b(c4158h0, null));
                            return Unit.f64582a;
                        }
                        return enumC18475a;
                    }
                    if (abstractC4228l0 instanceof AbstractC4228l0.b) {
                        c19081x3 = ((AbstractC4228l0.b) abstractC4228l0).f14257a;
                    } else {
                        if (!(abstractC4228l0 instanceof AbstractC4228l0.a)) {
                            throw new C8537n();
                        }
                        c19081x3 = null;
                    }
                    interfaceC4124r1 = interfaceC4124r0;
                    if (c19081x3 == null) {
                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new c(c4158h0, null));
                    } else {
                        c19081x3.m25297a();
                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r1, new d(c4158h0, null));
                    }
                    if (c19081x3 != null) {
                        interfaceC21233l.invoke(new C6543c(c19081x3.f61095c));
                    }
                    return Unit.f64582a;
                case 4:
                    interfaceC4124r2 = (InterfaceC4124r0) this.f14373e;
                    C8541r.m11034b(obj);
                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r2, new b(c4158h0, null));
                    return Unit.f64582a;
                case 5:
                    InterfaceC4124r0 interfaceC4124r5 = (InterfaceC4124r0) this.f14370b;
                    C19081x c19081x8 = (C19081x) this.f14369a;
                    InterfaceC19060c interfaceC19060c5 = (InterfaceC19060c) this.f14373e;
                    C8541r.m11034b(obj);
                    C19081x c19081x9 = (C19081x) obj;
                    if (c19081x9 != null) {
                        C4235n1.a aVar3 = C4235n1.f14293a;
                        interfaceC4124r0M6221c = C4101g.m6221c(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new e(interfaceC4124r5, c4158h0, null), 1);
                        if (interfaceC21238q != C4235n1.f14293a) {
                            C4235n1.m6401g(interfaceC4052G, interfaceC4124r0M6221c, new f(interfaceC21238q, c4158h0, c19081x9, null));
                        }
                        if (interfaceC21233l2 == null) {
                            this.f14373e = interfaceC4124r0M6221c;
                            this.f14369a = c19081x8;
                            this.f14370b = null;
                            this.f14372d = 6;
                            obj = C4235n1.m6403i(interfaceC19060c5, EnumC19073p.Main, this);
                            if (obj != enumC18475a) {
                                interfaceC4124r3 = interfaceC4124r0M6221c;
                                c19081x6 = c19081x8;
                                c19081x7 = (C19081x) obj;
                                if (c19081x7 == null) {
                                    c19081x7.m25297a();
                                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r3, new g(c4158h0, null));
                                    throw null;
                                }
                                C4235n1.m6401g(interfaceC4052G, interfaceC4124r3, new h(c4158h0, null));
                                interfaceC21233l.invoke(new C6543c(c19081x6.f61095c));
                            }
                        } else {
                            this.f14373e = interfaceC19060c5;
                            this.f14369a = interfaceC4124r0M6221c;
                            this.f14370b = c19081x8;
                            this.f14371c = c19081x9;
                            this.f14372d = 7;
                            Object objM6402h2 = C4235n1.m6402h(interfaceC19060c5, EnumC19073p.Main, this);
                            if (objM6402h2 != enumC18475a) {
                                c19081x4 = c19081x9;
                                obj = objM6402h2;
                                c19081x5 = c19081x8;
                                interfaceC19060c3 = interfaceC19060c5;
                                abstractC4228l1 = (AbstractC4228l0) obj;
                                if (C19981l.m26521c(abstractC4228l1, AbstractC4228l0.c.f14258a)) {
                                    interfaceC21233l2.invoke(new C6543c(c19081x4.f61095c));
                                    this.f14373e = interfaceC4124r0M6221c;
                                    this.f14369a = null;
                                    this.f14370b = null;
                                    this.f14371c = null;
                                    this.f14372d = 8;
                                    if (C4235n1.m6395a(interfaceC19060c3, this) != enumC18475a) {
                                        interfaceC4124r4 = interfaceC4124r0M6221c;
                                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r4, new j(c4158h0, null));
                                        return Unit.f64582a;
                                    }
                                } else {
                                    if (abstractC4228l1 instanceof AbstractC4228l0.b) {
                                        c19081x7 = ((AbstractC4228l0.b) abstractC4228l1).f14257a;
                                    } else {
                                        if (abstractC4228l1 instanceof AbstractC4228l0.a) {
                                            throw new C8537n();
                                        }
                                        c19081x7 = null;
                                    }
                                    interfaceC4124r3 = interfaceC4124r0M6221c;
                                    c19081x6 = c19081x5;
                                    if (c19081x7 == null) {
                                        c19081x7.m25297a();
                                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r3, new g(c4158h0, null));
                                        throw null;
                                    }
                                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r3, new h(c4158h0, null));
                                    interfaceC21233l.invoke(new C6543c(c19081x6.f61095c));
                                }
                            }
                        }
                        return enumC18475a;
                    }
                    interfaceC21233l.invoke(new C6543c(c19081x8.f61095c));
                    return Unit.f64582a;
                case 6:
                    c19081x6 = (C19081x) this.f14369a;
                    interfaceC4124r3 = (InterfaceC4124r0) this.f14373e;
                    C8541r.m11034b(obj);
                    c19081x7 = (C19081x) obj;
                    if (c19081x7 == null) {
                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r3, new h(c4158h0, null));
                        interfaceC21233l.invoke(new C6543c(c19081x6.f61095c));
                        return Unit.f64582a;
                    }
                    c19081x7.m25297a();
                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r3, new g(c4158h0, null));
                    throw null;
                case 7:
                    C19081x c19081x10 = this.f14371c;
                    C19081x c19081x11 = (C19081x) this.f14370b;
                    InterfaceC4124r0 interfaceC4124r6 = (InterfaceC4124r0) this.f14369a;
                    interfaceC19060c3 = (InterfaceC19060c) this.f14373e;
                    C8541r.m11034b(obj);
                    c19081x4 = c19081x10;
                    interfaceC4124r0M6221c = interfaceC4124r6;
                    c19081x5 = c19081x11;
                    abstractC4228l1 = (AbstractC4228l0) obj;
                    if (C19981l.m26521c(abstractC4228l1, AbstractC4228l0.c.f14258a)) {
                        interfaceC21233l2.invoke(new C6543c(c19081x4.f61095c));
                        this.f14373e = interfaceC4124r0M6221c;
                        this.f14369a = null;
                        this.f14370b = null;
                        this.f14371c = null;
                        this.f14372d = 8;
                        if (C4235n1.m6395a(interfaceC19060c3, this) != enumC18475a) {
                            interfaceC4124r4 = interfaceC4124r0M6221c;
                            C4235n1.m6401g(interfaceC4052G, interfaceC4124r4, new j(c4158h0, null));
                            return Unit.f64582a;
                        }
                        return enumC18475a;
                    }
                    if (abstractC4228l1 instanceof AbstractC4228l0.b) {
                        c19081x7 = ((AbstractC4228l0.b) abstractC4228l1).f14257a;
                    } else {
                        if (abstractC4228l1 instanceof AbstractC4228l0.a) {
                            throw new C8537n();
                        }
                        c19081x7 = null;
                    }
                    interfaceC4124r3 = interfaceC4124r0M6221c;
                    c19081x6 = c19081x5;
                    if (c19081x7 == null) {
                        C4235n1.m6401g(interfaceC4052G, interfaceC4124r3, new h(c4158h0, null));
                        interfaceC21233l.invoke(new C6543c(c19081x6.f61095c));
                        return Unit.f64582a;
                    }
                    c19081x7.m25297a();
                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r3, new g(c4158h0, null));
                    throw null;
                case 8:
                    interfaceC4124r4 = (InterfaceC4124r0) this.f14373e;
                    C8541r.m11034b(obj);
                    C4235n1.m6401g(interfaceC4052G, interfaceC4124r4, new j(c4158h0, null));
                    return Unit.f64582a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4244q1(InterfaceC19043E interfaceC19043E, InterfaceC21238q interfaceC21238q, InterfaceC21233l interfaceC21233l, C2993a0 c2993a0, InterfaceC21233l interfaceC21233l2, Continuation continuation) {
        super(2, continuation);
        this.f14365c = interfaceC19043E;
        this.f14366d = interfaceC21238q;
        this.f14367e = interfaceC21233l;
        this.f14368f = interfaceC21233l2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterfaceC21233l<C6543c, Unit> interfaceC21233l = this.f14368f;
        C4244q1 c4244q1 = new C4244q1(this.f14365c, this.f14366d, this.f14367e, null, interfaceC21233l, continuation);
        c4244q1.f14364b = obj;
        return c4244q1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4244q1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14363a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f14364b;
            InterfaceC19043E interfaceC19043E = this.f14365c;
            C4158H0 c4158h0 = new C4158H0(interfaceC19043E);
            InterfaceC21233l<C6543c, Unit> interfaceC21233l = this.f14368f;
            a aVar = new a(interfaceC4052G, this.f14366d, this.f14367e, null, interfaceC21233l, c4158h0, null);
            this.f14363a = 1;
            if (C4219i0.m6373b(interfaceC19043E, aVar, this) == enumC18475a) {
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
