package Zg;

import Nj.C1699g;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f28462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Messenger f28463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedBlockingDeque<Message> f28464c = new LinkedBlockingDeque<>(20);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f28465d = new b();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p108ei.e f28466a;

        public a(p108ei.e eVar) {
            super(Looper.getMainLooper());
            this.f28466a = eVar;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            String string;
            kotlin.jvm.internal.l.g(msg, "msg");
            if (msg.what != 3) {
                msg.toString();
                super.handleMessage(msg);
                return;
            }
            Bundle data = msg.getData();
            if (data == null || (string = data.getString("SessionUpdateExtra")) == null) {
                string = "";
            }
            C1699g.c(Nj.H.a(this.f28466a), null, null, new E(string, null), 3);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            F f10 = F.this;
            f10.f28464c.size();
            f10.f28463b = new Messenger(iBinder);
            ArrayList arrayList = new ArrayList();
            f10.f28464c.drainTo(arrayList);
            C1699g.c(Nj.H.a(f10.f28462a), null, null, new G(f10, arrayList, null), 3);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            F f10 = F.this;
            f10.f28463b = null;
            f10.getClass();
        }
    }

    public F(p108ei.e eVar) {
        this.f28462a = eVar;
    }

    public static final Message a(F f10, ArrayList arrayList, int i10) {
        Object obj;
        f10.getClass();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((Message) obj2).what == i10) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long when = ((Message) next).getWhen();
                do {
                    Object next2 = it.next();
                    long when2 = ((Message) next2).getWhen();
                    if (when < when2) {
                        next = next2;
                        when = when2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (Message) obj;
    }

    public final void b(int i10) {
        ArrayList arrayList = new ArrayList();
        this.f28464c.drainTo(arrayList);
        Message messageObtain = Message.obtain(null, i10, 0, 0);
        kotlin.jvm.internal.l.f(messageObtain, "obtain(null, messageCode, 0, 0)");
        arrayList.add(messageObtain);
        C1699g.c(Nj.H.a(this.f28462a), null, null, new G(this, arrayList, null), 3);
    }
}
