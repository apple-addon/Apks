package K4;

import C3.C1005x;
import C3.d0;
import F.C1093a;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.text.TextUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f10565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f10566b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f10567c = new c("android.media.session.MediaController", -1, -1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<c> f10568d = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1093a<IBinder, c> f10569e = new C1093a<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f10570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f10571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public A.h f10572h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends C0092g<List<C1624d.h>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ c f10573f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f10574g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Bundle f10575h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Bundle f10576i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, c cVar, String str2, Bundle bundle, Bundle bundle2) {
            super(str);
            this.f10573f = cVar;
            this.f10574g = str2;
            this.f10575h = bundle;
            this.f10576i = bundle2;
        }

        @Override // K4.g.C0092g
        public final void d(List<C1624d.h> list) {
            List<C1624d.h> listA = list;
            C1093a<IBinder, c> c1093a = g.this.f10569e;
            c cVar = this.f10573f;
            j jVar = cVar.f10584e;
            jVar.getClass();
            c cVar2 = c1093a.get(jVar.f10603a.getBinder());
            String str = cVar.f10580a;
            String str2 = this.f10574g;
            if (cVar2 != cVar) {
                C1005x.b("Not sending onLoadChildren result for connection that has been disconnected. pkg=" + str + " id=" + str2);
                return;
            }
            int i10 = this.f10600e & 1;
            Bundle bundle = this.f10575h;
            if (i10 != 0) {
                listA = g.a(listA, bundle);
            }
            try {
                jVar.a(str2, listA, bundle, this.f10576i);
            } catch (RemoteException unused) {
                C1005x.g("Calling onLoadChildren() failed for id=" + str2 + " package=" + str);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f10579b;

        public b(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.f10578a = str;
            this.f10579b = bundle;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10582c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final B.b f10583d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final j f10584e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final HashMap<String, List<p448w2.b<IBinder, Bundle>>> f10585f = new HashMap<>();

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                C1093a<IBinder, c> c1093a = g.this.f10569e;
                j jVar = cVar.f10584e;
                jVar.getClass();
                c1093a.remove(jVar.f10603a.getBinder());
            }
        }

        public c(String str, int i10, int i11, j jVar) {
            this.f10580a = str;
            this.f10581b = i10;
            this.f10582c = i11;
            this.f10583d = new B.b(str, i10, i11);
            this.f10584e = jVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            g.this.f10571g.post(new a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f10588a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f10589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Messenger f10590c;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends MediaBrowserService {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ e f10592a;

            public a(e eVar, Context context) {
                this.f10592a = eVar;
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
                Bundle bundleB;
                b bVar;
                Bundle bundleN = d0.n(bundle);
                Bundle bundle2 = bundleN == null ? null : new Bundle(bundleN);
                e eVar = this.f10592a;
                g gVar = g.this;
                int i11 = -1;
                if (bundle2 == null || bundle2.getInt("extra_client_version", 0) == 0) {
                    bundleB = null;
                } else {
                    bundle2.remove("extra_client_version");
                    eVar.f10590c = new Messenger(gVar.f10571g);
                    bundleB = F9.f.b(2, "extra_service_version");
                    bundleB.putBinder("extra_messenger", eVar.f10590c.getBinder());
                    A.h hVar = gVar.f10572h;
                    if (hVar != null) {
                        InterfaceC1622b interfaceC1622bA = hVar.a();
                        bundleB.putBinder("extra_session_binder", interfaceC1622bA == null ? null : interfaceC1622bA.asBinder());
                    } else {
                        eVar.f10588a.add(bundleB);
                    }
                    i11 = bundle2.getInt("extra_calling_pid", -1);
                    bundle2.remove("extra_calling_pid");
                }
                c cVar = g.this.new c(str, i11, i10, null);
                gVar.f10570f = cVar;
                b bVarC = gVar.c(str, i10, bundle2);
                gVar.f10570f = null;
                if (bVarC == null) {
                    bVar = null;
                } else {
                    if (eVar.f10590c != null) {
                        gVar.f10568d.add(cVar);
                    }
                    Bundle bundle3 = bVarC.f10579b;
                    if (bundleB == null) {
                        bundleB = bundle3;
                    } else if (bundle3 != null) {
                        bundleB.putAll(bundle3);
                    }
                    bVar = new b(bVarC.f10578a, bundleB);
                }
                if (bVar == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(bVar.f10578a, bVar.f10579b);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
                h hVar = new h(result);
                e eVar = this.f10592a;
                eVar.getClass();
                l lVar = new l(str, hVar);
                g gVar = g.this;
                gVar.f10570f = gVar.f10567c;
                gVar.d(str, lVar);
                gVar.f10570f = null;
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
                h hVar = new h(result);
                e eVar = this.f10592a;
                eVar.getClass();
                n nVar = new n(str, hVar);
                g gVar = g.this;
                gVar.f10570f = gVar.f10567c;
                gVar.f(str, nVar);
                gVar.f10570f = null;
            }
        }

        public d() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends d {

        /* JADX INFO: compiled from: MusicApp */
        public class a extends d.a {
            public a(Context context) {
                super(e.this, context);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                Bundle bundleN = d0.n(bundle);
                e eVar = e.this;
                g gVar = g.this;
                o oVar = new o(eVar, str, new h(result), bundleN);
                gVar.f10570f = gVar.f10567c;
                gVar.e(str, oVar, bundleN);
                gVar.f10570f = null;
                g.this.f10570f = null;
            }
        }

        public e() {
            super();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends e {
        public f() {
            super();
        }
    }

    /* JADX INFO: renamed from: K4.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0092g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f10596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f10599d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10600e;

        public C0092g(Object obj) {
            this.f10596a = obj;
        }

        public void a() {
            boolean z10 = this.f10597b;
            Object obj = this.f10596a;
            if (z10) {
                throw new IllegalStateException(G4.A.b(obj, "detach() called when detach() had already been called for: "));
            }
            if (this.f10598c) {
                throw new IllegalStateException(G4.A.b(obj, "detach() called when sendResult() had already been called for: "));
            }
            if (this.f10599d) {
                throw new IllegalStateException(G4.A.b(obj, "detach() called when sendError() had already been called for: "));
            }
            this.f10597b = true;
        }

        public final boolean b() {
            return this.f10597b || this.f10598c || this.f10599d;
        }

        public void c() {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f10596a);
        }

        public void d(T t9) {
            throw null;
        }

        public final void e() {
            if (this.f10598c || this.f10599d) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f10596a);
            }
            this.f10599d = true;
            c();
        }

        public final void f(T t9) {
            if (this.f10598c || this.f10599d) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f10596a);
            }
            this.f10598c = true;
            d(t9);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaBrowserService.Result f10601a;

        public h(MediaBrowserService.Result result) {
            this.f10601a = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(T t9) {
            boolean z10 = t9 instanceof List;
            ArrayList arrayList = null;
            MediaBrowserService.Result result = this.f10601a;
            if (!z10) {
                if (!(t9 instanceof Parcel)) {
                    result.sendResult(null);
                    return;
                }
                Parcel parcel = (Parcel) t9;
                parcel.setDataPosition(0);
                result.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
                return;
            }
            List<Parcel> list = (List) t9;
            if (list != null) {
                arrayList = new ArrayList(list.size());
                for (Parcel parcel2 : list) {
                    parcel2.setDataPosition(0);
                    arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
                    parcel2.recycle();
                }
            }
            result.sendResult(arrayList);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i {
        public i() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Messenger f10603a;

        public j(Messenger messenger) {
            this.f10603a = messenger;
        }

        public final void a(String str, List<C1624d.h> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", C1623c.b(list, MediaBrowserCompat$MediaItem.CREATOR));
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle3);
            this.f10603a.send(messageObtain);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f10604a;

        public final void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            g gVar = this.f10604a;
            if (gVar == null) {
                removeCallbacksAndMessages(null);
                return;
            }
            Bundle data = message.getData();
            int i10 = message.what;
            i iVar = gVar.f10566b;
            switch (i10) {
                case 3:
                    Bundle bundleN = d0.n(data.getBundle("data_options"));
                    g.this.f10571g.a(new p(iVar, new j(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundleN));
                    break;
                case 4:
                    g.this.f10571g.a(new q(iVar, new j(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token")));
                    break;
                case 5:
                    String string = data.getString("data_media_item_id");
                    p067d.b bVar = (p067d.b) data.getParcelable("data_result_receiver");
                    j jVar = new j(message.replyTo);
                    iVar.getClass();
                    if (!TextUtils.isEmpty(string) && bVar != null) {
                        g.this.f10571g.a(new r(iVar, jVar, string, bVar));
                        break;
                    }
                    break;
                case 6:
                    Bundle bundleN2 = d0.n(data.getBundle("data_root_hints"));
                    g.this.f10571g.a(new s(iVar, new j(message.replyTo), data.getInt("data_calling_uid"), data.getString("data_package_name"), data.getInt("data_calling_pid"), bundleN2));
                    break;
                case 7:
                    g.this.f10571g.a(new t(iVar, new j(message.replyTo)));
                    break;
                case 8:
                    Bundle bundleN3 = d0.n(data.getBundle("data_search_extras"));
                    String string2 = data.getString("data_search_query");
                    p067d.b bVar2 = (p067d.b) data.getParcelable("data_result_receiver");
                    j jVar2 = new j(message.replyTo);
                    iVar.getClass();
                    if (!TextUtils.isEmpty(string2) && bVar2 != null) {
                        g.this.f10571g.a(new u(iVar, jVar2, string2, bundleN3, bVar2));
                        break;
                    }
                    break;
                case 9:
                    Bundle bundleN4 = d0.n(data.getBundle("data_custom_action_extras"));
                    String string3 = data.getString("data_custom_action");
                    p067d.b bVar3 = (p067d.b) data.getParcelable("data_result_receiver");
                    j jVar3 = new j(message.replyTo);
                    iVar.getClass();
                    if (!TextUtils.isEmpty(string3) && bVar3 != null) {
                        g.this.f10571g.a(new v(iVar, jVar3, string3, bundleN4, bVar3));
                        break;
                    }
                    break;
                default:
                    C1005x.g("Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    break;
            }
        }

        @Override // android.os.Handler
        public final boolean sendMessageAtTime(Message message, long j10) {
            Bundle data = message.getData();
            ClassLoader classLoader = C1624d.class.getClassLoader();
            classLoader.getClass();
            data.setClassLoader(classLoader);
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                data.putInt("data_calling_pid", -1);
            }
            return super.sendMessageAtTime(message, j10);
        }
    }

    public g() {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        k kVar = new k(looperMyLooper);
        kVar.f10604a = this;
        this.f10571g = kVar;
    }

    public static List a(List list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        if (bundle != null) {
            int i10 = bundle.getInt("android.media.browse.extra.PAGE", -1);
            int i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
            if (i10 != -1 || i11 != -1) {
                int i12 = i11 * i10;
                int size = i12 + i11;
                if (i10 < 0 || i11 < 1 || i12 >= list.size()) {
                    return Collections.EMPTY_LIST;
                }
                if (size > list.size()) {
                    size = list.size();
                }
                return list.subList(i12, size);
            }
        }
        return list;
    }

    public void b(String str, Bundle bundle, K4.j jVar) {
        jVar.e();
    }

    public abstract b c(String str, int i10, Bundle bundle);

    public abstract void d(String str, C0092g<List<C1624d.h>> c0092g);

    public void e(String str, C0092g<List<C1624d.h>> c0092g, Bundle bundle) {
        c0092g.f10600e = 1;
        d(str, c0092g);
    }

    public void f(String str, C0092g<C1624d.h> c0092g) {
        c0092g.f10600e = 2;
        c0092g.f(null);
    }

    public void g(String str, Bundle bundle, K4.i iVar) {
        iVar.f10600e = 4;
        iVar.f(null);
    }

    public final void j(String str, c cVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, cVar, str, bundle, bundle2);
        this.f10570f = cVar;
        if (bundle == null) {
            d(str, aVar);
        } else {
            e(str, aVar, bundle);
        }
        this.f10570f = null;
        if (!aVar.b()) {
            throw new IllegalStateException(F9.k.c(new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package="), cVar.f10580a, " id=", str));
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        f fVar = this.f10565a;
        fVar.getClass();
        d.a aVar = fVar.f10589b;
        aVar.getClass();
        return aVar.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f fVar = new f();
        this.f10565a = fVar;
        e.a aVar = new e.a(this);
        fVar.f10589b = aVar;
        aVar.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f10571g.f10604a = null;
    }

    public void i(String str) {
    }

    public void h(String str, Bundle bundle) {
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
