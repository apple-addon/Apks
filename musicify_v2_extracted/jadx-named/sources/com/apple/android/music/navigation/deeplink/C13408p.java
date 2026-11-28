package com.apple.android.music.navigation.deeplink;

import ai.C8540q;
import ai.C8541r;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p196J4.C2802w1;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13408p implements InterfaceC21239r {
    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Object objM11033a;
        String str = (String) obj3;
        Bundle bundle = (Bundle) obj4;
        C19981l.m26525g((Uri) obj, "<unused var>");
        C19981l.m26525g((Map) obj2, "<unused var>");
        C19981l.m26525g(bundle, "bundle");
        try {
            objM11033a = C0767v.m1394e().m26792d().countryCodeOrDefault();
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        if (objM11033a instanceof C8540q.a) {
            objM11033a = null;
        }
        String str2 = (String) objM11033a;
        if (str2 != null) {
            bundle.putString(PathRoomFragment.INTENT_KEY_PATH, C2802w1.m4655d("/v1/editorial/", str2, "/rooms/", str));
        }
        return Unit.f64582a;
    }
}
