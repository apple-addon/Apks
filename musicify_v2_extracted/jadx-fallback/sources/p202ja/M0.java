package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p202ja.M0 f60526a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60527b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O2.e.a<java.lang.Long> f60528c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60529d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60530e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile java.lang.Long f60531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile java.lang.Integer f60532g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.SearchPreferencesManager$cachedLastUsedSearchTab$2$initial$1", f = "SearchPreferencesManager.kt", l = {188}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Integer>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60533a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                ja.M0$a r0 = new ja.M0$a
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Integer> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ja.M0$a r0 = (ja.M0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f60533a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                return r6
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                ja.M0 r6 = p202ja.M0.f60526a
                r6.getClass()
                ja.E0 r6 = p202ja.M0.c()
                r1 = 0
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                O2.e$a<java.lang.Integer> r3 = p202ja.M0.f60530e
                Qj.g r6 = r6.c(r3, r1)
                ja.Q0 r1 = new ja.Q0
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                Qj.b0 r3 = new Qj.b0
                r3.<init>(r6, r1)
                r5.f60533a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.v(r3, r5)
                if (r5 != r0) goto L41
                return r0
            L41:
                return r5
        }
    }

    static {
            ja.M0 r0 = new ja.M0
            r0.<init>()
            p202ja.M0.f60526a = r0
            java.lang.String r0 = "key_is_show_search_weights_enabled"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.M0.f60527b = r0
            java.lang.String r0 = "key_search2_show_recently_searched_widget"
            O2.h.a(r0)
            java.lang.String r0 = "key_search_nonsub_upsell_close_time"
            O2.e$a r0 = O2.h.c(r0)
            p202ja.M0.f60528c = r0
            java.lang.String r0 = "recent_search"
            O2.h.d(r0)
            java.lang.String r0 = "recent_search_media_entity"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.M0.f60529d = r0
            java.lang.String r0 = "last_used_search_tab_ordinal"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.M0.f60530e = r0
            return
    }

    public static final java.io.Serializable a(p202ja.M0 r4, p150gi.c r5) {
            r4.getClass()
            boolean r0 = r5 instanceof p202ja.O0
            if (r0 == 0) goto L16
            r0 = r5
            ja.O0 r0 = (p202ja.O0) r0
            int r1 = r0.f60542c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f60542c = r1
            goto L1b
        L16:
            ja.O0 r0 = new ja.O0
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r4 = r0.f60540a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f60542c
            O2.e$a<java.lang.String> r2 = p202ja.M0.f60529d
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2c
            p020ai.r.b(r4)
            goto L44
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            p020ai.r.b(r4)
            ja.E0 r4 = c()
            r0.f60542c = r3
            java.lang.Object r4 = r4.f(r2, r0)
            if (r4 != r5) goto L44
            goto L75
        L44:
            java.lang.String r4 = (java.lang.String) r4
            bi.x r5 = p042bi.x.f36258a
            if (r4 == 0) goto L75
            int r0 = r4.length()
            if (r0 != 0) goto L51
            goto L75
        L51:
            java.util.List r4 = p474x9.a2.c(r4)     // Catch: p044bk.i -> L5a
            if (r4 != 0) goto L58
            goto L75
        L58:
            r5 = r4
            goto L75
        L5a:
            r4 = move-exception
            r4.getMessage()
            java.lang.Exception r0 = new java.lang.Exception
            java.lang.String r1 = "getRecentSearchesMediaEntity(): Exception while json parsing"
            r0.<init>(r1, r4)
            p080dc.c.c(r0)
            ja.M0 r4 = p202ja.M0.f60526a
            r4.getClass()
            ja.E0 r4 = c()
            r0 = 0
            r4.h(r2, r0)
        L75:
            java.io.Serializable r5 = (java.io.Serializable) r5
            return r5
    }

    public static final int b() {
            java.lang.Integer r0 = p202ja.M0.f60532g
            if (r0 == 0) goto L9
            int r0 = r0.intValue()
            return r0
        L9:
            ja.M0 r0 = p202ja.M0.f60526a
            monitor-enter(r0)
            java.lang.Integer r1 = p202ja.M0.f60532g     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L16:
            r1 = move-exception
            goto L35
        L18:
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.M0$a r2 = new ja.M0$a     // Catch: java.lang.Throwable -> L16
            r3 = 2
            r4 = 0
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = Nj.C1699g.d(r1, r2)     // Catch: java.lang.Throwable -> L16
            java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L16
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L16
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L16
            p202ja.M0.f60532g = r2     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            return r1
        L35:
            monitor-exit(r0)
            throw r1
    }

    public static p202ja.E0 c() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r0 = r0.e()
            return r0
    }
}
