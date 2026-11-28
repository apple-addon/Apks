package p124fd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p124fd.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f58116a;

        public final void a() {
                r1 = this;
                boolean r1 = r1.f58116a
                if (r1 != 0) goto L5
                return
            L5:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Already released"
                r1.<init>(r0)
                throw r1
        }
    }
}
