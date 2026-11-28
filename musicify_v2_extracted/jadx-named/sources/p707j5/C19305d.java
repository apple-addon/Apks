package p707j5;

import ai.C8541r;
import androidx.room.AbstractC9504w;
import androidx.room.C9491j;
import androidx.room.InterfaceC9463F;
import androidx.room.InterfaceC9464G;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p634f5.InterfaceC18405n;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", m24904f = "DBUtil.android.kt", m24905l = {56, 57, 59, 60}, m24906m = "invokeSuspend")
public final class C19305d extends AbstractC18781i implements InterfaceC21237p<InterfaceC9464G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC9464G.a f61753a;

    /* JADX INFO: renamed from: b */
    public int f61754b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f61755c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f61756d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f61757e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC9504w f61758f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l f61759g;

    /* JADX INFO: renamed from: j5.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", m24904f = "DBUtil.android.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC9463F<Object>, Continuation<Object>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f61760a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l f61761b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC21233l interfaceC21233l, Continuation continuation) {
            super(2, continuation);
            this.f61761b = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f61761b, continuation);
            aVar.f61760a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC9463F<Object> interfaceC9463F, Continuation<Object> continuation) {
            return ((a) create(interfaceC9463F, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC9463F interfaceC9463F = (InterfaceC9463F) this.f61760a;
            C19981l.m26523e(interfaceC9463F, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
            return this.f61761b.invoke(((InterfaceC18405n) interfaceC9463F).mo24564d());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19305d(AbstractC9504w abstractC9504w, Continuation continuation, InterfaceC21233l interfaceC21233l, boolean z10, boolean z11) {
        super(2, continuation);
        this.f61756d = z10;
        this.f61757e = z11;
        this.f61758f = abstractC9504w;
        this.f61759g = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19305d c19305d = new C19305d(this.f61758f, continuation, this.f61759g, this.f61756d, this.f61757e);
        c19305d.f61755c = obj;
        return c19305d;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC9464G interfaceC9464G, Continuation<Object> continuation) {
        return ((C19305d) create(interfaceC9464G, continuation)).invokeSuspend(Unit.f64582a);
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
        int i10 = this.f61754b;
        InterfaceC21233l interfaceC21233l = this.f61759g;
        AbstractC9504w abstractC9504w = this.f61758f;
        boolean z10 = this.f61757e;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC9464G interfaceC9464G4 = (InterfaceC9464G) this.f61755c;
            if (!this.f61756d) {
                C19981l.m26523e(interfaceC9464G4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return interfaceC21233l.invoke(((InterfaceC18405n) interfaceC9464G4).mo24564d());
            }
            aVar = z10 ? InterfaceC9464G.a.DEFERRED : InterfaceC9464G.a.IMMEDIATE;
            if (z10) {
                InterfaceC9464G.a aVar3 = aVar;
                interfaceC9464G = interfaceC9464G4;
                aVar2 = aVar3;
                a aVar4 = new a(interfaceC21233l, null);
                this.f61755c = interfaceC9464G;
                this.f61753a = null;
                this.f61754b = 3;
                obj = interfaceC9464G.mo13813a(aVar2, aVar4, this);
                if (obj != enumC18475a) {
                    if (z10) {
                        return obj;
                    }
                    this.f61755c = obj;
                    this.f61754b = 4;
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
                this.f61755c = interfaceC9464G4;
                this.f61753a = aVar;
                this.f61754b = 1;
                Object objMo13814b2 = interfaceC9464G4.mo13814b(this);
                if (objMo13814b2 != enumC18475a) {
                    interfaceC9464G2 = interfaceC9464G4;
                    obj = objMo13814b2;
                }
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            aVar = this.f61753a;
            interfaceC9464G2 = (InterfaceC9464G) this.f61755c;
            C8541r.m11034b(obj);
        } else {
            if (i10 == 2) {
                aVar = this.f61753a;
                interfaceC9464G3 = (InterfaceC9464G) this.f61755c;
                C8541r.m11034b(obj);
                aVar2 = aVar;
                interfaceC9464G = interfaceC9464G3;
                a aVar5 = new a(interfaceC21233l, null);
                this.f61755c = interfaceC9464G;
                this.f61753a = null;
                this.f61754b = 3;
                obj = interfaceC9464G.mo13813a(aVar2, aVar5, this);
                if (obj != enumC18475a) {
                    if (z10) {
                        return obj;
                    }
                    this.f61755c = obj;
                    this.f61754b = 4;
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
                interfaceC9464G = (InterfaceC9464G) this.f61755c;
                C8541r.m11034b(obj);
                if (z10) {
                    return obj;
                }
                this.f61755c = obj;
                this.f61754b = 4;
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
            obj2 = this.f61755c;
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
            a aVar6 = new a(interfaceC21233l, null);
            this.f61755c = interfaceC9464G;
            this.f61753a = null;
            this.f61754b = 3;
            obj = interfaceC9464G.mo13813a(aVar2, aVar6, this);
            if (obj != enumC18475a) {
                if (z10) {
                    return obj;
                }
                this.f61755c = obj;
                this.f61754b = 4;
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
            this.f61755c = interfaceC9464G2;
            this.f61753a = aVar;
            this.f61754b = 2;
            if (invalidationTracker4.m13853c(this) != enumC18475a) {
                interfaceC9464G3 = interfaceC9464G2;
                aVar2 = aVar;
                interfaceC9464G = interfaceC9464G3;
                a aVar7 = new a(interfaceC21233l, null);
                this.f61755c = interfaceC9464G;
                this.f61753a = null;
                this.f61754b = 3;
                obj = interfaceC9464G.mo13813a(aVar2, aVar7, this);
                if (obj != enumC18475a) {
                    if (z10) {
                        return obj;
                    }
                    this.f61755c = obj;
                    this.f61754b = 4;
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
