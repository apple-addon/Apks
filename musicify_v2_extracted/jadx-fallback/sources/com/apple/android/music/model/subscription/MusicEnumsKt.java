package com.apple.android.music.model.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002¨\u0006\u0007"}, d2 = {"toMusicStatus", "Lcom/apple/android/music/model/subscription/MusicStatus;", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "toMusicReason", "Lcom/apple/android/music/model/subscription/MusicReason;", "toMusicSource", "Lcom/apple/android/music/model/subscription/MusicSource;", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MusicEnumsKt {
    public static final com.apple.android.music.model.subscription.MusicReason toMusicReason(com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.model.subscription.MusicReason$Companion r0 = com.apple.android.music.model.subscription.MusicReason.Companion
            java.lang.String r1 = r1.getReason()
            com.apple.android.music.model.subscription.MusicReason r1 = r0.fromString(r1)
            return r1
    }

    public static final com.apple.android.music.model.subscription.MusicSource toMusicSource(com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.model.subscription.MusicSource$Companion r0 = com.apple.android.music.model.subscription.MusicSource.Companion
            java.lang.String r1 = r1.getSource()
            com.apple.android.music.model.subscription.MusicSource r1 = r0.fromString(r1)
            return r1
    }

    public static final com.apple.android.music.model.subscription.MusicStatus toMusicStatus(com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.model.subscription.MusicStatus$Companion r0 = com.apple.android.music.model.subscription.MusicStatus.Companion
            java.lang.String r3 = r3.getStatus()
            r1 = 0
            r2 = 2
            com.apple.android.music.model.subscription.MusicStatus r3 = com.apple.android.music.model.subscription.MusicStatus.Companion.fromString$default(r0, r3, r1, r2, r1)
            return r3
    }
}
