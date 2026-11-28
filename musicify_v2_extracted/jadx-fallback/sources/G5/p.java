package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G5.p.a f5055a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ G5.p.a f5056a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final G5.q f5057b = null;

        static {
                G5.p$a r0 = new G5.p$a
                r0.<init>()
                G5.p.a.f5056a = r0
                G5.q r0 = new G5.q
                r0.<init>()
                G5.p.a.f5057b = r0
                return
        }
    }

    static {
            G5.p$a r0 = G5.p.a.f5056a
            G5.p.f5055a = r0
            return
    }

    default G5.o a(android.content.Context r1) {
            r0 = this;
            ai.o r0 = new ai.o
            java.lang.String r1 = "Must override computeCurrentWindowMetrics(context) and provide an implementation."
            r0.<init>(r1)
            throw r0
    }
}
