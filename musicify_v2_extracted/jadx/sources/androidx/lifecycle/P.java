package androidx.lifecycle;

import Nj.C1699g;
import Nj.C1709l;
import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {83}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f31466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC2922u f31467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AbstractC2922u.b f31468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f31469e;

        /* JADX INFO: renamed from: androidx.lifecycle.P$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {BR.height}, m = "invokeSuspend", v = 1)
        public static final class C0361a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public kotlin.jvm.internal.F f31470a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public kotlin.jvm.internal.F f31471b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Nj.G f31472c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f31473d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ AbstractC2922u f31474e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ AbstractC2922u.b f31475f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ Nj.G f31476g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ p150gi.i f31477h;

            /* JADX INFO: renamed from: androidx.lifecycle.P$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0362a implements A {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ AbstractC2922u.a f31478a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ kotlin.jvm.internal.F<InterfaceC1721r0> f31479b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Nj.G f31480c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ AbstractC2922u.a f31481d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ C1709l f31482e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Zj.c f31483f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p150gi.i f31484g;

                /* JADX INFO: renamed from: androidx.lifecycle.P$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {BR.heroOverlayTitle, 110}, m = "invokeSuspend", v = 1)
                public static final class C0363a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public Zj.a f31485a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public p150gi.i f31486b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public int f31487c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ Zj.c f31488d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ p150gi.i f31489e;

                    /* JADX INFO: renamed from: androidx.lifecycle.P$a$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @p150gi.e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {110}, m = "invokeSuspend", v = 1)
                    public static final class C0364a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public int f31490a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public /* synthetic */ Object f31491b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ p308oi.p<Nj.G, Continuation<? super Unit>, Object> f31492c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C0364a(p308oi.p<? super Nj.G, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super C0364a> continuation) {
                            super(2, continuation);
                            this.f31492c = pVar;
                        }

                        @Override // p150gi.a
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C0364a c0364a = new C0364a(this.f31492c, continuation);
                            c0364a.f31491b = obj;
                            return c0364a;
                        }

                        @Override // p308oi.p
                        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                            return ((C0364a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                        }

                        @Override // p150gi.a
                        public final Object invokeSuspend(Object obj) {
                            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                            int i10 = this.f31490a;
                            if (i10 == 0) {
                                p020ai.r.b(obj);
                                Nj.G g10 = (Nj.G) this.f31491b;
                                this.f31490a = 1;
                                if (this.f31492c.invoke(g10, this) == aVar) {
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
                    public C0363a(Zj.c cVar, p308oi.p pVar, Continuation continuation) {
                        super(2, continuation);
                        this.f31488d = cVar;
                        this.f31489e = (p150gi.i) pVar;
                    }

                    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
                    @Override // p150gi.a
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0363a(this.f31488d, this.f31489e, continuation);
                    }

                    @Override // p308oi.p
                    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                        return ((C0363a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v2, types: [oi.p] */
                    /* JADX WARN: Type inference failed for: r1v5 */
                    /* JADX WARN: Type inference failed for: r1v6 */
                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Zj.a aVar;
                        ?? r10;
                        Throwable th2;
                        Zj.a aVar2;
                        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
                        int i10 = this.f31487c;
                        try {
                            if (i10 == 0) {
                                p020ai.r.b(obj);
                                aVar = this.f31488d;
                                this.f31485a = aVar;
                                p150gi.i iVar = this.f31489e;
                                this.f31486b = iVar;
                                this.f31487c = 1;
                                r10 = iVar;
                                if (aVar.a(this) != aVar3) {
                                }
                                return aVar3;
                            }
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                aVar2 = this.f31485a;
                                try {
                                    p020ai.r.b(obj);
                                    Unit unit = Unit.f62964a;
                                    aVar2.b(null);
                                    return Unit.f62964a;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    aVar2.b(null);
                                    throw th2;
                                }
                            }
                            p308oi.p pVar = (p308oi.p) this.f31486b;
                            Zj.a aVar4 = this.f31485a;
                            p020ai.r.b(obj);
                            aVar = aVar4;
                            r10 = pVar;
                            C0364a c0364a = new C0364a(r10, null);
                            this.f31485a = aVar;
                            this.f31486b = null;
                            this.f31487c = 2;
                            if (Nj.H.e(c0364a, this) != aVar3) {
                                aVar2 = aVar;
                                Unit unit2 = Unit.f62964a;
                                aVar2.b(null);
                                return Unit.f62964a;
                            }
                            return aVar3;
                        } catch (Throwable th4) {
                            Zj.a aVar5 = aVar;
                            th2 = th4;
                            aVar2 = aVar5;
                            aVar2.b(null);
                            throw th2;
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public C0362a(AbstractC2922u.a aVar, kotlin.jvm.internal.F f10, Nj.G g10, AbstractC2922u.a aVar2, C1709l c1709l, Zj.c cVar, p308oi.p pVar) {
                    this.f31478a = aVar;
                    this.f31479b = f10;
                    this.f31480c = g10;
                    this.f31481d = aVar2;
                    this.f31482e = c1709l;
                    this.f31483f = cVar;
                    this.f31484g = (p150gi.i) pVar;
                }

                /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.p] */
                /* JADX WARN: Type inference failed for: r3v3, types: [Nj.J0, T] */
                @Override // androidx.lifecycle.A
                public final void i(C c10, AbstractC2922u.a aVar) {
                    kotlin.jvm.internal.F<InterfaceC1721r0> f10 = this.f31479b;
                    if (aVar == this.f31478a) {
                        f10.f62969a = C1699g.c(this.f31480c, null, null, new C0363a(this.f31483f, this.f31484g, null), 3);
                        return;
                    }
                    if (aVar == this.f31481d) {
                        InterfaceC1721r0 interfaceC1721r0 = f10.f62969a;
                        if (interfaceC1721r0 != null) {
                            interfaceC1721r0.a(null);
                        }
                        f10.f62969a = null;
                    }
                    if (aVar == AbstractC2922u.a.ON_DESTROY) {
                        this.f31482e.resumeWith(Unit.f62964a);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0361a(AbstractC2922u abstractC2922u, AbstractC2922u.b bVar, Nj.G g10, p308oi.p<? super Nj.G, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super C0361a> continuation) {
                super(2, continuation);
                this.f31474e = abstractC2922u;
                this.f31475f = bVar;
                this.f31476g = g10;
                this.f31477h = (p150gi.i) pVar;
            }

            /* JADX WARN: Type inference failed for: r4v0, types: [gi.i, oi.p] */
            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0361a(this.f31474e, this.f31475f, this.f31476g, this.f31477h, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((C0361a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:25:0x007b  */
            /* JADX WARN: Code duplicated, block: B:28:0x0084  */
            /* JADX WARN: Code duplicated, block: B:38:0x0098  */
            /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
            /* JADX WARN: Code duplicated, block: B:49:? A[SYNTHETIC] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v0, types: [gi.i, oi.p] */
            /* JADX WARN: Type inference failed for: r4v1, types: [T, androidx.lifecycle.B, androidx.lifecycle.P$a$a$a] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.jvm.internal.F f10;
                Throwable th2;
                kotlin.jvm.internal.F f11;
                InterfaceC1721r0 interfaceC1721r0;
                A a10;
                InterfaceC1721r0 interfaceC1721r1;
                A a11;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f31473d;
                AbstractC2922u abstractC2922u = this.f31474e;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f10 = this.f31471b;
                    f11 = this.f31470a;
                    try {
                        p020ai.r.b(obj);
                        interfaceC1721r1 = (InterfaceC1721r0) f11.f62969a;
                        if (interfaceC1721r1 != null) {
                            interfaceC1721r1.a(null);
                        }
                        a11 = (A) f10.f62969a;
                        if (a11 != null) {
                            abstractC2922u.d(a11);
                        }
                        return Unit.f62964a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        interfaceC1721r0 = (InterfaceC1721r0) f11.f62969a;
                        if (interfaceC1721r0 != null) {
                            interfaceC1721r0.a(null);
                        }
                        a10 = (A) f10.f62969a;
                        if (a10 != null) {
                            throw th2;
                        }
                        abstractC2922u.d(a10);
                        throw th2;
                    }
                }
                p020ai.r.b(obj);
                if (abstractC2922u.b() == AbstractC2922u.b.DESTROYED) {
                    return Unit.f62964a;
                }
                kotlin.jvm.internal.F f12 = new kotlin.jvm.internal.F();
                f10 = new kotlin.jvm.internal.F();
                try {
                    AbstractC2922u.b bVar = this.f31475f;
                    Nj.G g10 = this.f31476g;
                    ?? r11 = this.f31477h;
                    this.f31470a = f12;
                    this.f31471b = f10;
                    this.f31472c = g10;
                    this.f31473d = 1;
                    C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(this));
                    c1709l.s();
                    try {
                        AbstractC2922u.a.Companion.getClass();
                        ?? c0362a = new C0362a(AbstractC2922u.a.C0367a.c(bVar), f12, g10, AbstractC2922u.a.C0367a.a(bVar), c1709l, Zj.d.a(), r11);
                        f10.f62969a = c0362a;
                        abstractC2922u.a(c0362a);
                        if (c1709l.r() == aVar) {
                            return aVar;
                        }
                        f11 = f12;
                        interfaceC1721r1 = (InterfaceC1721r0) f11.f62969a;
                        if (interfaceC1721r1 != null) {
                            interfaceC1721r1.a(null);
                        }
                        a11 = (A) f10.f62969a;
                        if (a11 != null) {
                            abstractC2922u.d(a11);
                        }
                        return Unit.f62964a;
                    } catch (Throwable th4) {
                        th2 = th4;
                        f11 = f12;
                        interfaceC1721r0 = (InterfaceC1721r0) f11.f62969a;
                        if (interfaceC1721r0 != null) {
                            interfaceC1721r0.a(null);
                        }
                        a10 = (A) f10.f62969a;
                        if (a10 != null) {
                            throw th2;
                        }
                        abstractC2922u.d(a10);
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC2922u abstractC2922u, AbstractC2922u.b bVar, p308oi.p<? super Nj.G, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f31467c = abstractC2922u;
            this.f31468d = bVar;
            this.f31469e = (p150gi.i) pVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f31467c, this.f31468d, this.f31469e, continuation);
            aVar.f31466b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r7v0, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f31465a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f31466b;
                Xj.c cVar = Nj.Y.f13596a;
                Oj.e eVarZ0 = Uj.q.f22955a.z0();
                C0361a c0361a = new C0361a(this.f31467c, this.f31468d, g10, this.f31469e, null);
                this.f31465a = 1;
                if (C1699g.f(eVarZ0, c0361a, this) == aVar) {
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

    public static final Object a(AbstractC2922u abstractC2922u, AbstractC2922u.b bVar, p308oi.p<? super Nj.G, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super Unit> continuation) {
        if (bVar == AbstractC2922u.b.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (abstractC2922u.b() == AbstractC2922u.b.DESTROYED) {
            return Unit.f62964a;
        }
        Object objE = Nj.H.e(new a(abstractC2922u, bVar, pVar, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    public static final Object b(C c10, AbstractC2922u.b bVar, p308oi.p<? super Nj.G, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super Unit> continuation) {
        Object objA = a(c10.getLifecycle(), bVar, pVar, continuation);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
