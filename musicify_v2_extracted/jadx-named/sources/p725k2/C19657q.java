package p725k2;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p195J3.C2446B;
import p570c.InterfaceC10100a;

/* JADX INFO: renamed from: k2.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19657q {

    /* JADX INFO: renamed from: c */
    public static String f63416c;

    /* JADX INFO: renamed from: f */
    public static c f63419f;

    /* JADX INFO: renamed from: a */
    public final NotificationManager f63420a;

    /* JADX INFO: renamed from: b */
    public static final Object f63415b = new Object();

    /* JADX INFO: renamed from: d */
    public static HashSet f63417d = new HashSet();

    /* JADX INFO: renamed from: e */
    public static final Object f63418e = new Object();

    /* JADX INFO: renamed from: k2.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements d {

        /* JADX INFO: renamed from: a */
        public final String f63421a;

        /* JADX INFO: renamed from: b */
        public final Notification f63422b;

        public a(String str, Notification notification) {
            this.f63421a = str;
            this.f63422b = notification;
        }

        @Override // p725k2.C19657q.d
        /* JADX INFO: renamed from: a */
        public final void mo26240a(InterfaceC10100a interfaceC10100a) throws RemoteException {
            interfaceC10100a.mo14490V0(this.f63421a, this.f63422b);
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("NotifyTask[packageName:"), this.f63421a, ", id:41251, tag:null]");
        }
    }

    /* JADX INFO: renamed from: k2.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final ComponentName f63423a;

        /* JADX INFO: renamed from: b */
        public final IBinder f63424b;

        public b(ComponentName componentName, IBinder iBinder) {
            this.f63423a = componentName;
            this.f63424b = iBinder;
        }
    }

    /* JADX INFO: renamed from: k2.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a */
        public final Context f63425a;

        /* JADX INFO: renamed from: b */
        public final Handler f63426b;

        /* JADX INFO: renamed from: c */
        public final HashMap f63427c = new HashMap();

        /* JADX INFO: renamed from: d */
        public HashSet f63428d = new HashSet();

        /* JADX INFO: renamed from: k2.q$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a */
            public final ComponentName f63429a;

            /* JADX INFO: renamed from: c */
            public InterfaceC10100a f63431c;

            /* JADX INFO: renamed from: b */
            public boolean f63430b = false;

            /* JADX INFO: renamed from: d */
            public final ArrayDeque<d> f63432d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e */
            public int f63433e = 0;

            public a(ComponentName componentName) {
                this.f63429a = componentName;
            }
        }

        public c(Context context) {
            this.f63425a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            handlerThread.start();
            this.f63426b = new Handler(handlerThread.getLooper(), this);
        }

        /* JADX INFO: renamed from: a */
        public final void m26241a(a aVar) {
            boolean z10;
            ArrayDeque<d> arrayDeque;
            boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
            ComponentName componentName = aVar.f63429a;
            if (zIsLoggable) {
                Objects.toString(componentName);
                aVar.f63432d.size();
            }
            if (aVar.f63432d.isEmpty()) {
                return;
            }
            if (aVar.f63430b) {
                z10 = true;
            } else {
                Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
                Context context = this.f63425a;
                boolean zBindService = context.bindService(component, this, 33);
                aVar.f63430b = zBindService;
                if (zBindService) {
                    aVar.f63433e = 0;
                } else {
                    Objects.toString(componentName);
                    context.unbindService(this);
                }
                z10 = aVar.f63430b;
            }
            if (!z10 || aVar.f63431c == null) {
                m26242b(aVar);
                return;
            }
            while (true) {
                arrayDeque = aVar.f63432d;
                d dVarPeek = arrayDeque.peek();
                if (dVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        dVarPeek.toString();
                    }
                    dVarPeek.mo26240a(aVar.f63431c);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName);
                    }
                } catch (RemoteException unused2) {
                    Objects.toString(componentName);
                }
            }
            if (arrayDeque.isEmpty()) {
                return;
            }
            m26242b(aVar);
        }

        /* JADX INFO: renamed from: b */
        public final void m26242b(a aVar) {
            Handler handler = this.f63426b;
            ComponentName componentName = aVar.f63429a;
            if (handler.hasMessages(3, componentName)) {
                return;
            }
            int i10 = aVar.f63433e;
            int i11 = i10 + 1;
            aVar.f63433e = i11;
            if (i11 <= 6) {
                int i12 = (1 << i10) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                Log.isLoggable("NotifManCompat", 3);
                handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i12);
            } else {
                ArrayDeque<d> arrayDeque = aVar.f63432d;
                arrayDeque.size();
                Objects.toString(componentName);
                arrayDeque.clear();
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            HashSet hashSet;
            int i10 = message.what;
            InterfaceC10100a interfaceC10100a = null;
            if (i10 == 0) {
                d dVar = (d) message.obj;
                String string = Settings.Secure.getString(this.f63425a.getContentResolver(), "enabled_notification_listeners");
                synchronized (C19657q.f63415b) {
                    if (string != null) {
                        try {
                            if (!string.equals(C19657q.f63416c)) {
                                String[] strArrSplit = string.split(":", -1);
                                HashSet hashSet2 = new HashSet(strArrSplit.length);
                                for (String str : strArrSplit) {
                                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                    if (componentNameUnflattenFromString != null) {
                                        hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                    }
                                }
                                C19657q.f63417d = hashSet2;
                                C19657q.f63416c = string;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    hashSet = C19657q.f63417d;
                }
                if (!hashSet.equals(this.f63428d)) {
                    this.f63428d = hashSet;
                    List<ResolveInfo> listQueryIntentServices = this.f63425a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                    HashSet<ComponentName> hashSet3 = new HashSet();
                    for (ResolveInfo resolveInfo : listQueryIntentServices) {
                        if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                            ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                            if (resolveInfo.serviceInfo.permission != null) {
                                componentName.toString();
                            } else {
                                hashSet3.add(componentName);
                            }
                        }
                    }
                    for (ComponentName componentName2 : hashSet3) {
                        if (!this.f63427c.containsKey(componentName2)) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(componentName2);
                            }
                            this.f63427c.put(componentName2, new a(componentName2));
                        }
                    }
                    Iterator it = this.f63427c.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (!hashSet3.contains(entry.getKey())) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(entry.getKey());
                            }
                            a aVar = (a) entry.getValue();
                            if (aVar.f63430b) {
                                this.f63425a.unbindService(this);
                                aVar.f63430b = false;
                            }
                            aVar.f63431c = null;
                            it.remove();
                        }
                    }
                }
                for (a aVar2 : this.f63427c.values()) {
                    aVar2.f63432d.add(dVar);
                    m26241a(aVar2);
                }
            } else if (i10 == 1) {
                b bVar = (b) message.obj;
                ComponentName componentName3 = bVar.f63423a;
                IBinder iBinder = bVar.f63424b;
                a aVar3 = (a) this.f63427c.get(componentName3);
                if (aVar3 != null) {
                    int i11 = InterfaceC10100a.a.f36920f;
                    if (iBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC10100a.f36919d);
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC10100a)) {
                            InterfaceC10100a.a.C26135a c26135a = new InterfaceC10100a.a.C26135a();
                            c26135a.f36921f = iBinder;
                            interfaceC10100a = c26135a;
                        } else {
                            interfaceC10100a = (InterfaceC10100a) iInterfaceQueryLocalInterface;
                        }
                    }
                    aVar3.f63431c = interfaceC10100a;
                    aVar3.f63433e = 0;
                    m26241a(aVar3);
                    return true;
                }
            } else if (i10 == 2) {
                a aVar4 = (a) this.f63427c.get((ComponentName) message.obj);
                if (aVar4 != null) {
                    if (aVar4.f63430b) {
                        this.f63425a.unbindService(this);
                        aVar4.f63430b = false;
                    }
                    aVar4.f63431c = null;
                    return true;
                }
            } else {
                if (i10 != 3) {
                    return false;
                }
                a aVar5 = (a) this.f63427c.get((ComponentName) message.obj);
                if (aVar5 != null) {
                    m26241a(aVar5);
                    return true;
                }
            }
            return true;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f63426b.obtainMessage(1, new b(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f63426b.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: k2.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo26240a(InterfaceC10100a interfaceC10100a) throws RemoteException;
    }

    public C19657q(Context context) {
        this.f63420a = (NotificationManager) context.getSystemService("notification");
    }
}
