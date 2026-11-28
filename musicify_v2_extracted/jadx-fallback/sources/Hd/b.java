package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements C3.C1004w.a, C3.InterfaceC0997o, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6226a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f6226a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ b(J3.InterfaceC1328b.a r1, p509z3.r r2, I3.C1285f r3) {
            r0 = this;
            r1 = 1
            r0.f6226a = r1
            r0.<init>()
            return
    }

    public static java.lang.Object a(com.apple.android.music.storeapi.modelprivate.Response r0, com.google.gson.Gson r1, java.lang.Class r2, java.lang.String r3) {
            java.lang.String r0 = r0.bodyAsString()
            java.lang.Object r0 = r1.fromJson(r0, r2)
            kotlin.jvm.internal.l.f(r0, r3)
            return r0
    }

    public static java.util.Map b(java.util.HashMap r1) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r1)
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r0)
            return r1
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f6226a
            switch(r0) {
                case 2: goto L11;
                case 3: goto L5;
                case 4: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.apple.android.music.library.LibraryPrimaryViewModel.t(r1)
            return
        Lb:
            java.util.concurrent.ExecutorService r1 = (java.util.concurrent.ExecutorService) r1
            r1.shutdown()
            return
        L11:
            J4.n4 r1 = (J4.n4) r1
            r1.I()
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f6226a
            switch(r0) {
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            K3.h$a r1 = (K3.InterfaceC1605h.a) r1
            r1.d()
            return
        Lb:
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
