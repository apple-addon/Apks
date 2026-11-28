package K2;

import Nj.C1699g;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
public final class D extends p150gi.i implements p308oi.l<Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f9902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f9903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<Object, Continuation<Object>, Object> f9904e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1", f = "DataStoreImpl.kt", l = {331}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<Object, Continuation<Object>, Object> f9906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1576d<Object> f9907c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.p<Object, ? super Continuation<Object>, ? extends Object> pVar, C1576d<Object> c1576d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9906b = pVar;
            this.f9907c = c1576d;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f9906b, this.f9907c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<Object> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f9905a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            Object obj2 = this.f9907c.f9980b;
            this.f9905a = 1;
            Object objInvoke = this.f9906b.invoke(obj2, this);
            return objInvoke == aVar ? aVar : objInvoke;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public D(C1585m<Object> c1585m, p108ei.e eVar, p308oi.p<Object, ? super Continuation<Object>, ? extends Object> pVar, Continuation<? super D> continuation) {
        super(1, continuation);
        this.f9902c = c1585m;
        this.f9903d = eVar;
        this.f9904e = pVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new D(this.f9902c, this.f9903d, this.f9904e, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<Object> continuation) {
        return ((D) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:22:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C1576d c1576d;
        T t9;
        int iHashCode;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f9901b;
        C1585m<Object> c1585m = this.f9902c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f9901b = 1;
            obj = C1585m.f(c1585m, true, this);
            if (obj != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            p020ai.r.b(obj);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = this.f9900a;
                p020ai.r.b(obj);
                return obj2;
            }
            c1576d = (C1576d) this.f9900a;
            p020ai.r.b(obj);
        }
        t9 = c1576d.f9980b;
        if (t9 != 0) {
            iHashCode = t9.hashCode();
        } else {
            iHashCode = 0;
        }
        if (iHashCode == c1576d.f9981c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
        if (!kotlin.jvm.internal.l.c(c1576d.f9980b, obj)) {
            this.f9900a = obj;
            this.f9901b = 3;
            if (c1585m.j(obj, true, this) == aVar) {
                return aVar;
            }
        }
        return obj;
        c1576d = (C1576d) obj;
        a aVar2 = new a(this.f9904e, c1576d, null);
        this.f9900a = c1576d;
        this.f9901b = 2;
        obj = C1699g.f(this.f9903d, aVar2, this);
        if (obj != aVar) {
            t9 = c1576d.f9980b;
            if (t9 != 0) {
                iHashCode = t9.hashCode();
            } else {
                iHashCode = 0;
            }
            if (iHashCode == c1576d.f9981c) {
                throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
            }
            if (!kotlin.jvm.internal.l.c(c1576d.f9980b, obj)) {
                this.f9900a = obj;
                this.f9901b = 3;
                if (c1585m.j(obj, true, this) == aVar) {
                }
            }
            return obj;
        }
        return aVar;
    }
}
