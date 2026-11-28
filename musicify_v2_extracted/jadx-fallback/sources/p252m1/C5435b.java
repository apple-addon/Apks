package p252m1;

/* JADX INFO: renamed from: m1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5435b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p252m1.C5461o f64951a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p252m1.C5461o f64952b = null;

    /* JADX INFO: renamed from: m1.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<java.lang.Integer, java.lang.Integer, java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p252m1.C5435b.a f64953a = null;

        static {
                m1.b$a r0 = new m1.b$a
                java.lang.String r4 = "min(II)I"
                r5 = 1
                r1 = 2
                java.lang.Class<qi.a> r2 = p347qi.a.class
                java.lang.String r3 = "min"
                r0.<init>(r1, r2, r3, r4, r5)
                p252m1.C5435b.a.f64953a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Integer invoke(java.lang.Integer r1, java.lang.Integer r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r0 = r1.intValue()
                java.lang.Number r2 = (java.lang.Number) r2
                int r1 = r2.intValue()
                int r0 = java.lang.Math.min(r0, r1)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: renamed from: m1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class C0768b extends kotlin.jvm.internal.C5267k implements p308oi.p<java.lang.Integer, java.lang.Integer, java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p252m1.C5435b.C0768b f64954a = null;

        static {
                m1.b$b r0 = new m1.b$b
                java.lang.String r4 = "max(II)I"
                r5 = 1
                r1 = 2
                java.lang.Class<qi.a> r2 = p347qi.a.class
                java.lang.String r3 = "max"
                r0.<init>(r1, r2, r3, r4, r5)
                p252m1.C5435b.C0768b.f64954a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Integer invoke(java.lang.Integer r1, java.lang.Integer r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r0 = r1.intValue()
                java.lang.Number r2 = (java.lang.Number) r2
                int r1 = r2.intValue()
                int r0 = java.lang.Math.max(r0, r1)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
        }
    }

    static {
            m1.o r0 = new m1.o
            m1.b$a r1 = p252m1.C5435b.a.f64953a
            r0.<init>(r1)
            p252m1.C5435b.f64951a = r0
            m1.o r0 = new m1.o
            m1.b$b r1 = p252m1.C5435b.C0768b.f64954a
            r0.<init>(r1)
            p252m1.C5435b.f64952b = r0
            return
    }
}
