package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Dh.e, C3.C1004w.a, J4.G2.e {
    public static android.content.Intent a(android.content.Context r1, java.lang.Class r2, java.lang.String r3, int r4) {
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r1, r2)
            r0.putExtra(r3, r4)
            return r0
    }

    public static java.lang.String b(int r0, java.lang.String r1, java.lang.StringBuilder r2) {
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r1, int r2) {
            r0 = this;
            r1.w(r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
