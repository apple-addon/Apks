package com.apple.android.music.utils;

import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import p034Bc.C0348a;
import p660gk.C18823r;
import p660gk.C18824s;

/* JADX INFO: renamed from: com.apple.android.music.utils.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15511N0 {

    /* JADX INFO: renamed from: a */
    public static final C18823r f52535a = C18824s.m25077a(new C0348a(4));

    /* JADX INFO: renamed from: a */
    public static final SubscriptionOffers m19371a(String str) {
        try {
            C18823r c18823r = f52535a;
            c18823r.getClass();
            return (SubscriptionOffers) c18823r.m25051b(SubscriptionOffers.INSTANCE.serializer(), str);
        } catch (Exception e10) {
            e10.getMessage();
            throw e10;
        }
    }
}
