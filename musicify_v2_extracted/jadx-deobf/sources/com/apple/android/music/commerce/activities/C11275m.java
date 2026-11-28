package com.apple.android.music.commerce.activities;

import android.content.ContextWrapper;
import android.content.Intent;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.C15502J0;
import com.google.firebase.messaging.EnhancedIntentService;
import java.util.HashMap;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7195e;
import p952xb.C25083c;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11275m implements InterfaceC0873e, InterfaceC7195e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ContextWrapper f41190a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f41191b;

    public /* synthetic */ C11275m(ContextWrapper contextWrapper, Object obj) {
        this.f41190a = contextWrapper;
        this.f41191b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Response response = (Response) obj;
        int i10 = StoreBaseActivity.f41152n0;
        StoreBaseActivity storeBaseActivity = (StoreBaseActivity) this.f41190a;
        storeBaseActivity.getClass();
        String str = response.getHeaders().get(AppleHeaderName.ContentType);
        if (str == null) {
            str = response.getHeaders().get("Content-Type");
        }
        if (str == null) {
            str = "";
        }
        if (str.contains("text/html")) {
            storeBaseActivity.f41153j0.getClass();
            C15502J0.m19357a(response).toString();
            storeBaseActivity.f41153j0.getClass();
            storeBaseActivity.m15652r0((String) this.f41191b, true, C15502J0.m19357a(response));
            return;
        }
        String strBodyAsString = response.bodyAsString();
        if (strBodyAsString == null || strBodyAsString.isEmpty()) {
            return;
        }
        C25083c.m31179b(C0767v.m1394e(), new HashMap(), strBodyAsString, null);
        storeBaseActivity.m15649o0(false);
    }

    @Override // p452Ve.InterfaceC7195e
    /* JADX INFO: renamed from: b */
    public void mo388b(AbstractC7201k abstractC7201k) {
        ((EnhancedIntentService) this.f41190a).lambda$onStartCommand$1((Intent) this.f41191b, abstractC7201k);
    }
}
