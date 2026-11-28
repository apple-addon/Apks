package com.google.firebase.datatransport;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.Keep
public class TransportRegistrar implements com.google.firebase.components.ComponentRegistrar {
    private static final java.lang.String LIBRARY_NAME = "fire-transport";

    public TransportRegistrar() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ Ed.i a(p326pg.v r0) {
            Ed.i r0 = lambda$getComponents$2(r0)
            return r0
    }

    public static /* synthetic */ Ed.i b(p326pg.v r0) {
            Ed.i r0 = lambda$getComponents$1(r0)
            return r0
    }

    public static /* synthetic */ Ed.i c(p326pg.v r0) {
            Ed.i r0 = lambda$getComponents$0(r0)
            return r0
    }

    private static /* synthetic */ Ed.i lambda$getComponents$0(p326pg.b r1) {
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r1 = r1.a(r0)
            android.content.Context r1 = (android.content.Context) r1
            Hd.y.b(r1)
            Hd.y r1 = Hd.y.a()
            Fd.a r0 = Fd.a.f4376f
            Hd.v r1 = r1.c(r0)
            return r1
    }

    private static /* synthetic */ Ed.i lambda$getComponents$1(p326pg.b r1) {
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r1 = r1.a(r0)
            android.content.Context r1 = (android.content.Context) r1
            Hd.y.b(r1)
            Hd.y r1 = Hd.y.a()
            Fd.a r0 = Fd.a.f4376f
            Hd.v r1 = r1.c(r0)
            return r1
    }

    private static /* synthetic */ Ed.i lambda$getComponents$2(p326pg.b r1) {
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r1 = r1.a(r0)
            android.content.Context r1 = (android.content.Context) r1
            Hd.y.b(r1)
            Hd.y r1 = Hd.y.a()
            Fd.a r0 = Fd.a.f4375e
            Hd.v r1 = r1.c(r0)
            return r1
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public java.util.List<p326pg.a<?>> getComponents() {
            r6 = this;
            java.lang.Class<Ed.i> r6 = Ed.i.class
            pg.a$a r0 = p326pg.a.a(r6)
            java.lang.String r1 = "fire-transport"
            r0.f68562a = r1
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            pg.k r3 = p326pg.k.a(r2)
            r0.a(r3)
            F9.g r3 = new F9.g
            r4 = 1
            r3.<init>(r4)
            r0.f68567f = r3
            pg.a r0 = r0.b()
            pg.u r3 = new pg.u
            java.lang.Class<Gg.a> r4 = Gg.a.class
            r3.<init>(r4, r6)
            pg.a$a r3 = p326pg.a.b(r3)
            pg.k r4 = p326pg.k.a(r2)
            r3.a(r4)
            F9.h r4 = new F9.h
            r5 = 1
            r4.<init>(r5)
            r3.f68567f = r4
            pg.a r3 = r3.b()
            pg.u r4 = new pg.u
            java.lang.Class<Gg.b> r5 = Gg.b.class
            r4.<init>(r5, r6)
            pg.a$a r6 = p326pg.a.b(r4)
            pg.k r2 = p326pg.k.a(r2)
            r6.a(r2)
            F9.i r2 = new F9.i
            r2.<init>()
            r6.f68567f = r2
            pg.a r6 = r6.b()
            java.lang.String r2 = "19.0.0"
            pg.a r1 = Xg.f.a(r1, r2)
            pg.a[] r6 = new p326pg.a[]{r0, r3, r6, r1}
            java.util.List r6 = java.util.Arrays.asList(r6)
            return r6
    }
}
