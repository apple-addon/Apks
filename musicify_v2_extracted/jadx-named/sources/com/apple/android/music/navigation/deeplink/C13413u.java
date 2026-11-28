package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13413u implements InterfaceC21239r {
    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Uri uri = (Uri) obj;
        Map params = (Map) obj2;
        String str = (String) obj3;
        Bundle bundle = (Bundle) obj4;
        C19981l.m26525g(uri, "uri");
        C19981l.m26525g(params, "params");
        C19981l.m26525g(bundle, "bundle");
        bundle.putInt("launchMode", 1);
        if (str != null) {
            bundle.putString("cloudUId", str);
        }
        C13416x.f46887a.invoke(uri, params, str, bundle);
        return Unit.f64582a;
    }
}
