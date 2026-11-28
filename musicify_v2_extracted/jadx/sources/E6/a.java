package E6;

import N5.C1670v;
import U5.r;
import android.content.Intent;
import android.os.ResultReceiver;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.C;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.v;
import p152h.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3198a = new LinkedHashMap();

    public C1670v a(r id2) {
        l.g(id2, "id");
        return (C1670v) ((LinkedHashMap) this.f3198a).remove(id2);
    }

    public List b(String workSpecId) {
        l.g(workSpecId, "workSpecId");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3198a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (l.c(((r) entry.getKey()).f22155a, workSpecId)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap2.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.remove((r) it.next());
        }
        return v.M0(linkedHashMap2.values());
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a aVar = (p152h.a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f3198a;
        proxyBillingActivityV2.getClass();
        Intent intent = aVar.f58946b;
        int i10 = C.e("ProxyBillingActivityV2", intent).f37672a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f37621h0;
        if (resultReceiver != null) {
            resultReceiver.send(i10, intent == null ? null : intent.getExtras());
        }
        if (aVar.f58945a != -1 || i10 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    public C1670v d(r rVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3198a;
        Object c1670v = linkedHashMap.get(rVar);
        if (c1670v == null) {
            c1670v = new C1670v(rVar);
            linkedHashMap.put(rVar, c1670v);
        }
        return (C1670v) c1670v;
    }
}
