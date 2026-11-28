package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hi.Q.a f6420a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Hi.Q.a f6421a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ei.C f6422b = null;

        static {
                Hi.Q$a r0 = new Hi.Q$a
                r0.<init>()
                Hi.Q.a.f6421a = r0
                Ei.C r0 = new Ei.C
                java.lang.String r1 = "PackageViewDescriptorFactory"
                r2 = 0
                r0.<init>(r1, r2)
                Hi.Q.a.f6422b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Hi.Q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Hi.Q.b f6423b = null;

        static {
                Hi.Q$b r0 = new Hi.Q$b
                r0.<init>()
                Hi.Q.b.f6423b = r0
                return
        }

        @Override // Hi.Q
        public final Hi.H a(Hi.N r1, p087dj.c r2, p408tj.c r3) {
                r0 = this;
                java.lang.String r0 = "module"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "fqName"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "storageManager"
                kotlin.jvm.internal.l.g(r3, r0)
                Hi.H r0 = new Hi.H
                r0.<init>(r1, r2, r3)
                return r0
        }
    }

    static {
            Hi.Q$a r0 = Hi.Q.a.f6421a
            Hi.Q.f6420a = r0
            return
    }

    Hi.H a(Hi.N r1, p087dj.c r2, p408tj.c r3);
}
