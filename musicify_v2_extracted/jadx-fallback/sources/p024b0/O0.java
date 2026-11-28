package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0.O0.b f34330a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends kotlin.jvm.internal.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b0.O0.a f34331a = null;

        static {
                b0.O0$a r0 = new b0.O0$a
                java.lang.String r1 = "isCtrlPressed-ZmokQxo(Landroid/view/KeyEvent;)Z"
                r2 = 1
                java.lang.Class<g1.c> r3 = p133g1.c.class
                java.lang.String r4 = "isCtrlPressed"
                r0.<init>(r3, r4, r1, r2)
                b0.O0.a.f34331a = r0
                return
        }

        @Override // kotlin.jvm.internal.x, p445vi.n
        public final java.lang.Object get(java.lang.Object r1) {
                r0 = this;
                g1.b r1 = (p133g1.b) r1
                android.view.KeyEvent r0 = r1.f58485a
                boolean r0 = r0.isCtrlPressed()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Mf.c f34332a;

        public b(Mf.c r1) {
                r0 = this;
                r0.<init>()
                r0.f34332a = r1
                return
        }
    }

    static {
            b0.O0$a r0 = b0.O0.a.f34331a
            Mf.c r1 = new Mf.c
            r1.<init>(r0)
            b0.O0$b r0 = new b0.O0$b
            r0.<init>(r1)
            p024b0.O0.f34330a = r0
            return
    }
}
