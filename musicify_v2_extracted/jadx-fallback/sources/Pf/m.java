package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends Pf.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.os.IBinder f15441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pf.o f15442c;

    public m(Pf.o r1, android.os.IBinder r2) {
            r0 = this;
            r0.f15442c = r1
            r0.f15441b = r2
            r0.<init>()
            return
    }

    @Override // Pf.h
    public final void a() {
            r5 = this;
            Pf.o r0 = r5.f15442c
            int r1 = Pf.d.f15434f
            android.os.IBinder r5 = r5.f15441b
            if (r5 != 0) goto La
            r5 = 0
            goto L1e
        La:
            java.lang.String r1 = "com.google.android.play.core.inappreview.protocol.IInAppReviewService"
            android.os.IInterface r1 = r5.queryLocalInterface(r1)
            boolean r2 = r1 instanceof Pf.e
            if (r2 == 0) goto L18
            r5 = r1
            Pf.e r5 = (Pf.e) r5
            goto L1e
        L18:
            Pf.c r1 = new Pf.c
            r1.<init>(r5)
            r5 = r1
        L1e:
            Pf.e r5 = (Pf.e) r5
            Pf.p r0 = r0.f15444a
            r0.f15457m = r5
            Pf.g r5 = r0.f15447b
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "linkToDeath"
            r5.a(r3, r2)
            Pf.e r5 = r0.f15457m     // Catch: android.os.RemoteException -> L3a
            android.os.IBinder r5 = r5.asBinder()     // Catch: android.os.RemoteException -> L3a
            Pf.i r2 = r0.f15455j     // Catch: android.os.RemoteException -> L3a
            r5.linkToDeath(r2, r1)     // Catch: android.os.RemoteException -> L3a
            goto L51
        L3a:
            java.lang.Object[] r5 = new java.lang.Object[r1]
            Pf.g r2 = r0.f15447b
            r2.getClass()
            r3 = 6
            java.lang.String r4 = "PlayCore"
            boolean r3 = android.util.Log.isLoggable(r4, r3)
            if (r3 == 0) goto L51
            java.lang.String r2 = r2.f15435a
            java.lang.String r3 = "linkToDeath failed"
            Pf.g.b(r2, r3, r5)
        L51:
            r0.f15452g = r1
            java.util.ArrayList r5 = r0.f15449d
            java.util.Iterator r5 = r5.iterator()
        L59:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L69
            java.lang.Object r1 = r5.next()
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r1.run()
            goto L59
        L69:
            java.util.ArrayList r5 = r0.f15449d
            r5.clear()
            return
    }
}
