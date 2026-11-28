package p300O6;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import fi.EnumC18475a;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import p149Gj.C1725p;
import p170I.C2126l0;
import p212K.C2992a;
import p293O.C4220i1;
import p314P.C4540a;
import p314P.C4547h;
import p314P.C4553n;
import p314P.InterfaceC4541b;
import p452Ve.InterfaceC7194d;
import p452Ve.InterfaceC7196f;
import p452Ve.InterfaceC7197g;
import p661h.C18832a;
import p661h.InterfaceC18833b;

/* JADX INFO: renamed from: O6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4398a implements InterfaceC4541b, InterfaceC7197g, InterfaceC7196f, InterfaceC7194d, InterfaceC18833b {

    /* JADX INFO: renamed from: a */
    public Object f14966a;

    public /* synthetic */ C4398a(Object obj) {
        this.f14966a = obj;
    }

    @Override // p314P.InterfaceC4541b
    /* JADX INFO: renamed from: a */
    public Object mo4753a(C4220i1.a aVar, Float f10, Float f11, C2992a c2992a, C4547h c4547h) {
        float fFloatValue = f10.floatValue();
        float fFloatValue2 = f11.floatValue();
        Object objM6857b = C4553n.m6857b(aVar, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, C1725p.m2942b(0.0f, fFloatValue2, 28), (C2126l0) this.f14966a, c2992a, c4547h);
        return objM6857b == EnumC18475a.COROUTINE_SUSPENDED ? objM6857b : (C4540a) objM6857b;
    }

    /* JADX INFO: renamed from: b */
    public void m6729b() {
        SystemClock.elapsedRealtime();
        for (Integer num : ((ConcurrentHashMap) this.f14966a).keySet()) {
            AbstractC10525l abstractC10525l = ((C4399b) ((ConcurrentHashMap) this.f14966a).get(num)).f14967a.get();
            if (abstractC10525l != null) {
                abstractC10525l.hashCode();
                if (!abstractC10525l.f38424e) {
                    for (Integer num2 : abstractC10525l.f38422c.keySet()) {
                        num2.getClass();
                        String canonicalName = abstractC10525l.f38422c.get(num2).getClass().getCanonicalName();
                        if (canonicalName != null) {
                            canonicalName.isEmpty();
                        }
                    }
                }
            } else {
                ((ConcurrentHashMap) this.f14966a).remove(num);
            }
        }
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a c18832a = (C18832a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f14966a;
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
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i10);
        }
        int i12 = C17307C.m21792e("ProxyBillingActivityV2", intent).f38263a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f38207e0;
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

    @Override // p452Ve.InterfaceC7194d
    public void onCanceled() {
        ((CountDownLatch) this.f14966a).countDown();
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        ((CountDownLatch) this.f14966a).countDown();
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        ((CountDownLatch) this.f14966a).countDown();
    }

    public /* synthetic */ C4398a() {
        this.f14966a = new CountDownLatch(1);
    }
}
