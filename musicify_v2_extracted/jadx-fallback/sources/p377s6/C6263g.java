package p377s6;

/* JADX INFO: renamed from: s6.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6263g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f75285a;

    /* JADX INFO: renamed from: s6.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.HashSet f75286a;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.HashSet r0 = new java.util.HashSet
                r0.<init>()
                r1.f75286a = r0
                return
        }
    }

    public /* synthetic */ C6263g(java.util.HashSet r3) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
            java.util.List r3 = java.util.Collections.unmodifiableList(r1)
            r0.<init>(r3)
            r2.f75285a = r0
            return
    }
}
