package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements p308oi.r {
    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Uri uri = (Uri) obj;
        Map params = (Map) obj2;
        Bundle bundle = (Bundle) obj4;
        kotlin.jvm.internal.l.g(uri, "uri");
        kotlin.jvm.internal.l.g(params, "params");
        kotlin.jvm.internal.l.g(bundle, "bundle");
        bundle.putInt("intent_key_content_type", 6);
        bundle.putString("adamId", (String) obj3);
        Unit unit = Unit.f62964a;
        bundle.putBoolean("intent_key_show_albums", true);
        bundle.putInt("intent_key_show_albums_for_type", 6);
        String string = bundle.getString("titleOfPage");
        if (string != null) {
            bundle.putString("intent_key_library_detail_title", string);
        }
        return Unit.f62964a;
    }
}
