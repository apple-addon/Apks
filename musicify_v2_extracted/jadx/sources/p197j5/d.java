package p197j5;

import androidx.room.C2976j;
import androidx.room.F;
import androidx.room.G;
import androidx.room.w;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p116f5.n;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60}, m = "invokeSuspend")
public final class d extends i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public G.a f60182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f60183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f60184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f60185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f60186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f60187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f60188g;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<F<Object>, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l f60190b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l lVar, Continuation continuation) {
            super(2, continuation);
            this.f60190b = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f60190b, continuation);
            aVar.f60189a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(F<Object> f10, Continuation<Object> continuation) {
            return ((a) create(f10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            F f10 = (F) this.f60189a;
            kotlin.jvm.internal.l.e(f10, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
            return this.f60190b.invoke(((n) f10).d());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(w wVar, Continuation continuation, l lVar, boolean z10, boolean z11) {
        super(2, continuation);
        this.f60185d = z10;
        this.f60186e = z11;
        this.f60187f = wVar;
        this.f60188g = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        d dVar = new d(this.f60187f, continuation, this.f60188g, this.f60185d, this.f60186e);
        dVar.f60184c = obj;
        return dVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009e A[DONT_INVERT, PHI: r1 r11
      0x009e: PHI (r1v11 androidx.room.G) = (r1v8 androidx.room.G), (r1v16 androidx.room.G) binds: [B:34:0x009b, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r11v15 java.lang.Object) = (r11v13 java.lang.Object), (r11v0 java.lang.Object) binds: [B:34:0x009b, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4 A[RETURN] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        G.a aVar;
        G g10;
        G.a aVar2;
        G g11;
        G g12;
        Object objB;
        Object obj2;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f60183b;
        l lVar = this.f60188g;
        w wVar = this.f60187f;
        boolean z10 = this.f60186e;
        if (i10 == 0) {
            r.b(obj);
            G g13 = (G) this.f60184c;
            if (!this.f60185d) {
                kotlin.jvm.internal.l.e(g13, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return lVar.invoke(((n) g13).d());
            }
            aVar = z10 ? G.a.DEFERRED : G.a.IMMEDIATE;
            if (z10) {
                G.a aVar4 = aVar;
                g10 = g13;
                aVar2 = aVar4;
                a aVar5 = new a(lVar, null);
                this.f60184c = g10;
                this.f60182a = null;
                this.f60183b = 3;
                obj = g10.a(aVar2, aVar5, this);
                if (obj != aVar3) {
                    if (z10) {
                        return obj;
                    }
                    this.f60184c = obj;
                    this.f60183b = 4;
                    objB = g10.b(this);
                    if (objB != aVar3) {
                        Object obj3 = obj;
                        obj = objB;
                        obj2 = obj3;
                        if (!((Boolean) obj).booleanValue()) {
                            C2976j invalidationTracker = wVar.getInvalidationTracker();
                            invalidationTracker.f33753c.e(invalidationTracker.f33756f, invalidationTracker.f33757g);
                        }
                        return obj2;
                    }
                }
            } else {
                this.f60184c = g13;
                this.f60182a = aVar;
                this.f60183b = 1;
                Object objB2 = g13.b(this);
                if (objB2 != aVar3) {
                    g11 = g13;
                    obj = objB2;
                }
            }
            return aVar3;
        }
        if (i10 == 1) {
            aVar = this.f60182a;
            g11 = (G) this.f60184c;
            r.b(obj);
        } else {
            if (i10 == 2) {
                aVar = this.f60182a;
                g12 = (G) this.f60184c;
                r.b(obj);
                aVar2 = aVar;
                g10 = g12;
                a aVar6 = new a(lVar, null);
                this.f60184c = g10;
                this.f60182a = null;
                this.f60183b = 3;
                obj = g10.a(aVar2, aVar6, this);
                if (obj != aVar3) {
                    if (z10) {
                        return obj;
                    }
                    this.f60184c = obj;
                    this.f60183b = 4;
                    objB = g10.b(this);
                    if (objB != aVar3) {
                        Object obj4 = obj;
                        obj = objB;
                        obj2 = obj4;
                    }
                }
                return aVar3;
            }
            if (i10 == 3) {
                g10 = (G) this.f60184c;
                r.b(obj);
                if (z10) {
                    return obj;
                }
                this.f60184c = obj;
                this.f60183b = 4;
                objB = g10.b(this);
                if (objB != aVar3) {
                    Object obj5 = obj;
                    obj = objB;
                    obj2 = obj5;
                }
                return aVar3;
            }
            if (i10 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f60184c;
            r.b(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            C2976j invalidationTracker2 = wVar.getInvalidationTracker();
            invalidationTracker2.f33753c.e(invalidationTracker2.f33756f, invalidationTracker2.f33757g);
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            aVar2 = aVar;
            g10 = g11;
            a aVar7 = new a(lVar, null);
            this.f60184c = g10;
            this.f60182a = null;
            this.f60183b = 3;
            obj = g10.a(aVar2, aVar7, this);
            if (obj != aVar3) {
                if (z10) {
                    return obj;
                }
                this.f60184c = obj;
                this.f60183b = 4;
                objB = g10.b(this);
                if (objB != aVar3) {
                    Object obj6 = obj;
                    obj = objB;
                    obj2 = obj6;
                    if (!((Boolean) obj).booleanValue()) {
                        C2976j invalidationTracker3 = wVar.getInvalidationTracker();
                        invalidationTracker3.f33753c.e(invalidationTracker3.f33756f, invalidationTracker3.f33757g);
                    }
                    return obj2;
                }
            }
        } else {
            C2976j invalidationTracker4 = wVar.getInvalidationTracker();
            this.f60184c = g11;
            this.f60182a = aVar;
            this.f60183b = 2;
            if (invalidationTracker4.c(this) != aVar3) {
                g12 = g11;
                aVar2 = aVar;
                g10 = g12;
                a aVar8 = new a(lVar, null);
                this.f60184c = g10;
                this.f60182a = null;
                this.f60183b = 3;
                obj = g10.a(aVar2, aVar8, this);
                if (obj != aVar3) {
                    if (z10) {
                        return obj;
                    }
                    this.f60184c = obj;
                    this.f60183b = 4;
                    objB = g10.b(this);
                    if (objB != aVar3) {
                        Object obj7 = obj;
                        obj = objB;
                        obj2 = obj7;
                        if (!((Boolean) obj).booleanValue()) {
                            C2976j invalidationTracker5 = wVar.getInvalidationTracker();
                            invalidationTracker5.f33753c.e(invalidationTracker5.f33756f, invalidationTracker5.f33757g);
                        }
                        return obj2;
                    }
                }
            }
        }
        return aVar3;
    }
}
