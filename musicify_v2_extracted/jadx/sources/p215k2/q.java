package p215k2;

import J3.B;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f61812c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static c f61815f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f61816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f61811b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashSet f61813d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f61814e = new Object();

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f61817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Notification f61818b;

        public a(String str, Notification notification) {
            this.f61817a = str;
            this.f61818b = notification;
        }

        @Override // k2.q.d
        public final void a(p045c.a aVar) throws RemoteException {
            aVar.V0(this.f61817a, this.f61818b);
        }

        public final String toString() {
            return B.a(new StringBuilder("NotifyTask[packageName:"), this.f61817a, ", id:41251, tag:null]");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ComponentName f61819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final IBinder f61820b;

        public b(ComponentName componentName, IBinder iBinder) {
            this.f61819a = componentName;
            this.f61820b = iBinder;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f61821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f61822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashMap f61823c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public HashSet f61824d = new HashSet();

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ComponentName f61825a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public p045c.a f61827c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f61826b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final ArrayDeque<d> f61828d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f61829e = 0;

            public a(ComponentName componentName) {
                this.f61825a = componentName;
            }
        }

        public c(Context context) {
            this.f61821a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            handlerThread.start();
            this.f61822b = new Handler(handlerThread.getLooper(), this);
        }

        public final void a(a aVar) {
            boolean z10;
            ArrayDeque<d> arrayDeque;
            boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
            ComponentName componentName = aVar.f61825a;
            if (zIsLoggable) {
                Objects.toString(componentName);
                aVar.f61828d.size();
            }
            if (aVar.f61828d.isEmpty()) {
                return;
            }
            if (aVar.f61826b) {
                z10 = true;
            } else {
                Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
                Context context = this.f61821a;
                boolean zBindService = context.bindService(component, this, 33);
                aVar.f61826b = zBindService;
                if (zBindService) {
                    aVar.f61829e = 0;
                } else {
                    Objects.toString(componentName);
                    context.unbindService(this);
                }
                z10 = aVar.f61826b;
            }
            if (!z10 || aVar.f61827c == null) {
                b(aVar);
                return;
            }
            while (true) {
                arrayDeque = aVar.f61828d;
                d dVarPeek = arrayDeque.peek();
                if (dVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        dVarPeek.toString();
                    }
                    dVarPeek.a(aVar.f61827c);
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
            b(aVar);
        }

        public final void b(a aVar) {
            Handler handler = this.f61822b;
            ComponentName componentName = aVar.f61825a;
            if (handler.hasMessages(3, componentName)) {
                return;
            }
            int i10 = aVar.f61829e;
            int i11 = i10 + 1;
            aVar.f61829e = i11;
            if (i11 <= 6) {
                int i12 = (1 << i10) * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                Log.isLoggable("NotifManCompat", 3);
                handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i12);
            } else {
                ArrayDeque<d> arrayDeque = aVar.f61828d;
                arrayDeque.size();
                Objects.toString(componentName);
                arrayDeque.clear();
            }
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            HashSet hashSet;
            int i10 = message.what;
            p045c.a aVar = null;
            if (i10 == 0) {
                d dVar = (d) message.obj;
                String string = Settings.Secure.getString(this.f61821a.getContentResolver(), "enabled_notification_listeners");
                synchronized (q.f61811b) {
                    if (string != null) {
                        try {
                            if (!string.equals(q.f61812c)) {
                                String[] strArrSplit = string.split(":", -1);
                                HashSet hashSet2 = new HashSet(strArrSplit.length);
                                for (String str : strArrSplit) {
                                    ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                                    if (componentNameUnflattenFromString != null) {
                                        hashSet2.add(componentNameUnflattenFromString.getPackageName());
                                    }
                                }
                                q.f61813d = hashSet2;
                                q.f61812c = string;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    hashSet = q.f61813d;
                }
                if (!hashSet.equals(this.f61824d)) {
                    this.f61824d = hashSet;
                    List<ResolveInfo> listQueryIntentServices = this.f61821a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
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
                        if (!this.f61823c.containsKey(componentName2)) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(componentName2);
                            }
                            this.f61823c.put(componentName2, new a(componentName2));
                        }
                    }
                    Iterator it = this.f61823c.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (!hashSet3.contains(entry.getKey())) {
                            if (Log.isLoggable("NotifManCompat", 3)) {
                                Objects.toString(entry.getKey());
                            }
                            a aVar2 = (a) entry.getValue();
                            if (aVar2.f61826b) {
                                this.f61821a.unbindService(this);
                                aVar2.f61826b = false;
                            }
                            aVar2.f61827c = null;
                            it.remove();
                        }
                    }
                }
                for (a aVar3 : this.f61823c.values()) {
                    aVar3.f61828d.add(dVar);
                    a(aVar3);
                }
            } else if (i10 == 1) {
                b bVar = (b) message.obj;
                ComponentName componentName3 = bVar.f61819a;
                IBinder iBinder = bVar.f61820b;
                a aVar4 = (a) this.f61823c.get(componentName3);
                if (aVar4 != null) {
                    int i11 = p045c.a.AbstractBinderC0443a.f36356f;
                    if (iBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(p045c.a.f36355d);
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof p045c.a)) {
                            p045c.a.AbstractBinderC0443a.C0444a c0444a = new p045c.a.AbstractBinderC0443a.C0444a();
                            c0444a.f36357f = iBinder;
                            aVar = c0444a;
                        } else {
                            aVar = (p045c.a) iInterfaceQueryLocalInterface;
                        }
                    }
                    aVar4.f61827c = aVar;
                    aVar4.f61829e = 0;
                    a(aVar4);
                    return true;
                }
            } else if (i10 == 2) {
                a aVar5 = (a) this.f61823c.get((ComponentName) message.obj);
                if (aVar5 != null) {
                    if (aVar5.f61826b) {
                        this.f61821a.unbindService(this);
                        aVar5.f61826b = false;
                    }
                    aVar5.f61827c = null;
                    return true;
                }
            } else {
                if (i10 != 3) {
                    return false;
                }
                a aVar6 = (a) this.f61823c.get((ComponentName) message.obj);
                if (aVar6 != null) {
                    a(aVar6);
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
            this.f61822b.obtainMessage(1, new b(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f61822b.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        void a(p045c.a aVar) throws RemoteException;
    }

    public q(Context context) {
        this.f61816a = (NotificationManager) context.getSystemService("notification");
    }
}
