package p217K4;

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
import p047C3.C0519d0;
import p047C3.C0550x;
import p108F.C1199a;
import p118F9.C1360f;
import p118F9.C1365k;
import p134G4.C1505A;
import p590d.C18028b;
import p922w2.C24287b;

/* JADX INFO: renamed from: K4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC3214g extends Service {

    /* JADX INFO: renamed from: a */
    public f f10687a;

    /* JADX INFO: renamed from: b */
    public final i f10688b = new i();

    /* JADX INFO: renamed from: c */
    public final c f10689c = new c("android.media.session.MediaController", -1, -1, null);

    /* JADX INFO: renamed from: d */
    public final ArrayList<c> f10690d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    public final C1199a<IBinder, c> f10691e = new C1199a<>();

    /* JADX INFO: renamed from: f */
    public c f10692f;

    /* JADX INFO: renamed from: g */
    public final k f10693g;

    /* JADX INFO: renamed from: h */
    public C3202A.h f10694h;

    /* JADX INFO: renamed from: K4.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends g<List<C3211d.h>> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ c f10695f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f10696g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Bundle f10697h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Bundle f10698i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, c cVar, String str2, Bundle bundle, Bundle bundle2) {
            super(str);
            this.f10695f = cVar;
            this.f10696g = str2;
            this.f10697h = bundle;
            this.f10698i = bundle2;
        }

        @Override // p217K4.AbstractServiceC3214g.g
        /* JADX INFO: renamed from: d */
        public final void mo5071d(List<C3211d.h> list) {
            List<C3211d.h> listM5069a = list;
            C1199a<IBinder, c> c1199a = AbstractServiceC3214g.this.f10691e;
            c cVar = this.f10695f;
            j jVar = cVar.f10706e;
            jVar.getClass();
            c cVar2 = c1199a.get(jVar.f10725a.getBinder());
            String str = cVar.f10702a;
            String str2 = this.f10696g;
            if (cVar2 != cVar) {
                C0550x.m1057b("Not sending onLoadChildren result for connection that has been disconnected. pkg=" + str + " id=" + str2);
                return;
            }
            int i10 = this.f10722e & 1;
            Bundle bundle = this.f10697h;
            if (i10 != 0) {
                listM5069a = AbstractServiceC3214g.m5069a(listM5069a, bundle);
            }
            try {
                jVar.m5078a(str2, listM5069a, bundle, this.f10698i);
            } catch (RemoteException unused) {
                C0550x.m1062g("Calling onLoadChildren() failed for id=" + str2 + " package=" + str);
            }
        }
    }

    /* JADX INFO: renamed from: K4.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f10700a;

        /* JADX INFO: renamed from: b */
        public final Bundle f10701b;

        public b(String str, Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
            }
            this.f10700a = str;
            this.f10701b = bundle;
        }
    }

    /* JADX INFO: renamed from: K4.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a */
        public final String f10702a;

        /* JADX INFO: renamed from: b */
        public final int f10703b;

        /* JADX INFO: renamed from: c */
        public final int f10704c;

        /* JADX INFO: renamed from: d */
        public final C3203B.b f10705d;

        /* JADX INFO: renamed from: e */
        public final j f10706e;

        /* JADX INFO: renamed from: f */
        public final HashMap<String, List<C24287b<IBinder, Bundle>>> f10707f = new HashMap<>();

        /* JADX INFO: renamed from: K4.g$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                C1199a<IBinder, c> c1199a = AbstractServiceC3214g.this.f10691e;
                j jVar = cVar.f10706e;
                jVar.getClass();
                c1199a.remove(jVar.f10725a.getBinder());
            }
        }

        public c(String str, int i10, int i11, j jVar) {
            this.f10702a = str;
            this.f10703b = i10;
            this.f10704c = i11;
            this.f10705d = new C3203B.b(str, i10, i11);
            this.f10706e = jVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            AbstractServiceC3214g.this.f10693g.post(new a());
        }
    }

    /* JADX INFO: renamed from: K4.g$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d {

        /* JADX INFO: renamed from: a */
        public final ArrayList f10710a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public a f10711b;

        /* JADX INFO: renamed from: c */
        public Messenger f10712c;

        /* JADX INFO: renamed from: K4.g$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends MediaBrowserService {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ e f10714a;

            public a(e eVar, Context context) {
                this.f10714a = eVar;
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
                Bundle bundleM2287b;
                b bVar;
                Bundle bundleM1000n = C0519d0.m1000n(bundle);
                Bundle bundle2 = bundleM1000n == null ? null : new Bundle(bundleM1000n);
                e eVar = this.f10714a;
                AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
                int i11 = -1;
                if (bundle2 == null || bundle2.getInt("extra_client_version", 0) == 0) {
                    bundleM2287b = null;
                } else {
                    bundle2.remove("extra_client_version");
                    eVar.f10712c = new Messenger(abstractServiceC3214g.f10693g);
                    bundleM2287b = C1360f.m2287b(2, "extra_service_version");
                    bundleM2287b.putBinder("extra_messenger", eVar.f10712c.getBinder());
                    C3202A.h hVar = abstractServiceC3214g.f10694h;
                    if (hVar != null) {
                        InterfaceC3209b interfaceC3209bM5050a = hVar.m5050a();
                        bundleM2287b.putBinder("extra_session_binder", interfaceC3209bM5050a == null ? null : interfaceC3209bM5050a.asBinder());
                    } else {
                        eVar.f10710a.add(bundleM2287b);
                    }
                    i11 = bundle2.getInt("extra_calling_pid", -1);
                    bundle2.remove("extra_calling_pid");
                }
                c cVar = AbstractServiceC3214g.this.new c(str, i11, i10, null);
                abstractServiceC3214g.f10692f = cVar;
                b bVarMo4242c = abstractServiceC3214g.mo4242c(str, i10, bundle2);
                abstractServiceC3214g.f10692f = null;
                if (bVarMo4242c == null) {
                    bVar = null;
                } else {
                    if (eVar.f10712c != null) {
                        abstractServiceC3214g.f10690d.add(cVar);
                    }
                    Bundle bundle3 = bVarMo4242c.f10701b;
                    if (bundleM2287b == null) {
                        bundleM2287b = bundle3;
                    } else if (bundle3 != null) {
                        bundleM2287b.putAll(bundle3);
                    }
                    bVar = new b(bVarMo4242c.f10700a, bundleM2287b);
                }
                if (bVar == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(bVar.f10700a, bVar.f10701b);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
                h hVar = new h(result);
                e eVar = this.f10714a;
                eVar.getClass();
                C3219l c3219l = new C3219l(str, hVar);
                AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
                abstractServiceC3214g.f10692f = abstractServiceC3214g.f10689c;
                abstractServiceC3214g.mo4243d(str, c3219l);
                abstractServiceC3214g.f10692f = null;
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
                h hVar = new h(result);
                e eVar = this.f10714a;
                eVar.getClass();
                C3221n c3221n = new C3221n(str, hVar);
                AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
                abstractServiceC3214g.f10692f = abstractServiceC3214g.f10689c;
                abstractServiceC3214g.mo4245f(str, c3221n);
                abstractServiceC3214g.f10692f = null;
            }
        }

        public d() {
        }
    }

    /* JADX INFO: renamed from: K4.g$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends d {

        /* JADX INFO: renamed from: K4.g$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends d.a {
            public a(Context context) {
                super(e.this, context);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                Bundle bundleM1000n = C0519d0.m1000n(bundle);
                e eVar = e.this;
                AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
                C3222o c3222o = new C3222o(eVar, str, new h(result), bundleM1000n);
                abstractServiceC3214g.f10692f = abstractServiceC3214g.f10689c;
                abstractServiceC3214g.mo4244e(str, c3222o, bundleM1000n);
                abstractServiceC3214g.f10692f = null;
                AbstractServiceC3214g.this.f10692f = null;
            }
        }

        public e() {
            super();
        }
    }

    /* JADX INFO: renamed from: K4.g$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f extends e {
        public f() {
            super();
        }
    }

    /* JADX INFO: renamed from: K4.g$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g<T> {

        /* JADX INFO: renamed from: a */
        public final Object f10718a;

        /* JADX INFO: renamed from: b */
        public boolean f10719b;

        /* JADX INFO: renamed from: c */
        public boolean f10720c;

        /* JADX INFO: renamed from: d */
        public boolean f10721d;

        /* JADX INFO: renamed from: e */
        public int f10722e;

        public g(Object obj) {
            this.f10718a = obj;
        }

        /* JADX INFO: renamed from: a */
        public void mo5072a() {
            boolean z10 = this.f10719b;
            Object obj = this.f10718a;
            if (z10) {
                throw new IllegalStateException(C1505A.m2595b(obj, "detach() called when detach() had already been called for: "));
            }
            if (this.f10720c) {
                throw new IllegalStateException(C1505A.m2595b(obj, "detach() called when sendResult() had already been called for: "));
            }
            if (this.f10721d) {
                throw new IllegalStateException(C1505A.m2595b(obj, "detach() called when sendError() had already been called for: "));
            }
            this.f10719b = true;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m5073b() {
            return this.f10719b || this.f10720c || this.f10721d;
        }

        /* JADX INFO: renamed from: c */
        public void mo5074c() {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f10718a);
        }

        /* JADX INFO: renamed from: d */
        public void mo5071d(T t9) {
            throw null;
        }

        /* JADX INFO: renamed from: e */
        public final void m5075e() {
            if (this.f10720c || this.f10721d) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f10718a);
            }
            this.f10721d = true;
            mo5074c();
        }

        /* JADX INFO: renamed from: f */
        public final void m5076f(T t9) {
            if (this.f10720c || this.f10721d) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f10718a);
            }
            this.f10720c = true;
            mo5071d(t9);
        }
    }

    /* JADX INFO: renamed from: K4.g$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h<T> {

        /* JADX INFO: renamed from: a */
        public final MediaBrowserService.Result f10723a;

        public h(MediaBrowserService.Result result) {
            this.f10723a = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m5077a(T t9) {
            boolean z10 = t9 instanceof List;
            ArrayList arrayList = null;
            MediaBrowserService.Result result = this.f10723a;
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

    /* JADX INFO: renamed from: K4.g$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i {
        public i() {
        }
    }

    /* JADX INFO: renamed from: K4.g$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j {

        /* JADX INFO: renamed from: a */
        public final Messenger f10725a;

        public j(Messenger messenger) {
            this.f10725a = messenger;
        }

        /* JADX INFO: renamed from: a */
        public final void m5078a(String str, List<C3211d.h> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", C3210c.m5063b(list, MediaBrowserCompat$MediaItem.CREATOR));
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle3);
            this.f10725a.send(messageObtain);
        }
    }

    /* JADX INFO: renamed from: K4.g$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends Handler {

        /* JADX INFO: renamed from: a */
        public AbstractServiceC3214g f10726a;

        /* JADX INFO: renamed from: a */
        public final void m5079a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            AbstractServiceC3214g abstractServiceC3214g = this.f10726a;
            if (abstractServiceC3214g == null) {
                removeCallbacksAndMessages(null);
                return;
            }
            Bundle data = message.getData();
            int i10 = message.what;
            i iVar = abstractServiceC3214g.f10688b;
            switch (i10) {
                case 3:
                    Bundle bundleM1000n = C0519d0.m1000n(data.getBundle("data_options"));
                    AbstractServiceC3214g.this.f10693g.m5079a(new RunnableC3223p(iVar, new j(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundleM1000n));
                    break;
                case 4:
                    AbstractServiceC3214g.this.f10693g.m5079a(new RunnableC3224q(iVar, new j(message.replyTo), data.getString("data_media_item_id"), data.getBinder("data_callback_token")));
                    break;
                case 5:
                    String string = data.getString("data_media_item_id");
                    C18028b c18028b = (C18028b) data.getParcelable("data_result_receiver");
                    j jVar = new j(message.replyTo);
                    iVar.getClass();
                    if (!TextUtils.isEmpty(string) && c18028b != null) {
                        AbstractServiceC3214g.this.f10693g.m5079a(new RunnableC3225r(iVar, jVar, string, c18028b));
                        break;
                    }
                    break;
                case 6:
                    Bundle bundleM1000n2 = C0519d0.m1000n(data.getBundle("data_root_hints"));
                    AbstractServiceC3214g.this.f10693g.m5079a(new RunnableC3226s(iVar, new j(message.replyTo), data.getInt("data_calling_uid"), data.getString("data_package_name"), data.getInt("data_calling_pid"), bundleM1000n2));
                    break;
                case 7:
                    AbstractServiceC3214g.this.f10693g.m5079a(new RunnableC3227t(iVar, new j(message.replyTo)));
                    break;
                case 8:
                    Bundle bundleM1000n3 = C0519d0.m1000n(data.getBundle("data_search_extras"));
                    String string2 = data.getString("data_search_query");
                    C18028b c18028b2 = (C18028b) data.getParcelable("data_result_receiver");
                    j jVar2 = new j(message.replyTo);
                    iVar.getClass();
                    if (!TextUtils.isEmpty(string2) && c18028b2 != null) {
                        AbstractServiceC3214g.this.f10693g.m5079a(new RunnableC3228u(iVar, jVar2, string2, bundleM1000n3, c18028b2));
                        break;
                    }
                    break;
                case 9:
                    Bundle bundleM1000n4 = C0519d0.m1000n(data.getBundle("data_custom_action_extras"));
                    String string3 = data.getString("data_custom_action");
                    C18028b c18028b3 = (C18028b) data.getParcelable("data_result_receiver");
                    j jVar3 = new j(message.replyTo);
                    iVar.getClass();
                    if (!TextUtils.isEmpty(string3) && c18028b3 != null) {
                        AbstractServiceC3214g.this.f10693g.m5079a(new RunnableC3229v(iVar, jVar3, string3, bundleM1000n4, c18028b3));
                        break;
                    }
                    break;
                default:
                    C0550x.m1062g("Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    break;
            }
        }

        @Override // android.os.Handler
        public final boolean sendMessageAtTime(Message message, long j10) {
            Bundle data = message.getData();
            ClassLoader classLoader = C3211d.class.getClassLoader();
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

    public AbstractServiceC3214g() {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        k kVar = new k(looperMyLooper);
        kVar.f10726a = this;
        this.f10693g = kVar;
    }

    /* JADX INFO: renamed from: a */
    public static List m5069a(List list, Bundle bundle) {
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

    /* JADX INFO: renamed from: b */
    public void mo4241b(String str, Bundle bundle, C3217j c3217j) {
        c3217j.m5075e();
    }

    /* JADX INFO: renamed from: c */
    public abstract b mo4242c(String str, int i10, Bundle bundle);

    /* JADX INFO: renamed from: d */
    public abstract void mo4243d(String str, g<List<C3211d.h>> gVar);

    /* JADX INFO: renamed from: e */
    public void mo4244e(String str, g<List<C3211d.h>> gVar, Bundle bundle) {
        gVar.f10722e = 1;
        mo4243d(str, gVar);
    }

    /* JADX INFO: renamed from: f */
    public void mo4245f(String str, g<C3211d.h> gVar) {
        gVar.f10722e = 2;
        gVar.m5076f(null);
    }

    /* JADX INFO: renamed from: g */
    public void mo4246g(String str, Bundle bundle, C3216i c3216i) {
        c3216i.f10722e = 4;
        c3216i.m5076f(null);
    }

    /* JADX INFO: renamed from: j */
    public final void m5070j(String str, c cVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, cVar, str, bundle, bundle2);
        this.f10692f = cVar;
        if (bundle == null) {
            mo4243d(str, aVar);
        } else {
            mo4244e(str, aVar, bundle);
        }
        this.f10692f = null;
        if (!aVar.m5073b()) {
            throw new IllegalStateException(C1365k.m2299c(new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package="), cVar.f10702a, " id=", str));
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        f fVar = this.f10687a;
        fVar.getClass();
        d.a aVar = fVar.f10711b;
        aVar.getClass();
        return aVar.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f fVar = new f();
        this.f10687a = fVar;
        e.a aVar = new e.a(this);
        fVar.f10711b = aVar;
        aVar.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f10693g.f10726a = null;
    }

    /* JADX INFO: renamed from: i */
    public void mo4248i(String str) {
    }

    /* JADX INFO: renamed from: h */
    public void mo4247h(String str, Bundle bundle) {
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
