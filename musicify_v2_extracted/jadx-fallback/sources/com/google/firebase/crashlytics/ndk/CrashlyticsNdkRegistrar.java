package com.google.firebase.crashlytics.ndk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsNdkRegistrar implements com.google.firebase.components.ComponentRegistrar {
    public CrashlyticsNdkRegistrar() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final java.util.List<p326pg.a<?>> getComponents() {
            r3 = this;
            java.lang.Class<sg.a> r0 = p385sg.a.class
            pg.a$a r0 = p326pg.a.a(r0)
            java.lang.String r1 = "fire-cls-ndk"
            r0.f68562a = r1
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            pg.k r2 = p326pg.k.a(r2)
            r0.a(r2)
            com.google.firebase.crashlytics.ndk.a r2 = new com.google.firebase.crashlytics.ndk.a
            r2.<init>(r3)
            r0.f68567f = r2
            r3 = 2
            r0.c(r3)
            pg.a r3 = r0.b()
            java.lang.String r0 = "19.4.1"
            pg.a r0 = Xg.f.a(r1, r0)
            pg.a[] r3 = new p326pg.a[]{r3, r0}
            java.util.List r3 = java.util.Arrays.asList(r3)
            return r3
    }
}
