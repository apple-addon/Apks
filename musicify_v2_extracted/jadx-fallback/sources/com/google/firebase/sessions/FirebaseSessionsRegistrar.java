package com.google.firebase.sessions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.Keep
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lpg/a;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "a", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FirebaseSessionsRegistrar implements com.google.firebase.components.ComponentRegistrar {
    private static final com.google.firebase.sessions.FirebaseSessionsRegistrar.a Companion = null;
    private static final java.lang.String LIBRARY_NAME = "fire-sessions";
    private static final p326pg.u<Nj.C> backgroundDispatcher = null;
    private static final p326pg.u<Nj.C> blockingDispatcher = null;
    private static final p326pg.u<p229kg.f> firebaseApp = null;
    private static final p326pg.u<Qg.g> firebaseInstallationsApi = null;
    private static final p326pg.u<Zg.I> sessionLifecycleServiceBinder = null;
    private static final p326pg.u<p041bh.f> sessionsSettings = null;
    private static final p326pg.u<Ed.i> transportFactory = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.google.firebase.sessions.FirebaseSessionsRegistrar$a r0 = new com.google.firebase.sessions.FirebaseSessionsRegistrar$a
            r0.<init>()
            com.google.firebase.sessions.FirebaseSessionsRegistrar.Companion = r0
            java.lang.Class<kg.f> r0 = p229kg.f.class
            pg.u r0 = p326pg.u.a(r0)
            com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseApp = r0
            java.lang.Class<Qg.g> r0 = Qg.g.class
            pg.u r0 = p326pg.u.a(r0)
            com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseInstallationsApi = r0
            pg.u r0 = new pg.u
            java.lang.Class<og.a> r1 = p306og.a.class
            java.lang.Class<Nj.C> r2 = Nj.C.class
            r0.<init>(r1, r2)
            com.google.firebase.sessions.FirebaseSessionsRegistrar.backgroundDispatcher = r0
            pg.u r0 = new pg.u
            java.lang.Class<og.b> r1 = p306og.b.class
            r0.<init>(r1, r2)
            com.google.firebase.sessions.FirebaseSessionsRegistrar.blockingDispatcher = r0
            java.lang.Class<Ed.i> r0 = Ed.i.class
            pg.u r0 = p326pg.u.a(r0)
            com.google.firebase.sessions.FirebaseSessionsRegistrar.transportFactory = r0
            java.lang.Class<bh.f> r0 = p041bh.f.class
            pg.u r0 = p326pg.u.a(r0)
            com.google.firebase.sessions.FirebaseSessionsRegistrar.sessionsSettings = r0
            java.lang.Class<Zg.I> r0 = Zg.I.class
            pg.u r0 = p326pg.u.a(r0)
            com.google.firebase.sessions.FirebaseSessionsRegistrar.sessionLifecycleServiceBinder = r0
            return
    }

    public FirebaseSessionsRegistrar() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ Zg.t a(p326pg.v r0) {
            Zg.t r0 = getComponents$lambda$4(r0)
            return r0
    }

    public static /* synthetic */ Zg.I b(p326pg.v r0) {
            Zg.I r0 = getComponents$lambda$5(r0)
            return r0
    }

    public static /* synthetic */ p041bh.f c(p326pg.v r0) {
            bh.f r0 = getComponents$lambda$3(r0)
            return r0
    }

    public static /* synthetic */ Zg.y d(p326pg.v r0) {
            Zg.y r0 = getComponents$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ Zg.C e(p326pg.v r0) {
            Zg.C r0 = getComponents$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ Zg.C2820l f(p326pg.v r0) {
            Zg.l r0 = getComponents$lambda$0(r0)
            return r0
    }

    private static final Zg.C2820l getComponents$lambda$0(p326pg.b r5) {
            Zg.l r0 = new Zg.l
            pg.u<kg.f> r1 = com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseApp
            java.lang.Object r1 = r5.e(r1)
            java.lang.String r2 = "container[firebaseApp]"
            kotlin.jvm.internal.l.f(r1, r2)
            kg.f r1 = (p229kg.f) r1
            pg.u<bh.f> r2 = com.google.firebase.sessions.FirebaseSessionsRegistrar.sessionsSettings
            java.lang.Object r2 = r5.e(r2)
            java.lang.String r3 = "container[sessionsSettings]"
            kotlin.jvm.internal.l.f(r2, r3)
            bh.f r2 = (p041bh.f) r2
            pg.u<Nj.C> r3 = com.google.firebase.sessions.FirebaseSessionsRegistrar.backgroundDispatcher
            java.lang.Object r3 = r5.e(r3)
            java.lang.String r4 = "container[backgroundDispatcher]"
            kotlin.jvm.internal.l.f(r3, r4)
            ei.e r3 = (p108ei.e) r3
            pg.u<Zg.I> r4 = com.google.firebase.sessions.FirebaseSessionsRegistrar.sessionLifecycleServiceBinder
            java.lang.Object r5 = r5.e(r4)
            java.lang.String r4 = "container[sessionLifecycleServiceBinder]"
            kotlin.jvm.internal.l.f(r5, r4)
            Zg.I r5 = (Zg.I) r5
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    private static final Zg.C getComponents$lambda$1(p326pg.b r1) {
            Zg.C r1 = new Zg.C
            r0 = 0
            r1.<init>(r0)
            return r1
    }

    private static final Zg.y getComponents$lambda$2(p326pg.b r7) {
            Zg.z r0 = new Zg.z
            pg.u<kg.f> r1 = com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseApp
            java.lang.Object r1 = r7.e(r1)
            java.lang.String r2 = "container[firebaseApp]"
            kotlin.jvm.internal.l.f(r1, r2)
            kg.f r1 = (p229kg.f) r1
            pg.u<Qg.g> r2 = com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseInstallationsApi
            java.lang.Object r2 = r7.e(r2)
            java.lang.String r3 = "container[firebaseInstallationsApi]"
            kotlin.jvm.internal.l.f(r2, r3)
            Qg.g r2 = (Qg.g) r2
            pg.u<bh.f> r3 = com.google.firebase.sessions.FirebaseSessionsRegistrar.sessionsSettings
            java.lang.Object r3 = r7.e(r3)
            java.lang.String r4 = "container[sessionsSettings]"
            kotlin.jvm.internal.l.f(r3, r4)
            bh.f r3 = (p041bh.f) r3
            J4.n2 r4 = new J4.n2
            pg.u<Ed.i> r5 = com.google.firebase.sessions.FirebaseSessionsRegistrar.transportFactory
            Pg.b r5 = r7.d(r5)
            java.lang.String r6 = "container.getProvider(transportFactory)"
            kotlin.jvm.internal.l.f(r5, r6)
            r4.<init>(r5)
            pg.u<Nj.C> r5 = com.google.firebase.sessions.FirebaseSessionsRegistrar.backgroundDispatcher
            java.lang.Object r7 = r7.e(r5)
            java.lang.String r5 = "container[backgroundDispatcher]"
            kotlin.jvm.internal.l.f(r7, r5)
            r5 = r7
            ei.e r5 = (p108ei.e) r5
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    private static final p041bh.f getComponents$lambda$3(p326pg.b r5) {
            bh.f r0 = new bh.f
            pg.u<kg.f> r1 = com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseApp
            java.lang.Object r1 = r5.e(r1)
            java.lang.String r2 = "container[firebaseApp]"
            kotlin.jvm.internal.l.f(r1, r2)
            kg.f r1 = (p229kg.f) r1
            pg.u<Nj.C> r2 = com.google.firebase.sessions.FirebaseSessionsRegistrar.blockingDispatcher
            java.lang.Object r2 = r5.e(r2)
            java.lang.String r3 = "container[blockingDispatcher]"
            kotlin.jvm.internal.l.f(r2, r3)
            ei.e r2 = (p108ei.e) r2
            pg.u<Nj.C> r3 = com.google.firebase.sessions.FirebaseSessionsRegistrar.backgroundDispatcher
            java.lang.Object r3 = r5.e(r3)
            java.lang.String r4 = "container[backgroundDispatcher]"
            kotlin.jvm.internal.l.f(r3, r4)
            ei.e r3 = (p108ei.e) r3
            pg.u<Qg.g> r4 = com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseInstallationsApi
            java.lang.Object r5 = r5.e(r4)
            java.lang.String r4 = "container[firebaseInstallationsApi]"
            kotlin.jvm.internal.l.f(r5, r4)
            Qg.g r5 = (Qg.g) r5
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    private static final Zg.t getComponents$lambda$4(p326pg.b r3) {
            Zg.u r0 = new Zg.u
            pg.u<kg.f> r1 = com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseApp
            java.lang.Object r1 = r3.e(r1)
            kg.f r1 = (p229kg.f) r1
            r1.a()
            android.content.Context r1 = r1.f62893a
            java.lang.String r2 = "container[firebaseApp].applicationContext"
            kotlin.jvm.internal.l.f(r1, r2)
            pg.u<Nj.C> r2 = com.google.firebase.sessions.FirebaseSessionsRegistrar.backgroundDispatcher
            java.lang.Object r3 = r3.e(r2)
            java.lang.String r2 = "container[backgroundDispatcher]"
            kotlin.jvm.internal.l.f(r3, r2)
            ei.e r3 = (p108ei.e) r3
            r0.<init>(r1, r3)
            return r0
    }

    private static final Zg.I getComponents$lambda$5(p326pg.b r2) {
            Zg.J r0 = new Zg.J
            pg.u<kg.f> r1 = com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseApp
            java.lang.Object r2 = r2.e(r1)
            java.lang.String r1 = "container[firebaseApp]"
            kotlin.jvm.internal.l.f(r2, r1)
            kg.f r2 = (p229kg.f) r2
            r0.<init>(r2)
            return r0
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public java.util.List<p326pg.a<? extends java.lang.Object>> getComponents() {
            r12 = this;
            java.lang.Class<Zg.l> r12 = Zg.C2820l.class
            pg.a$a r12 = p326pg.a.a(r12)
            java.lang.String r0 = "fire-sessions"
            r12.f68562a = r0
            pg.u<kg.f> r1 = com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseApp
            pg.k r2 = p326pg.k.b(r1)
            r12.a(r2)
            pg.u<bh.f> r2 = com.google.firebase.sessions.FirebaseSessionsRegistrar.sessionsSettings
            pg.k r3 = p326pg.k.b(r2)
            r12.a(r3)
            pg.u<Nj.C> r3 = com.google.firebase.sessions.FirebaseSessionsRegistrar.backgroundDispatcher
            pg.k r4 = p326pg.k.b(r3)
            r12.a(r4)
            pg.u<Zg.I> r4 = com.google.firebase.sessions.FirebaseSessionsRegistrar.sessionLifecycleServiceBinder
            pg.k r4 = p326pg.k.b(r4)
            r12.a(r4)
            F9.b r4 = new F9.b
            r5 = 6
            r4.<init>(r5)
            r12.f68567f = r4
            r4 = 2
            r12.c(r4)
            pg.a r5 = r12.b()
            java.lang.Class<Zg.C> r12 = Zg.C.class
            pg.a$a r12 = p326pg.a.a(r12)
            java.lang.String r4 = "session-generator"
            r12.f68562a = r4
            F9.c r4 = new F9.c
            r4.<init>()
            r12.f68567f = r4
            pg.a r6 = r12.b()
            java.lang.Class<Zg.y> r12 = Zg.y.class
            pg.a$a r12 = p326pg.a.a(r12)
            java.lang.String r4 = "session-publisher"
            r12.f68562a = r4
            pg.k r4 = new pg.k
            r7 = 1
            r8 = 0
            r4.<init>(r1, r7, r8)
            r12.a(r4)
            pg.u<Qg.g> r4 = com.google.firebase.sessions.FirebaseSessionsRegistrar.firebaseInstallationsApi
            pg.k r9 = p326pg.k.b(r4)
            r12.a(r9)
            pg.k r9 = new pg.k
            r9.<init>(r2, r7, r8)
            r12.a(r9)
            pg.u<Ed.i> r2 = com.google.firebase.sessions.FirebaseSessionsRegistrar.transportFactory
            pg.k r9 = new pg.k
            r9.<init>(r2, r7, r7)
            r12.a(r9)
            pg.k r2 = new pg.k
            r2.<init>(r3, r7, r8)
            r12.a(r2)
            F9.d r2 = new F9.d
            r9 = 5
            r2.<init>(r9)
            r12.f68567f = r2
            pg.a r12 = r12.b()
            java.lang.Class<bh.f> r2 = p041bh.f.class
            pg.a$a r2 = p326pg.a.a(r2)
            java.lang.String r9 = "sessions-settings"
            r2.f68562a = r9
            pg.k r9 = new pg.k
            r9.<init>(r1, r7, r8)
            r2.a(r9)
            pg.u<Nj.C> r9 = com.google.firebase.sessions.FirebaseSessionsRegistrar.blockingDispatcher
            pg.k r9 = p326pg.k.b(r9)
            r2.a(r9)
            pg.k r9 = new pg.k
            r9.<init>(r3, r7, r8)
            r2.a(r9)
            pg.k r9 = new pg.k
            r9.<init>(r4, r7, r8)
            r2.a(r9)
            F9.e r4 = new F9.e
            r9 = 2
            r4.<init>(r9)
            r2.f68567f = r4
            pg.a r2 = r2.b()
            java.lang.Class<Zg.t> r4 = Zg.t.class
            pg.a$a r4 = p326pg.a.a(r4)
            java.lang.String r9 = "sessions-datastore"
            r4.f68562a = r9
            pg.k r9 = new pg.k
            r9.<init>(r1, r7, r8)
            r4.a(r9)
            pg.k r9 = new pg.k
            r9.<init>(r3, r7, r8)
            r4.a(r9)
            F9.f r3 = new F9.f
            r3.<init>()
            r4.f68567f = r3
            pg.a r9 = r4.b()
            java.lang.Class<Zg.I> r3 = Zg.I.class
            pg.a$a r3 = p326pg.a.a(r3)
            java.lang.String r4 = "sessions-service-binder"
            r3.f68562a = r4
            pg.k r4 = new pg.k
            r4.<init>(r1, r7, r8)
            r3.a(r4)
            F9.g r1 = new F9.g
            r4 = 7
            r1.<init>(r4)
            r3.f68567f = r1
            pg.a r10 = r3.b()
            java.lang.String r1 = "2.0.9"
            pg.a r11 = Xg.f.a(r0, r1)
            r7 = r12
            r8 = r2
            pg.a[] r12 = new p326pg.a[]{r5, r6, r7, r8, r9, r10, r11}
            java.util.List r12 = p042bi.o.t(r12)
            return r12
    }
}
