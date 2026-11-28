package K2;

import Qj.y0;
import Qj.z0;
import Re.C1947m0;
import Re.R0;
import Re.Y0;
import Re.c4;
import Re.n4;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements n4, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9928a;

    public /* synthetic */ K(Object obj) {
        this.f9928a = obj;
    }

    public k0 a() {
        return (k0) ((y0) this.f9928a).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    public void b(k0 newState) {
        y0 y0Var;
        Object value;
        k0 k0Var;
        kotlin.jvm.internal.l.g(newState, "newState");
        do {
            y0Var = (y0) this.f9928a;
            value = y0Var.getValue();
            k0Var = (k0) value;
            if (k0Var instanceof a0 ? true : kotlin.jvm.internal.l.c(k0Var, n0.f10063b)) {
                k0Var = newState;
            } else if (k0Var instanceof C1576d) {
                if (newState.f10033a > k0Var.f10033a) {
                    k0Var = newState;
                }
            } else if (!(k0Var instanceof W)) {
                throw new p020ai.n();
            }
        } while (!y0Var.compareAndSet(value, k0Var));
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a aVar = (p152h.a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f9928a;
        proxyBillingActivityV2.getClass();
        Intent intent = aVar.f58946b;
        int i10 = com.google.android.gms.internal.play_billing.C.e("ProxyBillingActivityV2", intent).f37672a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f37616c0;
        if (resultReceiver != null) {
            resultReceiver.send(i10, intent == null ? null : intent.getExtras());
        }
        if (aVar.f58945a != -1 || i10 != 0) {
            Log.isLoggable("ProxyBillingActivityV2", 5);
        }
        proxyBillingActivityV2.finish();
    }

    @Override // Re.n4
    public void p(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        c4 c4Var = (c4) this.f9928a;
        if (!zIsEmpty) {
            c4Var.k().r(new Y0(this, str, str2, bundle));
            return;
        }
        R0 r10 = c4Var.f17778x;
        if (r10 != null) {
            C1947m0 c1947m0 = r10.f17600j;
            R0.h(c1947m0);
            c1947m0.f17991f.a(str2, "AppId not known when logging event");
        }
    }

    public K() {
        this.f9928a = z0.a(n0.f10063b);
    }
}
