package com.google.firebase.installations;

import F3.m;
import J4.Y;
import Qg.f;
import Qg.g;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p306og.a;
import p326pg.b;
import p326pg.k;
import p326pg.u;
import p345qg.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static g lambda$getComponents$0(b bVar) {
        return new f((p229kg.f) bVar.a(p229kg.f.class), bVar.f(Ng.g.class), (ExecutorService) bVar.e(new u(a.class, ExecutorService.class)), new o((Executor) bVar.e(new u(p306og.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p326pg.a<?>> getComponents() {
        p326pg.a.C0805a c0805aA = p326pg.a.a(g.class);
        c0805aA.f68562a = LIBRARY_NAME;
        c0805aA.a(k.a(p229kg.f.class));
        c0805aA.a(new k(0, 1, Ng.g.class));
        c0805aA.a(new k((u<?>) new u(a.class, ExecutorService.class), 1, 0));
        c0805aA.a(new k((u<?>) new u(p306og.b.class, Executor.class), 1, 0));
        c0805aA.f68567f = new A3.f(2);
        p326pg.a aVarB = c0805aA.b();
        m mVar = new m(1);
        p326pg.a.C0805a c0805aA2 = p326pg.a.a(Ng.f.class);
        c0805aA2.f68566e = 1;
        c0805aA2.f68567f = new Y(mVar, 9);
        return Arrays.asList(aVarB, c0805aA2.b(), Xg.f.a(LIBRARY_NAME, "18.0.0"));
    }
}
