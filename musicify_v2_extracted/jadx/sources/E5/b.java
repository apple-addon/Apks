package E5;

import V0.W;
import Ve.F;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.C;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3194a;

    public b(int i10) {
        switch (i10) {
            case 5:
                this.f3194a = new ArrayList();
                break;
            default:
                this.f3194a = new F();
                break;
        }
    }

    public void a(W w) {
        ArrayList arrayList = (ArrayList) this.f3194a;
        arrayList.add(w);
        while (arrayList.size() > 3) {
            arrayList.remove(0);
        }
    }

    @Override // p152h.b
    public void c(Object obj) {
        p152h.a aVar = (p152h.a) obj;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.f3194a;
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
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i10);
        }
        int i12 = C.e("ProxyBillingActivityV2", intent).f37672a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.f37619f0;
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

    public /* synthetic */ b(Object obj) {
        this.f3194a = obj;
    }
}
