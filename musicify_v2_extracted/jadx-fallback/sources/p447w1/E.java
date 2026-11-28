package p447w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p447w1.K<java.lang.Boolean> f80105a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p447w1.K<java.lang.String> f80106b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<java.lang.String, java.lang.String, java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w1.E.a f80107a = null;

        static {
                w1.E$a r0 = new w1.E$a
                r1 = 2
                r0.<init>(r1)
                w1.E.a.f80107a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.String invoke(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String r2 = (java.lang.String) r2
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.p<java.lang.Boolean, java.lang.Boolean, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w1.E.b f80108a = null;

        static {
                w1.E$b r0 = new w1.E$b
                r1 = 2
                r0.<init>(r1)
                w1.E.b.f80108a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Boolean invoke(java.lang.Boolean r1, java.lang.Boolean r2) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                r2.booleanValue()
                return r1
        }
    }

    static {
            w1.K r0 = new w1.K
            r1 = 0
            w1.E$b r2 = w1.E.b.f80108a
            java.lang.String r3 = "TestTagsAsResourceId"
            r0.<init>(r3, r1, r2)
            p447w1.E.f80105a = r0
            w1.K r0 = new w1.K
            r1 = 1
            w1.E$a r2 = w1.E.a.f80107a
            java.lang.String r3 = "AccessibilityClassName"
            r0.<init>(r3, r1, r2)
            p447w1.E.f80106b = r0
            return
    }
}
