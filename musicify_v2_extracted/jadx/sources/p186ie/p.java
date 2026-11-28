package p186ie;

import Re.RunnableC1954n2;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p245le.C5419y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f59819b;

    public /* synthetic */ p(Object obj, int i10) {
        this.f59818a = i10;
        this.f59819b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f59818a) {
            case 0:
                break;
            case 1:
                ((C5419y) this.f59819b).a();
                return;
            default:
                ((View) this.f59819b).animate().alpha(1.0f).setDuration(250L);
                return;
        }
        while (true) {
            t tVar = (t) this.f59819b;
            synchronized (tVar) {
                try {
                    if (tVar.f59823a != 2) {
                        return;
                    }
                    if (tVar.f59826d.isEmpty()) {
                        tVar.c();
                        return;
                    }
                    w wVar = (w) tVar.f59826d.poll();
                    tVar.f59827e.put(wVar.f59831a, wVar);
                    tVar.f59828f.f59837b.schedule(new RunnableC1954n2(tVar, wVar), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(wVar));
                    }
                    z zVar = tVar.f59828f;
                    Messenger messenger = tVar.f59824b;
                    int i10 = wVar.f59833c;
                    Context context = zVar.f59836a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i10;
                    messageObtain.arg1 = wVar.f59831a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", wVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", wVar.f59834d);
                    messageObtain.setData(bundle);
                    try {
                        u uVar = tVar.f59825c;
                        Messenger messenger2 = uVar.f59829a;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            l lVar = uVar.f59830b;
                            if (lVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = lVar.f59807a;
                            messenger3.getClass();
                            messenger3.send(messageObtain);
                        }
                    } catch (RemoteException e10) {
                        tVar.a(e10.getMessage());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public p(C5419y c5419y) {
        this.f59818a = 1;
        Objects.requireNonNull(c5419y);
        this.f59819b = c5419y;
    }
}
