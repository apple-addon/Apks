package ie;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p371Re.RunnableC5323n2;
import p750le.C20385y;

/* JADX INFO: renamed from: ie.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC19161p implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f61386a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f61387b;

    public /* synthetic */ RunnableC19161p(Object obj, int i10) {
        this.f61386a = i10;
        this.f61387b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f61386a) {
            case 0:
                break;
            case 1:
                ((C20385y) this.f61387b).m26845a();
                return;
            default:
                ((View) this.f61387b).animate().alpha(1.0f).setDuration(250L);
                return;
        }
        while (true) {
            ServiceConnectionC19165t serviceConnectionC19165t = (ServiceConnectionC19165t) this.f61387b;
            synchronized (serviceConnectionC19165t) {
                try {
                    if (serviceConnectionC19165t.f61391a != 2) {
                        return;
                    }
                    if (serviceConnectionC19165t.f61394d.isEmpty()) {
                        serviceConnectionC19165t.m25387c();
                        return;
                    }
                    AbstractC19168w abstractC19168w = (AbstractC19168w) serviceConnectionC19165t.f61394d.poll();
                    serviceConnectionC19165t.f61395e.put(abstractC19168w.f61399a, abstractC19168w);
                    serviceConnectionC19165t.f61396f.f61405b.schedule(new RunnableC5323n2(serviceConnectionC19165t, abstractC19168w), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(abstractC19168w));
                    }
                    C19171z c19171z = serviceConnectionC19165t.f61396f;
                    Messenger messenger = serviceConnectionC19165t.f61392b;
                    int i10 = abstractC19168w.f61401c;
                    Context context = c19171z.f61404a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i10;
                    messageObtain.arg1 = abstractC19168w.f61399a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", abstractC19168w.mo25390b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", abstractC19168w.f61402d);
                    messageObtain.setData(bundle);
                    try {
                        C19166u c19166u = serviceConnectionC19165t.f61393c;
                        Messenger messenger2 = c19166u.f61397a;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            C19157l c19157l = c19166u.f61398b;
                            if (c19157l == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = c19157l.f61375a;
                            messenger3.getClass();
                            messenger3.send(messageObtain);
                        }
                    } catch (RemoteException e10) {
                        serviceConnectionC19165t.m25385a(e10.getMessage());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public RunnableC19161p(C20385y c20385y) {
        this.f61386a = 1;
        Objects.requireNonNull(c20385y);
        this.f61387b = c20385y;
    }
}
