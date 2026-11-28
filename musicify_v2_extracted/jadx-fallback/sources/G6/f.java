package G6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum f extends java.lang.Enum<G6.f> {
    private static final /* synthetic */ G6.f[] $VALUES = null;
    public static final G6.f INSTANCE = null;
    private final G6.e receiver;

    static {
            G6.f r0 = new G6.f
            r0.<init>()
            G6.f.INSTANCE = r0
            G6.f[] r0 = new G6.f[]{r0}
            G6.f.$VALUES = r0
            return
    }

    public f() {
            r2 = this;
            java.lang.String r0 = "INSTANCE"
            r1 = 0
            r2.<init>(r0, r1)
            G6.e r0 = new G6.e
            r0.<init>()
            r1 = 0
            r0.f5060a = r1
            r2.receiver = r0
            return
    }

    public static G6.f valueOf(java.lang.String r1) {
            java.lang.Class<G6.f> r0 = G6.f.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            G6.f r1 = (G6.f) r1
            return r1
    }

    public static G6.f[] values() {
            G6.f[] r0 = G6.f.$VALUES
            java.lang.Object r0 = r0.clone()
            G6.f[] r0 = (G6.f[]) r0
            return r0
    }

    public final void a(android.content.Context r3) {
            r2 = this;
            G6.e r0 = r2.receiver
            boolean r1 = r0.f5060a
            if (r1 != 0) goto L19
            r1 = 1
            r0.f5060a = r1
            android.content.Context r3 = r3.getApplicationContext()
            G6.e r2 = r2.receiver
            android.content.IntentFilter r0 = new android.content.IntentFilter
            java.lang.String r1 = "android.net.conn.CONNECTIVITY_CHANGE"
            r0.<init>(r1)
            r3.registerReceiver(r2, r0)
        L19:
            return
    }

    public final void e(android.content.Context r2) {
            r1 = this;
            G6.e r0 = r1.receiver     // Catch: java.lang.Exception -> L14
            boolean r0 = r0.f5060a     // Catch: java.lang.Exception -> L14
            if (r0 == 0) goto L14
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Exception -> L14
            G6.e r0 = r1.receiver     // Catch: java.lang.Exception -> L14
            r2.unregisterReceiver(r0)     // Catch: java.lang.Exception -> L14
            G6.e r1 = r1.receiver     // Catch: java.lang.Exception -> L14
            r2 = 0
            r1.f5060a = r2     // Catch: java.lang.Exception -> L14
        L14:
            return
    }
}
