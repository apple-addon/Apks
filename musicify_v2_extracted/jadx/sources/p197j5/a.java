package p197j5;

import Nj.G;
import androidx.room.C2976j;
import androidx.room.F;
import androidx.room.w;
import com.apple.android.music.playback.BR;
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
@e(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", f = "DBUtil.android.kt", l = {BR.isPlayerVisible}, m = "invokeSuspend")
public final class a extends i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f60158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f60159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f60160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<p295o5.a, Object> f60161e;

    /* JADX INFO: renamed from: j5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60}, m = "invokeSuspend")
    public static final class C0717a extends i implements p<androidx.room.G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.room.G.a f60162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f60163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f60164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f60165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f60166e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ w f60167f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ l f60168g;

        /* JADX INFO: renamed from: j5.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {}, m = "invokeSuspend")
        public static final class C0718a extends i implements p<F<Object>, Continuation<Object>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f60169a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ l f60170b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0718a(l lVar, Continuation continuation) {
                super(2, continuation);
                this.f60170b = lVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0718a c0718a = new C0718a(this.f60170b, continuation);
                c0718a.f60169a = obj;
                return c0718a;
            }

            @Override // p308oi.p
            public final Object invoke(F<Object> f10, Continuation<Object> continuation) {
                return ((C0718a) create(f10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                F f10 = (F) this.f60169a;
                kotlin.jvm.internal.l.e(f10, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.f60170b.invoke(((n) f10).d());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0717a(w wVar, Continuation continuation, l lVar, boolean z10, boolean z11) {
            super(2, continuation);
            this.f60165d = z10;
            this.f60166e = z11;
            this.f60167f = wVar;
            this.f60168g = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0717a c0717a = new C0717a(this.f60167f, continuation, this.f60168g, this.f60165d, this.f60166e);
            c0717a.f60164c = obj;
            return c0717a;
        }

        @Override // p308oi.p
        public final Object invoke(androidx.room.G g10, Continuation<Object> continuation) {
            return ((C0717a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
            androidx.room.G.a aVar;
            androidx.room.G g10;
            androidx.room.G.a aVar2;
            androidx.room.G g11;
            androidx.room.G g12;
            Object objB;
            Object obj2;
            p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60163b;
            l lVar = this.f60168g;
            w wVar = this.f60167f;
            boolean z10 = this.f60166e;
            if (i10 == 0) {
                r.b(obj);
                androidx.room.G g13 = (androidx.room.G) this.f60164c;
                if (!this.f60165d) {
                    kotlin.jvm.internal.l.e(g13, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return lVar.invoke(((n) g13).d());
                }
                aVar = z10 ? androidx.room.G.a.DEFERRED : androidx.room.G.a.IMMEDIATE;
                if (z10) {
                    androidx.room.G.a aVar4 = aVar;
                    g10 = g13;
                    aVar2 = aVar4;
                    C0718a c0718a = new C0718a(lVar, null);
                    this.f60164c = g10;
                    this.f60162a = null;
                    this.f60163b = 3;
                    obj = g10.a(aVar2, c0718a, this);
                    if (obj != aVar3) {
                        if (z10) {
                            return obj;
                        }
                        this.f60164c = obj;
                        this.f60163b = 4;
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
                    this.f60164c = g13;
                    this.f60162a = aVar;
                    this.f60163b = 1;
                    Object objB2 = g13.b(this);
                    if (objB2 != aVar3) {
                        g11 = g13;
                        obj = objB2;
                    }
                }
                return aVar3;
            }
            if (i10 == 1) {
                aVar = this.f60162a;
                g11 = (androidx.room.G) this.f60164c;
                r.b(obj);
            } else {
                if (i10 == 2) {
                    aVar = this.f60162a;
                    g12 = (androidx.room.G) this.f60164c;
                    r.b(obj);
                    aVar2 = aVar;
                    g10 = g12;
                    C0718a c0718a2 = new C0718a(lVar, null);
                    this.f60164c = g10;
                    this.f60162a = null;
                    this.f60163b = 3;
                    obj = g10.a(aVar2, c0718a2, this);
                    if (obj != aVar3) {
                        if (z10) {
                            return obj;
                        }
                        this.f60164c = obj;
                        this.f60163b = 4;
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
                    g10 = (androidx.room.G) this.f60164c;
                    r.b(obj);
                    if (z10) {
                        return obj;
                    }
                    this.f60164c = obj;
                    this.f60163b = 4;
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
                obj2 = this.f60164c;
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
                C0718a c0718a3 = new C0718a(lVar, null);
                this.f60164c = g10;
                this.f60162a = null;
                this.f60163b = 3;
                obj = g10.a(aVar2, c0718a3, this);
                if (obj != aVar3) {
                    if (z10) {
                        return obj;
                    }
                    this.f60164c = obj;
                    this.f60163b = 4;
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
                this.f60164c = g11;
                this.f60162a = aVar;
                this.f60163b = 2;
                if (invalidationTracker4.c(this) != aVar3) {
                    g12 = g11;
                    aVar2 = aVar;
                    g10 = g12;
                    C0718a c0718a4 = new C0718a(lVar, null);
                    this.f60164c = g10;
                    this.f60162a = null;
                    this.f60163b = 3;
                    obj = g10.a(aVar2, c0718a4, this);
                    if (obj != aVar3) {
                        if (z10) {
                            return obj;
                        }
                        this.f60164c = obj;
                        this.f60163b = 4;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(w wVar, Continuation continuation, l lVar, boolean z10, boolean z11) {
        super(2, continuation);
        this.f60158b = wVar;
        this.f60159c = z10;
        this.f60160d = z11;
        this.f60161e = lVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.f60158b, continuation, this.f60161e, this.f60159c, this.f60160d);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f60157a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        l<p295o5.a, Object> lVar = this.f60161e;
        boolean z10 = this.f60160d;
        boolean z11 = this.f60159c;
        w wVar = this.f60158b;
        C0717a c0717a = new C0717a(wVar, null, lVar, z10, z11);
        this.f60157a = 1;
        Object objUseConnection$room_runtime_release = wVar.useConnection$room_runtime_release(z11, c0717a, this);
        return objUseConnection$room_runtime_release == aVar ? aVar : objUseConnection$room_runtime_release;
    }
}
