package O6;

import Gj.p;
import I.C1250l0;
import K.C1522a;
import O.i1;
import P.h;
import P.n;
import Ve.InterfaceC2601d;
import Ve.InterfaceC2603f;
import Ve.g;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.apple.android.medialibrary.results.l;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.C;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements P.b, g, InterfaceC2603f, InterfaceC2601d, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f14777a;

    public /* synthetic */ a(Object obj) {
        this.f14777a = obj;
    }

    @Override // P.b
    public Object a(i1.a aVar, Float f10, Float f11, C1522a c1522a, h hVar) {
        float fFloatValue = f10.floatValue();
        float fFloatValue2 = f11.floatValue();
        Object objB = n.b(aVar, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, p.b(0.0f, fFloatValue2, 28), (C1250l0) this.f14777a, c1522a, hVar);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : (P.a) objB;
    }

    public void b() {
        SystemClock.elapsedRealtime();
        for (Integer num : ((ConcurrentHashMap) this.f14777a).keySet()) {
            l lVar = ((b) ((ConcurrentHashMap) this.f14777a).get(num)).f14778a.get();
            if (lVar != null) {
                lVar.hashCode();
                if (!lVar.f37829e) {
                    for (Integer num2 : lVar.f37827c.keySet()) {
                        num2.getClass();
                        String canonicalName = lVar.f37827c.get(num2).getClass().getCanonicalName();
                        if (canonicalName != null) {
                            canonicalName.isEmpty();
                        }
                    }
                }
            } else {
                ((ConcurrentHashMap) this.f14777a).remove(num);
            }
        }
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a aVar = (p152h.a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f14777a;
        proxyBillingActivityV2.getClass();
        Intent intent = aVar.f58946b;
        Bundle extras = intent == null ? null : intent.getExtras();
        int i10 = aVar.f58945a;
        if (i10 != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            int i11 = C.f53942a;
            Log.isLoggable("ProxyBillingActivityV2", 5);
            extras.putInt("INTERNAL_LOG_ERROR_REASON", A2.ERROR_IN_ACTIVITY_RESULT.a());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i10);
        }
        int i12 = C.e("ProxyBillingActivityV2", intent).f37672a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f37618e0;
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

    @Override // Ve.InterfaceC2601d
    public void onCanceled() {
        ((CountDownLatch) this.f14777a).countDown();
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        ((CountDownLatch) this.f14777a).countDown();
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        ((CountDownLatch) this.f14777a).countDown();
    }

    public /* synthetic */ a() {
        this.f14777a = new CountDownLatch(1);
    }
}
