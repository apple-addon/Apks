package A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements E1.Z, C3.C1004w.a, W0.i, com.airbnb.epoxy.AbstractC3245w.b, Tf.e {
    public static int c(int r0, java.lang.String r1) {
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r1 = r1.length()
            int r1 = r1 + r0
            return r1
    }

    public static java.lang.String d(java.lang.String r1, java.lang.String r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static void e(java.util.HashMap r0, java.lang.String r1, java.lang.Integer r2, int r3, java.lang.String r4) {
            r0.put(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0.put(r4, r1)
            return
    }

    @Override // E1.Z
    public E1.Y a(p507z1.C7015c r2) {
            r1 = this;
            E1.Y r1 = new E1.Y
            E1.B$a$a r0 = E1.B.a.f3049a
            r1.<init>(r2, r0)
            return r1
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r3) {
            r2 = this;
            z3.w$j r3 = (p509z3.C7059w.j) r3
            r3.getClass()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r0 = p509z3.C7059w.j.f87100h
            android.net.Uri r1 = r3.f87106a
            r2.putParcelable(r0, r1)
            java.lang.String r0 = r3.f87107b
            if (r0 == 0) goto L1a
            java.lang.String r1 = p509z3.C7059w.j.f87101i
            r2.putString(r1, r0)
        L1a:
            java.lang.String r0 = r3.f87108c
            if (r0 == 0) goto L23
            java.lang.String r1 = p509z3.C7059w.j.f87102j
            r2.putString(r1, r0)
        L23:
            int r0 = r3.f87109d
            if (r0 == 0) goto L2c
            java.lang.String r1 = p509z3.C7059w.j.f87103k
            r2.putInt(r1, r0)
        L2c:
            int r0 = r3.f87110e
            if (r0 == 0) goto L35
            java.lang.String r1 = p509z3.C7059w.j.l
            r2.putInt(r1, r0)
        L35:
            java.lang.String r0 = r3.f87111f
            if (r0 == 0) goto L3e
            java.lang.String r1 = p509z3.C7059w.j.f87104m
            r2.putString(r1, r0)
        L3e:
            java.lang.String r3 = r3.f87112g
            if (r3 == 0) goto L47
            java.lang.String r0 = p509z3.C7059w.j.f87105n
            r2.putString(r0, r3)
        L47:
            return r2
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = com.apple.android.music.library2.LibraryUpsellEpoxyController.a(r1, r2, r3)
            return r0
    }

    @Override // W0.i
    public double h(double r1) {
            r0 = this;
            float[] r0 = W0.e.f24662a
            W0.p r0 = W0.e.f24664c
            double r0 = W0.e.b(r0, r1)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
