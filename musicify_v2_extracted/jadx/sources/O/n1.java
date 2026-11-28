package O;

import J3.C1367y;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.BR;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p173i1.C5058o;
import p173i1.C5060q;
import p173i1.EnumC5059p;
import p173i1.InterfaceC5046c;
import p446w0.K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f14114a = new a(3, null);

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$NoPressGesture$1", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.q<E0, U0.c, Continuation<? super Unit>, Object> {
        @Override // p308oi.q
        public final Object invoke(E0 e10, U0.c cVar, Continuation<? super Unit> continuation) {
            long j10 = cVar.f21743a;
            return new a(3, continuation).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", l = {BR.message}, m = "awaitFirstDown", v = 1)
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC5046c f14115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public EnumC5059p f14116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f14117c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f14118d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14119e;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f14118d = obj;
            this.f14119e |= Integer.MIN_VALUE;
            return n1.b(null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", f = "TapGestureDetector.kt", l = {BR.isPreviewPlaying}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f14121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f14122c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f14123d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<U0.c, Unit> f14124e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ H0 f14125f;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", f = "TapGestureDetector.kt", l = {BR.isSeeAllVisible, BR.isSwipingActionSupported}, m = "invokeSuspend", v = 1)
        public static final class a extends p150gi.h implements p308oi.p<InterfaceC5046c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Nj.J0 f14126a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f14127b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f14128c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Nj.G f14129d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ p150gi.i f14130e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ p308oi.l<U0.c, Unit> f14131f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ H0 f14132g;

            /* JADX INFO: renamed from: O.n1$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", f = "TapGestureDetector.kt", l = {BR.isShowOffYourPlaylistMode}, m = "invokeSuspend", v = 1)
            public static final class C0140a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f14133a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p150gi.i f14134b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ H0 f14135c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p173i1.x f14136d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0140a(p308oi.q<? super E0, ? super U0.c, ? super Continuation<? super Unit>, ? extends Object> qVar, H0 h3, p173i1.x xVar, Continuation<? super C0140a> continuation) {
                    super(2, continuation);
                    this.f14134b = (p150gi.i) qVar;
                    this.f14135c = h3;
                    this.f14136d = xVar;
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0140a(this.f14134b, this.f14135c, this.f14136d, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                    return ((C0140a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.q] */
                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f14133a;
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        U0.c cVar = new U0.c(this.f14136d.f59533c);
                        this.f14133a = 1;
                        if (this.f14134b.invoke(this.f14135c, cVar, this) == aVar) {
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
            @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ H0 f14137a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(H0 h3, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f14137a = h3;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f14137a, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                    return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    p020ai.r.b(obj);
                    this.f14137a.b();
                    return Unit.f62964a;
                }
            }

            /* JADX INFO: renamed from: O.n1$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", f = "TapGestureDetector.kt", l = {}, m = "invokeSuspend", v = 1)
            public static final class C0141c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ H0 f14138a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0141c(H0 h3, Continuation<? super C0141c> continuation) {
                    super(2, continuation);
                    this.f14138a = h3;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0141c(this.f14138a, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                    return ((C0141c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    p020ai.r.b(obj);
                    this.f14138a.d();
                    return Unit.f62964a;
                }
            }

            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$resetJob$1", f = "TapGestureDetector.kt", l = {BR.isPronunciationRtl}, m = "invokeSuspend", v = 1)
            public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f14139a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ H0 f14140b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(H0 h3, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f14140b = h3;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f14140b, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                    return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f14139a;
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        this.f14139a = 1;
                        if (this.f14140b.f(this) == aVar) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Nj.G g10, p308oi.q<? super E0, ? super U0.c, ? super Continuation<? super Unit>, ? extends Object> qVar, p308oi.l<? super U0.c, Unit> lVar, H0 h3, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f14129d = g10;
                this.f14130e = (p150gi.i) qVar;
                this.f14131f = lVar;
                this.f14132g = h3;
            }

            /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.q] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                p308oi.l<U0.c, Unit> lVar = this.f14131f;
                H0 h3 = this.f14132g;
                a aVar = new a(this.f14129d, this.f14130e, lVar, h3, continuation);
                aVar.f14128c = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0077  */
            /* JADX WARN: Code duplicated, block: B:24:0x0080  */
            /* JADX WARN: Type inference failed for: r8v0, types: [gi.i, oi.q] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Nj.J0 j0C;
                InterfaceC5046c interfaceC5046c;
                InterfaceC1721r0 interfaceC1721r0;
                p173i1.x xVar;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f14127b;
                H0 h3 = this.f14132g;
                Nj.G g10 = this.f14129d;
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    InterfaceC5046c interfaceC5046c2 = (InterfaceC5046c) this.f14128c;
                    a aVar2 = n1.f14114a;
                    j0C = C1699g.c(g10, null, Nj.I.UNDISPATCHED, new d(h3, null), 1);
                    this.f14128c = interfaceC5046c2;
                    this.f14126a = j0C;
                    this.f14127b = 1;
                    Object objC = n1.c(interfaceC5046c2, null, this, 3);
                    if (objC != aVar) {
                        interfaceC5046c = interfaceC5046c2;
                        obj = objC;
                    }
                    return aVar;
                }
                if (i10 == 1) {
                    j0C = this.f14126a;
                    interfaceC5046c = (InterfaceC5046c) this.f14128c;
                    p020ai.r.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1721r0 = (InterfaceC1721r0) this.f14128c;
                    p020ai.r.b(obj);
                }
                xVar = (p173i1.x) obj;
                if (xVar == null) {
                    n1.g(g10, interfaceC1721r0, new b(h3, null));
                } else {
                    xVar.a();
                    n1.g(g10, interfaceC1721r0, new C0141c(h3, null));
                    this.f14131f.invoke(new U0.c(xVar.f59533c));
                }
                return Unit.f62964a;
                p173i1.x xVar2 = (p173i1.x) obj;
                xVar2.a();
                a aVar3 = n1.f14114a;
                ?? r10 = this.f14130e;
                if (r10 != aVar3) {
                    n1.g(g10, j0C, new C0140a(r10, h3, xVar2, null));
                }
                this.f14128c = j0C;
                this.f14126a = null;
                this.f14127b = 2;
                obj = n1.i(interfaceC5046c, EnumC5059p.Main, this);
                if (obj != aVar) {
                    interfaceC1721r0 = j0C;
                    xVar = (p173i1.x) obj;
                    if (xVar == null) {
                        n1.g(g10, interfaceC1721r0, new b(h3, null));
                    } else {
                        xVar.a();
                        n1.g(g10, interfaceC1721r0, new C0141c(h3, null));
                        this.f14131f.invoke(new U0.c(xVar.f59533c));
                    }
                    return Unit.f62964a;
                }
                return aVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(p173i1.E e10, p308oi.q<? super E0, ? super U0.c, ? super Continuation<? super Unit>, ? extends Object> qVar, p308oi.l<? super U0.c, Unit> lVar, H0 h3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f14122c = e10;
            this.f14123d = (p150gi.i) qVar;
            this.f14124e = lVar;
            this.f14125f = h3;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.q] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p308oi.l<U0.c, Unit> lVar = this.f14124e;
            H0 h3 = this.f14125f;
            c cVar = new c(this.f14122c, this.f14123d, lVar, h3, continuation);
            cVar.f14121b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.q] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f14120a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                a aVar2 = new a((Nj.G) this.f14121b, this.f14123d, this.f14124e, this.f14125f, null);
                this.f14120a = 1;
                if (C1755i0.b(this.f14122c, aVar2, this) == aVar) {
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
    public static final java.lang.Object a(p173i1.InterfaceC5046c r8, p150gi.a r9) {
        /*
            boolean r0 = r9 instanceof O.p1
            if (r0 == 0) goto L13
            r0 = r9
            O.p1 r0 = (O.p1) r0
            int r1 = r0.f14176c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14176c = r1
            goto L18
        L13:
            O.p1 r0 = new O.p1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f14175b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f14176c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            i1.c r8 = r0.f14174a
            p020ai.r.b(r9)
            goto L41
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            p020ai.r.b(r9)
        L34:
            r0.f14174a = r8
            r0.f14176c = r3
            i1.p r9 = p173i1.EnumC5059p.Main
            java.lang.Object r9 = r8.H1(r9, r0)
            if (r9 != r1) goto L41
            return r1
        L41:
            i1.o r9 = (p173i1.C5058o) r9
            java.lang.Object r2 = r9.f59518a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r6 = r5
        L4e:
            if (r6 >= r4) goto L5c
            java.lang.Object r7 = r2.get(r6)
            i1.x r7 = (p173i1.x) r7
            r7.a()
            int r6 = r6 + 1
            goto L4e
        L5c:
            java.lang.Object r9 = r9.f59518a
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
        L65:
            if (r5 >= r2) goto L75
            java.lang.Object r4 = r9.get(r5)
            i1.x r4 = (p173i1.x) r4
            boolean r4 = r4.f59534d
            if (r4 == 0) goto L72
            goto L34
        L72:
            int r5 = r5 + 1
            goto L65
        L75:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: O.n1.a(i1.c, gi.a):java.lang.Object");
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
    public static final java.lang.Object b(p173i1.InterfaceC5046c r5, boolean r6, p173i1.EnumC5059p r7, kotlin.coroutines.Continuation<? super p173i1.x> r8) {
        /*
            boolean r0 = r8 instanceof O.n1.b
            if (r0 == 0) goto L13
            r0 = r8
            O.n1$b r0 = (O.n1.b) r0
            int r1 = r0.f14119e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14119e = r1
            goto L18
        L13:
            O.n1$b r0 = new O.n1$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f14118d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f14119e
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            boolean r5 = r0.f14117c
            i1.p r6 = r0.f14116b
            i1.c r7 = r0.f14115a
            p020ai.r.b(r8)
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
            p020ai.r.b(r8)
        L3c:
            r0.f14115a = r5
            r0.f14116b = r7
            r0.f14117c = r6
            r0.f14119e = r3
            java.lang.Object r8 = r5.H1(r7, r0)
            if (r8 != r1) goto L4b
            return r1
        L4b:
            i1.o r8 = (p173i1.C5058o) r8
            boolean r2 = f(r8, r6)
            if (r2 == 0) goto L3c
            java.lang.Object r5 = r8.f59518a
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: O.n1.b(i1.c, boolean, i1.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object c(InterfaceC5046c interfaceC5046c, EnumC5059p enumC5059p, Continuation continuation, int i10) {
        boolean z10 = (i10 & 1) != 0;
        if ((i10 & 2) != 0) {
            enumC5059p = EnumC5059p.Main;
        }
        return b(interfaceC5046c, z10, enumC5059p, continuation);
    }

    public static final Object d(p173i1.E e10, p308oi.q<? super E0, ? super U0.c, ? super Continuation<? super Unit>, ? extends Object> qVar, p308oi.l<? super U0.c, Unit> lVar, Continuation<? super Unit> continuation) {
        Object objE = Nj.H.e(new c(e10, qVar, lVar, new H0(e10), null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    public static Object e(p173i1.E e10, Ck.k0 k0Var, K4.a aVar, p308oi.l lVar, Continuation continuation, int i10) {
        if ((i10 & 2) != 0) {
            k0Var = null;
        }
        Ck.k0 k0Var2 = k0Var;
        p308oi.q qVar = aVar;
        if ((i10 & 4) != 0) {
            qVar = f14114a;
        }
        Object objE = Nj.H.e(new q1(e10, qVar, k0Var2, null, lVar, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    public static boolean f(C5058o c5058o, boolean z10) {
        ?? r10 = c5058o.f59518a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            p173i1.x xVar = (p173i1.x) r10.get(i10);
            if (!(z10 ? Oc.c.d(xVar) : Oc.c.e(xVar))) {
                return false;
            }
        }
        return true;
    }

    public static Nj.J0 g(Nj.G g10, InterfaceC1721r0 interfaceC1721r0, p308oi.p pVar) {
        return C1699g.c(g10, null, Nj.I.UNDISPATCHED, new r1(interfaceC1721r0, pVar, null), 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [O.l0$a, T] */
    public static final Object h(InterfaceC5046c interfaceC5046c, EnumC5059p enumC5059p, p150gi.a aVar) {
        s1 s1Var;
        kotlin.jvm.internal.F f10;
        if (aVar instanceof s1) {
            s1Var = (s1) aVar;
            int i10 = s1Var.f14240c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                s1Var.f14240c = i10 - Integer.MIN_VALUE;
            } else {
                s1Var = new s1(aVar);
            }
        } else {
            s1Var = new s1(aVar);
        }
        Object obj = s1Var.f14239b;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = s1Var.f14240c;
        try {
            if (i11 == 0) {
                kotlin.jvm.internal.F fA = C1367y.a(obj);
                fA.f62969a = AbstractC1761l0.a.f14078a;
                long jB = interfaceC5046c.getViewConfiguration().b();
                p308oi.p t1Var = new t1(enumC5059p, fA, null);
                s1Var.f14238a = fA;
                s1Var.f14240c = 1;
                if (interfaceC5046c.c1(jB, t1Var, s1Var) == obj2) {
                    return obj2;
                }
                f10 = fA;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f10 = s1Var.f14238a;
                p020ai.r.b(obj);
            }
            return f10.f62969a;
        } catch (C5060q unused) {
            return AbstractC1761l0.c.f14080a;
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
    public static final java.lang.Object i(p173i1.InterfaceC5046c r17, p173i1.EnumC5059p r18, p150gi.a r19) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O.n1.i(i1.c, i1.p, gi.a):java.lang.Object");
    }
}
