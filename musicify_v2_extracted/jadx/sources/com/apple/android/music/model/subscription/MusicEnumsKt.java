package com.apple.android.music.model.subscription;

import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002¨\u0006\u0007"}, d2 = {"toMusicStatus", "Lcom/apple/android/music/model/subscription/MusicStatus;", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatusMusic;", "toMusicReason", "Lcom/apple/android/music/model/subscription/MusicReason;", "toMusicSource", "Lcom/apple/android/music/model/subscription/MusicSource;", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MusicEnumsKt {
    public static final MusicReason toMusicReason(SubscriptionStatusMusic subscriptionStatusMusic) {
        l.g(subscriptionStatusMusic, "<this>");
        return MusicReason.INSTANCE.fromString(subscriptionStatusMusic.getReason());
    }

    public static final MusicSource toMusicSource(SubscriptionStatusMusic subscriptionStatusMusic) {
        l.g(subscriptionStatusMusic, "<this>");
        return MusicSource.INSTANCE.fromString(subscriptionStatusMusic.getSource());
    }

    public static final MusicStatus toMusicStatus(SubscriptionStatusMusic subscriptionStatusMusic) {
        l.g(subscriptionStatusMusic, "<this>");
        return MusicStatus.Companion.fromString$default(MusicStatus.INSTANCE, subscriptionStatusMusic.getStatus(), null, 2, null);
    }
}
