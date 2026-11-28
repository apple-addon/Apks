package ie;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.CountDownLatch;
import p168Hi.C1987K;
import p452Ve.C7190F;
import p452Ve.C7204n;
import p868s6.C23058b;
import p868s6.InterfaceC23059c;

/* JADX INFO: renamed from: ie.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC19159n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f61377a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f61378b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f61379c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f61380d;

    public /* synthetic */ RunnableC19159n(Object obj, Object obj2, Object obj3, int i10) {
        this.f61377a = i10;
        this.f61378b = obj;
        this.f61379c = obj2;
        this.f61380d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        C7190F c7190fM25393b;
        switch (this.f61377a) {
            case 0:
                C19146a c19146a = (C19146a) this.f61379c;
                Intent intent = c19146a.f61355a;
                String stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MSGID);
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MSGID_SERVER);
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    c7190fM25393b = C7204n.m9693e(null);
                } else {
                    Bundle bundle = new Bundle();
                    Intent intent2 = c19146a.f61355a;
                    String stringExtra2 = intent2.getStringExtra(Constants.MessagePayloadKeys.MSGID);
                    if (stringExtra2 == null) {
                        stringExtra2 = intent2.getStringExtra(Constants.MessagePayloadKeys.MSGID_SERVER);
                    }
                    bundle.putString(Constants.MessagePayloadKeys.MSGID, stringExtra2);
                    Intent intent3 = c19146a.f61355a;
                    Integer numValueOf = intent3.hasExtra(Constants.MessagePayloadKeys.PRODUCT_ID) ? Integer.valueOf(intent3.getIntExtra(Constants.MessagePayloadKeys.PRODUCT_ID, 0)) : null;
                    if (numValueOf != null) {
                        bundle.putInt(Constants.MessagePayloadKeys.PRODUCT_ID, numValueOf.intValue());
                    }
                    bundle.putBoolean("supports_message_handled", true);
                    C19171z c19171zM25392a = C19171z.m25392a((Context) this.f61378b);
                    synchronized (c19171zM25392a) {
                        i10 = c19171zM25392a.f61407d;
                        c19171zM25392a.f61407d = i10 + 1;
                    }
                    c7190fM25393b = c19171zM25392a.m25393b(new C19167v(i10, 2, bundle));
                }
                c7190fM25393b.mo9663c(ExecutorC19158m.f61376a, new C1987K((CountDownLatch) this.f61380d, 3));
                return;
            default:
                super/*com.android.billingclient.api.b*/.mo14997a((C23058b) this.f61379c, (InterfaceC23059c) this.f61380d);
                return;
        }
    }
}
