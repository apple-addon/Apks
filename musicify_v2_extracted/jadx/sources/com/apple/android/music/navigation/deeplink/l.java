package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p308oi.r {
    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Uri uri = (Uri) obj;
        Map captures = (Map) obj2;
        Bundle bundle = (Bundle) obj4;
        kotlin.jvm.internal.l.g(uri, "uri");
        kotlin.jvm.internal.l.g(captures, "captures");
        kotlin.jvm.internal.l.g(bundle, "bundle");
        bundle.putString("username", uri.getLastPathSegment());
        x.f45639b.invoke(uri, captures, (String) obj3, bundle);
        return Unit.f62964a;
    }
}
