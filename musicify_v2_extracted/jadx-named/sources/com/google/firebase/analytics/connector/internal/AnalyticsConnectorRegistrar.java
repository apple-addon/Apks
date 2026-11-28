package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.apple.android.music.library3.librarypin.C13012j;
import com.google.android.gms.internal.measurement.C16945C0;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import kg.C19945f;
import mg.C20657b;
import mg.C20659d;
import mg.ExecutorC20658c;
import mg.InterfaceC20656a;
import ne.C20856m;
import p269Mg.InterfaceC3746d;
import p493Xg.C7843f;
import pg.C21639a;
import pg.C21649k;
import pg.InterfaceC21640b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public static InterfaceC20656a lambda$getComponents$0(InterfaceC21640b interfaceC21640b) {
        C19945f c19945f = (C19945f) interfaceC21640b.mo28302a(C19945f.class);
        Context context = (Context) interfaceC21640b.mo28302a(Context.class);
        InterfaceC3746d interfaceC3746d = (InterfaceC3746d) interfaceC21640b.mo28302a(InterfaceC3746d.class);
        C20856m.m27427h(c19945f);
        C20856m.m27427h(context);
        C20856m.m27427h(interfaceC3746d);
        C20856m.m27427h(context.getApplicationContext());
        if (C20657b.f67129c == null) {
            synchronized (C20657b.class) {
                try {
                    if (C20657b.f67129c == null) {
                        Bundle bundle = new Bundle(1);
                        c19945f.m26416a();
                        if ("[DEFAULT]".equals(c19945f.f64511b)) {
                            interfaceC3746d.mo5756b(new ExecutorC20658c(), new C20659d());
                            bundle.putBoolean("dataCollectionDefaultEnabled", c19945f.m26420g());
                        }
                        C20657b.f67129c = new C20657b(C16945C0.m20746a(context, bundle).f54840d);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return C20657b.f67129c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<C21639a<?>> getComponents() {
        C21639a.a aVarM28296a = C21639a.m28296a(InterfaceC20656a.class);
        aVarM28296a.m28299a(C21649k.m28314a(C19945f.class));
        aVarM28296a.m28299a(C21649k.m28314a(Context.class));
        aVarM28296a.m28299a(C21649k.m28314a(InterfaceC3746d.class));
        aVarM28296a.f70258f = new C13012j(7);
        aVarM28296a.m28301c(2);
        return Arrays.asList(aVarM28296a.m28300b(), C7843f.m10284a("fire-analytics", "22.3.0"));
    }
}
