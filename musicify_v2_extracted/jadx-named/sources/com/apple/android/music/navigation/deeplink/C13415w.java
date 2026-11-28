package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13415w implements InterfaceC21239r {
    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Uri uri = (Uri) obj;
        Map params = (Map) obj2;
        Bundle bundle = (Bundle) obj4;
        C19981l.m26525g(uri, "uri");
        C19981l.m26525g(params, "params");
        C19981l.m26525g(bundle, "bundle");
        bundle.putInt("intent_key_content_type", 6);
        bundle.putString("adamId", (String) obj3);
        Unit unit = Unit.f64582a;
        bundle.putBoolean("intent_key_show_albums", true);
        bundle.putInt("intent_key_show_albums_for_type", 6);
        String string = bundle.getString("titleOfPage");
        if (string != null) {
            bundle.putString("intent_key_library_detail_title", string);
        }
        return Unit.f64582a;
    }
}
