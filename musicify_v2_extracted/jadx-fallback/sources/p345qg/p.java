package p345qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum p extends java.lang.Enum<p345qg.p> implements java.util.concurrent.Executor {
    private static final /* synthetic */ p345qg.p[] $VALUES = null;

    @android.annotation.SuppressLint({"ThreadPoolCreation"})
    private static final android.os.Handler HANDLER = null;
    public static final p345qg.p INSTANCE = null;

    static {
            qg.p r0 = new qg.p
            java.lang.String r1 = "INSTANCE"
            r2 = 0
            r0.<init>(r1, r2)
            p345qg.p.INSTANCE = r0
            qg.p[] r0 = new p345qg.p[]{r0}
            p345qg.p.$VALUES = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            p345qg.p.HANDLER = r0
            return
    }

    public p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p345qg.p valueOf(java.lang.String r1) {
            java.lang.Class<qg.p> r0 = p345qg.p.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            qg.p r1 = (p345qg.p) r1
            return r1
    }

    public static p345qg.p[] values() {
            qg.p[] r0 = p345qg.p.$VALUES
            java.lang.Object r0 = r0.clone()
            qg.p[] r0 = (p345qg.p[]) r0
            return r0
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r1) {
            r0 = this;
            android.os.Handler r0 = p345qg.p.HANDLER
            r0.post(r1)
            return
    }
}
