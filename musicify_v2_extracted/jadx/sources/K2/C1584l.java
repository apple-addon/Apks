package K2;

import com.apple.android.music.playback.BR;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {BR.tileTitle, BR.useWidePointer, 546, 468}, m = "invokeSuspend")
public final class C1584l extends p150gi.i implements p308oi.l<Continuation<? super C1576d<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Serializable f10035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f10036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f10037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f10038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10041h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object>.a f10042j;

    /* JADX INFO: renamed from: K2.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements X<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Zj.a f10043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.B f10044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<Object> f10045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C1585m<Object> f10046d;

        public a(Zj.a aVar, kotlin.jvm.internal.B b10, kotlin.jvm.internal.F<Object> f10, C1585m<Object> c1585m) {
            this.f10043a = aVar;
            this.f10044b = b10;
            this.f10045c = f10;
            this.f10046d = c1585m;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00b2 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x0050, B:35:0x00aa, B:37:0x00b2), top: B:52:0x0050 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // K2.X
        public final Object a(C1580h c1580h, p150gi.c cVar) throws Throwable {
            C1583k c1583k;
            Zj.a aVar;
            kotlin.jvm.internal.B b10;
            kotlin.jvm.internal.F<Object> f10;
            C1585m<Object> c1585m;
            p308oi.p pVar;
            Zj.a aVar2;
            Zj.a aVar3;
            kotlin.jvm.internal.F<Object> f11;
            T t9;
            if (cVar instanceof C1583k) {
                c1583k = (C1583k) cVar;
                int i10 = c1583k.f10032h;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1583k.f10032h = i10 - Integer.MIN_VALUE;
                } else {
                    c1583k = new C1583k(this, cVar);
                }
            } else {
                c1583k = new C1583k(this, cVar);
            }
            Object obj = c1583k.f10030f;
            p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = c1583k.f10032h;
            try {
                if (i11 == 0) {
                    p020ai.r.b(obj);
                    c1583k.f10025a = c1580h;
                    aVar = this.f10043a;
                    c1583k.f10026b = aVar;
                    b10 = this.f10044b;
                    c1583k.f10027c = b10;
                    f10 = this.f10045c;
                    c1583k.f10028d = f10;
                    c1585m = this.f10046d;
                    c1583k.f10029e = c1585m;
                    c1583k.f10032h = 1;
                    pVar = c1580h;
                    if (aVar.a(c1583k) != aVar4) {
                    }
                    return aVar4;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj2 = c1583k.f10027c;
                        f11 = (kotlin.jvm.internal.F) c1583k.f10026b;
                        aVar2 = (Zj.a) c1583k.f10025a;
                        try {
                            p020ai.r.b(obj);
                            t9 = obj2;
                            f11.f62969a = t9;
                            Object obj3 = f11.f62969a;
                            aVar2.b(null);
                            return obj3;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar2.b(null);
                            throw th;
                        }
                    }
                    c1585m = (C1585m) c1583k.f10027c;
                    f11 = (kotlin.jvm.internal.F) c1583k.f10026b;
                    aVar3 = (Zj.a) c1583k.f10025a;
                    try {
                        p020ai.r.b(obj);
                        if (!kotlin.jvm.internal.l.c(obj, f11.f62969a)) {
                            c1583k.f10025a = aVar3;
                            c1583k.f10026b = f11;
                            c1583k.f10027c = obj;
                            c1583k.f10032h = 3;
                            if (c1585m.j(obj, false, c1583k) != aVar4) {
                                t9 = obj;
                                aVar2 = aVar3;
                                f11.f62969a = t9;
                            }
                            return aVar4;
                        }
                        aVar2 = aVar3;
                        Object obj4 = f11.f62969a;
                        aVar2.b(null);
                        return obj4;
                    } catch (Throwable th3) {
                        th = th3;
                        aVar2 = aVar3;
                        aVar2.b(null);
                        throw th;
                    }
                }
                c1585m = c1583k.f10029e;
                kotlin.jvm.internal.F<Object> f12 = c1583k.f10028d;
                b10 = (kotlin.jvm.internal.B) c1583k.f10027c;
                Zj.a aVar5 = (Zj.a) c1583k.f10026b;
                p308oi.p pVar2 = (p308oi.p) c1583k.f10025a;
                p020ai.r.b(obj);
                f10 = f12;
                pVar = pVar2;
                aVar = aVar5;
                if (b10.f62965a) {
                    throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                }
                Object obj5 = f10.f62969a;
                c1583k.f10025a = aVar;
                c1583k.f10026b = f10;
                c1583k.f10027c = c1585m;
                c1583k.f10028d = null;
                c1583k.f10029e = null;
                c1583k.f10032h = 2;
                Object objInvoke = pVar.invoke(obj5, c1583k);
                if (objInvoke != aVar4) {
                    aVar3 = aVar;
                    obj = objInvoke;
                    f11 = f10;
                    if (!kotlin.jvm.internal.l.c(obj, f11.f62969a)) {
                        c1583k.f10025a = aVar3;
                        c1583k.f10026b = f11;
                        c1583k.f10027c = obj;
                        c1583k.f10032h = 3;
                        if (c1585m.j(obj, false, c1583k) != aVar4) {
                            t9 = obj;
                            aVar2 = aVar3;
                            f11.f62969a = t9;
                        }
                    } else {
                        aVar2 = aVar3;
                    }
                    Object obj6 = f11.f62969a;
                    aVar2.b(null);
                    return obj6;
                }
                return aVar4;
            } catch (Throwable th4) {
                th = th4;
                aVar2 = aVar;
                aVar2.b(null);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1584l(C1585m<Object> c1585m, C1585m<Object>.a aVar, Continuation<? super C1584l> continuation) {
        super(1, continuation);
        this.f10041h = c1585m;
        this.f10042j = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C1584l(this.f10041h, this.f10042j, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super C1576d<Object>> continuation) {
        return ((C1584l) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x00a0->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws C1574b {
        Zj.a aVarA;
        kotlin.jvm.internal.B b10;
        kotlin.jvm.internal.F f10;
        kotlin.jvm.internal.F f11;
        Zj.a aVar;
        Iterator it;
        Zj.a aVar2;
        kotlin.jvm.internal.B b11;
        kotlin.jvm.internal.F f12;
        a aVar3;
        kotlin.jvm.internal.F f13;
        kotlin.jvm.internal.B b12;
        p308oi.p pVar;
        Object obj2;
        int iHashCode;
        Integer version;
        Object obj3;
        int i10;
        p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = this.f10040g;
        C1585m<Object>.a aVar5 = this.f10042j;
        C1585m<Object> c1585m = this.f10041h;
        if (i11 == 0) {
            p020ai.r.b(obj);
            aVarA = Zj.d.a();
            b10 = new kotlin.jvm.internal.B();
            f10 = new kotlin.jvm.internal.F();
            this.f10034a = aVarA;
            this.f10035b = b10;
            this.f10036c = f10;
            this.f10037d = f10;
            this.f10040g = 1;
            obj = C1585m.f(c1585m, true, this);
            if (obj != aVar4) {
                f11 = f10;
            }
            return aVar4;
        }
        if (i11 == 1) {
            f10 = (kotlin.jvm.internal.F) this.f10037d;
            f11 = (kotlin.jvm.internal.F) this.f10036c;
            b10 = (kotlin.jvm.internal.B) this.f10035b;
            aVarA = (Zj.a) this.f10034a;
            p020ai.r.b(obj);
        } else {
            if (i11 == 2) {
                it = this.f10038e;
                aVar3 = (a) this.f10037d;
                f12 = (kotlin.jvm.internal.F) this.f10036c;
                b11 = (kotlin.jvm.internal.B) this.f10035b;
                aVar2 = (Zj.a) this.f10034a;
                p020ai.r.b(obj);
                while (it.hasNext()) {
                    pVar = (p308oi.p) it.next();
                    this.f10034a = aVar2;
                    this.f10035b = b11;
                    this.f10036c = f12;
                    this.f10037d = aVar3;
                    this.f10038e = it;
                    this.f10040g = 2;
                    if (pVar.invoke(aVar3, this) == aVar4) {
                        return aVar4;
                    }
                }
                f11 = f12;
                b10 = b11;
                aVar = aVar2;
                aVar5.f10058c = null;
                this.f10034a = b10;
                this.f10035b = f11;
                this.f10036c = aVar;
                this.f10037d = null;
                this.f10038e = null;
                this.f10040g = 3;
                if (aVar.a(this) != aVar4) {
                    f13 = f11;
                    b12 = b10;
                    b12.f62965a = true;
                    Unit unit = Unit.f62964a;
                    aVar.b(null);
                    obj2 = f13.f62969a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    Y yG = c1585m.g();
                    this.f10034a = obj2;
                    this.f10035b = null;
                    this.f10036c = null;
                    this.f10039f = iHashCode;
                    this.f10040g = 4;
                    version = yG.getVersion();
                    if (version != aVar4) {
                        obj = version;
                        obj3 = obj2;
                        i10 = iHashCode;
                    }
                }
                return aVar4;
            }
            if (i11 == 3) {
                aVar = (Zj.a) this.f10036c;
                f13 = (kotlin.jvm.internal.F) this.f10035b;
                b12 = (kotlin.jvm.internal.B) this.f10034a;
                p020ai.r.b(obj);
                try {
                    b12.f62965a = true;
                    Unit unit2 = Unit.f62964a;
                    aVar.b(null);
                    obj2 = f13.f62969a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    Y yG2 = c1585m.g();
                    this.f10034a = obj2;
                    this.f10035b = null;
                    this.f10036c = null;
                    this.f10039f = iHashCode;
                    this.f10040g = 4;
                    version = yG2.getVersion();
                    if (version != aVar4) {
                        obj = version;
                        obj3 = obj2;
                        i10 = iHashCode;
                    }
                    return aVar4;
                } catch (Throwable th2) {
                    aVar.b(null);
                    throw th2;
                }
            }
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.f10039f;
            obj3 = this.f10034a;
            p020ai.r.b(obj);
        }
        return new C1576d(i10, ((Number) obj).intValue(), obj3);
        f10.f62969a = ((C1576d) obj).f9980b;
        a aVar6 = new a(aVarA, b10, f11, c1585m);
        List<? extends p308oi.p<? super X<Object>, ? super Continuation<? super Unit>, ? extends Object>> list = aVar5.f10058c;
        if (list != null) {
            it = list.iterator();
            aVar2 = aVarA;
            b11 = b10;
            f12 = f11;
            aVar3 = aVar6;
            while (it.hasNext()) {
                pVar = (p308oi.p) it.next();
                this.f10034a = aVar2;
                this.f10035b = b11;
                this.f10036c = f12;
                this.f10037d = aVar3;
                this.f10038e = it;
                this.f10040g = 2;
                if (pVar.invoke(aVar3, this) == aVar4) {
                    return aVar4;
                }
            }
            f11 = f12;
            b10 = b11;
            aVar = aVar2;
        } else {
            aVar = aVarA;
        }
        aVar5.f10058c = null;
        this.f10034a = b10;
        this.f10035b = f11;
        this.f10036c = aVar;
        this.f10037d = null;
        this.f10038e = null;
        this.f10040g = 3;
        if (aVar.a(this) != aVar4) {
            f13 = f11;
            b12 = b10;
            b12.f62965a = true;
            Unit unit3 = Unit.f62964a;
            aVar.b(null);
            obj2 = f13.f62969a;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            Y yG3 = c1585m.g();
            this.f10034a = obj2;
            this.f10035b = null;
            this.f10036c = null;
            this.f10039f = iHashCode;
            this.f10040g = 4;
            version = yG3.getVersion();
            if (version != aVar4) {
                obj = version;
                obj3 = obj2;
                i10 = iHashCode;
                return new C1576d(i10, ((Number) obj).intValue(), obj3);
            }
        }
        return aVar4;
    }
}
