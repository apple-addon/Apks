package p094E6;

import android.content.Intent;
import android.os.ResultReceiver;
import android.util.Log;
import bi.C10083v;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.C17307C;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p279N5.C3908v;
import p424U5.C6657r;
import p661h.C18832a;
import p661h.InterfaceC18833b;

/* JADX INFO: renamed from: E6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1002a implements InterfaceC18833b {

    /* JADX INFO: renamed from: a */
    public Object f3203a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public C3908v m1724a(C6657r id2) {
        C19981l.m26525g(id2, "id");
        return (C3908v) ((LinkedHashMap) this.f3203a).remove(id2);
    }

    /* JADX INFO: renamed from: b */
    public List m1725b(String workSpecId) {
        C19981l.m26525g(workSpecId, "workSpecId");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3203a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (C19981l.m26521c(((C6657r) entry.getKey()).f22438a, workSpecId)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap2.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.remove((C6657r) it.next());
        }
        return C10083v.m14426M0(linkedHashMap2.values());
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        C18832a c18832a = (C18832a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f3203a;
        proxyBillingActivityV2.getClass();
        Intent intent = c18832a.f60506b;
        int i10 = C17307C.m21792e("ProxyBillingActivityV2", intent).f38263a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f38210h0;
        if (resultReceiver != null) {
            resultReceiver.send(i10, intent == null ? null : intent.getExtras());
        }
        if (c18832a.f60505a != -1 || i10 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    /* JADX INFO: renamed from: d */
    public C3908v m1726d(C6657r c6657r) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3203a;
        Object c3908v = linkedHashMap.get(c6657r);
        if (c3908v == null) {
            c3908v = new C3908v(c6657r);
            linkedHashMap.put(c6657r, c3908v);
        }
        return (C3908v) c3908v;
    }
}
