package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p038Bg.C0402g;
import p125Fg.C1429a;
import p125Fg.C1430b;
import p493Xg.C7843f;
import pg.C21639a;
import pg.C21649k;
import pg.C21660v;
import pg.InterfaceC21642d;
import sg.InterfaceC23197a;
import vg.C23789h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<C21639a<?>> getComponents() {
        C21639a.a aVarM28296a = C21639a.m28296a(InterfaceC23197a.class);
        aVarM28296a.f70253a = "fire-cls-ndk";
        aVarM28296a.m28299a(C21649k.m28314a(Context.class));
        aVarM28296a.f70258f = new InterfaceC21642d() { // from class: com.google.firebase.crashlytics.ndk.a
            @Override // pg.InterfaceC21642d
            /* JADX INFO: renamed from: c */
            public final Object mo135c(C21660v c21660v) {
                this.f57032a.getClass();
                Context context = (Context) c21660v.mo28302a(Context.class);
                return new C1430b(new C1429a(context, new JniNativeApi(context), new C0402g(context)), !(C23789h.m30151e(context, "com.google.firebase.crashlytics.unity_version", "string") != 0));
            }
        };
        aVarM28296a.m28301c(2);
        return Arrays.asList(aVarM28296a.m28300b(), C7843f.m10284a("fire-cls-ndk", "19.4.1"));
    }
}
