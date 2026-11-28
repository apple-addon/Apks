package J3;

/* JADX INFO: renamed from: J3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1344j implements C3.C1004w.a, J4.BinderC1495z1.a, Dh.e, com.airbnb.epoxy.AbstractC3245w.b {
    public static int a(int r0, int r1, int r2, int r3) {
            int r0 = com.google.protobuf.AbstractC4896k.s(r0)
            int r0 = r0 + r1
            int r0 = r0 + r2
            int r0 = r0 + r3
            return r0
    }

    public static Q.l c(p506z0.C6994q r1) {
            Q.l r0 = new Q.l
            r0.<init>()
            r1.t(r0)
            return r0
    }

    public static Re.K2 d(Re.R0 r0) {
            Re.K2 r0 = r0.s()
            r0.g()
            r0.n()
            return r0
    }

    public static java.lang.String e(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            r0.append(r5)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static void g(int r1, java.lang.String r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            com.google.android.exoplayer2.util.Log.w(r3, r1)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            int r0 = com.apple.android.music.common.SwipingAddDownloadStateButton.f40662L
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int r1, int r2, int r3) {
            r0 = this;
            int r0 = com.apple.android.music.library2.LibraryMainContentEpoxyController.f(r1, r2, r3)
            return r0
    }

    @Override // J4.BinderC1495z1.a
    public void f(J4.C1391e1 r2) {
            r1 = this;
            boolean r1 = r2.k()
            if (r1 != 0) goto L7
            return
        L7:
            J4.B r1 = r2.t0()
            r1.getClass()
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Handler r0 = r1.f7998e
            android.os.Looper r0 = r0.getLooper()
            if (r2 != r0) goto L1c
            r2 = 1
            goto L1d
        L1c:
            r2 = 0
        L1d:
            F3.m.y(r2)
            J4.B$a r1 = r1.f7997d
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
