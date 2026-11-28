package J3;

/* JADX INFO: renamed from: J3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1342i implements C3.C1004w.a, Dh.e, Tf.e {
    public static int a(int r0, int r1, int r2) {
            int r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.m1(r0)
            int r0 = r0 + r1
            int r0 = r0 + r2
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.pushnotifications.PushNotificationsHandler.b(r1)
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r5) {
            r4 = this;
            android.os.Bundle r5 = (android.os.Bundle) r5
            java.lang.String r4 = z3.Q.a.f86677f
            android.os.Bundle r4 = r5.getBundle(r4)
            r4.getClass()
            z3.N r4 = p509z3.N.a(r4)
            java.lang.String r0 = z3.Q.a.f86678g
            int[] r0 = r5.getIntArray(r0)
            int r1 = r4.f86550a
            int[] r2 = new int[r1]
            java.lang.Object r0 = Tf.g.a(r0, r2)
            int[] r0 = (int[]) r0
            java.lang.String r2 = z3.Q.a.f86679h
            boolean[] r2 = r5.getBooleanArray(r2)
            boolean[] r1 = new boolean[r1]
            java.lang.Object r1 = Tf.g.a(r2, r1)
            boolean[] r1 = (boolean[]) r1
            java.lang.String r2 = z3.Q.a.f86680i
            r3 = 0
            boolean r5 = r5.getBoolean(r2, r3)
            z3.Q$a r2 = new z3.Q$a
            r2.<init>(r4, r5, r0, r1)
            return r2
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
