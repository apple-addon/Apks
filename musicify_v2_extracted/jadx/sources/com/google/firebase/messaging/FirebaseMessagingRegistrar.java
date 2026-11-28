package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(p326pg.u uVar, p326pg.b bVar) {
        return new FirebaseMessaging((p229kg.f) bVar.a(p229kg.f.class), (Og.a) bVar.a(Og.a.class), bVar.f(Xg.g.class), bVar.f(Ng.h.class), (Qg.g) bVar.a(Qg.g.class), bVar.d(uVar), (Mg.d) bVar.a(Mg.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<p326pg.a<?>> getComponents() {
        p326pg.u uVar = new p326pg.u(Gg.b.class, Ed.i.class);
        p326pg.a.C0805a c0805aA = p326pg.a.a(FirebaseMessaging.class);
        c0805aA.f68562a = LIBRARY_NAME;
        c0805aA.a(p326pg.k.a(p229kg.f.class));
        c0805aA.a(new p326pg.k(0, 0, Og.a.class));
        c0805aA.a(new p326pg.k(0, 1, Xg.g.class));
        c0805aA.a(new p326pg.k(0, 1, Ng.h.class));
        c0805aA.a(p326pg.k.a(Qg.g.class));
        c0805aA.a(new p326pg.k((p326pg.u<?>) uVar, 0, 1));
        c0805aA.a(p326pg.k.a(Mg.d.class));
        c0805aA.f68567f = new D9.k(uVar, 5);
        c0805aA.c(1);
        return Arrays.asList(c0805aA.b(), Xg.f.a(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
