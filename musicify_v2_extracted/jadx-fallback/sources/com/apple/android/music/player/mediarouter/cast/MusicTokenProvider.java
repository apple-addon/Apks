package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MusicTokenProvider {
    private static final java.lang.String TAG = "MusicTokenProvider";



    public MusicTokenProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r0, boolean r1, Mh.a.C0120a r2) {
            r0.lambda$fetchCastBag$2(r1, r2)
            return
    }

    private static <T> void acceptSafely(Dh.e<T> r0, T r1) {
            r0.accept(r1)     // Catch: java.lang.Throwable -> L3
        L3:
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r0, java.lang.String r1, p522zh.n r2) {
            r0.lambda$fetchCastBag$1(r2, r1)
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.player.mediarouter.cast.MusicTokenProvider r0, java.lang.String r1, p522zh.n r2, java.lang.String r3) {
            r0.lambda$fetchCastBag$0(r1, r2, r3)
            return
    }

    private org.json.JSONObject createCastTokensBag(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            lb.b r3 = D1.v.e()
            java.lang.String r3 = r3.k()
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto L13
            java.lang.String r0 = r0.getCountryCode()
            goto L14
        L13:
            r0 = 0
        L14:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r2 = "storefront"
            r1.put(r2, r3)     // Catch: org.json.JSONException -> L48
            if (r0 == 0) goto L25
            java.lang.String r3 = "countrycode"
            r1.put(r3, r0)     // Catch: org.json.JSONException -> L48
        L25:
            java.lang.String r3 = "developerKey"
            r1.put(r3, r4)     // Catch: org.json.JSONException -> L48
            java.lang.String r3 = "musicUserToken"
            r1.put(r3, r5)     // Catch: org.json.JSONException -> L48
            java.lang.String r3 = "isQA"
            ja.B r4 = p202ja.B.f60375a     // Catch: org.json.JSONException -> L48
            ja.E0 r4 = p202ja.B.b()     // Catch: org.json.JSONException -> L48
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: org.json.JSONException -> L48
            O2.e$a<java.lang.Boolean> r0 = p202ja.B.f60377c     // Catch: org.json.JSONException -> L48
            java.lang.Object r4 = r4.d(r0, r5)     // Catch: org.json.JSONException -> L48
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: org.json.JSONException -> L48
            boolean r4 = r4.booleanValue()     // Catch: org.json.JSONException -> L48
            r1.put(r3, r4)     // Catch: org.json.JSONException -> L48
        L48:
            return r1
    }

    public static /* bridge */ /* synthetic */ void d(Dh.e r0, java.lang.Object r1) {
            acceptSafely(r0, r1)
            return
    }

    private /* synthetic */ void lambda$fetchCastBag$0(java.lang.String r1, p522zh.n r2, java.lang.String r3) throws java.lang.Throwable {
            r0 = this;
            org.json.JSONObject r0 = r0.createCastTokensBag(r1, r3)
            Mh.a$a r2 = (Mh.a.C0120a) r2
            r2.a(r0)
            return
    }

    private /* synthetic */ void lambda$fetchCastBag$1(p522zh.n r2, java.lang.String r3) throws java.lang.Throwable {
            r1 = this;
            if (r3 == 0) goto L11
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L11
            com.apple.android.music.player.mediarouter.cast.i r0 = new com.apple.android.music.player.mediarouter.cast.i
            r0.<init>(r1, r3, r2)
            r1.fetchUserToken(r3, r0)
            return
        L11:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            Mh.a$a r2 = (Mh.a.C0120a) r2
            r2.a(r1)
            return
    }

    private void lambda$fetchCastBag$2(boolean r4, p522zh.n r5) throws java.lang.Throwable {
            r3 = this;
            if (r4 == 0) goto L28
            ja.T r4 = p202ja.T.f60556a
            java.lang.String r4 = "key_api_token_"
            java.lang.String r0 = "com.apple.music.Chromecast"
            java.lang.String r4 = r4.concat(r0)
            ja.T r0 = p202ja.T.f60556a
            r0.getClass()
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            ja.O r1 = new ja.O
            r2 = 0
            r1.<init>(r4, r2)
            Nj.C1699g.d(r0, r1)
            ja.O r4 = new ja.O
            java.lang.String r1 = "key_music_user_token"
            r4.<init>(r1, r2)
            Nj.C1699g.d(r0, r4)
        L28:
            com.apple.android.music.collection.mediaapi.viewmodel.w r4 = new com.apple.android.music.collection.mediaapi.viewmodel.w
            r4.<init>(r3, r5)
            r3.fetchApiToken(r4)
            return
    }

    public void fetchApiToken(Dh.e<java.lang.String> r5) throws java.lang.Throwable {
            r4 = this;
            ja.T r0 = p202ja.T.f60556a
            java.lang.String r0 = "key_api_token_"
            java.lang.String r1 = "com.apple.music.Chromecast"
            java.lang.String r0 = r0.concat(r1)
            ja.T r1 = p202ja.T.f60556a
            r1.getClass()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            ja.K r2 = new ja.K
            r3 = 0
            r2.<init>(r0, r3)
            java.lang.Object r0 = Nj.C1699g.d(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L2b
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L2b
            r5.accept(r0)
            return
        L2b:
            D1.v.e()
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider$1 r0 = new com.apple.android.music.player.mediarouter.cast.MusicTokenProvider$1
            r0.<init>(r4, r5)
            zb.e r4 = new zb.e
            r5 = 1
            r4.<init>(r5, r3)
            Pb.e.b(r4, r0)
            return
    }

    public p522zh.m<org.json.JSONObject> fetchCastBag(boolean r2) {
            r1 = this;
            J4.l0 r0 = new J4.l0
            r0.<init>(r1, r2)
            Mh.a r1 = new Mh.a
            r1.<init>(r0)
            return r1
    }

    public void fetchUserToken(java.lang.String r2, Dh.e<java.lang.String> r3) throws java.lang.Throwable {
            r1 = this;
            lb.b r2 = D1.v.e()
            ai.t r2 = r2.f64308p
            java.lang.Object r2 = r2.getValue()
            jb.s r2 = (p203jb.s) r2
            com.apple.android.music.player.mediarouter.cast.MusicTokenProvider$2 r0 = new com.apple.android.music.player.mediarouter.cast.MusicTokenProvider$2
            r0.<init>(r1, r3)
            r2.d(r0)
            return
    }
}
