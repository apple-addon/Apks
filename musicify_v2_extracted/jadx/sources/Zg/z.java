package Zg;

import J4.C1437n2;
import Nj.C1699g;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f28577f = Math.random();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f28578g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p229kg.f f28579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qg.g f28580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p041bh.f f28581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1437n2 f28582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p108ei.e f28583e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", f = "SessionFirelogPublisher.kt", l = {63, 64, 70}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public o f28584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public z f28585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public x f28586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p229kg.f f28587d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public v f28588e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p041bh.f f28589f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f28590g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ v f28592j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(v vVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28592j = vVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new a(this.f28592j, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x007d  */
        /* JADX WARN: Code duplicated, block: B:26:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object objA;
            o oVar;
            x xVar;
            p229kg.f fVar;
            p041bh.f fVar2;
            v sessionDetails;
            Object objB2;
            p229kg.f firebaseApp;
            p041bh.f sessionsSettings;
            p019ah.c cVar;
            EnumC2817i enumC2817i;
            p019ah.c cVar2;
            EnumC2817i enumC2817i2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f28590g;
            z zVar = z.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f28590g = 1;
                objB = z.b(zVar, this);
                if (objB != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                p020ai.r.b(obj);
                objB = obj;
            } else {
                if (i10 == 2) {
                    p020ai.r.b(obj);
                    objA = obj;
                    oVar = (o) objA;
                    xVar = x.f28575a;
                    fVar = zVar.f28579a;
                    fVar2 = zVar.f28581c;
                    p019ah.a aVar2 = p019ah.a.f29075a;
                    this.f28584a = oVar;
                    this.f28585b = zVar;
                    this.f28586c = xVar;
                    this.f28587d = fVar;
                    sessionDetails = this.f28592j;
                    this.f28588e = sessionDetails;
                    this.f28589f = fVar2;
                    this.f28590g = 3;
                    objB2 = aVar2.b(this);
                    if (objB2 != aVar) {
                        firebaseApp = fVar;
                        sessionsSettings = fVar2;
                    }
                    return aVar;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sessionsSettings = this.f28589f;
                v vVar = this.f28588e;
                firebaseApp = this.f28587d;
                xVar = this.f28586c;
                zVar = this.f28585b;
                o oVar2 = this.f28584a;
                p020ai.r.b(obj);
                sessionDetails = vVar;
                oVar = oVar2;
                objB2 = obj;
            }
            Map subscribers = (Map) objB2;
            String str = oVar.f28534a;
            xVar.getClass();
            kotlin.jvm.internal.l.g(firebaseApp, "firebaseApp");
            kotlin.jvm.internal.l.g(sessionDetails, "sessionDetails");
            kotlin.jvm.internal.l.g(sessionsSettings, "sessionsSettings");
            kotlin.jvm.internal.l.g(subscribers, "subscribers");
            String firebaseAuthenticationToken = oVar.f28535b;
            kotlin.jvm.internal.l.g(firebaseAuthenticationToken, "firebaseAuthenticationToken");
            EnumC2819k enumC2819k = EnumC2819k.SESSION_START;
            cVar = (p019ah.c) subscribers.get(ah.c.a.PERFORMANCE);
            if (cVar == null) {
                enumC2817i = EnumC2817i.COLLECTION_SDK_NOT_INSTALLED;
            } else if (cVar.a()) {
                enumC2817i = EnumC2817i.COLLECTION_ENABLED;
            } else {
                enumC2817i = EnumC2817i.COLLECTION_DISABLED;
            }
            cVar2 = (p019ah.c) subscribers.get(ah.c.a.CRASHLYTICS);
            if (cVar2 == null) {
                enumC2817i2 = EnumC2817i.COLLECTION_SDK_NOT_INSTALLED;
            } else if (cVar2.a()) {
                enumC2817i2 = EnumC2817i.COLLECTION_ENABLED;
            } else {
                enumC2817i2 = EnumC2817i.COLLECTION_DISABLED;
            }
            w wVar = new w(enumC2819k, new D(sessionDetails.f28568a, sessionDetails.f28569b, sessionDetails.f28570c, sessionDetails.f28571d, new C2818j(enumC2817i, enumC2817i2, sessionsSettings.a()), str, firebaseAuthenticationToken), x.a(firebaseApp));
            int i11 = z.f28578g;
            zVar.getClass();
            try {
                zVar.f28582d.b(wVar);
            } catch (RuntimeException unused) {
            }
            return Unit.f62964a;
            if (((Boolean) objB).booleanValue()) {
                o.a aVar3 = o.f28533c;
                Qg.g gVar = zVar.f28580b;
                this.f28590g = 2;
                objA = aVar3.a(gVar, this);
                if (objA != aVar) {
                    oVar = (o) objA;
                    xVar = x.f28575a;
                    fVar = zVar.f28579a;
                    fVar2 = zVar.f28581c;
                    p019ah.a aVar4 = p019ah.a.f29075a;
                    this.f28584a = oVar;
                    this.f28585b = zVar;
                    this.f28586c = xVar;
                    this.f28587d = fVar;
                    sessionDetails = this.f28592j;
                    this.f28588e = sessionDetails;
                    this.f28589f = fVar2;
                    this.f28590g = 3;
                    objB2 = aVar4.b(this);
                    if (objB2 != aVar) {
                        firebaseApp = fVar;
                        sessionsSettings = fVar2;
                        Map subscribers2 = (Map) objB2;
                        String str2 = oVar.f28534a;
                        xVar.getClass();
                        kotlin.jvm.internal.l.g(firebaseApp, "firebaseApp");
                        kotlin.jvm.internal.l.g(sessionDetails, "sessionDetails");
                        kotlin.jvm.internal.l.g(sessionsSettings, "sessionsSettings");
                        kotlin.jvm.internal.l.g(subscribers2, "subscribers");
                        String firebaseAuthenticationToken2 = oVar.f28535b;
                        kotlin.jvm.internal.l.g(firebaseAuthenticationToken2, "firebaseAuthenticationToken");
                        EnumC2819k enumC2819k2 = EnumC2819k.SESSION_START;
                        cVar = (p019ah.c) subscribers2.get(ah.c.a.PERFORMANCE);
                        if (cVar == null) {
                            enumC2817i = EnumC2817i.COLLECTION_SDK_NOT_INSTALLED;
                        } else if (cVar.a()) {
                            enumC2817i = EnumC2817i.COLLECTION_ENABLED;
                        } else {
                            enumC2817i = EnumC2817i.COLLECTION_DISABLED;
                        }
                        cVar2 = (p019ah.c) subscribers2.get(ah.c.a.CRASHLYTICS);
                        if (cVar2 == null) {
                            enumC2817i2 = EnumC2817i.COLLECTION_SDK_NOT_INSTALLED;
                        } else if (cVar2.a()) {
                            enumC2817i2 = EnumC2817i.COLLECTION_ENABLED;
                        } else {
                            enumC2817i2 = EnumC2817i.COLLECTION_DISABLED;
                        }
                        w wVar2 = new w(enumC2819k2, new D(sessionDetails.f28568a, sessionDetails.f28569b, sessionDetails.f28570c, sessionDetails.f28571d, new C2818j(enumC2817i, enumC2817i2, sessionsSettings.a()), str2, firebaseAuthenticationToken2), x.a(firebaseApp));
                        int i12 = z.f28578g;
                        zVar.getClass();
                        zVar.f28582d.b(wVar2);
                    }
                }
                return aVar;
            }
            return Unit.f62964a;
        }
    }

    public z(p229kg.f fVar, Qg.g gVar, p041bh.f fVar2, C1437n2 c1437n2, p108ei.e eVar) {
        this.f28579a = fVar;
        this.f28580b = gVar;
        this.f28581c = fVar2;
        this.f28582d = c1437n2;
        this.f28583e = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(z zVar, p150gi.c cVar) {
        A a10;
        zVar.getClass();
        if (cVar instanceof A) {
            a10 = (A) cVar;
            int i10 = a10.f28446d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                a10.f28446d = i10 - Integer.MIN_VALUE;
            } else {
                a10 = new A(zVar, cVar);
            }
        } else {
            a10 = new A(zVar, cVar);
        }
        Object obj = a10.f28444b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = a10.f28446d;
        boolean zBooleanValue = true;
        if (i11 == 0) {
            p020ai.r.b(obj);
            a10.f28443a = zVar;
            a10.f28446d = 1;
            if (zVar.f28581c.b(a10) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zVar = a10.f28443a;
            p020ai.r.b(obj);
        }
        p041bh.f fVar = zVar.f28581c;
        Boolean boolB = fVar.f36183a.b();
        if (boolB != null) {
            zBooleanValue = boolB.booleanValue();
        } else {
            Boolean boolA = fVar.f36184b.a();
            if (boolA != null) {
                zBooleanValue = boolA.booleanValue();
            }
        }
        if (zBooleanValue) {
            return f28577f <= zVar.f28581c.a() ? Boolean.TRUE : Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    @Override // Zg.y
    public final void a(v vVar) {
        C1699g.c(Nj.H.a(this.f28583e), null, null, new a(vVar, null), 3);
    }
}
