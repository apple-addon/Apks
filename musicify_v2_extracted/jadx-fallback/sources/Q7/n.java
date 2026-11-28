package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q7.n.a f15730a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.apple.android.music.model.notifications.InappPayload f15731b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(R7.a r1, android.content.Context r2) {
                if (r1 == 0) goto L11
                com.apple.android.music.model.notifications.NotificationsDB r2 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r2)
                java.lang.String r0 = r1.j()
                int r1 = r1.getViewCount()
                r2.updateCurrentUsage(r0, r1)
            L11:
                return
        }

        public static void c(com.apple.android.music.model.notifications.BannerTargetLocation r2, R7.a r3, p308oi.a r4, androidx.lifecycle.C r5, android.content.Context r6) {
                java.lang.String r0 = "targetLoc"
                kotlin.jvm.internal.l.g(r2, r0)
                androidx.lifecycle.x r5 = E.a.g(r5)
                Q7.l r0 = new Q7.l
                r1 = 0
                r0.<init>(r3, r4, r2, r1)
                r2 = 3
                Nj.J0 r2 = Nj.C1699g.c(r5, r1, r1, r0, r2)
                Q7.j r4 = new Q7.j
                r5 = 0
                r4.<init>(r3, r5, r6)
                r2.G(r4)
                return
        }

        public static Ah.e d(com.apple.android.music.model.notifications.BannerTargetLocation r4, androidx.lifecycle.MutableLiveData r5) {
                java.lang.String r0 = "targetLoc"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "bannerLiveData"
                kotlin.jvm.internal.l.g(r5, r0)
                com.apple.android.music.common.Q0 r0 = new com.apple.android.music.common.Q0
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication.a.a()
                r0.<init>()
                Nj.L0 r1 = Gj.p.c()
                Xj.c r2 = Nj.Y.f13596a
                Xj.b r2 = Xj.b.f26480b
                ei.e r1 = ei.e.a.C0675a.c(r1, r2)
                Uj.d r1 = Nj.H.a(r1)
                Q7.m r2 = new Q7.m
                r3 = 0
                r2.<init>(r4, r0, r5, r3)
                r4 = 3
                Nj.C1699g.c(r1, r3, r3, r2, r4)
                J4.C2 r4 = new J4.C2
                r5 = 1
                r4.<init>(r1, r5)
                Ah.e r5 = new Ah.e
                r5.<init>(r4)
                return r5
        }

        public static com.apple.android.music.model.BaseCollectionItemView e(com.apple.android.music.common.w0 r2) {
                boolean r0 = r2 instanceof R7.a
                r1 = 0
                if (r0 == 0) goto L8
                R7.a r2 = (R7.a) r2
                goto L9
            L8:
                r2 = r1
            L9:
                if (r2 == 0) goto L28
                int r0 = r2.getItemCount()
                if (r0 <= 0) goto L21
                Q7.n$a r0 = Q7.n.f15730a
                r0 = 0
                com.apple.android.music.model.CollectionItemView r2 = r2.getItemAtIndex(r0)
                boolean r0 = r2 instanceof com.apple.android.music.model.BaseCollectionItemView
                if (r0 == 0) goto L1f
                com.apple.android.music.model.BaseCollectionItemView r2 = (com.apple.android.music.model.BaseCollectionItemView) r2
                goto L24
            L1f:
                r2 = r1
                goto L24
            L21:
                Q7.n$a r2 = Q7.n.f15730a
                goto L1f
            L24:
                if (r2 != 0) goto L27
                goto L28
            L27:
                return r2
            L28:
                Q7.n$a r2 = Q7.n.f15730a
                return r1
        }

        public static void f(R7.a r1, int r2) {
                int r0 = r1.getItemCount()     // Catch: java.lang.Exception -> L3c
                if (r0 <= 0) goto L39
                r0 = 0
                com.apple.android.music.model.CollectionItemView r1 = r1.getItemAtIndex(r0)     // Catch: java.lang.Exception -> L3c
                if (r2 != 0) goto L36
                int r2 = r1.getContentType()     // Catch: java.lang.Exception -> L3c
                r0 = 40
                if (r2 != r0) goto L36
                boolean r2 = r1 instanceof com.apple.android.music.model.notifications.InappPayload     // Catch: java.lang.Exception -> L3c
                if (r2 == 0) goto L1d
                r2 = r1
                com.apple.android.music.model.notifications.InappPayload r2 = (com.apple.android.music.model.notifications.InappPayload) r2     // Catch: java.lang.Exception -> L3c
                goto L1e
            L1d:
                r2 = 0
            L1e:
                if (r2 == 0) goto L30
                Q7.n$a r1 = Q7.n.f15730a     // Catch: java.lang.Exception -> L3c
                com.apple.android.music.model.notifications.BannerTargetLocation r1 = r2.getBannerTarget()     // Catch: java.lang.Exception -> L3c
                r2.getTitle()     // Catch: java.lang.Exception -> L3c
                java.util.Objects.toString(r1)     // Catch: java.lang.Exception -> L3c
                r2.incrementViewCount()     // Catch: java.lang.Exception -> L3c
                return
            L30:
                Q7.n$a r2 = Q7.n.f15730a     // Catch: java.lang.Exception -> L3c
                r1.toString()     // Catch: java.lang.Exception -> L3c
                return
            L36:
                Q7.n$a r1 = Q7.n.f15730a     // Catch: java.lang.Exception -> L3c
                return
            L39:
                Q7.n$a r1 = Q7.n.f15730a     // Catch: java.lang.Exception -> L3c
                return
            L3c:
                Q7.n$a r1 = Q7.n.f15730a
                return
        }

        public final java.lang.Object b(p150gi.c r7) {
                r6 = this;
                boolean r0 = r7 instanceof Q7.k
                if (r0 == 0) goto L13
                r0 = r7
                Q7.k r0 = (Q7.k) r0
                int r1 = r0.f15718d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f15718d = r1
                goto L18
            L13:
                Q7.k r0 = new Q7.k
                r0.<init>(r6, r7)
            L18:
                java.lang.Object r6 = r0.f15716b
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r0.f15718d
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L42
                if (r1 == r5) goto L3e
                if (r1 == r4) goto L37
                if (r1 != r3) goto L2f
                p020ai.r.b(r6)
                goto Lcd
            L2f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L37:
                java.lang.String r1 = r0.f15715a
                p020ai.r.b(r6)
                goto Laf
            L3e:
                p020ai.r.b(r6)
                goto L80
            L42:
                p020ai.r.b(r6)
                com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication.a.a()
                lb.b r6 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r6 = r6.a()
                boolean r6 = r6.isLoggedIn()
                if (r6 == 0) goto L67
                Qb.a r6 = Qb.a.f15781a
                r6.getClass()
                boolean r6 = Qb.a.j()
                if (r6 != 0) goto L64
                goto L67
            L64:
                Q7.n$a r6 = Q7.n.f15730a
                return r2
            L67:
                Qb.a r6 = Qb.a.f15781a
                r0.f15718d = r5
                r6.getClass()
                Xj.c r6 = Nj.Y.f13596a
                Xj.b r6 = Xj.b.f26480b
                Qb.c r1 = new Qb.c
                java.lang.String r5 = "FUSE.UpsellBanner.Subscribe.Long"
                r1.<init>(r5, r2)
                java.lang.Object r6 = Nj.C1699g.f(r6, r1, r0)
                if (r6 != r7) goto L80
                goto Lcc
            L80:
                java.lang.String r6 = (java.lang.String) r6
                if (r6 == 0) goto Le0
                int r1 = r6.length()
                if (r1 != 0) goto Le0
                com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()
                r1 = 2132018189(0x7f14040d, float:1.9674678E38)
                java.lang.String r1 = r6.getString(r1)
                ja.a1 r6 = p202ja.a1.f60659a
                r0.f15715a = r1
                r0.f15718d = r4
                r6.getClass()
                ja.E0 r6 = p202ja.a1.j()
                java.lang.Boolean r4 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r5 = p202ja.a1.f60678u
                java.lang.Object r6 = r6.e(r5, r4, r0)
                if (r6 != r7) goto Laf
                goto Lcc
            Laf:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 != 0) goto Ldf
                ja.a1 r6 = p202ja.a1.f60659a
                r0.f15715a = r2
                r0.f15718d = r3
                r6.getClass()
                ja.E0 r6 = p202ja.a1.j()
                O2.e$a<java.lang.String> r1 = p202ja.a1.f60675r
                java.lang.Object r6 = r6.f(r1, r0)
                if (r6 != r7) goto Lcd
            Lcc:
                return r7
            Lcd:
                java.lang.String r6 = (java.lang.String) r6
                if (r6 != 0) goto Le0
                com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()
                r7 = 2132018190(0x7f14040e, float:1.967468E38)
                java.lang.String r6 = r6.getString(r7)
                goto Le0
            Ldf:
                r6 = r1
            Le0:
                Q7.n$a r7 = Q7.n.f15730a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends java.lang.Throwable {
    }

    static {
            Q7.n$a r0 = new Q7.n$a
            r0.<init>()
            Q7.n.f15730a = r0
            com.apple.android.music.model.notifications.InappPayload r0 = new com.apple.android.music.model.notifications.InappPayload
            r0.<init>()
            java.lang.String r1 = "ERROR_PAYLOAD"
            r0.setId(r1)
            Q7.n.f15731b = r0
            return
    }
}
