package p195j3;

/* JADX INFO: renamed from: j3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5090j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f60082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f60083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f60084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pj.c f60085d;

    public AbstractC5090j(java.lang.String r3) {
            r2 = this;
            r2.<init>()
            r2.f60082a = r3
            java.util.concurrent.atomic.AtomicBoolean r3 = new java.util.concurrent.atomic.AtomicBoolean
            r0 = 1
            r3.<init>(r0)
            r2.f60083b = r3
            java.util.concurrent.atomic.AtomicBoolean r3 = new java.util.concurrent.atomic.AtomicBoolean
            r0 = 0
            r3.<init>(r0)
            r2.f60084c = r3
            r3 = 6
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            Pj.c r3 = Pj.k.a(r0, r3, r1)
            r2.f60085d = r3
            return
    }

    public abstract Z2.a1 a();

    public void b() {
            r0 = this;
            return
    }

    public kotlin.Unit c(android.content.Context r1, java.lang.Throwable r2) {
            r0 = this;
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public abstract java.lang.Object d(android.content.Context r1, X2.p r2, j3.x.a r3);

    public abstract java.lang.Object e(android.content.Context r1, java.lang.Object r2, p195j3.C5089i r3);

    public abstract H0.h f(android.content.Context r1);

    public final java.lang.Object g(android.content.Context r7, com.apple.android.music.social.fragments.onboarding.v r8, p150gi.c r9) {
            r6 = this;
            boolean r0 = r9 instanceof p195j3.C5089i
            if (r0 == 0) goto L13
            r0 = r9
            j3.i r0 = (p195j3.C5089i) r0
            int r1 = r0.f60081f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60081f = r1
            goto L18
        L13:
            j3.i r0 = new j3.i
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f60079d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60081f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            Pj.j r7 = r0.f60078c
            oi.l r8 = r0.f60077b
            android.content.Context r2 = r0.f60076a
            p020ai.r.b(r9)     // Catch: Pj.o -> L82
        L2f:
            r5 = r2
            r2 = r7
            r7 = r5
            goto L52
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            Pj.j r7 = r0.f60078c
            oi.l r8 = r0.f60077b
            android.content.Context r2 = r0.f60076a
            p020ai.r.b(r9)     // Catch: Pj.o -> L82
            goto L64
        L45:
            p020ai.r.b(r9)
            Pj.c r9 = r6.f60085d     // Catch: Pj.o -> L82
            r9.getClass()     // Catch: Pj.o -> L82
            Pj.c$a r2 = new Pj.c$a     // Catch: Pj.o -> L82
            r2.<init>(r9)     // Catch: Pj.o -> L82
        L52:
            r0.f60076a = r7     // Catch: Pj.o -> L82
            r0.f60077b = r8     // Catch: Pj.o -> L82
            r0.f60078c = r2     // Catch: Pj.o -> L82
            r0.f60081f = r4     // Catch: Pj.o -> L82
            java.lang.Object r9 = r2.a(r0)     // Catch: Pj.o -> L82
            if (r9 != r1) goto L61
            goto L81
        L61:
            r5 = r2
            r2 = r7
            r7 = r5
        L64:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: Pj.o -> L82
            boolean r9 = r9.booleanValue()     // Catch: Pj.o -> L82
            if (r9 == 0) goto L82
            java.lang.Object r9 = r7.next()     // Catch: Pj.o -> L82
            r8.invoke(r9)     // Catch: Pj.o -> L82
            r0.f60076a = r2     // Catch: Pj.o -> L82
            r0.f60077b = r8     // Catch: Pj.o -> L82
            r0.f60078c = r7     // Catch: Pj.o -> L82
            r0.f60081f = r3     // Catch: Pj.o -> L82
            java.lang.Object r9 = r6.e(r2, r9, r0)     // Catch: Pj.o -> L82
            if (r9 != r1) goto L2f
        L81:
            return r1
        L82:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public abstract java.lang.Object h(java.util.ArrayList r1, p195j3.o r2);

    public final java.lang.Object i(java.lang.Object r1, p150gi.c r2) {
            r0 = this;
            Pj.c r0 = r0.f60085d
            java.lang.Object r0 = r0.I(r1, r2)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto Lb
            return r0
        Lb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
