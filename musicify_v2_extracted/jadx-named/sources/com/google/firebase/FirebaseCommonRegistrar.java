package com.google.firebase;

import ai.C8533j;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kg.C19945f;
import p157H6.C1902c;
import p157H6.C1903d;
import p177I6.C2282P;
import p195J3.C2533x;
import p195J3.C2537z;
import p196J4.C2628S;
import p289Ng.C3995e;
import p289Ng.InterfaceC3996f;
import p289Ng.InterfaceC3997g;
import p289Ng.InterfaceC3998h;
import p493Xg.AbstractC7841d;
import p493Xg.C7843f;
import p493Xg.InterfaceC7844g;
import p801og.InterfaceC21210a;
import pg.C21639a;
import pg.C21649k;
import pg.C21659u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* JADX INFO: renamed from: a */
    public static String m23022a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<C21639a<?>> getComponents() {
        String string;
        ArrayList arrayList = new ArrayList();
        C21639a.a aVarM28296a = C21639a.m28296a(InterfaceC7844g.class);
        aVarM28296a.m28299a(new C21649k(2, 0, AbstractC7841d.class));
        aVarM28296a.f70258f = new C2537z(2);
        arrayList.add(aVarM28296a.m28300b());
        C21659u c21659u = new C21659u(InterfaceC21210a.class, Executor.class);
        C21639a.a aVar = new C21639a.a(C3995e.class, new Class[]{InterfaceC3997g.class, InterfaceC3998h.class});
        aVar.m28299a(C21649k.m28314a(Context.class));
        aVar.m28299a(C21649k.m28314a(C19945f.class));
        aVar.m28299a(new C21649k(2, 0, InterfaceC3996f.class));
        aVar.m28299a(new C21649k(1, 1, InterfaceC7844g.class));
        aVar.m28299a(new C21649k((C21659u<?>) c21659u, 1, 0));
        aVar.f70258f = new C2628S(c21659u, 3);
        arrayList.add(aVar.m28300b());
        arrayList.add(C7843f.m10284a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(C7843f.m10284a("fire-core", "21.0.0"));
        arrayList.add(C7843f.m10284a("device-name", m23022a(Build.PRODUCT)));
        arrayList.add(C7843f.m10284a("device-model", m23022a(Build.DEVICE)));
        arrayList.add(C7843f.m10284a("device-brand", m23022a(Build.BRAND)));
        arrayList.add(C7843f.m10285b("android-target-sdk", new C1902c()));
        arrayList.add(C7843f.m10285b("android-min-sdk", new C1903d(3)));
        arrayList.add(C7843f.m10285b("android-platform", new C2282P()));
        arrayList.add(C7843f.m10285b("android-installer", new C2533x()));
        try {
            string = C8533j.f29519e.toString();
        } catch (NoClassDefFoundError unused) {
            string = null;
        }
        if (string != null) {
            arrayList.add(C7843f.m10284a("kotlin", string));
        }
        return arrayList;
    }
}
