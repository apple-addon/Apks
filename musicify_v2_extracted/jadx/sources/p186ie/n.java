package p186ie;

import Hi.K;
import Ve.F;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.CountDownLatch;
import p377s6.C6258b;
import p377s6.InterfaceC6259c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f59810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f59811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f59812d;

    public /* synthetic */ n(Object obj, Object obj2, Object obj3, int i10) {
        this.f59809a = i10;
        this.f59810b = obj;
        this.f59811c = obj2;
        this.f59812d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        F fB;
        switch (this.f59809a) {
            case 0:
                C5063a c5063a = (C5063a) this.f59811c;
                Intent intent = c5063a.f59787a;
                String stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MSGID);
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MSGID_SERVER);
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    fB = Ve.n.e(null);
                } else {
                    Bundle bundle = new Bundle();
                    Intent intent2 = c5063a.f59787a;
                    String stringExtra2 = intent2.getStringExtra(Constants.MessagePayloadKeys.MSGID);
                    if (stringExtra2 == null) {
                        stringExtra2 = intent2.getStringExtra(Constants.MessagePayloadKeys.MSGID_SERVER);
                    }
                    bundle.putString(Constants.MessagePayloadKeys.MSGID, stringExtra2);
                    Intent intent3 = c5063a.f59787a;
                    Integer numValueOf = intent3.hasExtra(Constants.MessagePayloadKeys.PRODUCT_ID) ? Integer.valueOf(intent3.getIntExtra(Constants.MessagePayloadKeys.PRODUCT_ID, 0)) : null;
                    if (numValueOf != null) {
                        bundle.putInt(Constants.MessagePayloadKeys.PRODUCT_ID, numValueOf.intValue());
                    }
                    bundle.putBoolean("supports_message_handled", true);
                    z zVarA = z.a((Context) this.f59810b);
                    synchronized (zVarA) {
                        i10 = zVarA.f59839d;
                        zVarA.f59839d = i10 + 1;
                    }
                    fB = zVarA.b(new v(i10, 2, bundle));
                }
                fB.c(m.f59808a, new K((CountDownLatch) this.f59812d, 3));
                return;
            default:
                super/*com.android.billingclient.api.b*/.a((C6258b) this.f59811c, (InterfaceC6259c) this.f59812d);
                return;
        }
    }
}
