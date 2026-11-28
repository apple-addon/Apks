package com.apple.android.music.navigation.deeplink;

import J4.C1480w1;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements p308oi.r {
    @Override // p308oi.r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Object objA;
        String str = (String) obj3;
        Bundle bundle = (Bundle) obj4;
        kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
        kotlin.jvm.internal.l.g((Map) obj2, "<unused var>");
        kotlin.jvm.internal.l.g(bundle, "bundle");
        try {
            objA = D1.v.e().d().countryCodeOrDefault();
        } catch (Throwable th2) {
            objA = p020ai.r.a(th2);
        }
        if (objA instanceof ai.q.a) {
            objA = null;
        }
        String str2 = (String) objA;
        if (str2 != null) {
            bundle.putString(PathRoomFragment.INTENT_KEY_PATH, C1480w1.d("/v1/editorial/", str2, "/rooms/", str));
        }
        return Unit.f62964a;
    }
}
