package com.apple.android.music.navigation.deeplink;

import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.utils.EnumC15594w0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p347Qb.C4777a;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13409q implements InterfaceC21239r {
    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Bundle bundle = (Bundle) obj4;
        C19981l.m26525g((Uri) obj, "<unused var>");
        C19981l.m26525g((Map) obj2, "<unused var>");
        C19981l.m26525g(bundle, "bundle");
        C4777a.f15977a.getClass();
        if (C4777a.m7054h()) {
            ExtensionsKt.m19305k(bundle, EnumC15594w0.NEW_PLAYLIST);
        }
        bundle.putString("url", bundle.getString("content_uri"));
        return Unit.f64582a;
    }
}
