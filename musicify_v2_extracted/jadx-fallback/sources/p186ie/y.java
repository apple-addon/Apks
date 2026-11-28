package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends p186ie.w {
    @Override // p186ie.w
    public final void a(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "data"
            android.os.Bundle r3 = r3.getBundle(r0)
            if (r3 != 0) goto La
            android.os.Bundle r3 = android.os.Bundle.EMPTY
        La:
            java.lang.String r0 = "MessengerIpcClient"
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 == 0) goto L19
            r2.toString()
            java.lang.String.valueOf(r3)
        L19:
            Ve.l r2 = r2.f59832b
            r2.b(r3)
            return
    }

    @Override // p186ie.w
    public final boolean b() {
            r0 = this;
            r0 = 0
            return r0
    }
}
