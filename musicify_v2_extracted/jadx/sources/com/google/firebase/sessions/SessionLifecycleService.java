package com.google.firebase.sessions;

import Gj.C1149a;
import Hj.c;
import Zg.C;
import Zg.t;
import Zg.v;
import Zg.y;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p041bh.e;
import p229kg.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/google/firebase/sessions/SessionLifecycleService;", "Landroid/app/Service;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SessionLifecycleService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HandlerThread f55606a = new HandlerThread("FirebaseSessions_HandlerThread");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f55607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Messenger f55608c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f55609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f55610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<Messenger> f55611c;

        public a(Looper looper) {
            super(looper);
            this.f55611c = new ArrayList<>();
        }

        public final void a() {
            Object objB = f.c().b(y.class);
            l.f(objB, "Firebase.app[SessionFirelogPublisher::class.java]");
            y yVar = (y) objB;
            Object objB2 = f.c().b(C.class);
            l.f(objB2, "Firebase.app[SessionGenerator::class.java]");
            v vVar = ((C) objB2).f28452e;
            if (vVar == null) {
                l.m("currentSession");
                throw null;
            }
            yVar.a(vVar);
            for (Messenger it : new ArrayList(this.f55611c)) {
                l.f(it, "it");
                b(it);
            }
        }

        public final void b(Messenger messenger) {
            try {
                if (!this.f55609a) {
                    Object objB = f.c().b(t.class);
                    l.f(objB, "Firebase.app[SessionDatastore::class.java]");
                    String strA = ((t) objB).a();
                    if (strA != null) {
                        d(messenger, strA);
                        return;
                    }
                    return;
                }
                Object objB2 = f.c().b(C.class);
                l.f(objB2, "Firebase.app[SessionGenerator::class.java]");
                v vVar = ((C) objB2).f28452e;
                if (vVar != null) {
                    d(messenger, vVar.f28568a);
                } else {
                    l.m("currentSession");
                    throw null;
                }
            } catch (IllegalStateException unused) {
            }
        }

        public final void c() {
            try {
                Object objB = f.c().b(C.class);
                l.f(objB, "Firebase.app[SessionGenerator::class.java]");
                C c10 = (C) objB;
                int i10 = c10.f28451d + 1;
                c10.f28451d = i10;
                String strA = i10 == 0 ? c10.f28450c : c10.a();
                int i11 = c10.f28451d;
                c10.f28448a.getClass();
                c10.f28452e = new v(System.currentTimeMillis() * 1000, i11, strA, c10.f28450c);
                a();
                Object objB2 = f.c().b(t.class);
                l.f(objB2, "Firebase.app[SessionDatastore::class.java]");
                t tVar = (t) objB2;
                Object objB3 = f.c().b(C.class);
                l.f(objB3, "Firebase.app[SessionGenerator::class.java]");
                v vVar = ((C) objB3).f28452e;
                if (vVar != null) {
                    tVar.b(vVar.f28568a);
                } else {
                    l.m("currentSession");
                    throw null;
                }
            } catch (IllegalStateException unused) {
            }
        }

        public final void d(Messenger messenger, String str) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("SessionUpdateExtra", str);
                Message messageObtain = Message.obtain(null, 3, 0, 0);
                messageObtain.setData(bundle);
                messenger.send(messageObtain);
            } catch (DeadObjectException unused) {
                Objects.toString(messenger);
                this.f55611c.remove(messenger);
            } catch (Exception unused2) {
                Objects.toString(messenger);
            }
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:43:0x00da  */
        /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            e eVar;
            Integer num;
            long jU;
            Hj.a aVar = null;
            l.g(msg, "msg");
            if (this.f55610b > msg.getWhen()) {
                msg.getWhen();
                return;
            }
            int i10 = msg.what;
            if (i10 != 1) {
                if (i10 == 2) {
                    msg.getWhen();
                    this.f55610b = msg.getWhen();
                    return;
                }
                if (i10 != 4) {
                    msg.toString();
                    super.handleMessage(msg);
                    return;
                }
                ArrayList<Messenger> arrayList = this.f55611c;
                arrayList.add(msg.replyTo);
                Messenger messenger = msg.replyTo;
                l.f(messenger, "msg.replyTo");
                b(messenger);
                Objects.toString(msg.replyTo);
                msg.getWhen();
                arrayList.size();
                return;
            }
            msg.getWhen();
            if (this.f55609a) {
                long when = msg.getWhen() - this.f55610b;
                p041bh.f.f36181c.getClass();
                Object objB = f.c().b(p041bh.f.class);
                l.f(objB, "Firebase.app[SessionsSettings::class.java]");
                p041bh.f fVar = (p041bh.f) objB;
                Bundle bundle = (Bundle) fVar.f36183a.f2865a;
                Hj.a aVar2 = bundle.containsKey("firebase_sessions_sessions_restart_timeout") ? new Hj.a(C1149a.u(bundle.getInt("firebase_sessions_sessions_restart_timeout"), c.SECONDS)) : null;
                if (aVar2 != null) {
                    int i11 = Hj.a.f6551d;
                    jU = aVar2.f6552a;
                    if (jU <= 0 || Hj.a.r(jU)) {
                        eVar = fVar.f36184b.b().f36197b;
                        if (eVar != null) {
                            l.m("sessionConfigs");
                            throw null;
                        }
                        num = eVar.f36178c;
                        if (num != null) {
                            int i12 = Hj.a.f6551d;
                            aVar = new Hj.a(C1149a.u(num.intValue(), c.SECONDS));
                        }
                        if (aVar != null) {
                            int i13 = Hj.a.f6551d;
                            jU = aVar.f6552a;
                            if (jU > 0 || Hj.a.r(jU)) {
                                int i14 = Hj.a.f6551d;
                                jU = C1149a.u(30, c.MINUTES);
                            }
                        } else {
                            int i15 = Hj.a.f6551d;
                            jU = C1149a.u(30, c.MINUTES);
                        }
                    }
                } else {
                    eVar = fVar.f36184b.b().f36197b;
                    if (eVar != null) {
                        l.m("sessionConfigs");
                        throw null;
                    }
                    num = eVar.f36178c;
                    if (num != null) {
                        int i16 = Hj.a.f6551d;
                        aVar = new Hj.a(C1149a.u(num.intValue(), c.SECONDS));
                    }
                    if (aVar != null) {
                        int i17 = Hj.a.f6551d;
                        jU = aVar.f6552a;
                        if (jU > 0) {
                            int i18 = Hj.a.f6551d;
                            jU = C1149a.u(30, c.MINUTES);
                        } else {
                            int i19 = Hj.a.f6551d;
                            jU = C1149a.u(30, c.MINUTES);
                        }
                    } else {
                        int i110 = Hj.a.f6551d;
                        jU = C1149a.u(30, c.MINUTES);
                    }
                }
                if (when > Hj.a.n(jU)) {
                    c();
                }
            } else {
                this.f55609a = true;
                c();
            }
            this.f55610b = msg.getWhen();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (intent != null) {
            intent.getAction();
            Messenger messenger = Build.VERSION.SDK_INT >= 33 ? (Messenger) intent.getParcelableExtra("ClientCallbackMessenger", Messenger.class) : (Messenger) intent.getParcelableExtra("ClientCallbackMessenger");
            if (messenger != null) {
                Message messageObtain = Message.obtain(null, 4, 0, 0);
                messageObtain.replyTo = messenger;
                a aVar = this.f55607b;
                if (aVar != null) {
                    aVar.sendMessage(messageObtain);
                }
            }
            Messenger messenger2 = this.f55608c;
            if (messenger2 != null) {
                return messenger2.getBinder();
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = this.f55606a;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        l.f(looper, "handlerThread.looper");
        this.f55607b = new a(looper);
        this.f55608c = new Messenger(this.f55607b);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f55606a.quit();
    }
}
