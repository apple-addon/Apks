package com.google.firebase.datatransport;

import Ed.i;
import F9.g;
import F9.h;
import Fd.a;
import Hd.y;
import Xg.f;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p326pg.b;
import p326pg.k;
import p326pg.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i lambda$getComponents$0(b bVar) {
        y.b((Context) bVar.a(Context.class));
        return y.a().c(a.f4376f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i lambda$getComponents$1(b bVar) {
        y.b((Context) bVar.a(Context.class));
        return y.a().c(a.f4376f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i lambda$getComponents$2(b bVar) {
        y.b((Context) bVar.a(Context.class));
        return y.a().c(a.f4375e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p326pg.a<?>> getComponents() {
        p326pg.a.C0805a c0805aA = p326pg.a.a(i.class);
        c0805aA.f68562a = LIBRARY_NAME;
        c0805aA.a(k.a(Context.class));
        c0805aA.f68567f = new g(1);
        p326pg.a aVarB = c0805aA.b();
        p326pg.a.C0805a c0805aB = p326pg.a.b(new u(Gg.a.class, i.class));
        c0805aB.a(k.a(Context.class));
        c0805aB.f68567f = new h(1);
        p326pg.a aVarB2 = c0805aB.b();
        p326pg.a.C0805a c0805aB2 = p326pg.a.b(new u(Gg.b.class, i.class));
        c0805aB2.a(k.a(Context.class));
        c0805aB2.f68567f = new F9.i();
        return Arrays.asList(aVarB, aVarB2, c0805aB2.b(), f.a(LIBRARY_NAME, "19.0.0"));
    }
}
