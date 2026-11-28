package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements p308oi.r {
    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Uri uri = (Uri) obj;
        Map params = (Map) obj2;
        String str = (String) obj3;
        Bundle bundle = (Bundle) obj4;
        kotlin.jvm.internal.l.g(uri, "uri");
        kotlin.jvm.internal.l.g(params, "params");
        kotlin.jvm.internal.l.g(bundle, "bundle");
        bundle.putInt("launchMode", 1);
        if (str != null) {
            bundle.putString("cloudUId", str);
        }
        x.f45638a.invoke(uri, params, str, bundle);
        return Unit.f62964a;
    }
}
