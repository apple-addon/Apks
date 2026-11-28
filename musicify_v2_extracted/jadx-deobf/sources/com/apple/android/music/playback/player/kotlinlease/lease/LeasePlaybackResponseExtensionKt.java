package com.apple.android.music.playback.player.kotlinlease.lease;

import com.apple.android.music.playback.util.SerializationUtils;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p326Pb.C4603e;
import p569bk.C10097i;
import p660gk.AbstractC18808c;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "toLeasePlaybackResponse", "(Ltb/f;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;", "", "TAG", "Ljava/lang/String;", "SV_MediaPlayback_fuseRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LeasePlaybackResponseExtensionKt {
    private static final String TAG = "LeasePlaybackResponse";

    public static final LeasePlaybackResponse toLeasePlaybackResponse(C23313f<? extends Response> c23313f) {
        C19981l.m26525g(c23313f, "<this>");
        Map<String, Object> mapM6903d = C4603e.m6903d(c23313f.f77956b);
        mapM6903d.size();
        String strSerializeStringObjectMap = SerializationUtils.serializeStringObjectMap(mapM6903d);
        try {
            AbstractC18808c.a aVar = AbstractC18808c.f60459d;
            aVar.getClass();
            Object objM25051b = aVar.m25051b(LeasePlaybackResponse.INSTANCE.serializer(), strSerializeStringObjectMap);
            return (LeasePlaybackResponse) objM25051b;
        } catch (C10097i unused) {
            return null;
        }
    }
}
