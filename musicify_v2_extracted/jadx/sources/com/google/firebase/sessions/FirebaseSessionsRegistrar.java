package com.google.firebase.sessions;

import Ed.i;
import F9.c;
import F9.d;
import J4.C1437n2;
import Nj.C;
import Qg.g;
import Zg.C2820l;
import Zg.I;
import Zg.J;
import Zg.t;
import Zg.y;
import Zg.z;
import android.content.Context;
import androidx.annotation.Keep;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.o;
import p108ei.e;
import p229kg.f;
import p306og.b;
import p326pg.k;
import p326pg.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lpg/a;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-sessions";
    private static final a Companion = new a();
    private static final u<f> firebaseApp = u.a(f.class);
    private static final u<g> firebaseInstallationsApi = u.a(g.class);
    private static final u<C> backgroundDispatcher = new u<>(p306og.a.class, C.class);
    private static final u<C> blockingDispatcher = new u<>(b.class, C.class);
    private static final u<i> transportFactory = u.a(i.class);
    private static final u<p041bh.f> sessionsSettings = u.a(p041bh.f.class);
    private static final u<I> sessionLifecycleServiceBinder = u.a(I.class);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2820l getComponents$lambda$0(p326pg.b bVar) {
        Object objE = bVar.e(firebaseApp);
        l.f(objE, "container[firebaseApp]");
        Object objE2 = bVar.e(sessionsSettings);
        l.f(objE2, "container[sessionsSettings]");
        Object objE3 = bVar.e(backgroundDispatcher);
        l.f(objE3, "container[backgroundDispatcher]");
        Object objE4 = bVar.e(sessionLifecycleServiceBinder);
        l.f(objE4, "container[sessionLifecycleServiceBinder]");
        return new C2820l((f) objE, (p041bh.f) objE2, (e) objE3, (I) objE4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Zg.C getComponents$lambda$1(p326pg.b bVar) {
        return new Zg.C(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y getComponents$lambda$2(p326pg.b bVar) {
        Object objE = bVar.e(firebaseApp);
        l.f(objE, "container[firebaseApp]");
        Object objE2 = bVar.e(firebaseInstallationsApi);
        l.f(objE2, "container[firebaseInstallationsApi]");
        Object objE3 = bVar.e(sessionsSettings);
        l.f(objE3, "container[sessionsSettings]");
        Pg.b bVarD = bVar.d(transportFactory);
        l.f(bVarD, "container.getProvider(transportFactory)");
        C1437n2 c1437n2 = new C1437n2(bVarD);
        Object objE4 = bVar.e(backgroundDispatcher);
        l.f(objE4, "container[backgroundDispatcher]");
        return new z((f) objE, (g) objE2, (p041bh.f) objE3, c1437n2, (e) objE4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p041bh.f getComponents$lambda$3(p326pg.b bVar) {
        Object objE = bVar.e(firebaseApp);
        l.f(objE, "container[firebaseApp]");
        Object objE2 = bVar.e(blockingDispatcher);
        l.f(objE2, "container[blockingDispatcher]");
        Object objE3 = bVar.e(backgroundDispatcher);
        l.f(objE3, "container[backgroundDispatcher]");
        Object objE4 = bVar.e(firebaseInstallationsApi);
        l.f(objE4, "container[firebaseInstallationsApi]");
        return new p041bh.f((f) objE, (e) objE2, (e) objE3, (g) objE4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t getComponents$lambda$4(p326pg.b bVar) {
        f fVar = (f) bVar.e(firebaseApp);
        fVar.a();
        Context context = fVar.f62893a;
        l.f(context, "container[firebaseApp].applicationContext");
        Object objE = bVar.e(backgroundDispatcher);
        l.f(objE, "container[backgroundDispatcher]");
        return new Zg.u(context, (e) objE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final I getComponents$lambda$5(p326pg.b bVar) {
        Object objE = bVar.e(firebaseApp);
        l.f(objE, "container[firebaseApp]");
        return new J((f) objE);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p326pg.a<? extends Object>> getComponents() {
        p326pg.a.C0805a c0805aA = p326pg.a.a(C2820l.class);
        c0805aA.f68562a = LIBRARY_NAME;
        u<f> uVar = firebaseApp;
        c0805aA.a(k.b(uVar));
        u<p041bh.f> uVar2 = sessionsSettings;
        c0805aA.a(k.b(uVar2));
        u<C> uVar3 = backgroundDispatcher;
        c0805aA.a(k.b(uVar3));
        c0805aA.a(k.b(sessionLifecycleServiceBinder));
        c0805aA.f68567f = new F9.b(6);
        c0805aA.c(2);
        p326pg.a aVarB = c0805aA.b();
        p326pg.a.C0805a c0805aA2 = p326pg.a.a(Zg.C.class);
        c0805aA2.f68562a = "session-generator";
        c0805aA2.f68567f = new c();
        p326pg.a aVarB2 = c0805aA2.b();
        p326pg.a.C0805a c0805aA3 = p326pg.a.a(y.class);
        c0805aA3.f68562a = "session-publisher";
        c0805aA3.a(new k(uVar, 1, 0));
        u<g> uVar4 = firebaseInstallationsApi;
        c0805aA3.a(k.b(uVar4));
        c0805aA3.a(new k(uVar2, 1, 0));
        c0805aA3.a(new k(transportFactory, 1, 1));
        c0805aA3.a(new k(uVar3, 1, 0));
        c0805aA3.f68567f = new d(5);
        p326pg.a aVarB3 = c0805aA3.b();
        p326pg.a.C0805a c0805aA4 = p326pg.a.a(p041bh.f.class);
        c0805aA4.f68562a = "sessions-settings";
        c0805aA4.a(new k(uVar, 1, 0));
        c0805aA4.a(k.b(blockingDispatcher));
        c0805aA4.a(new k(uVar3, 1, 0));
        c0805aA4.a(new k(uVar4, 1, 0));
        c0805aA4.f68567f = new F9.e(2);
        p326pg.a aVarB4 = c0805aA4.b();
        p326pg.a.C0805a c0805aA5 = p326pg.a.a(t.class);
        c0805aA5.f68562a = "sessions-datastore";
        c0805aA5.a(new k(uVar, 1, 0));
        c0805aA5.a(new k(uVar3, 1, 0));
        c0805aA5.f68567f = new F9.f();
        p326pg.a aVarB5 = c0805aA5.b();
        p326pg.a.C0805a c0805aA6 = p326pg.a.a(I.class);
        c0805aA6.f68562a = "sessions-service-binder";
        c0805aA6.a(new k(uVar, 1, 0));
        c0805aA6.f68567f = new F9.g(7);
        return o.t(aVarB, aVarB2, aVarB3, aVarB4, aVarB5, c0805aA6.b(), Xg.f.a(LIBRARY_NAME, "2.0.9"));
    }
}
