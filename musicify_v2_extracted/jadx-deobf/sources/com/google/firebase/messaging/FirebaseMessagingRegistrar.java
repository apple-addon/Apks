package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import kg.C19945f;
import p075D9.C0834k;
import p101Ed.InterfaceC1067i;
import p146Gg.InterfaceC1700b;
import p269Mg.InterfaceC3746d;
import p289Ng.InterfaceC3998h;
import p310Og.InterfaceC4503a;
import p352Qg.InterfaceC4796g;
import p493Xg.C7843f;
import p493Xg.InterfaceC7844g;
import pg.C21639a;
import pg.C21649k;
import pg.C21659u;
import pg.InterfaceC21640b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(C21659u c21659u, InterfaceC21640b interfaceC21640b) {
        return new FirebaseMessaging((C19945f) interfaceC21640b.mo28302a(C19945f.class), (InterfaceC4503a) interfaceC21640b.mo28302a(InterfaceC4503a.class), interfaceC21640b.mo28307f(InterfaceC7844g.class), interfaceC21640b.mo28307f(InterfaceC3998h.class), (InterfaceC4796g) interfaceC21640b.mo28302a(InterfaceC4796g.class), interfaceC21640b.mo28305d(c21659u), (InterfaceC3746d) interfaceC21640b.mo28302a(InterfaceC3746d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<C21639a<?>> getComponents() {
        C21659u c21659u = new C21659u(InterfaceC1700b.class, InterfaceC1067i.class);
        C21639a.a aVarM28296a = C21639a.m28296a(FirebaseMessaging.class);
        aVarM28296a.f70253a = LIBRARY_NAME;
        aVarM28296a.m28299a(C21649k.m28314a(C19945f.class));
        aVarM28296a.m28299a(new C21649k(0, 0, InterfaceC4503a.class));
        aVarM28296a.m28299a(new C21649k(0, 1, InterfaceC7844g.class));
        aVarM28296a.m28299a(new C21649k(0, 1, InterfaceC3998h.class));
        aVarM28296a.m28299a(C21649k.m28314a(InterfaceC4796g.class));
        aVarM28296a.m28299a(new C21649k((C21659u<?>) c21659u, 0, 1));
        aVarM28296a.m28299a(C21649k.m28314a(InterfaceC3746d.class));
        aVarM28296a.f70258f = new C0834k(c21659u, 5);
        aVarM28296a.m28301c(1);
        return Arrays.asList(aVarM28296a.m28300b(), C7843f.m10284a(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
