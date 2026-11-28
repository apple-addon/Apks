package O;

import K.C1523a0;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.EnumC5059p;
import p173i1.InterfaceC5046c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", f = "TapGestureDetector.kt", l = {104}, m = "invokeSuspend", v = 1)
public final class q1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p173i1.E f14185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<E0, U0.c, Continuation<? super Unit>, Object> f14186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U0.c, Unit> f14187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U0.c, Unit> f14188f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", l = {105, BR.displayTextTitle, BR.duration, 122, BR.frequencyTxt, BR.hiddenOnSocialProfile, BR.hideDivider, BR.horizontalMargin}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f14189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f14190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p173i1.x f14191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14192d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f14193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Nj.G f14194f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.q<E0, U0.c, Continuation<? super Unit>, Object> f14195g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<U0.c, Unit> f14196h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<U0.c, Unit> f14197j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ H0 f14198k;

        /* JADX INFO: renamed from: O.q1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", f = "TapGestureDetector.kt", l = {110}, m = "invokeSuspend", v = 1)
        public static final class C0142a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f14199a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.q<E0, U0.c, Continuation<? super Unit>, Object> f14200b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ H0 f14201c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p173i1.x f14202d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0142a(p308oi.q<? super E0, ? super U0.c, ? super Continuation<? super Unit>, ? extends Object> qVar, H0 h3, p173i1.x xVar, Continuation<? super C0142a> continuation) {
                super(2, continuation);
                this.f14200b = qVar;
                this.f14201c = h3;
                this.f14202d = xVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0142a(this.f14200b, this.f14201c, this.f14202d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0142a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f14199a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    U0.c cVar = new U0.c(this.f14202d.f59533c);
                    this.f14199a = 1;
                    if (this.f14200b.invoke(this.f14201c, cVar, this) == aVar) {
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

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H0 f14203a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(H0 h3, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f14203a = h3;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f14203a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                this.f14203a.d();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H0 f14204a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(H0 h3, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f14204a = h3;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f14204a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                this.f14204a.b();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H0 f14205a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(H0 h3, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f14205a = h3;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f14205a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                this.f14205a.d();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", f = "TapGestureDetector.kt", l = {BR.hasOwnerRequestedToFollow, BR.hasPrevious}, m = "invokeSuspend", v = 1)
        public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f14206a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1721r0 f14207b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ H0 f14208c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(InterfaceC1721r0 interfaceC1721r0, H0 h3, Continuation<? super e> continuation) {
                super(2, continuation);
                this.f14207b = interfaceC1721r0;
                this.f14208c = h3;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(this.f14207b, this.f14208c, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
            
                if (r4.f14208c.f(r4) == r0) goto L15;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r4.f14206a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1c
                    if (r1 == r3) goto L18
                    if (r1 != r2) goto L10
                    p020ai.r.b(r5)
                    goto L35
                L10:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L18:
                    p020ai.r.b(r5)
                    goto L2a
                L1c:
                    p020ai.r.b(r5)
                    r4.f14206a = r3
                    Nj.r0 r5 = r4.f14207b
                    java.lang.Object r5 = r5.L(r4)
                    if (r5 != r0) goto L2a
                    goto L34
                L2a:
                    r4.f14206a = r2
                    O.H0 r5 = r4.f14208c
                    java.lang.Object r4 = r5.f(r4)
                    if (r4 != r0) goto L35
                L34:
                    return r0
                L35:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: O.q1.a.e.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", f = "TapGestureDetector.kt", l = {BR.height}, m = "invokeSuspend", v = 1)
        public static final class f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f14209a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p308oi.q<E0, U0.c, Continuation<? super Unit>, Object> f14210b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ H0 f14211c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ p173i1.x f14212d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public f(p308oi.q<? super E0, ? super U0.c, ? super Continuation<? super Unit>, ? extends Object> qVar, H0 h3, p173i1.x xVar, Continuation<? super f> continuation) {
                super(2, continuation);
                this.f14210b = qVar;
                this.f14211c = h3;
                this.f14212d = xVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new f(this.f14210b, this.f14211c, this.f14212d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f14209a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    U0.c cVar = new U0.c(this.f14212d.f59533c);
                    this.f14209a = 1;
                    if (this.f14210b.invoke(this.f14211c, cVar, this) == aVar) {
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

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H0 f14213a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(H0 h3, Continuation<? super g> continuation) {
                super(2, continuation);
                this.f14213a = h3;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new g(this.f14213a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                this.f14213a.d();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class h extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H0 f14214a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(H0 h3, Continuation<? super h> continuation) {
                super(2, continuation);
                this.f14214a = h3;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new h(this.f14214a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                this.f14214a.b();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$resetJob$1", f = "TapGestureDetector.kt", l = {108}, m = "invokeSuspend", v = 1)
        public static final class i extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f14215a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ H0 f14216b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(H0 h3, Continuation<? super i> continuation) {
                super(2, continuation);
                this.f14216b = h3;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new i(this.f14216b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f14215a;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    this.f14215a = 1;
                    if (this.f14216b.f(this) == aVar) {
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

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$secondUp$1", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class j extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ H0 f14217a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(H0 h3, Continuation<? super j> continuation) {
                super(2, continuation);
                this.f14217a = h3;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new j(this.f14217a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                this.f14217a.d();
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Nj.G g10, p308oi.q qVar, p308oi.l lVar, C1523a0 c1523a0, p308oi.l lVar2, H0 h3, Continuation continuation) {
            super(2, continuation);
            this.f14194f = g10;
            this.f14195g = qVar;
            this.f14196h = lVar;
            this.f14197j = lVar2;
            this.f14198k = h3;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p308oi.l<U0.c, Unit> lVar = this.f14197j;
            H0 h3 = this.f14198k;
            a aVar = new a(this.f14194f, this.f14195g, this.f14196h, null, lVar, h3, continuation);
            aVar.f14193e = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC5046c interfaceC5046c;
            p173i1.x xVar;
            Nj.J0 j0C;
            Object objH;
            p173i1.x xVar2;
            InterfaceC5046c interfaceC5046c2;
            InterfaceC1721r0 interfaceC1721r0;
            InterfaceC1721r0 interfaceC1721r1;
            p173i1.x xVar3;
            AbstractC1761l0 abstractC1761l0;
            InterfaceC1721r0 interfaceC1721r2;
            InterfaceC1721r0 interfaceC1721r0C;
            p173i1.x xVar4;
            p173i1.x xVar5;
            InterfaceC5046c interfaceC5046c3;
            InterfaceC1721r0 interfaceC1721r3;
            p173i1.x xVar6;
            p173i1.x xVar7;
            AbstractC1761l0 abstractC1761l1;
            InterfaceC1721r0 interfaceC1721r4;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f14192d;
            p308oi.l<U0.c, Unit> lVar = this.f14197j;
            H0 h3 = this.f14198k;
            Nj.G g10 = this.f14194f;
            p308oi.q<E0, U0.c, Continuation<? super Unit>, Object> qVar = this.f14195g;
            p308oi.l<U0.c, Unit> lVar2 = this.f14196h;
            switch (i10) {
                case 0:
                    p020ai.r.b(obj);
                    InterfaceC5046c interfaceC5046c4 = (InterfaceC5046c) this.f14193e;
                    this.f14193e = interfaceC5046c4;
                    this.f14192d = 1;
                    Object objC = n1.c(interfaceC5046c4, null, this, 3);
                    if (objC != aVar) {
                        interfaceC5046c = interfaceC5046c4;
                        obj = objC;
                        xVar = (p173i1.x) obj;
                        xVar.a();
                        n1.a aVar2 = n1.f14114a;
                        j0C = C1699g.c(g10, null, Nj.I.UNDISPATCHED, new i(h3, null), 1);
                        if (qVar != n1.f14114a) {
                            n1.g(g10, j0C, new C0142a(qVar, h3, xVar, null));
                        }
                        if (lVar2 == null) {
                            this.f14193e = interfaceC5046c;
                            this.f14189a = j0C;
                            this.f14192d = 2;
                            obj = n1.i(interfaceC5046c, EnumC5059p.Main, this);
                            if (obj != aVar) {
                                interfaceC1721r1 = j0C;
                                xVar3 = (p173i1.x) obj;
                                if (xVar3 == null) {
                                    n1.g(g10, interfaceC1721r1, new c(h3, null));
                                } else {
                                    xVar3.a();
                                    n1.g(g10, interfaceC1721r1, new d(h3, null));
                                }
                                if (xVar3 != null) {
                                    lVar.invoke(new U0.c(xVar3.f59533c));
                                }
                                return Unit.f62964a;
                            }
                        } else {
                            this.f14193e = interfaceC5046c;
                            this.f14189a = xVar;
                            this.f14190b = j0C;
                            this.f14192d = 3;
                            objH = n1.h(interfaceC5046c, EnumC5059p.Main, this);
                            if (objH != aVar) {
                                xVar2 = xVar;
                                obj = objH;
                                interfaceC5046c2 = interfaceC5046c;
                                interfaceC1721r0 = j0C;
                                abstractC1761l0 = (AbstractC1761l0) obj;
                                if (kotlin.jvm.internal.l.c(abstractC1761l0, AbstractC1761l0.c.f14080a)) {
                                    if (abstractC1761l0 instanceof AbstractC1761l0.b) {
                                        xVar3 = ((AbstractC1761l0.b) abstractC1761l0).f14079a;
                                    } else {
                                        if (!(abstractC1761l0 instanceof AbstractC1761l0.a)) {
                                            throw new p020ai.n();
                                        }
                                        xVar3 = null;
                                    }
                                    interfaceC1721r1 = interfaceC1721r0;
                                    if (xVar3 == null) {
                                        n1.g(g10, interfaceC1721r1, new c(h3, null));
                                    } else {
                                        xVar3.a();
                                        n1.g(g10, interfaceC1721r1, new d(h3, null));
                                    }
                                    if (xVar3 != null) {
                                        lVar.invoke(new U0.c(xVar3.f59533c));
                                    }
                                    return Unit.f62964a;
                                }
                                lVar2.invoke(new U0.c(xVar2.f59533c));
                                this.f14193e = interfaceC1721r0;
                                this.f14189a = null;
                                this.f14190b = null;
                                this.f14192d = 4;
                                if (n1.a(interfaceC5046c2, this) != aVar) {
                                    interfaceC1721r2 = interfaceC1721r0;
                                    n1.g(g10, interfaceC1721r2, new b(h3, null));
                                    return Unit.f62964a;
                                }
                            }
                        }
                    }
                    return aVar;
                case 1:
                    interfaceC5046c = (InterfaceC5046c) this.f14193e;
                    p020ai.r.b(obj);
                    xVar = (p173i1.x) obj;
                    xVar.a();
                    n1.a aVar3 = n1.f14114a;
                    j0C = C1699g.c(g10, null, Nj.I.UNDISPATCHED, new i(h3, null), 1);
                    if (qVar != n1.f14114a) {
                        n1.g(g10, j0C, new C0142a(qVar, h3, xVar, null));
                    }
                    if (lVar2 == null) {
                        this.f14193e = interfaceC5046c;
                        this.f14189a = j0C;
                        this.f14192d = 2;
                        obj = n1.i(interfaceC5046c, EnumC5059p.Main, this);
                        if (obj != aVar) {
                            interfaceC1721r1 = j0C;
                            xVar3 = (p173i1.x) obj;
                            if (xVar3 == null) {
                                n1.g(g10, interfaceC1721r1, new c(h3, null));
                            } else {
                                xVar3.a();
                                n1.g(g10, interfaceC1721r1, new d(h3, null));
                            }
                            if (xVar3 != null) {
                                lVar.invoke(new U0.c(xVar3.f59533c));
                            }
                            return Unit.f62964a;
                        }
                    } else {
                        this.f14193e = interfaceC5046c;
                        this.f14189a = xVar;
                        this.f14190b = j0C;
                        this.f14192d = 3;
                        objH = n1.h(interfaceC5046c, EnumC5059p.Main, this);
                        if (objH != aVar) {
                            xVar2 = xVar;
                            obj = objH;
                            interfaceC5046c2 = interfaceC5046c;
                            interfaceC1721r0 = j0C;
                            abstractC1761l0 = (AbstractC1761l0) obj;
                            if (kotlin.jvm.internal.l.c(abstractC1761l0, AbstractC1761l0.c.f14080a)) {
                                if (abstractC1761l0 instanceof AbstractC1761l0.b) {
                                    xVar3 = ((AbstractC1761l0.b) abstractC1761l0).f14079a;
                                } else {
                                    if (!(abstractC1761l0 instanceof AbstractC1761l0.a)) {
                                        throw new p020ai.n();
                                    }
                                    xVar3 = null;
                                }
                                interfaceC1721r1 = interfaceC1721r0;
                                if (xVar3 == null) {
                                    n1.g(g10, interfaceC1721r1, new c(h3, null));
                                } else {
                                    xVar3.a();
                                    n1.g(g10, interfaceC1721r1, new d(h3, null));
                                }
                                if (xVar3 != null) {
                                    lVar.invoke(new U0.c(xVar3.f59533c));
                                }
                                return Unit.f62964a;
                            }
                            lVar2.invoke(new U0.c(xVar2.f59533c));
                            this.f14193e = interfaceC1721r0;
                            this.f14189a = null;
                            this.f14190b = null;
                            this.f14192d = 4;
                            if (n1.a(interfaceC5046c2, this) != aVar) {
                                interfaceC1721r2 = interfaceC1721r0;
                                n1.g(g10, interfaceC1721r2, new b(h3, null));
                                return Unit.f62964a;
                            }
                        }
                    }
                    return aVar;
                case 2:
                    interfaceC1721r1 = (InterfaceC1721r0) this.f14189a;
                    p020ai.r.b(obj);
                    xVar3 = (p173i1.x) obj;
                    if (xVar3 == null) {
                        n1.g(g10, interfaceC1721r1, new c(h3, null));
                    } else {
                        xVar3.a();
                        n1.g(g10, interfaceC1721r1, new d(h3, null));
                    }
                    if (xVar3 != null) {
                        lVar.invoke(new U0.c(xVar3.f59533c));
                    }
                    return Unit.f62964a;
                case 3:
                    interfaceC1721r0 = (InterfaceC1721r0) this.f14190b;
                    xVar2 = (p173i1.x) this.f14189a;
                    interfaceC5046c2 = (InterfaceC5046c) this.f14193e;
                    p020ai.r.b(obj);
                    abstractC1761l0 = (AbstractC1761l0) obj;
                    if (kotlin.jvm.internal.l.c(abstractC1761l0, AbstractC1761l0.c.f14080a)) {
                        lVar2.invoke(new U0.c(xVar2.f59533c));
                        this.f14193e = interfaceC1721r0;
                        this.f14189a = null;
                        this.f14190b = null;
                        this.f14192d = 4;
                        if (n1.a(interfaceC5046c2, this) != aVar) {
                            interfaceC1721r2 = interfaceC1721r0;
                            n1.g(g10, interfaceC1721r2, new b(h3, null));
                            return Unit.f62964a;
                        }
                        return aVar;
                    }
                    if (abstractC1761l0 instanceof AbstractC1761l0.b) {
                        xVar3 = ((AbstractC1761l0.b) abstractC1761l0).f14079a;
                    } else {
                        if (!(abstractC1761l0 instanceof AbstractC1761l0.a)) {
                            throw new p020ai.n();
                        }
                        xVar3 = null;
                    }
                    interfaceC1721r1 = interfaceC1721r0;
                    if (xVar3 == null) {
                        n1.g(g10, interfaceC1721r1, new c(h3, null));
                    } else {
                        xVar3.a();
                        n1.g(g10, interfaceC1721r1, new d(h3, null));
                    }
                    if (xVar3 != null) {
                        lVar.invoke(new U0.c(xVar3.f59533c));
                    }
                    return Unit.f62964a;
                case 4:
                    interfaceC1721r2 = (InterfaceC1721r0) this.f14193e;
                    p020ai.r.b(obj);
                    n1.g(g10, interfaceC1721r2, new b(h3, null));
                    return Unit.f62964a;
                case 5:
                    InterfaceC1721r0 interfaceC1721r5 = (InterfaceC1721r0) this.f14190b;
                    p173i1.x xVar8 = (p173i1.x) this.f14189a;
                    InterfaceC5046c interfaceC5046c5 = (InterfaceC5046c) this.f14193e;
                    p020ai.r.b(obj);
                    p173i1.x xVar9 = (p173i1.x) obj;
                    if (xVar9 != null) {
                        n1.a aVar4 = n1.f14114a;
                        interfaceC1721r0C = C1699g.c(g10, null, Nj.I.UNDISPATCHED, new e(interfaceC1721r5, h3, null), 1);
                        if (qVar != n1.f14114a) {
                            n1.g(g10, interfaceC1721r0C, new f(qVar, h3, xVar9, null));
                        }
                        if (lVar2 == null) {
                            this.f14193e = interfaceC1721r0C;
                            this.f14189a = xVar8;
                            this.f14190b = null;
                            this.f14192d = 6;
                            obj = n1.i(interfaceC5046c5, EnumC5059p.Main, this);
                            if (obj != aVar) {
                                interfaceC1721r3 = interfaceC1721r0C;
                                xVar6 = xVar8;
                                xVar7 = (p173i1.x) obj;
                                if (xVar7 == null) {
                                    xVar7.a();
                                    n1.g(g10, interfaceC1721r3, new g(h3, null));
                                    throw null;
                                }
                                n1.g(g10, interfaceC1721r3, new h(h3, null));
                                lVar.invoke(new U0.c(xVar6.f59533c));
                            }
                        } else {
                            this.f14193e = interfaceC5046c5;
                            this.f14189a = interfaceC1721r0C;
                            this.f14190b = xVar8;
                            this.f14191c = xVar9;
                            this.f14192d = 7;
                            Object objH2 = n1.h(interfaceC5046c5, EnumC5059p.Main, this);
                            if (objH2 != aVar) {
                                xVar4 = xVar9;
                                obj = objH2;
                                xVar5 = xVar8;
                                interfaceC5046c3 = interfaceC5046c5;
                                abstractC1761l1 = (AbstractC1761l0) obj;
                                if (kotlin.jvm.internal.l.c(abstractC1761l1, AbstractC1761l0.c.f14080a)) {
                                    lVar2.invoke(new U0.c(xVar4.f59533c));
                                    this.f14193e = interfaceC1721r0C;
                                    this.f14189a = null;
                                    this.f14190b = null;
                                    this.f14191c = null;
                                    this.f14192d = 8;
                                    if (n1.a(interfaceC5046c3, this) != aVar) {
                                        interfaceC1721r4 = interfaceC1721r0C;
                                        n1.g(g10, interfaceC1721r4, new j(h3, null));
                                        return Unit.f62964a;
                                    }
                                } else {
                                    if (abstractC1761l1 instanceof AbstractC1761l0.b) {
                                        xVar7 = ((AbstractC1761l0.b) abstractC1761l1).f14079a;
                                    } else {
                                        if (abstractC1761l1 instanceof AbstractC1761l0.a) {
                                            throw new p020ai.n();
                                        }
                                        xVar7 = null;
                                    }
                                    interfaceC1721r3 = interfaceC1721r0C;
                                    xVar6 = xVar5;
                                    if (xVar7 == null) {
                                        xVar7.a();
                                        n1.g(g10, interfaceC1721r3, new g(h3, null));
                                        throw null;
                                    }
                                    n1.g(g10, interfaceC1721r3, new h(h3, null));
                                    lVar.invoke(new U0.c(xVar6.f59533c));
                                }
                            }
                        }
                        return aVar;
                    }
                    lVar.invoke(new U0.c(xVar8.f59533c));
                    return Unit.f62964a;
                case 6:
                    xVar6 = (p173i1.x) this.f14189a;
                    interfaceC1721r3 = (InterfaceC1721r0) this.f14193e;
                    p020ai.r.b(obj);
                    xVar7 = (p173i1.x) obj;
                    if (xVar7 == null) {
                        n1.g(g10, interfaceC1721r3, new h(h3, null));
                        lVar.invoke(new U0.c(xVar6.f59533c));
                        return Unit.f62964a;
                    }
                    xVar7.a();
                    n1.g(g10, interfaceC1721r3, new g(h3, null));
                    throw null;
                case 7:
                    p173i1.x xVar10 = this.f14191c;
                    p173i1.x xVar11 = (p173i1.x) this.f14190b;
                    InterfaceC1721r0 interfaceC1721r6 = (InterfaceC1721r0) this.f14189a;
                    interfaceC5046c3 = (InterfaceC5046c) this.f14193e;
                    p020ai.r.b(obj);
                    xVar4 = xVar10;
                    interfaceC1721r0C = interfaceC1721r6;
                    xVar5 = xVar11;
                    abstractC1761l1 = (AbstractC1761l0) obj;
                    if (kotlin.jvm.internal.l.c(abstractC1761l1, AbstractC1761l0.c.f14080a)) {
                        lVar2.invoke(new U0.c(xVar4.f59533c));
                        this.f14193e = interfaceC1721r0C;
                        this.f14189a = null;
                        this.f14190b = null;
                        this.f14191c = null;
                        this.f14192d = 8;
                        if (n1.a(interfaceC5046c3, this) != aVar) {
                            interfaceC1721r4 = interfaceC1721r0C;
                            n1.g(g10, interfaceC1721r4, new j(h3, null));
                            return Unit.f62964a;
                        }
                        return aVar;
                    }
                    if (abstractC1761l1 instanceof AbstractC1761l0.b) {
                        xVar7 = ((AbstractC1761l0.b) abstractC1761l1).f14079a;
                    } else {
                        if (abstractC1761l1 instanceof AbstractC1761l0.a) {
                            throw new p020ai.n();
                        }
                        xVar7 = null;
                    }
                    interfaceC1721r3 = interfaceC1721r0C;
                    xVar6 = xVar5;
                    if (xVar7 == null) {
                        n1.g(g10, interfaceC1721r3, new h(h3, null));
                        lVar.invoke(new U0.c(xVar6.f59533c));
                        return Unit.f62964a;
                    }
                    xVar7.a();
                    n1.g(g10, interfaceC1721r3, new g(h3, null));
                    throw null;
                case 8:
                    interfaceC1721r4 = (InterfaceC1721r0) this.f14193e;
                    p020ai.r.b(obj);
                    n1.g(g10, interfaceC1721r4, new j(h3, null));
                    return Unit.f62964a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(p173i1.E e10, p308oi.q qVar, p308oi.l lVar, C1523a0 c1523a0, p308oi.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f14185c = e10;
        this.f14186d = qVar;
        this.f14187e = lVar;
        this.f14188f = lVar2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        p308oi.l<U0.c, Unit> lVar = this.f14188f;
        q1 q1Var = new q1(this.f14185c, this.f14186d, this.f14187e, null, lVar, continuation);
        q1Var.f14184b = obj;
        return q1Var;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((q1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14183a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g10 = (Nj.G) this.f14184b;
            p173i1.E e10 = this.f14185c;
            H0 h3 = new H0(e10);
            p308oi.l<U0.c, Unit> lVar = this.f14188f;
            a aVar2 = new a(g10, this.f14186d, this.f14187e, null, lVar, h3, null);
            this.f14183a = 1;
            if (C1755i0.b(e10, aVar2, this) == aVar) {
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
