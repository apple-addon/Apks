package Zg;

import Nj.C1699g;
import android.app.Application;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Zg.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2820l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p229kg.f f28522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p041bh.f f28523b;

    /* JADX INFO: renamed from: Zg.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.FirebaseSessions$1", f = "FirebaseSessions.kt", l = {45, 49}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28524a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p108ei.e f28526c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ I f28527d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p108ei.e eVar, I i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28526c = eVar;
            this.f28527d = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C2820l.this.new a(this.f28526c, this.f28527d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
        
            if (r6.b(r5) == r0) goto L25;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f28524a
                r2 = 1
                r3 = 2
                Zg.l r4 = Zg.C2820l.this
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r6)
                goto L64
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2c
            L1e:
                p020ai.r.b(r6)
                ah.a r6 = p019ah.a.f29075a
                r5.f28524a = r2
                java.lang.Object r6 = r6.b(r5)
                if (r6 != r0) goto L2c
                goto L63
            L2c:
                java.util.Map r6 = (java.util.Map) r6
                java.util.Collection r6 = r6.values()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                boolean r1 = r6 instanceof java.util.Collection
                if (r1 == 0) goto L43
                r1 = r6
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L43
                goto Lbd
            L43:
                java.util.Iterator r6 = r6.iterator()
            L47:
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto Lbd
                java.lang.Object r1 = r6.next()
                ah.c r1 = (p019ah.c) r1
                boolean r1 = r1.a()
                if (r1 == 0) goto L47
                bh.f r6 = r4.f28523b
                r5.f28524a = r3
                java.lang.Object r6 = r6.b(r5)
                if (r6 != r0) goto L64
            L63:
                return r0
            L64:
                bh.f r6 = r4.f28523b
                Dg.a r0 = r6.f36183a
                java.lang.Boolean r0 = r0.b()
                if (r0 == 0) goto L73
                boolean r6 = r0.booleanValue()
                goto L81
            L73:
                bh.b r6 = r6.f36184b
                java.lang.Boolean r6 = r6.a()
                if (r6 == 0) goto L80
                boolean r6 = r6.booleanValue()
                goto L81
            L80:
                r6 = r2
            L81:
                if (r6 != 0) goto L84
                goto Lbd
            L84:
                Zg.F r6 = new Zg.F
                ei.e r0 = r5.f28526c
                r6.<init>(r0)
                Zg.I r5 = r5.f28527d
                android.os.Messenger r1 = new android.os.Messenger
                Zg.F$a r3 = new Zg.F$a
                r3.<init>(r0)
                r1.<init>(r3)
                Zg.F$b r0 = r6.f28465d
                r5.a(r1, r0)
                Zg.K r5 = Zg.K.f28472a
                r5.getClass()
                Zg.K.f28474c = r6
                boolean r5 = Zg.K.f28473b
                if (r5 == 0) goto Lad
                r5 = 0
                Zg.K.f28473b = r5
                r6.b(r2)
            Lad:
                kg.f r5 = r4.f28522a
                J3.c r6 = new J3.c
                r0 = 4
                r6.<init>(r0)
                r5.a()
                java.util.concurrent.CopyOnWriteArrayList r5 = r5.f62902j
                r5.add(r6)
            Lbd:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: Zg.C2820l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C2820l(p229kg.f fVar, p041bh.f fVar2, p108ei.e eVar, I i10) {
        this.f28522a = fVar;
        this.f28523b = fVar2;
        fVar.a();
        Context applicationContext = fVar.f62893a.getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            applicationContext.getClass().toString();
        } else {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(K.f28472a);
            C1699g.c(Nj.H.a(eVar), null, null, new a(eVar, i10, null), 3);
        }
    }
}
