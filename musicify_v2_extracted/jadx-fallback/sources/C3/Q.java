package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements C3.InterfaceC0992j {
    @Override // C3.InterfaceC0992j
    public final C3.S createHandler(android.os.Looper r2, android.os.Handler.Callback r3) {
            r1 = this;
            C3.S r1 = new C3.S
            android.os.Handler r0 = new android.os.Handler
            r0.<init>(r2, r3)
            r1.<init>(r0)
            return r1
    }

    @Override // C3.InterfaceC0992j
    public final long elapsedRealtime() {
            r2 = this;
            long r0 = android.os.SystemClock.elapsedRealtime()
            return r0
    }
}
