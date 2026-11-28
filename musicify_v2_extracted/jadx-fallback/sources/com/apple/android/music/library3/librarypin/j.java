package com.apple.android.music.library3.librarypin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements Re.Q, Wc.c, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44710a;

    public /* synthetic */ j(int r1) {
            r0 = this;
            r0.f44710a = r1
            r0.<init>()
            return
    }

    public static byte[] d(java.lang.String r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            r0 = 11
            byte[] r1 = android.util.Base64.decode(r1, r0)
            return r1
    }

    public static java.lang.String e(byte[] r1) {
            if (r1 != 0) goto L4
            r1 = 0
            return r1
        L4:
            r0 = 11
            java.lang.String r1 = android.util.Base64.encodeToString(r1, r0)
            return r1
    }

    public static final p506z0.InterfaceC7000t0 f(androidx.lifecycle.H r3, java.lang.Object r4, p506z0.InterfaceC6988n r5, int r6) {
            z0.O0<androidx.lifecycle.C> r6 = p333q3.c.f69365a
            java.lang.Object r6 = r5.y(r6)
            androidx.lifecycle.C r6 = (androidx.lifecycle.C) r6
            java.lang.Object r0 = r5.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L21
            boolean r0 = r3.isInitialized()
            if (r0 == 0) goto L1a
            java.lang.Object r4 = r3.getValue()
        L1a:
            z0.C0 r0 = C4.f.h(r4)
            r5.t(r0)
        L21:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            boolean r4 = r5.C(r3)
            boolean r2 = r5.C(r6)
            r4 = r4 | r2
            java.lang.Object r2 = r5.A()
            if (r4 != 0) goto L34
            if (r2 != r1) goto L3d
        L34:
            I0.a r2 = new I0.a
            r4 = 0
            r2.<init>(r3, r6, r0, r4)
            r5.t(r2)
        L3d:
            oi.l r2 = (p308oi.l) r2
            p506z0.V.a(r3, r6, r2, r5)
            return r0
    }

    public static final p506z0.InterfaceC7000t0 g(androidx.lifecycle.H r2, p506z0.InterfaceC6988n r3) {
            java.lang.Object r0 = r2.getValue()
            r1 = 0
            z0.t0 r2 = f(r2, r0, r3, r1)
            return r2
    }

    public static final java.lang.Object h(java.util.Set r1, java.lang.Enum r2, java.lang.Enum r3, java.lang.Enum r4, boolean r5) {
            if (r5 == 0) goto L25
            boolean r5 = r1.contains(r2)
            r0 = 0
            if (r5 == 0) goto Lb
            r1 = r2
            goto L14
        Lb:
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto L13
            r1 = r3
            goto L14
        L13:
            r1 = r0
        L14:
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            if (r2 == 0) goto L21
            boolean r2 = kotlin.jvm.internal.l.c(r4, r3)
            if (r2 == 0) goto L21
            return r0
        L21:
            if (r4 != 0) goto L24
            return r1
        L24:
            return r4
        L25:
            if (r4 == 0) goto L2f
            java.util.LinkedHashSet r1 = p042bi.L.v(r1, r4)
            java.util.Set r1 = p042bi.v.R0(r1)
        L2f:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.Object r1 = p042bi.v.A0(r1)
            return r1
    }

    public static void i(int r2, java.lang.String r3) {
            if (r2 <= 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r3 = " > 0 required but it was "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            r0.<init>(r2)
            throw r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f44710a
            switch(r0) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.T4 r0 = com.google.android.gms.internal.measurement.T4.f53605b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.S4 r0 = (com.google.android.gms.internal.measurement.S4) r0
            boolean r0 = r0.b()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            com.google.android.gms.internal.measurement.l5 r0 = com.google.android.gms.internal.measurement.C4642l5.f53812b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.k5 r0 = (com.google.android.gms.internal.measurement.InterfaceC4635k5) r0
            boolean r0 = r0.a()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // Wc.c
    public Kc.v b(Kc.v r4, Ic.i r5) {
            r3 = this;
            java.lang.Object r3 = r4.get()
            Vc.c r3 = (Vc.c) r3
            Vc.c$a r3 = r3.f24119a
            Vc.f r3 = r3.f24129a
            Gc.e r3 = r3.f24131a
            java.nio.ByteBuffer r3 = r3.f5283d
            java.nio.ByteBuffer r3 = r3.asReadOnlyBuffer()
            Sc.b r4 = new Sc.b
            java.util.concurrent.atomic.AtomicReference<byte[]> r5 = p103ed.a.f57216a
            boolean r5 = r3.isReadOnly()
            if (r5 != 0) goto L34
            boolean r5 = r3.hasArray()
            if (r5 == 0) goto L34
            ed.a$b r5 = new ed.a$b
            byte[] r0 = r3.array()
            int r1 = r3.arrayOffset()
            int r2 = r3.limit()
            r5.<init>(r0, r1, r2)
            goto L35
        L34:
            r5 = 0
        L35:
            if (r5 == 0) goto L47
            int r0 = r5.f57219a
            if (r0 != 0) goto L47
            byte[] r0 = r5.f57221c
            int r0 = r0.length
            int r5 = r5.f57220b
            if (r5 != r0) goto L47
            byte[] r3 = r3.array()
            goto L5c
        L47:
            java.nio.ByteBuffer r3 = r3.asReadOnlyBuffer()
            int r5 = r3.limit()
            byte[] r5 = new byte[r5]
            r0 = 0
            java.nio.Buffer r0 = r3.position(r0)
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            r3.get(r5)
            r3 = r5
        L5c:
            r4.<init>(r3)
            return r4
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            mg.a r0 = com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar.lambda$getComponents$0(r1)
            return r0
    }
}
