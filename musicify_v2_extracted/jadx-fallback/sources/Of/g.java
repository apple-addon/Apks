package Of;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends Pf.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.l f15057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Of.i f15058c;

    public g(Of.i r1, Ve.l r2, Ve.l r3) {
            r0 = this;
            r0.f15058c = r1
            r0.f15057b = r3
            r0.<init>(r2)
            return
    }

    @Override // Pf.h
    public final void a() {
            r5 = this;
            Ve.l r0 = r5.f15057b
            Of.i r5 = r5.f15058c
            Pf.p r1 = r5.f15063a     // Catch: android.os.RemoteException -> L17
            Pf.e r1 = r1.f15457m     // Catch: android.os.RemoteException -> L17
            java.lang.String r2 = r5.f15064b     // Catch: android.os.RemoteException -> L17
            android.os.Bundle r3 = Of.j.a()     // Catch: android.os.RemoteException -> L17
            Of.h r4 = new Of.h     // Catch: android.os.RemoteException -> L17
            r4.<init>(r5, r0)     // Catch: android.os.RemoteException -> L17
            r1.c3(r2, r3, r4)     // Catch: android.os.RemoteException -> L17
            return
        L17:
            r1 = move-exception
            Pf.g r2 = Of.i.f15062c
            java.lang.String r5 = r5.f15064b
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r2.getClass()
            r3 = 6
            java.lang.String r4 = "PlayCore"
            boolean r3 = android.util.Log.isLoggable(r4, r3)
            if (r3 == 0) goto L33
            java.lang.String r2 = r2.f15435a
            java.lang.String r3 = "error requesting in-app review for %s"
            Pf.g.b(r2, r3, r5)
        L33:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            r5.<init>(r1)
            r0.c(r5)
            return
    }
}
