package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements p308oi.r {
    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Uri uri = (Uri) obj;
        Bundle bundle = (Bundle) obj4;
        kotlin.jvm.internal.l.g(uri, "uri");
        kotlin.jvm.internal.l.g((Map) obj2, "<unused var>");
        kotlin.jvm.internal.l.g(bundle, "bundle");
        String queryParameter = uri.getQueryParameter("i");
        if (queryParameter != null) {
            bundle.putString("highlightItemId", queryParameter);
        }
        return Unit.f62964a;
    }
}
