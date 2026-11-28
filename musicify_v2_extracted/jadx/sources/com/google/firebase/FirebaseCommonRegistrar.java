package com.google.firebase;

import H6.c;
import I6.P;
import J3.C1366x;
import J3.C1368z;
import J4.S;
import Ng.e;
import Ng.h;
import Xg.d;
import Xg.g;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p020ai.j;
import p229kg.f;
import p326pg.a;
import p326pg.k;
import p326pg.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<a<?>> getComponents() {
        String string;
        ArrayList arrayList = new ArrayList();
        a.C0805a c0805aA = a.a(g.class);
        c0805aA.a(new k(2, 0, d.class));
        c0805aA.f68567f = new C1368z(2);
        arrayList.add(c0805aA.b());
        u uVar = new u(p306og.a.class, Executor.class);
        a.C0805a c0805a = new a.C0805a(e.class, new Class[]{Ng.g.class, h.class});
        c0805a.a(k.a(Context.class));
        c0805a.a(k.a(f.class));
        c0805a.a(new k(2, 0, Ng.f.class));
        c0805a.a(new k(1, 1, g.class));
        c0805a.a(new k((u<?>) uVar, 1, 0));
        c0805a.f68567f = new S(uVar, 3);
        arrayList.add(c0805a.b());
        arrayList.add(Xg.f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(Xg.f.a("fire-core", "21.0.0"));
        arrayList.add(Xg.f.a("device-name", a(Build.PRODUCT)));
        arrayList.add(Xg.f.a("device-model", a(Build.DEVICE)));
        arrayList.add(Xg.f.a("device-brand", a(Build.BRAND)));
        arrayList.add(Xg.f.b("android-target-sdk", new c()));
        arrayList.add(Xg.f.b("android-min-sdk", new H6.d(3)));
        arrayList.add(Xg.f.b("android-platform", new P()));
        arrayList.add(Xg.f.b("android-installer", new C1366x()));
        try {
            string = j.f29105e.toString();
        } catch (NoClassDefFoundError unused) {
            string = null;
        }
        if (string != null) {
            arrayList.add(Xg.f.a("kotlin", string));
        }
        return arrayList;
    }
}
