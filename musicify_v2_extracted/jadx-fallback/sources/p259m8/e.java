package p259m8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile p259m8.e f65166c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.util.HashSet f65167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m8.e.a f65168b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.g<com.apple.android.music.model.FollowsResponse, p522zh.m<com.apple.android.music.model.FollowsResponse>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p259m8.e f65169a;

        public a(p259m8.e r1) {
                r0 = this;
                r0.<init>()
                r0.f65169a = r1
                return
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final p522zh.m<com.apple.android.music.model.FollowsResponse> mo3apply(com.apple.android.music.model.FollowsResponse r4) throws java.lang.Throwable {
                r3 = this;
                com.apple.android.music.model.FollowsResponse r4 = (com.apple.android.music.model.FollowsResponse) r4
                m8.e r0 = r3.f65169a
                java.util.HashSet r0 = r0.f65167a
                if (r0 != 0) goto L11
                m8.e r0 = r3.f65169a
                java.util.HashSet r1 = new java.util.HashSet
                r1.<init>()
                r0.f65167a = r1
            L11:
                java.util.List r0 = r4.getFollows()
                boolean r1 = r0.isEmpty()
                if (r1 == 0) goto L20
                Mh.k r3 = p522zh.m.g(r4)
                return r3
            L20:
                java.util.Iterator r4 = r0.iterator()
            L24:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L3c
                java.lang.Object r1 = r4.next()
                com.apple.android.music.model.Follow r1 = (com.apple.android.music.model.Follow) r1
                m8.e r2 = r3.f65169a
                java.util.HashSet r2 = r2.f65167a
                java.lang.String r1 = r1.getId()
                r2.add(r1)
                goto L24
            L3c:
                m8.e r4 = r3.f65169a
                r1 = 1
                java.lang.Object r0 = J3.C1366x.b(r1, r0)
                com.apple.android.music.model.Follow r0 = (com.apple.android.music.model.Follow) r0
                java.lang.String r0 = r0.getId()
                r4.getClass()
                Mh.a r4 = p259m8.e.a(r0)
                Mh.i r3 = r4.f(r3)
                return r3
        }
    }

    public e() {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f65167a = r0
            m8.e$a r0 = new m8.e$a
            r0.<init>(r1)
            r1.f65168b = r0
            return
    }

    public static Mh.a a(java.lang.String r2) {
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            long r0 = r0.dsid()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            kb.g r1 = new kb.g
            r1.<init>(r0, r2)
            Mh.a r2 = new Mh.a
            r2.<init>(r1)
            return r2
    }

    public static synchronized p259m8.e b() {
            java.lang.Class<m8.e> r0 = p259m8.e.class
            monitor-enter(r0)
            m8.e r1 = p259m8.e.f65166c     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            m8.e r1 = new m8.e     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            p259m8.e.f65166c = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r1 = move-exception
            goto L15
        L11:
            m8.e r1 = p259m8.e.f65166c     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)
            return r1
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r1
    }
}
