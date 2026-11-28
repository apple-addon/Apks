package p215K2;

import ai.C8537n;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.C17307C;
import kotlin.jvm.internal.C19981l;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p371Re.C5198R0;
import p371Re.C5259c4;
import p371Re.C5315m0;
import p371Re.InterfaceC5325n4;
import p371Re.RunnableC5233Y0;
import p661h.C18832a;
import p661h.InterfaceC18833b;

/* JADX INFO: renamed from: K2.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3094K implements InterfaceC5325n4, InterfaceC18833b {

    /* JADX INFO: renamed from: a */
    public final Object f10040a;

    public /* synthetic */ C3094K(Object obj) {
        this.f10040a = obj;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC3130k0 m4900a() {
        return (AbstractC3130k0) ((C4901y0) this.f10040a).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX INFO: renamed from: b */
    public void m4901b(AbstractC3130k0 newState) {
        C4901y0 c4901y0;
        Object value;
        AbstractC3130k0 abstractC3130k0;
        C19981l.m26525g(newState, "newState");
        do {
            c4901y0 = (C4901y0) this.f10040a;
            value = c4901y0.getValue();
            abstractC3130k0 = (AbstractC3130k0) value;
            if (abstractC3130k0 instanceof C3110a0 ? true : C19981l.m26521c(abstractC3130k0, C3136n0.f10176b)) {
                abstractC3130k0 = newState;
            } else if (abstractC3130k0 instanceof C3115d) {
                if (newState.f10145a > abstractC3130k0.f10145a) {
                    abstractC3130k0 = newState;
                }
            } else if (!(abstractC3130k0 instanceof C3105W)) {
                throw new C8537n();
            }
        } while (!c4901y0.compareAndSet(value, abstractC3130k0));
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a c18832a = (C18832a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f10040a;
        proxyBillingActivityV2.getClass();
        Intent intent = c18832a.f60506b;
        int i10 = C17307C.m21792e("ProxyBillingActivityV2", intent).f38263a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f38205c0;
        if (resultReceiver != null) {
            resultReceiver.send(i10, intent == null ? null : intent.getExtras());
        }
        if (c18832a.f60505a != -1 || i10 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // p371Re.InterfaceC5325n4
    /* JADX INFO: renamed from: p */
    public void mo2665p(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        C5259c4 c5259c4 = (C5259c4) this.f10040a;
        if (!zIsEmpty) {
            c5259c4.mo7590k().m7526r(new RunnableC5233Y0(this, str, str2, bundle));
            return;
        }
        C5198R0 c5198r0 = c5259c4.f18009x;
        if (c5198r0 != null) {
            C5315m0 c5315m0 = c5198r0.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18224f.m7867a(str2, "AppId not known when logging event");
        }
    }

    public C3094K() {
        this.f10040a = C4903z0.m7132a(C3136n0.f10176b);
    }
}
