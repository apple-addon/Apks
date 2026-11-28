package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kg.C19945f;
import p003A3.C0051f;
import p112F3.C1255m;
import p196J4.C2658Y;
import p289Ng.InterfaceC3996f;
import p289Ng.InterfaceC3997g;
import p352Qg.C4795f;
import p352Qg.InterfaceC4796g;
import p493Xg.C7843f;
import p801og.InterfaceC21210a;
import p801og.InterfaceC21211b;
import p835qg.ExecutorC22826o;
import pg.C21639a;
import pg.C21649k;
import pg.C21659u;
import pg.InterfaceC21640b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static InterfaceC4796g lambda$getComponents$0(InterfaceC21640b interfaceC21640b) {
        return new C4795f((C19945f) interfaceC21640b.mo28302a(C19945f.class), interfaceC21640b.mo28307f(InterfaceC3997g.class), (ExecutorService) interfaceC21640b.mo28306e(new C21659u(InterfaceC21210a.class, ExecutorService.class)), new ExecutorC22826o((Executor) interfaceC21640b.mo28306e(new C21659u(InterfaceC21211b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C21639a<?>> getComponents() {
        C21639a.a aVarM28296a = C21639a.m28296a(InterfaceC4796g.class);
        aVarM28296a.f70253a = LIBRARY_NAME;
        aVarM28296a.m28299a(C21649k.m28314a(C19945f.class));
        aVarM28296a.m28299a(new C21649k(0, 1, InterfaceC3997g.class));
        aVarM28296a.m28299a(new C21649k((C21659u<?>) new C21659u(InterfaceC21210a.class, ExecutorService.class), 1, 0));
        aVarM28296a.m28299a(new C21649k((C21659u<?>) new C21659u(InterfaceC21211b.class, Executor.class), 1, 0));
        aVarM28296a.f70258f = new C0051f(2);
        C21639a c21639aM28300b = aVarM28296a.m28300b();
        C1255m c1255m = new C1255m(1);
        C21639a.a aVarM28296a2 = C21639a.m28296a(InterfaceC3996f.class);
        aVarM28296a2.f70257e = 1;
        aVarM28296a2.f70258f = new C2658Y(c1255m, 9);
        return Arrays.asList(c21639aM28300b, aVarM28296a2.m28300b(), C7843f.m10284a(LIBRARY_NAME, "18.0.0"));
    }
}
