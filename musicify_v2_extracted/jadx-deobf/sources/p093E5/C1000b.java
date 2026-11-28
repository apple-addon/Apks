package p093E5;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import java.util.ArrayList;
import p438V0.InterfaceC6976W;
import p452Ve.C7190F;
import p661h.C18832a;
import p661h.InterfaceC18833b;

/* JADX INFO: renamed from: E5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1000b implements InterfaceC18833b {

    /* JADX INFO: renamed from: a */
    public Object f3199a;

    public C1000b(int i10) {
        switch (i10) {
            case 5:
                this.f3199a = new ArrayList();
                break;
            default:
                this.f3199a = new C7190F();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1720a(InterfaceC6976W interfaceC6976W) {
        ArrayList arrayList = (ArrayList) this.f3199a;
        arrayList.add(interfaceC6976W);
        while (arrayList.size() > 3) {
            arrayList.remove(0);
        }
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a c18832a = (C18832a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f3199a;
        proxyBillingActivityV2.getClass();
        Intent intent = c18832a.f60506b;
        Bundle extras = intent == null ? null : intent.getExtras();
        int i10 = c18832a.f60505a;
        if (i10 != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            int i11 = C17307C.f55387a;
            Log.isLoggable("ProxyBillingActivityV2", 5);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", EnumC17302A2.ERROR_IN_ACTIVITY_RESULT.mo21775a());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i10);
        }
        int i12 = C17307C.m21792e("ProxyBillingActivityV2", intent).f38263a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f38208f0;
        if (resultReceiver != null) {
            resultReceiver.send(i12, extras);
        } else {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        if (i12 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    public /* synthetic */ C1000b(Object obj) {
        this.f3199a = obj;
    }
}
