package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements p308oi.r {
    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Bundle bundle = (Bundle) obj4;
        kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
        kotlin.jvm.internal.l.g((Map) obj2, "<unused var>");
        kotlin.jvm.internal.l.g(bundle, "bundle");
        bundle.putBoolean("intent_key_favorite_songs_playlist", true);
        return Unit.f62964a;
    }
}
