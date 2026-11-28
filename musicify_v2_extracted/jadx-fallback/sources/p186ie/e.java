package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Ve.InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ p186ie.e f59800a = null;

    static {
            ie.e r0 = new ie.e
            r0.<init>()
            p186ie.e.f59800a = r0
            return
    }

    @Override // Ve.InterfaceC2599b
    public final java.lang.Object c(Ve.k r2) {
            r1 = this;
            boolean r1 = r2.o()
            if (r1 == 0) goto Ld
            java.lang.Object r1 = r2.k()
            android.os.Bundle r1 = (android.os.Bundle) r1
            return r1
        Ld:
            java.lang.String r1 = "Rpc"
            r0 = 3
            boolean r1 = android.util.Log.isLoggable(r1, r0)
            if (r1 != 0) goto L17
            goto L24
        L17:
            java.lang.Exception r1 = r2.j()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r0 = "Error making request: "
            r0.concat(r1)
        L24:
            java.io.IOException r1 = new java.io.IOException
            java.lang.Exception r2 = r2.j()
            java.lang.String r0 = "SERVICE_NOT_AVAILABLE"
            r1.<init>(r0, r2)
            throw r1
    }
}
