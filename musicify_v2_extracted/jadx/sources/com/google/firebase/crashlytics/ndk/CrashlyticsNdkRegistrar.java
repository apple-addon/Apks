package com.google.firebase.crashlytics.ndk;

import Bg.g;
import Xg.f;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p326pg.d;
import p326pg.k;
import p326pg.v;
import p443vg.C6353h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<p326pg.a<?>> getComponents() {
        p326pg.a.C0805a c0805aA = p326pg.a.a(p385sg.a.class);
        c0805aA.f68562a = "fire-cls-ndk";
        c0805aA.a(k.a(Context.class));
        c0805aA.f68567f = new d() { // from class: com.google.firebase.crashlytics.ndk.a
            @Override // p326pg.d
            public final Object c(v vVar) {
                this.f55558a.getClass();
                Context context = (Context) vVar.a(Context.class);
                return new Fg.b(new Fg.a(context, new JniNativeApi(context), new g(context)), !(C6353h.e(context, "com.google.firebase.crashlytics.unity_version", "string") != 0));
            }
        };
        c0805aA.c(2);
        return Arrays.asList(c0805aA.b(), f.a("fire-cls-ndk", "19.4.1"));
    }
}
