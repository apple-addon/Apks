package com.google.firebase.sessions;

import android.content.Context;
import androidx.annotation.Keep;
import bh.C10044f;
import bi.C10076o;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import kg.C19945f;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p101Ed.InterfaceC1067i;
import p118F9.C1356b;
import p118F9.C1357c;
import p118F9.C1358d;
import p118F9.C1359e;
import p118F9.C1360f;
import p118F9.C1361g;
import p196J4.C2749n2;
import p292Nj.AbstractC4044C;
import p331Pg.InterfaceC4662b;
import p352Qg.InterfaceC4796g;
import p493Xg.C7843f;
import p534Zg.C8307C;
import p534Zg.C8314J;
import p534Zg.C8328l;
import p534Zg.C8337u;
import p534Zg.C8342z;
import p534Zg.InterfaceC8313I;
import p534Zg.InterfaceC8336t;
import p534Zg.InterfaceC8341y;
import p625ei.InterfaceC18310e;
import p801og.InterfaceC21210a;
import p801og.InterfaceC21211b;
import pg.C21639a;
import pg.C21649k;
import pg.C21659u;
import pg.InterfaceC21640b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m26487d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lpg/a;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "com.google.firebase-firebase-sessions"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-sessions";
    private static final C17816a Companion = new C17816a();
    private static final C21659u<C19945f> firebaseApp = C21659u.m28317a(C19945f.class);
    private static final C21659u<InterfaceC4796g> firebaseInstallationsApi = C21659u.m28317a(InterfaceC4796g.class);
    private static final C21659u<AbstractC4044C> backgroundDispatcher = new C21659u<>(InterfaceC21210a.class, AbstractC4044C.class);
    private static final C21659u<AbstractC4044C> blockingDispatcher = new C21659u<>(InterfaceC21211b.class, AbstractC4044C.class);
    private static final C21659u<InterfaceC1067i> transportFactory = C21659u.m28317a(InterfaceC1067i.class);
    private static final C21659u<C10044f> sessionsSettings = C21659u.m28317a(C10044f.class);
    private static final C21659u<InterfaceC8313I> sessionLifecycleServiceBinder = C21659u.m28317a(InterfaceC8313I.class);

    /* JADX INFO: renamed from: com.google.firebase.sessions.FirebaseSessionsRegistrar$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C17816a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C8328l getComponents$lambda$0(InterfaceC21640b interfaceC21640b) {
        Object objMo28306e = interfaceC21640b.mo28306e(firebaseApp);
        C19981l.m26524f(objMo28306e, "container[firebaseApp]");
        Object objMo28306e2 = interfaceC21640b.mo28306e(sessionsSettings);
        C19981l.m26524f(objMo28306e2, "container[sessionsSettings]");
        Object objMo28306e3 = interfaceC21640b.mo28306e(backgroundDispatcher);
        C19981l.m26524f(objMo28306e3, "container[backgroundDispatcher]");
        Object objMo28306e4 = interfaceC21640b.mo28306e(sessionLifecycleServiceBinder);
        C19981l.m26524f(objMo28306e4, "container[sessionLifecycleServiceBinder]");
        return new C8328l((C19945f) objMo28306e, (C10044f) objMo28306e2, (InterfaceC18310e) objMo28306e3, (InterfaceC8313I) objMo28306e4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C8307C getComponents$lambda$1(InterfaceC21640b interfaceC21640b) {
        return new C8307C(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC8341y getComponents$lambda$2(InterfaceC21640b interfaceC21640b) {
        Object objMo28306e = interfaceC21640b.mo28306e(firebaseApp);
        C19981l.m26524f(objMo28306e, "container[firebaseApp]");
        Object objMo28306e2 = interfaceC21640b.mo28306e(firebaseInstallationsApi);
        C19981l.m26524f(objMo28306e2, "container[firebaseInstallationsApi]");
        Object objMo28306e3 = interfaceC21640b.mo28306e(sessionsSettings);
        C19981l.m26524f(objMo28306e3, "container[sessionsSettings]");
        InterfaceC4662b interfaceC4662bMo28305d = interfaceC21640b.mo28305d(transportFactory);
        C19981l.m26524f(interfaceC4662bMo28305d, "container.getProvider(transportFactory)");
        C2749n2 c2749n2 = new C2749n2(interfaceC4662bMo28305d);
        Object objMo28306e4 = interfaceC21640b.mo28306e(backgroundDispatcher);
        C19981l.m26524f(objMo28306e4, "container[backgroundDispatcher]");
        return new C8342z((C19945f) objMo28306e, (InterfaceC4796g) objMo28306e2, (C10044f) objMo28306e3, c2749n2, (InterfaceC18310e) objMo28306e4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C10044f getComponents$lambda$3(InterfaceC21640b interfaceC21640b) {
        Object objMo28306e = interfaceC21640b.mo28306e(firebaseApp);
        C19981l.m26524f(objMo28306e, "container[firebaseApp]");
        Object objMo28306e2 = interfaceC21640b.mo28306e(blockingDispatcher);
        C19981l.m26524f(objMo28306e2, "container[blockingDispatcher]");
        Object objMo28306e3 = interfaceC21640b.mo28306e(backgroundDispatcher);
        C19981l.m26524f(objMo28306e3, "container[backgroundDispatcher]");
        Object objMo28306e4 = interfaceC21640b.mo28306e(firebaseInstallationsApi);
        C19981l.m26524f(objMo28306e4, "container[firebaseInstallationsApi]");
        return new C10044f((C19945f) objMo28306e, (InterfaceC18310e) objMo28306e2, (InterfaceC18310e) objMo28306e3, (InterfaceC4796g) objMo28306e4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC8336t getComponents$lambda$4(InterfaceC21640b interfaceC21640b) {
        C19945f c19945f = (C19945f) interfaceC21640b.mo28306e(firebaseApp);
        c19945f.m26416a();
        Context context = c19945f.f64510a;
        C19981l.m26524f(context, "container[firebaseApp].applicationContext");
        Object objMo28306e = interfaceC21640b.mo28306e(backgroundDispatcher);
        C19981l.m26524f(objMo28306e, "container[backgroundDispatcher]");
        return new C8337u(context, (InterfaceC18310e) objMo28306e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC8313I getComponents$lambda$5(InterfaceC21640b interfaceC21640b) {
        Object objMo28306e = interfaceC21640b.mo28306e(firebaseApp);
        C19981l.m26524f(objMo28306e, "container[firebaseApp]");
        return new C8314J((C19945f) objMo28306e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C21639a<? extends Object>> getComponents() {
        C21639a.a aVarM28296a = C21639a.m28296a(C8328l.class);
        aVarM28296a.f70253a = LIBRARY_NAME;
        C21659u<C19945f> c21659u = firebaseApp;
        aVarM28296a.m28299a(C21649k.m28315b(c21659u));
        C21659u<C10044f> c21659u2 = sessionsSettings;
        aVarM28296a.m28299a(C21649k.m28315b(c21659u2));
        C21659u<AbstractC4044C> c21659u3 = backgroundDispatcher;
        aVarM28296a.m28299a(C21649k.m28315b(c21659u3));
        aVarM28296a.m28299a(C21649k.m28315b(sessionLifecycleServiceBinder));
        aVarM28296a.f70258f = new C1356b(6);
        aVarM28296a.m28301c(2);
        C21639a c21639aM28300b = aVarM28296a.m28300b();
        C21639a.a aVarM28296a2 = C21639a.m28296a(C8307C.class);
        aVarM28296a2.f70253a = "session-generator";
        aVarM28296a2.f70258f = new C1357c();
        C21639a c21639aM28300b2 = aVarM28296a2.m28300b();
        C21639a.a aVarM28296a3 = C21639a.m28296a(InterfaceC8341y.class);
        aVarM28296a3.f70253a = "session-publisher";
        aVarM28296a3.m28299a(new C21649k(c21659u, 1, 0));
        C21659u<InterfaceC4796g> c21659u4 = firebaseInstallationsApi;
        aVarM28296a3.m28299a(C21649k.m28315b(c21659u4));
        aVarM28296a3.m28299a(new C21649k(c21659u2, 1, 0));
        aVarM28296a3.m28299a(new C21649k(transportFactory, 1, 1));
        aVarM28296a3.m28299a(new C21649k(c21659u3, 1, 0));
        aVarM28296a3.f70258f = new C1358d(5);
        C21639a c21639aM28300b3 = aVarM28296a3.m28300b();
        C21639a.a aVarM28296a4 = C21639a.m28296a(C10044f.class);
        aVarM28296a4.f70253a = "sessions-settings";
        aVarM28296a4.m28299a(new C21649k(c21659u, 1, 0));
        aVarM28296a4.m28299a(C21649k.m28315b(blockingDispatcher));
        aVarM28296a4.m28299a(new C21649k(c21659u3, 1, 0));
        aVarM28296a4.m28299a(new C21649k(c21659u4, 1, 0));
        aVarM28296a4.f70258f = new C1359e(2);
        C21639a c21639aM28300b4 = aVarM28296a4.m28300b();
        C21639a.a aVarM28296a5 = C21639a.m28296a(InterfaceC8336t.class);
        aVarM28296a5.f70253a = "sessions-datastore";
        aVarM28296a5.m28299a(new C21649k(c21659u, 1, 0));
        aVarM28296a5.m28299a(new C21649k(c21659u3, 1, 0));
        aVarM28296a5.f70258f = new C1360f();
        C21639a c21639aM28300b5 = aVarM28296a5.m28300b();
        C21639a.a aVarM28296a6 = C21639a.m28296a(InterfaceC8313I.class);
        aVarM28296a6.f70253a = "sessions-service-binder";
        aVarM28296a6.m28299a(new C21649k(c21659u, 1, 0));
        aVarM28296a6.f70258f = new C1361g(7);
        return C10076o.m14390t(c21639aM28300b, c21639aM28300b2, c21639aM28300b3, c21639aM28300b4, c21639aM28300b5, aVarM28296a6.m28300b(), C7843f.m10284a(LIBRARY_NAME, "2.0.9"));
    }
}
