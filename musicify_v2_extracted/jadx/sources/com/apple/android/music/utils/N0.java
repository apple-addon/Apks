package com.apple.android.music.utils;

import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.r f51155a = gk.s.a(new Bc.a(4));

    public static final SubscriptionOffers a(String str) {
        try {
            gk.r rVar = f51155a;
            rVar.getClass();
            return (SubscriptionOffers) rVar.b(SubscriptionOffers.INSTANCE.serializer(), str);
        } catch (Exception e10) {
            e10.getMessage();
            throw e10;
        }
    }
}
