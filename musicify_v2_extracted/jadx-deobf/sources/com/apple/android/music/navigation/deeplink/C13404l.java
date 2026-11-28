package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13404l implements InterfaceC21239r {
    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Uri uri = (Uri) obj;
        Map captures = (Map) obj2;
        Bundle bundle = (Bundle) obj4;
        C19981l.m26525g(uri, "uri");
        C19981l.m26525g(captures, "captures");
        C19981l.m26525g(bundle, "bundle");
        bundle.putString("username", uri.getLastPathSegment());
        C13416x.f46888b.invoke(uri, captures, (String) obj3, bundle);
        return Unit.f64582a;
    }
}
