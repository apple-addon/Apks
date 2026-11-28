package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends p186ie.w {
    @Override // p186ie.w
    public final void a(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "ack"
            r1 = 0
            boolean r3 = r3.getBoolean(r0, r1)
            r0 = 0
            if (r3 == 0) goto L1c
            java.lang.String r3 = "MessengerIpcClient"
            r1 = 3
            boolean r3 = android.util.Log.isLoggable(r3, r1)
            if (r3 == 0) goto L16
            r2.toString()
        L16:
            Ve.l r2 = r2.f59832b
            r2.b(r0)
            return
        L1c:
            ie.x r3 = new ie.x
            java.lang.String r1 = "Invalid response to one way request"
            r3.<init>(r1, r0)
            r2.c(r3)
            return
    }

    @Override // p186ie.w
    public final boolean b() {
            r0 = this;
            r0 = 1
            return r0
    }
}
