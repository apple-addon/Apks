package p081Df;

import android.content.Intent;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.apple.android.music.common.C11422B;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import java.util.Objects;
import p083Dh.InterfaceC0873e;
import p170I.AbstractC2146s;
import p170I.C2124k1;
import p170I.C2127l1;
import p170I.C2130m1;
import p170I.C2139p1;
import p170I.InterfaceC2136o1;
import p661h.C18832a;
import p661h.InterfaceC18833b;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: Df.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0853d implements InterfaceC24895q, InterfaceC2136o1, InterfaceC0873e, InterfaceC18833b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f2862a;

    public /* synthetic */ C0853d(Object obj) {
        this.f2862a = obj;
    }

    @Override // p170I.InterfaceC2136o1, p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: a */
    public boolean mo1507a() {
        ((C2139p1) this.f2862a).getClass();
        return false;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        String str = ((C11422B) this.f2862a).f41515d;
        Objects.toString((Throwable) obj);
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: b */
    public long mo1508b(AbstractC2146s abstractC2146s, AbstractC2146s abstractC2146s2, AbstractC2146s abstractC2146s3) {
        return ((C2139p1) this.f2862a).mo1508b(abstractC2146s, abstractC2146s2, abstractC2146s3);
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a c18832a = (C18832a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f2862a;
        proxyBillingActivityV2.getClass();
        Intent intent = c18832a.f60506b;
        int i10 = C17307C.m21792e("ProxyBillingActivityV2", intent).f38263a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f38209g0;
        if (resultReceiver != null) {
            resultReceiver.send(i10, intent == null ? null : intent.getExtras());
        }
        if (c18832a.f60505a != -1 || i10 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: d */
    public AbstractC2146s mo1510d(AbstractC2146s abstractC2146s, AbstractC2146s abstractC2146s2, AbstractC2146s abstractC2146s3) {
        return ((C2139p1) this.f2862a).mo1510d(abstractC2146s, abstractC2146s2, abstractC2146s3);
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View view, C24877V c24877v) {
        int iM30979a = c24877v.m30979a();
        BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) this.f2862a;
        baseTransientBottomBar.f56509n = iM30979a;
        baseTransientBottomBar.f56510o = c24877v.m30980b();
        baseTransientBottomBar.f56511p = c24877v.m30981c();
        baseTransientBottomBar.m22489j();
        return c24877v;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: h */
    public AbstractC2146s mo1511h(long j10, AbstractC2146s abstractC2146s, AbstractC2146s abstractC2146s2, AbstractC2146s abstractC2146s3) {
        return ((C2139p1) this.f2862a).mo1511h(j10, abstractC2146s, abstractC2146s2, abstractC2146s3);
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: i */
    public AbstractC2146s mo1512i(long j10, AbstractC2146s abstractC2146s, AbstractC2146s abstractC2146s2, AbstractC2146s abstractC2146s3) {
        return ((C2139p1) this.f2862a).mo1512i(j10, abstractC2146s, abstractC2146s2, abstractC2146s3);
    }

    public C0853d(float f10, float f11, AbstractC2146s abstractC2146s) {
        int[] iArr = C2130m1.f6864a;
        this.f2862a = new C2139p1(abstractC2146s != null ? new C2124k1(f10, f11, abstractC2146s) : new C2127l1(f10, f11));
    }
}
