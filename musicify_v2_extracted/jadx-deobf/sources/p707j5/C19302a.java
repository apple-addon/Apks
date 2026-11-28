package p707j5;

import ai.C8541r;
import androidx.room.AbstractC9504w;
import androidx.room.C9491j;
import androidx.room.InterfaceC9463F;
import androidx.room.InterfaceC9464G;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p634f5.InterfaceC18405n;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", m24904f = "DBUtil.android.kt", m24905l = {C13449BR.isPlayerVisible}, m24906m = "invokeSuspend")
public final class C19302a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61728a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9504w f61729b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f61730c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f61731d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<InterfaceC21050a, Object> f61732e;

    /* JADX INFO: renamed from: j5.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1", m24904f = "DBUtil.android.kt", m24905l = {56, 57, 59, 60}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC9464G, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC9464G.a f61733a;

        /* JADX INFO: renamed from: b */
        public int f61734b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f61735c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f61736d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f61737e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AbstractC9504w f61738f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC21233l f61739g;

        /* JADX INFO: renamed from: j5.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1$1", m24904f = "DBUtil.android.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class C26229a extends AbstractC18781i implements InterfaceC21237p<InterfaceC9463F<Object>, Continuation<Object>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ Object f61740a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC21233l f61741b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26229a(InterfaceC21233l interfaceC21233l, Continuation continuation) {
                super(2, continuation);
                this.f61741b = interfaceC21233l;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C26229a c26229a = new C26229a(this.f61741b, continuation);
                c26229a.f61740a = obj;
                return c26229a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC9463F<Object> interfaceC9463F, Continuation<Object> continuation) {
                return ((C26229a) create(interfaceC9463F, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                InterfaceC9463F interfaceC9463F = (InterfaceC9463F) this.f61740a;
                C19981l.m26523e(interfaceC9463F, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.f61741b.invoke(((InterfaceC18405n) interfaceC9463F).mo24564d());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC9504w abstractC9504w, Continuation continuation, InterfaceC21233l interfaceC21233l, boolean z10, boolean z11) {
            super(2, continuation);
            this.f61736d = z10;
            this.f61737e = z11;
            this.f61738f = abstractC9504w;
            this.f61739g = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f61738f, continuation, this.f61739g, this.f61736d, this.f61737e);
            aVar.f61735c = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC9464G interfaceC9464G, Continuation<Object> continuation) {
            return ((a) create(interfaceC9464G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x009e A[DONT_INVERT, PHI: r1 r11
          0x009e: PHI (r1v11 androidx.room.G) = (r1v8 androidx.room.G), (r1v16 androidx.room.G) binds: [B:34:0x009b, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x009e: PHI (r11v15 java.lang.Object) = (r11v13 java.lang.Object), (r11v0 java.lang.Object) binds: [B:34:0x009b, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:45:0x00c4 A[RETURN] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC9464G.a aVar;
            InterfaceC9464G interfaceC9464G;
            InterfaceC9464G.a aVar2;
            InterfaceC9464G interfaceC9464G2;
            InterfaceC9464G interfaceC9464G3;
            Object objMo13814b;
            Object obj2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f61734b;
            InterfaceC21233l interfaceC21233l = this.f61739g;
            AbstractC9504w abstractC9504w = this.f61738f;
            boolean z10 = this.f61737e;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC9464G interfaceC9464G4 = (InterfaceC9464G) this.f61735c;
                if (!this.f61736d) {
                    C19981l.m26523e(interfaceC9464G4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return interfaceC21233l.invoke(((InterfaceC18405n) interfaceC9464G4).mo24564d());
                }
                aVar = z10 ? InterfaceC9464G.a.DEFERRED : InterfaceC9464G.a.IMMEDIATE;
                if (z10) {
                    InterfaceC9464G.a aVar3 = aVar;
                    interfaceC9464G = interfaceC9464G4;
                    aVar2 = aVar3;
                    C26229a c26229a = new C26229a(interfaceC21233l, null);
                    this.f61735c = interfaceC9464G;
                    this.f61733a = null;
                    this.f61734b = 3;
                    obj = interfaceC9464G.mo13813a(aVar2, c26229a, this);
                    if (obj != enumC18475a) {
                        if (z10) {
                            return obj;
                        }
                        this.f61735c = obj;
                        this.f61734b = 4;
                        objMo13814b = interfaceC9464G.mo13814b(this);
                        if (objMo13814b != enumC18475a) {
                            Object obj3 = obj;
                            obj = objMo13814b;
                            obj2 = obj3;
                            if (!((Boolean) obj).booleanValue()) {
                                C9491j invalidationTracker = abstractC9504w.getInvalidationTracker();
                                invalidationTracker.f34268c.m13820e(invalidationTracker.f34271f, invalidationTracker.f34272g);
                            }
                            return obj2;
                        }
                    }
                } else {
                    this.f61735c = interfaceC9464G4;
                    this.f61733a = aVar;
                    this.f61734b = 1;
                    Object objMo13814b2 = interfaceC9464G4.mo13814b(this);
                    if (objMo13814b2 != enumC18475a) {
                        interfaceC9464G2 = interfaceC9464G4;
                        obj = objMo13814b2;
                    }
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                aVar = this.f61733a;
                interfaceC9464G2 = (InterfaceC9464G) this.f61735c;
                C8541r.m11034b(obj);
            } else {
                if (i10 == 2) {
                    aVar = this.f61733a;
                    interfaceC9464G3 = (InterfaceC9464G) this.f61735c;
                    C8541r.m11034b(obj);
                    aVar2 = aVar;
                    interfaceC9464G = interfaceC9464G3;
                    C26229a c26229a2 = new C26229a(interfaceC21233l, null);
                    this.f61735c = interfaceC9464G;
                    this.f61733a = null;
                    this.f61734b = 3;
                    obj = interfaceC9464G.mo13813a(aVar2, c26229a2, this);
                    if (obj != enumC18475a) {
                        if (z10) {
                            return obj;
                        }
                        this.f61735c = obj;
                        this.f61734b = 4;
                        objMo13814b = interfaceC9464G.mo13814b(this);
                        if (objMo13814b != enumC18475a) {
                            Object obj4 = obj;
                            obj = objMo13814b;
                            obj2 = obj4;
                        }
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    interfaceC9464G = (InterfaceC9464G) this.f61735c;
                    C8541r.m11034b(obj);
                    if (z10) {
                        return obj;
                    }
                    this.f61735c = obj;
                    this.f61734b = 4;
                    objMo13814b = interfaceC9464G.mo13814b(this);
                    if (objMo13814b != enumC18475a) {
                        Object obj5 = obj;
                        obj = objMo13814b;
                        obj2 = obj5;
                    }
                    return enumC18475a;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f61735c;
                C8541r.m11034b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                C9491j invalidationTracker2 = abstractC9504w.getInvalidationTracker();
                invalidationTracker2.f34268c.m13820e(invalidationTracker2.f34271f, invalidationTracker2.f34272g);
            }
            return obj2;
            if (((Boolean) obj).booleanValue()) {
                aVar2 = aVar;
                interfaceC9464G = interfaceC9464G2;
                C26229a c26229a3 = new C26229a(interfaceC21233l, null);
                this.f61735c = interfaceC9464G;
                this.f61733a = null;
                this.f61734b = 3;
                obj = interfaceC9464G.mo13813a(aVar2, c26229a3, this);
                if (obj != enumC18475a) {
                    if (z10) {
                        return obj;
                    }
                    this.f61735c = obj;
                    this.f61734b = 4;
                    objMo13814b = interfaceC9464G.mo13814b(this);
                    if (objMo13814b != enumC18475a) {
                        Object obj6 = obj;
                        obj = objMo13814b;
                        obj2 = obj6;
                        if (!((Boolean) obj).booleanValue()) {
                            C9491j invalidationTracker3 = abstractC9504w.getInvalidationTracker();
                            invalidationTracker3.f34268c.m13820e(invalidationTracker3.f34271f, invalidationTracker3.f34272g);
                        }
                        return obj2;
                    }
                }
            } else {
                C9491j invalidationTracker4 = abstractC9504w.getInvalidationTracker();
                this.f61735c = interfaceC9464G2;
                this.f61733a = aVar;
                this.f61734b = 2;
                if (invalidationTracker4.m13853c(this) != enumC18475a) {
                    interfaceC9464G3 = interfaceC9464G2;
                    aVar2 = aVar;
                    interfaceC9464G = interfaceC9464G3;
                    C26229a c26229a4 = new C26229a(interfaceC21233l, null);
                    this.f61735c = interfaceC9464G;
                    this.f61733a = null;
                    this.f61734b = 3;
                    obj = interfaceC9464G.mo13813a(aVar2, c26229a4, this);
                    if (obj != enumC18475a) {
                        if (z10) {
                            return obj;
                        }
                        this.f61735c = obj;
                        this.f61734b = 4;
                        objMo13814b = interfaceC9464G.mo13814b(this);
                        if (objMo13814b != enumC18475a) {
                            Object obj7 = obj;
                            obj = objMo13814b;
                            obj2 = obj7;
                            if (!((Boolean) obj).booleanValue()) {
                                C9491j invalidationTracker5 = abstractC9504w.getInvalidationTracker();
                                invalidationTracker5.f34268c.m13820e(invalidationTracker5.f34271f, invalidationTracker5.f34272g);
                            }
                            return obj2;
                        }
                    }
                }
            }
            return enumC18475a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19302a(AbstractC9504w abstractC9504w, Continuation continuation, InterfaceC21233l interfaceC21233l, boolean z10, boolean z11) {
        super(2, continuation);
        this.f61729b = abstractC9504w;
        this.f61730c = z10;
        this.f61731d = z11;
        this.f61732e = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19302a(this.f61729b, continuation, this.f61732e, this.f61730c, this.f61731d);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C19302a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61728a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        InterfaceC21233l<InterfaceC21050a, Object> interfaceC21233l = this.f61732e;
        boolean z10 = this.f61731d;
        boolean z11 = this.f61730c;
        AbstractC9504w abstractC9504w = this.f61729b;
        a aVar = new a(abstractC9504w, null, interfaceC21233l, z10, z11);
        this.f61728a = 1;
        Object objUseConnection$room_runtime_release = abstractC9504w.useConnection$room_runtime_release(z11, aVar, this);
        return objUseConnection$room_runtime_release == enumC18475a ? enumC18475a : objUseConnection$room_runtime_release;
    }
}
