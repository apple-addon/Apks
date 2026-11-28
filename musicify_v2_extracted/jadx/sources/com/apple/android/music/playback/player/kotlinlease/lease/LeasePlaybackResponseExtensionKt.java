package com.apple.android.music.playback.player.kotlinlease.lease;

import Pb.e;
import com.apple.android.music.playback.util.SerializationUtils;
import com.apple.android.music.storeapi.modelprivate.Response;
import gk.AbstractC5005c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p044bk.i;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "toLeasePlaybackResponse", "(Ltb/f;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "", "TAG", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LeasePlaybackResponseExtensionKt {
    private static final String TAG = "LeasePlaybackResponse";

    public static final LeasePlaybackResponse toLeasePlaybackResponse(f<? extends Response> fVar) {
        l.g(fVar, "<this>");
        Map<String, Object> mapD = e.d(fVar.f76211b);
        mapD.size();
        String strSerializeStringObjectMap = SerializationUtils.serializeStringObjectMap(mapD);
        try {
            AbstractC5005c.a aVar = AbstractC5005c.f58899d;
            aVar.getClass();
            Object objB = aVar.b(LeasePlaybackResponse.INSTANCE.serializer(), strSerializeStringObjectMap);
            return (LeasePlaybackResponse) objB;
        } catch (i unused) {
            return null;
        }
    }
}
