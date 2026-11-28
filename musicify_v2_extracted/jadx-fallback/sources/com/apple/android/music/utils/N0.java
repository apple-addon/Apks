package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.r f51155a = null;

    static {
            Bc.a r0 = new Bc.a
            r1 = 4
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.utils.N0.f51155a = r0
            return
    }

    public static final com.apple.android.music.mediaapi.models.internals.SubscriptionOffers a(java.lang.String r2) {
            gk.r r0 = com.apple.android.music.utils.N0.f51155a     // Catch: java.lang.Exception -> L12
            r0.getClass()     // Catch: java.lang.Exception -> L12
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers$Companion r1 = com.apple.android.music.mediaapi.models.internals.SubscriptionOffers.Companion     // Catch: java.lang.Exception -> L12
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L12
            java.lang.Object r2 = r0.b(r1, r2)     // Catch: java.lang.Exception -> L12
            com.apple.android.music.mediaapi.models.internals.SubscriptionOffers r2 = (com.apple.android.music.mediaapi.models.internals.SubscriptionOffers) r2     // Catch: java.lang.Exception -> L12
            return r2
        L12:
            r2 = move-exception
            r2.getMessage()
            throw r2
    }
}
