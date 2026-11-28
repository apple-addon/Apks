package J3;

/* JADX INFO: renamed from: J3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1358q implements C3.C1004w.a, J4.G2.e, C3.InterfaceC0997o {
    public static java.lang.Object a(com.apple.android.music.storeapi.model.BagConfig r1, java.lang.String r2, java.lang.String r3) {
            com.apple.android.music.storeapi.model.BagConfig$BagValueReader r0 = new com.apple.android.music.storeapi.model.BagConfig$BagValueReader
            r0.<init>(r1, r2, r3)
            java.lang.Object r1 = r0.value()
            return r1
    }

    public static java.lang.String b(int r1, int r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r3)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static java.lang.String d(int r1, java.lang.String r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static void e(float r0, java.lang.String r1, java.lang.StringBuilder r2) {
            java.lang.String r0 = O1.f.g(r0)
            r2.append(r0)
            r2.append(r1)
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            J4.n4 r1 = (J4.n4) r1
            r1.y()
            return
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r1, int r2) {
            r0 = this;
            r1.getClass()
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
