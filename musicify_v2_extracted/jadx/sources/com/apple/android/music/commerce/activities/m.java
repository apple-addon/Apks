package com.apple.android.music.commerce.activities;

import D1.v;
import Ve.InterfaceC2602e;
import android.content.ContextWrapper;
import android.content.Intent;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.J0;
import com.google.firebase.messaging.EnhancedIntentService;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Dh.e, InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContextWrapper f40010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f40011b;

    public /* synthetic */ m(ContextWrapper contextWrapper, Object obj) {
        this.f40010a = contextWrapper;
        this.f40011b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Response response = (Response) obj;
        int i10 = StoreBaseActivity.f39972n0;
        StoreBaseActivity storeBaseActivity = (StoreBaseActivity) this.f40010a;
        storeBaseActivity.getClass();
        String str = response.getHeaders().get(AppleHeaderName.ContentType);
        if (str == null) {
            str = response.getHeaders().get("Content-Type");
        }
        if (str == null) {
            str = "";
        }
        if (str.contains("text/html")) {
            storeBaseActivity.f39973j0.getClass();
            J0.a(response).toString();
            storeBaseActivity.f39973j0.getClass();
            storeBaseActivity.r0((String) this.f40011b, true, J0.a(response));
            return;
        }
        String strBodyAsString = response.bodyAsString();
        if (strBodyAsString == null || strBodyAsString.isEmpty()) {
            return;
        }
        p476xb.c.b(v.e(), new HashMap(), strBodyAsString, null);
        storeBaseActivity.o0(false);
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k kVar) {
        ((EnhancedIntentService) this.f40010a).lambda$onStartCommand$1((Intent) this.f40011b, kVar);
    }
}
