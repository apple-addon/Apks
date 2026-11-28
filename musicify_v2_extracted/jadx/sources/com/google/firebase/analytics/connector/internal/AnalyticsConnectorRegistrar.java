package com.google.firebase.analytics.connector.internal;

import Mg.d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.apple.android.music.library3.librarypin.j;
import com.google.android.gms.internal.measurement.C0;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p229kg.f;
import p267mg.a;
import p267mg.c;
import p283ne.C5538m;
import p326pg.b;
import p326pg.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public static a lambda$getComponents$0(b bVar) {
        f fVar = (f) bVar.a(f.class);
        Context context = (Context) bVar.a(Context.class);
        d dVar = (d) bVar.a(d.class);
        C5538m.h(fVar);
        C5538m.h(context);
        C5538m.h(dVar);
        C5538m.h(context.getApplicationContext());
        if (p267mg.b.f65473c == null) {
            synchronized (p267mg.b.class) {
                try {
                    if (p267mg.b.f65473c == null) {
                        Bundle bundle = new Bundle(1);
                        fVar.a();
                        if ("[DEFAULT]".equals(fVar.f62894b)) {
                            dVar.b(new c(), new p267mg.d());
                            bundle.putBoolean("dataCollectionDefaultEnabled", fVar.g());
                        }
                        p267mg.b.f65473c = new p267mg.b(C0.a(context, bundle).f53399d);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return p267mg.b.f65473c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<p326pg.a<?>> getComponents() {
        p326pg.a.C0805a c0805aA = p326pg.a.a(a.class);
        c0805aA.a(k.a(f.class));
        c0805aA.a(k.a(Context.class));
        c0805aA.a(k.a(d.class));
        c0805aA.f68567f = new j(7);
        c0805aA.c(2);
        return Arrays.asList(c0805aA.b(), Xg.f.a("fire-analytics", "22.3.0"));
    }
}
