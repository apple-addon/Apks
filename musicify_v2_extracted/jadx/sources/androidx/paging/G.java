package androidx.paging;

import Nj.C1727u0;
import Qj.C1822a0;
import Qj.C1824b0;
import Qj.C1849y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import T4.C2367q;
import T4.C2371v;
import T4.C2372w;
import android.os.Build;
import android.util.Log;
import com.apple.android.music.playback.BR;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.InterfaceC5264h;
import p020ai.InterfaceC2826f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcher$flow$1", f = "PageFetcher.kt", l = {BR.explanation}, m = "invokeSuspend")
public final class G extends p150gi.i implements p308oi.p<T4.p0<W<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f32501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F<Object, Object> f32502c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcher$flow$1$1", f = "PageFetcher.kt", l = {63, 63}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Boolean>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f32504b;

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f32504b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Boolean> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1833h interfaceC1833h;
            T4.i0 i0Var;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f32503a;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC1833h = (InterfaceC1833h) this.f32504b;
                    p020ai.r.b(obj);
                    i0Var = (T4.i0) obj;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                return Unit.f62964a;
            }
            p020ai.r.b(obj);
            interfaceC1833h = (InterfaceC1833h) this.f32504b;
            i0Var = null;
            Boolean boolValueOf = Boolean.valueOf(i0Var == T4.i0.LAUNCH_INITIAL_REFRESH);
            this.f32504b = null;
            this.f32503a = 2;
            if (interfaceC1833h.emit(boolValueOf, this) == aVar) {
                return aVar;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcher$flow$1$2", f = "PageFetcher.kt", l = {73, 77}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.q<F.a<Object, Object>, Boolean, Continuation<? super F.a<Object, Object>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b0 f32505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32506b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ F.a f32507c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F<Object, Object> f32508d;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a extends C5267k implements p308oi.a<Unit> {
            @Override // p308oi.a
            public final Unit invoke() {
                F f10 = (F) this.receiver;
                f10.f32491c.c(Boolean.TRUE);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(F f10, Continuation continuation) {
            super(3, continuation);
            this.f32508d = f10;
        }

        @Override // p308oi.q
        public final Object invoke(F.a<Object, Object> aVar, Boolean bool, Continuation<? super F.a<Object, Object>> continuation) {
            bool.booleanValue();
            b bVar = new b(this.f32508d, continuation);
            bVar.f32507c = aVar;
            return bVar.invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005e  */
        /* JADX WARN: Code duplicated, block: B:28:0x0061  */
        /* JADX WARN: Code duplicated, block: B:40:0x0080  */
        /* JADX WARN: Code duplicated, block: B:41:0x0083  */
        /* JADX WARN: Code duplicated, block: B:43:0x0086  */
        /* JADX WARN: Code duplicated, block: B:47:0x008f  */
        /* JADX WARN: Code duplicated, block: B:49:0x0092  */
        /* JADX WARN: Code duplicated, block: B:52:0x0097  */
        /* JADX WARN: Code duplicated, block: B:53:0x009c  */
        /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            F.a aVar;
            Object objA;
            b0 b0Var;
            d0 d0Var;
            Object obj2;
            F.a aVar2;
            b0 b0Var2;
            Collection collection;
            Collection collection2;
            d0 d0Var2;
            Integer num;
            d0 d0Var3;
            Object objB;
            Integer num2;
            d0<Key, Value> d0Var4;
            p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f32506b;
            F<Object, Object> f10 = this.f32508d;
            if (i10 == 0) {
                p020ai.r.b(obj);
                aVar = this.f32507c;
                b0 b0Var3 = aVar != null ? aVar.f32494a.f32516b : null;
                this.f32507c = aVar;
                this.f32506b = 1;
                objA = F.a(f10, b0Var3, this);
                if (objA != aVar3) {
                }
                return aVar3;
            }
            if (i10 == 1) {
                aVar = this.f32507c;
                p020ai.r.b(obj);
                objA = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b0 b0Var4 = this.f32505a;
                aVar2 = this.f32507c;
                p020ai.r.b(obj);
                b0Var = b0Var4;
                obj2 = obj;
            }
            d0Var = (d0) obj2;
            aVar = aVar2;
            b0Var2 = b0Var;
            if (d0Var != null) {
                collection = d0Var.f32706a;
            } else {
                collection = null;
            }
            collection2 = collection;
            if ((collection2 != null || collection2.isEmpty()) && aVar != null && (d0Var2 = aVar.f32495b) != null && (!d0Var2.f32706a.isEmpty())) {
            }
            if (d0Var != null) {
                num = d0Var.f32707b;
            } else {
                num = null;
            }
            if (num == null) {
                if (aVar != null || (d0Var4 = aVar.f32495b) == 0) {
                    num2 = null;
                } else {
                    num2 = d0Var4.f32707b;
                }
                if (num2 != null) {
                    d0Var = aVar.f32495b;
                }
            }
            d0Var3 = d0Var;
            if (d0Var3 == null) {
                f10.getClass();
                objB = null;
            } else {
                objB = b0Var2.b(d0Var3);
                if (Build.ID != null && Log.isLoggable("Paging", 3)) {
                    String message = "Refresh key " + objB + " returned from PagingSource " + b0Var2;
                    kotlin.jvm.internal.l.g(message, "message");
                }
            }
            if (aVar != null) {
                aVar.f32494a.f32523i.a(null);
            }
            if (aVar != null) {
                aVar.f32496c.a(null);
            }
            return new F.a(new H(objB, b0Var2, f10.f32490b, (C2367q) f10.f32492d.f3286b, d0Var3, new a(0, f10, F.class, "refresh", "refresh()V", 0)), d0Var3, C1727u0.c());
            b0Var = (b0) objA;
            if (aVar != null) {
                H<Key, Value> h3 = aVar.f32494a;
                this.f32507c = aVar;
                this.f32505a = b0Var;
                this.f32506b = 2;
                Object objE = h3.e(this);
                if (objE != aVar3) {
                    obj2 = objE;
                    aVar2 = aVar;
                    d0Var = (d0) obj2;
                    aVar = aVar2;
                }
                return aVar3;
            }
            d0Var = null;
            b0Var2 = b0Var;
            if (d0Var != null) {
                collection = d0Var.f32706a;
            } else {
                collection = null;
            }
            collection2 = collection;
            d0Var = collection2 != null ? d0Var2 : d0Var2;
            if (d0Var != null) {
                num = d0Var.f32707b;
            } else {
                num = null;
            }
            if (num == null) {
                if (aVar != null) {
                    num2 = null;
                } else {
                    num2 = null;
                }
                if (num2 != null) {
                    d0Var = aVar.f32495b;
                }
            }
            d0Var3 = d0Var;
            if (d0Var3 == null) {
                f10.getClass();
                objB = null;
            } else {
                objB = b0Var2.b(d0Var3);
                if (Build.ID != null) {
                    String message2 = "Refresh key " + objB + " returned from PagingSource " + b0Var2;
                    kotlin.jvm.internal.l.g(message2, "message");
                }
            }
            if (aVar != null) {
                aVar.f32494a.f32523i.a(null);
            }
            if (aVar != null) {
                aVar.f32496c.a(null);
            }
            return new F.a(new H(objB, b0Var2, f10.f32490b, (C2367q) f10.f32492d.f3286b, d0Var3, new a(0, f10, F.class, "refresh", "refresh()V", 0)), d0Var3, C1727u0.c());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcher$flow$1$3$downstreamFlow$1", f = "PageFetcher.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<C<Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f32509a;

        public c() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(2, continuation);
            cVar.f32509a = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(C<Object> c10, Continuation<? super Unit> continuation) {
            return ((c) create(c10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            C c10 = (C) this.f32509a;
            if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                String message = "Sent " + c10;
                kotlin.jvm.internal.l.g(message, "message");
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d implements InterfaceC1833h, InterfaceC5264h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T4.p0<W<Object>> f32510a;

        public d(T4.p0<W<Object>> p0Var) {
            this.f32510a = p0Var;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            Object objI = this.f32510a.I((W) obj, continuation);
            return objI == p129fi.a.COROUTINE_SUSPENDED ? objI : Unit.f62964a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC1833h) && (obj instanceof InterfaceC5264h)) {
                return getFunctionDelegate().equals(((InterfaceC5264h) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.InterfaceC5264h
        public final InterfaceC2826f<?> getFunctionDelegate() {
            return new C5267k(2, this.f32510a, T4.p0.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1", f = "PageFetcher.kt", l = {105}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.q<InterfaceC1833h<? super W<Object>>, F.a<Object, Object>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f32512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f32513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F f32514d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(F f10, Continuation continuation) {
            super(3, continuation);
            this.f32514d = f10;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super W<Object>> interfaceC1833h, F.a<Object, Object> aVar, Continuation<? super Unit> continuation) {
            e eVar = new e(this.f32514d, continuation);
            eVar.f32512b = interfaceC1833h;
            eVar.f32513c = aVar;
            return eVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f32511a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f32512b;
                F.a aVar2 = (F.a) this.f32513c;
                H<Key, Value> h3 = aVar2.f32494a;
                F f10 = this.f32514d;
                f10.getClass();
                W w = new W(new C1824b0(h3.f32524j, new c(2, null)), new F.c(f10, f10.f32492d), new F.b(aVar2.f32494a), T4.c0.f20948a);
                this.f32511a = 1;
                if (interfaceC1833h.emit(w, this) == aVar) {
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
    public G(F f10, Continuation continuation) {
        super(2, continuation);
        this.f32502c = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        G g10 = new G(this.f32502c, continuation);
        g10.f32501b = obj;
        return g10;
    }

    @Override // p308oi.p
    public final Object invoke(T4.p0<W<Object>> p0Var, Continuation<? super Unit> continuation) {
        return ((G) create(p0Var, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f32500a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            T4.p0 p0Var = (T4.p0) this.f32501b;
            F<Object, Object> f10 = this.f32502c;
            InterfaceC1832g interfaceC1832gA = T4.o0.a(new C2372w(new C1822a0(new Qj.m0(new C2371v(new C1849y((C2367q) f10.f32491c.f3286b, new a(2, null)), new b(f10, null), null))), new e(f10, null), null));
            d dVar = new d(p0Var);
            this.f32500a = 1;
            if (interfaceC1832gA.collect(dVar, this) == aVar) {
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
