package p202ja;

import K2.InterfaceC1581i;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.C1850z;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.H;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f60417b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1581i<O2.e> f60418a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$editPreferencesAsync$1", f = "PreferencesManager.kt", l = {BR.hasProfile}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60419a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f60421c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p<? super O2.a, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f60421c = (p150gi.i) pVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return E0.this.new a(this.f60421c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60419a;
            if (i10 == 0) {
                r.b(obj);
                this.f60419a = 1;
                if (E0.a(E0.this, this.f60421c, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1832g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1850z f60422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O2.e.a f60423b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f60424c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f60425a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ O2.e.a f60426b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Object f60427c;

            /* JADX INFO: renamed from: ja.E0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$getPreference$$inlined$map$1$2", f = "PreferencesManager.kt", l = {50}, m = "emit")
            public static final class C0722a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f60428a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f60429b;

                public C0722a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f60428a = obj;
                    this.f60429b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h, O2.e.a aVar, Object obj) {
                this.f60425a = interfaceC1833h;
                this.f60426b = aVar;
                this.f60427c = obj;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0722a c0722a;
                if (continuation instanceof C0722a) {
                    c0722a = (C0722a) continuation;
                    int i10 = c0722a.f60429b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0722a.f60429b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0722a = new C0722a(continuation);
                    }
                } else {
                    c0722a = new C0722a(continuation);
                }
                Object obj2 = c0722a.f60428a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0722a.f60429b;
                if (i11 == 0) {
                    r.b(obj2);
                    Object objC = ((O2.e) obj).c(this.f60426b);
                    if (objC == null) {
                        objC = this.f60427c;
                    }
                    c0722a.f60429b = 1;
                    if (this.f60425a.emit(objC, c0722a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public b(C1850z c1850z, O2.e.a aVar, Object obj) {
            this.f60422a = c1850z;
            this.f60423b = aVar;
            this.f60424c = obj;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f60422a.collect(new a(interfaceC1833h, this.f60423b, this.f60424c), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$getPreference$1", f = "PreferencesManager.kt", l = {BR.highlightScale}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements q<InterfaceC1833h<? super O2.e>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f60432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Throwable f60433c;

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super O2.e> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            c cVar = new c(3, continuation);
            cVar.f60432b = interfaceC1833h;
            cVar.f60433c = th2;
            return cVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60431a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f60432b;
                this.f60433c.getMessage();
                O2.a aVarA = O2.f.a();
                this.f60432b = null;
                this.f60431a = 1;
                if (interfaceC1833h.emit(aVarA, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$getPreferenceBlocking$1", f = "PreferencesManager.kt", l = {192}, m = "invokeSuspend")
    public static final class d<T> extends p150gi.i implements p<G, Continuation<? super T>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60434a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O2.e.a<T> f60436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ T f60437d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(O2.e.a<T> aVar, T t9, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f60436c = aVar;
            this.f60437d = t9;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return E0.this.new d(this.f60436c, this.f60437d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Object obj) {
            return ((d) create(g10, (Continuation) obj)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60434a;
            T t9 = this.f60437d;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1832g<T> interfaceC1832gC = E0.this.c(this.f60436c, t9);
                this.f60434a = 1;
                obj = Q0.v(interfaceC1832gC, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return obj == null ? t9 : obj;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager", f = "PreferencesManager.kt", l = {51}, m = "getSavedPreference")
    public static final class e<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O2.e.a f60438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f60439b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f60441d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f60439b = obj;
            this.f60441d |= Integer.MIN_VALUE;
            return E0.this.f(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$getSavedPreference$2", f = "PreferencesManager.kt", l = {51}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements q<InterfaceC1833h<? super O2.e>, Throwable, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f60443b;

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super O2.e> interfaceC1833h, Throwable th2, Continuation<? super Unit> continuation) {
            f fVar = new f(3, continuation);
            fVar.f60443b = interfaceC1833h;
            return fVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60442a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f60443b;
                O2.a aVarA = O2.f.a();
                this.f60442a = 1;
                if (interfaceC1833h.emit(aVarA, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager", f = "PreferencesManager.kt", l = {63}, m = "getSavedPreference")
    public static final class g<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f60444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f60445b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f60447d;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f60445b = obj;
            this.f60447d |= Integer.MIN_VALUE;
            return E0.this.e(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager", f = "PreferencesManager.kt", l = {103, 107}, m = "setPreference")
    public static final class h<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public O2.e.a f60448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f60449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f60450c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f60452e;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f60450c = obj;
            this.f60452e |= Integer.MIN_VALUE;
            return E0.this.g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$setPreference$2", f = "PreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O2.e.a<T> f60454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T f60455c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(O2.e.a<T> aVar, T t9, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f60454b = aVar;
            this.f60455c = t9;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f60454b, this.f60455c, continuation);
            iVar.f60453a = obj;
            return iVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((i) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            ((O2.a) this.f60453a).h(this.f60454b, this.f60455c);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$setPreference$3", f = "PreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O2.e.a<T> f60457b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(O2.e.a<T> aVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f60457b = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f60457b, continuation);
            jVar.f60456a = obj;
            return jVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((j) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            ((O2.a) this.f60456a).g(this.f60457b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.PreferencesManager$setPreferenceAsync$1", f = "PreferencesManager.kt", l = {131}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60458a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ O2.e.a<T> f60460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ T f60461d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(O2.e.a<T> aVar, T t9, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f60460c = aVar;
            this.f60461d = t9;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return E0.this.new k(this.f60460c, this.f60461d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60458a;
            if (i10 == 0) {
                r.b(obj);
                this.f60458a = 1;
                if (E0.this.g(this.f60460c, this.f60461d, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public E0(InterfaceC1581i<O2.e> interfaceC1581i) {
        this.f60418a = interfaceC1581i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(E0 e10, p pVar, p150gi.c cVar) {
        D0 d10;
        e10.getClass();
        if (cVar instanceof D0) {
            d10 = (D0) cVar;
            int i10 = d10.f60414c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                d10.f60414c = i10 - Integer.MIN_VALUE;
            } else {
                d10 = new D0(e10, cVar);
            }
        } else {
            d10 = new D0(e10, cVar);
        }
        Object obj = d10.f60412a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = d10.f60414c;
        try {
            try {
                if (i11 == 0) {
                    r.b(obj);
                    InterfaceC1581i<O2.e> interfaceC1581i = e10.f60418a;
                    d10.f60414c = 1;
                    if (O2.j.f(interfaceC1581i, pVar, d10) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
            } catch (CancellationException e11) {
                throw e11;
            }
        } catch (IOException | Exception unused) {
        }
        return Unit.f62964a;
    }

    public final void b(p<? super O2.a, ? super Continuation<? super Unit>, ? extends Object> pVar) {
        Xj.c cVar = Y.f13596a;
        H.a("E0", Xj.b.f26480b, new a(pVar, null));
    }

    public final <T> InterfaceC1832g<T> c(O2.e.a<T> key, T t9) {
        l.g(key, "key");
        return Q0.o(new b(new C1850z(this.f60418a.getData(), new c(3, null)), key, t9));
    }

    public final <T> T d(O2.e.a<T> key, T t9) {
        l.g(key, "key");
        Xj.c cVar = Y.f13596a;
        return (T) C1699g.d(Xj.b.f26480b, new d(key, t9, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object e(O2.e.a<T> aVar, T t9, Continuation<? super T> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f60447d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f60447d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objF = gVar.f60445b;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f60447d;
        if (i11 == 0) {
            r.b(objF);
            gVar.f60444a = t9;
            gVar.f60447d = 1;
            objF = f(aVar, gVar);
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            t9 = (T) gVar.f60444a;
            r.b(objF);
        }
        return objF == null ? t9 : objF;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object f(O2.e.a<T> aVar, Continuation<? super T> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f60441d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f60441d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objV = eVar.f60439b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f60441d;
        if (i11 == 0) {
            r.b(objV);
            C1850z c1850z = new C1850z(this.f60418a.getData(), new f(3, null));
            eVar.f60438a = aVar;
            eVar.f60441d = 1;
            objV = Q0.v(c1850z, eVar);
            if (objV == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = eVar.f60438a;
            r.b(objV);
        }
        return ((O2.e) objV).c(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        if (r8 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object g(O2.e.a<T> r6, T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof ja.E0.h
            if (r0 == 0) goto L13
            r0 = r8
            ja.E0$h r0 = (ja.E0.h) r0
            int r1 = r0.f60452e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60452e = r1
            goto L18
        L13:
            ja.E0$h r0 = new ja.E0$h
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f60450c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60452e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.f60449b
            O2.e$a r6 = r0.f60448a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            goto L6d
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.Object r7 = r0.f60449b
            O2.e$a r6 = r0.f60448a
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            goto L58
        L3e:
            p020ai.r.b(r8)
            K2.i<O2.e> r5 = r5.f60418a
            r8 = 0
            if (r7 == 0) goto L5b
            ja.E0$i r2 = new ja.E0$i     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r2.<init>(r6, r7, r8)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60448a = r6     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60449b = r7     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60452e = r4     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            java.lang.Object r8 = O2.j.f(r5, r2, r0)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            if (r8 != r1) goto L58
            goto L6c
        L58:
            O2.e r8 = (O2.e) r8     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            goto L7b
        L5b:
            ja.E0$j r2 = new ja.E0$j     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r2.<init>(r6, r8)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60448a = r6     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60449b = r7     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            r0.f60452e = r3     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            java.lang.Object r8 = O2.j.f(r5, r2, r0)     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            if (r8 != r1) goto L6d
        L6c:
            return r1
        L6d:
            O2.e r8 = (O2.e) r8     // Catch: java.lang.Exception -> L70 java.io.IOException -> L76 java.util.concurrent.CancellationException -> L7e
            goto L7b
        L70:
            java.lang.String r5 = r6.f14422a
            java.util.Objects.toString(r7)
            goto L7b
        L76:
            java.lang.String r5 = r6.f14422a
            java.util.Objects.toString(r7)
        L7b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L7e:
            r5 = move-exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p202ja.E0.g(O2.e$a, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final <T> void h(O2.e.a<T> key, T t9) {
        l.g(key, "key");
        Xj.c cVar = Y.f13596a;
        H.a("E0", Xj.b.f26480b, new k(key, t9, null));
    }
}
