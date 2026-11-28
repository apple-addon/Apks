package p534Zg;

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
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Zg.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8310F {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18310e f28869a;

    /* JADX INFO: renamed from: b */
    public Messenger f28870b;

    /* JADX INFO: renamed from: c */
    public final LinkedBlockingDeque<Message> f28871c = new LinkedBlockingDeque<>(20);

    /* JADX INFO: renamed from: d */
    public final b f28872d = new b();

    /* JADX INFO: renamed from: Zg.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Handler {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18310e f28873a;

        public a(InterfaceC18310e interfaceC18310e) {
            super(Looper.getMainLooper());
            this.f28873a = interfaceC18310e;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            String string;
            C19981l.m26525g(msg, "msg");
            if (msg.what != 3) {
                msg.toString();
                super.handleMessage(msg);
                return;
            }
            Bundle data = msg.getData();
            if (data == null || (string = data.getString("SessionUpdateExtra")) == null) {
                string = "";
            }
            C4101g.m6221c(C4054H.m6142a(this.f28873a), null, null, new C8309E(string, null), 3);
        }
    }

    /* JADX INFO: renamed from: Zg.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C8310F c8310f = C8310F.this;
            c8310f.f28871c.size();
            c8310f.f28870b = new Messenger(iBinder);
            ArrayList arrayList = new ArrayList();
            c8310f.f28871c.drainTo(arrayList);
            C4101g.m6221c(C4054H.m6142a(c8310f.f28869a), null, null, new C8311G(c8310f, arrayList, null), 3);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C8310F c8310f = C8310F.this;
            c8310f.f28870b = null;
            c8310f.getClass();
        }
    }

    public C8310F(InterfaceC18310e interfaceC18310e) {
        this.f28869a = interfaceC18310e;
    }

    /* JADX INFO: renamed from: a */
    public static final Message m10860a(C8310F c8310f, ArrayList arrayList, int i10) {
        Object obj;
        c8310f.getClass();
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

    /* JADX INFO: renamed from: b */
    public final void m10861b(int i10) {
        ArrayList arrayList = new ArrayList();
        this.f28871c.drainTo(arrayList);
        Message messageObtain = Message.obtain(null, i10, 0, 0);
        C19981l.m26524f(messageObtain, "obtain(null, messageCode, 0, 0)");
        arrayList.add(messageObtain);
        C4101g.m6221c(C4054H.m6142a(this.f28869a), null, null, new C8311G(this, arrayList, null), 3);
    }
}
