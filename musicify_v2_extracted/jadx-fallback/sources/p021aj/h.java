package p021aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p021aj.h f29181b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<Yi.u> f29182a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p021aj.h a(Yi.v r2) {
                java.lang.String r0 = "table"
                kotlin.jvm.internal.l.g(r2, r0)
                java.util.List<Yi.u> r0 = r2.f27425b
                int r0 = r0.size()
                if (r0 != 0) goto L10
                aj.h r2 = p021aj.h.f29181b
                return r2
            L10:
                aj.h r0 = new aj.h
                java.util.List<Yi.u> r2 = r2.f27425b
                java.lang.String r1 = "getRequirementList(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }
    }

    static {
            aj.h r0 = new aj.h
            bi.x r1 = p042bi.x.f36258a
            r0.<init>(r1)
            p021aj.h.f29181b = r0
            return
    }

    public h(java.util.List<Yi.u> r1) {
            r0 = this;
            r0.<init>()
            r0.f29182a = r1
            return
    }
}
