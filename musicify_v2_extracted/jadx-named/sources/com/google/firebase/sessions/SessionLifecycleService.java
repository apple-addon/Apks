package com.google.firebase.sessions;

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
import bh.C10043e;
import bh.C10044f;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Objects;
import kg.C19945f;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p534Zg.C8307C;
import p534Zg.C8338v;
import p534Zg.InterfaceC8336t;
import p534Zg.InterfaceC8341y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/google/firebase/sessions/SessionLifecycleService;", "Landroid/app/Service;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "com.google.firebase-firebase-sessions"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public final class SessionLifecycleService extends Service {

    /* JADX INFO: renamed from: a */
    public final HandlerThread f57081a = new HandlerThread("FirebaseSessions_HandlerThread");

    /* JADX INFO: renamed from: b */
    public HandlerC17817a f57082b;

    /* JADX INFO: renamed from: c */
    public Messenger f57083c;

    /* JADX INFO: renamed from: com.google.firebase.sessions.SessionLifecycleService$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class HandlerC17817a extends Handler {

        /* JADX INFO: renamed from: a */
        public boolean f57084a;

        /* JADX INFO: renamed from: b */
        public long f57085b;

        /* JADX INFO: renamed from: c */
        public final ArrayList<Messenger> f57086c;

        public HandlerC17817a(Looper looper) {
            super(looper);
            this.f57086c = new ArrayList<>();
        }

        /* JADX INFO: renamed from: a */
        public final void m23071a() {
            Object objM26417b = C19945f.m26414c().m26417b(InterfaceC8341y.class);
            C19981l.m26524f(objM26417b, "Firebase.app[SessionFirelogPublisher::class.java]");
            InterfaceC8341y interfaceC8341y = (InterfaceC8341y) objM26417b;
            Object objM26417b2 = C19945f.m26414c().m26417b(C8307C.class);
            C19981l.m26524f(objM26417b2, "Firebase.app[SessionGenerator::class.java]");
            C8338v c8338v = ((C8307C) objM26417b2).f28859e;
            if (c8338v == null) {
                C19981l.m26531m("currentSession");
                throw null;
            }
            interfaceC8341y.mo10869a(c8338v);
            for (Messenger it : new ArrayList(this.f57086c)) {
                C19981l.m26524f(it, "it");
                m23072b(it);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m23072b(Messenger messenger) {
            try {
                if (!this.f57084a) {
                    Object objM26417b = C19945f.m26414c().m26417b(InterfaceC8336t.class);
                    C19981l.m26524f(objM26417b, "Firebase.app[SessionDatastore::class.java]");
                    String strMo10866a = ((InterfaceC8336t) objM26417b).mo10866a();
                    if (strMo10866a != null) {
                        m23074d(messenger, strMo10866a);
                        return;
                    }
                    return;
                }
                Object objM26417b2 = C19945f.m26414c().m26417b(C8307C.class);
                C19981l.m26524f(objM26417b2, "Firebase.app[SessionGenerator::class.java]");
                C8338v c8338v = ((C8307C) objM26417b2).f28859e;
                if (c8338v != null) {
                    m23074d(messenger, c8338v.f28975a);
                } else {
                    C19981l.m26531m("currentSession");
                    throw null;
                }
            } catch (IllegalStateException unused) {
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m23073c() {
            try {
                Object objM26417b = C19945f.m26414c().m26417b(C8307C.class);
                C19981l.m26524f(objM26417b, "Firebase.app[SessionGenerator::class.java]");
                C8307C c8307c = (C8307C) objM26417b;
                int i10 = c8307c.f28858d + 1;
                c8307c.f28858d = i10;
                String strM10859a = i10 == 0 ? c8307c.f28857c : c8307c.m10859a();
                int i11 = c8307c.f28858d;
                c8307c.f28855a.getClass();
                c8307c.f28859e = new C8338v(System.currentTimeMillis() * 1000, i11, strM10859a, c8307c.f28857c);
                m23071a();
                Object objM26417b2 = C19945f.m26414c().m26417b(InterfaceC8336t.class);
                C19981l.m26524f(objM26417b2, "Firebase.app[SessionDatastore::class.java]");
                InterfaceC8336t interfaceC8336t = (InterfaceC8336t) objM26417b2;
                Object objM26417b3 = C19945f.m26414c().m26417b(C8307C.class);
                C19981l.m26524f(objM26417b3, "Firebase.app[SessionGenerator::class.java]");
                C8338v c8338v = ((C8307C) objM26417b3).f28859e;
                if (c8338v != null) {
                    interfaceC8336t.mo10867b(c8338v.f28975a);
                } else {
                    C19981l.m26531m("currentSession");
                    throw null;
                }
            } catch (IllegalStateException unused) {
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m23074d(Messenger messenger, String str) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("SessionUpdateExtra", str);
                Message messageObtain = Message.obtain(null, 3, 0, 0);
                messageObtain.setData(bundle);
                messenger.send(messageObtain);
            } catch (DeadObjectException unused) {
                Objects.toString(messenger);
                this.f57086c.remove(messenger);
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
            C10043e c10043e;
            Integer num;
            long jM2907u;
            C2035a c2035a = null;
            C19981l.m26525g(msg, "msg");
            if (this.f57085b > msg.getWhen()) {
                msg.getWhen();
                return;
            }
            int i10 = msg.what;
            if (i10 != 1) {
                if (i10 == 2) {
                    msg.getWhen();
                    this.f57085b = msg.getWhen();
                    return;
                }
                if (i10 != 4) {
                    msg.toString();
                    super.handleMessage(msg);
                    return;
                }
                ArrayList<Messenger> arrayList = this.f57086c;
                arrayList.add(msg.replyTo);
                Messenger messenger = msg.replyTo;
                C19981l.m26524f(messenger, "msg.replyTo");
                m23072b(messenger);
                Objects.toString(msg.replyTo);
                msg.getWhen();
                arrayList.size();
                return;
            }
            msg.getWhen();
            if (this.f57084a) {
                long when = msg.getWhen() - this.f57085b;
                C10044f.f36742c.getClass();
                Object objM26417b = C19945f.m26414c().m26417b(C10044f.class);
                C19981l.m26524f(objM26417b, "Firebase.app[SessionsSettings::class.java]");
                C10044f c10044f = (C10044f) objM26417b;
                Bundle bundle = (Bundle) c10044f.f36744a.f2867a;
                C2035a c2035a2 = bundle.containsKey("firebase_sessions_sessions_restart_timeout") ? new C2035a(C1710a.m2907u(bundle.getInt("firebase_sessions_sessions_restart_timeout"), EnumC2037c.SECONDS)) : null;
                if (c2035a2 != null) {
                    int i11 = C2035a.f6615d;
                    jM2907u = c2035a2.f6616a;
                    if (jM2907u <= 0 || C2035a.m3377r(jM2907u)) {
                        c10043e = c10044f.f36745b.m14307b().f36758b;
                        if (c10043e != null) {
                            C19981l.m26531m("sessionConfigs");
                            throw null;
                        }
                        num = c10043e.f36739c;
                        if (num != null) {
                            int i12 = C2035a.f6615d;
                            c2035a = new C2035a(C1710a.m2907u(num.intValue(), EnumC2037c.SECONDS));
                        }
                        if (c2035a != null) {
                            int i13 = C2035a.f6615d;
                            jM2907u = c2035a.f6616a;
                            if (jM2907u > 0 || C2035a.m3377r(jM2907u)) {
                                int i14 = C2035a.f6615d;
                                jM2907u = C1710a.m2907u(30, EnumC2037c.MINUTES);
                            }
                        } else {
                            int i15 = C2035a.f6615d;
                            jM2907u = C1710a.m2907u(30, EnumC2037c.MINUTES);
                        }
                    }
                } else {
                    c10043e = c10044f.f36745b.m14307b().f36758b;
                    if (c10043e != null) {
                        C19981l.m26531m("sessionConfigs");
                        throw null;
                    }
                    num = c10043e.f36739c;
                    if (num != null) {
                        int i16 = C2035a.f6615d;
                        c2035a = new C2035a(C1710a.m2907u(num.intValue(), EnumC2037c.SECONDS));
                    }
                    if (c2035a != null) {
                        int i17 = C2035a.f6615d;
                        jM2907u = c2035a.f6616a;
                        if (jM2907u > 0) {
                            int i18 = C2035a.f6615d;
                            jM2907u = C1710a.m2907u(30, EnumC2037c.MINUTES);
                        } else {
                            int i19 = C2035a.f6615d;
                            jM2907u = C1710a.m2907u(30, EnumC2037c.MINUTES);
                        }
                    } else {
                        int i110 = C2035a.f6615d;
                        jM2907u = C1710a.m2907u(30, EnumC2037c.MINUTES);
                    }
                }
                if (when > C2035a.m3373n(jM2907u)) {
                    m23073c();
                }
            } else {
                this.f57084a = true;
                m23073c();
            }
            this.f57085b = msg.getWhen();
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
                HandlerC17817a handlerC17817a = this.f57082b;
                if (handlerC17817a != null) {
                    handlerC17817a.sendMessage(messageObtain);
                }
            }
            Messenger messenger2 = this.f57083c;
            if (messenger2 != null) {
                return messenger2.getBinder();
            }
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = this.f57081a;
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        C19981l.m26524f(looper, "handlerThread.looper");
        this.f57082b = new HandlerC17817a(looper);
        this.f57083c = new Messenger(this.f57082b);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f57081a.quit();
    }
}
