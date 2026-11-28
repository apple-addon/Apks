package K4;

import C3.C1005x;
import C3.d0;
import Ei.k0;
import F.C1093a;
import J4.C1441o1;
import J4.C1493z;
import J4.RunnableC1379c;
import J4.RunnableC1401g1;
import J4.v4;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: K4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1624d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f10537a;

    /* JADX INFO: renamed from: K4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<g> f10538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<Messenger> f10539b;

        public a(e eVar) {
            this.f10538a = new WeakReference<>(eVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            WeakReference<Messenger> weakReference = this.f10539b;
            if (weakReference == null) {
                return;
            }
            Messenger messenger = weakReference.get();
            g gVar = this.f10538a.get();
            if (messenger == null || gVar == null) {
                return;
            }
            Bundle data = message.getData();
            if (data != null) {
                ClassLoader classLoader = A.class.getClassLoader();
                classLoader.getClass();
                data.setClassLoader(classLoader);
            }
            try {
                if (message.what != 3) {
                    C1005x.g("Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                    return;
                }
                Bundle bundleN = d0.n(data.getBundle("data_options"));
                d0.n(data.getBundle("data_notify_children_changed_options"));
                String string = data.getString("data_media_item_id");
                C1623c.b(data.getParcelableArrayList("data_media_item_list"), h.CREATOR);
                gVar.a(messenger, string, bundleN);
            } catch (BadParcelableException unused) {
                C1005x.d("Could not unparcel the data.");
            }
        }
    }

    /* JADX INFO: renamed from: K4.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f10540a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f10541b;

        /* JADX INFO: renamed from: K4.d$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() {
                InterfaceC1622b interfaceC1622b;
                int i10 = 0;
                b bVar = b.this;
                e eVar = bVar.f10541b;
                if (eVar != null) {
                    MediaBrowser mediaBrowser = eVar.f10546b;
                    try {
                        Bundle bundleN = d0.n(mediaBrowser.getExtras());
                        if (bundleN != null) {
                            bundleN.getInt("extra_service_version", 0);
                            IBinder binder = bundleN.getBinder("extra_messenger");
                            if (binder != null) {
                                i iVar = new i(binder, eVar.f10547c);
                                eVar.f10550f = iVar;
                                a aVar = eVar.f10548d;
                                Messenger messenger = new Messenger(aVar);
                                eVar.f10551g = messenger;
                                aVar.getClass();
                                aVar.f10539b = new WeakReference<>(messenger);
                                try {
                                    Context context = eVar.f10545a;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("data_package_name", context.getPackageName());
                                    bundle.putInt("data_calling_pid", Process.myPid());
                                    bundle.putBundle("data_root_hints", iVar.f10556b);
                                    iVar.a(6, bundle, messenger);
                                } catch (RemoteException unused) {
                                    C1005x.f("Remote error registering client messenger.");
                                }
                            }
                            IBinder binder2 = bundleN.getBinder("extra_session_binder");
                            int i11 = InterfaceC1622b.a.f10535f;
                            if (binder2 == null) {
                                interfaceC1622b = null;
                            } else {
                                IInterface iInterfaceQueryLocalInterface = binder2.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1622b)) {
                                    InterfaceC1622b.a.C0090a c0090a = new InterfaceC1622b.a.C0090a();
                                    c0090a.f10536f = binder2;
                                    interfaceC1622b = c0090a;
                                } else {
                                    interfaceC1622b = (InterfaceC1622b) iInterfaceQueryLocalInterface;
                                }
                            }
                            if (interfaceC1622b != null) {
                                eVar.f10552h = new A.h(mediaBrowser.getSessionToken(), interfaceC1622b);
                            }
                        }
                    } catch (IllegalStateException e10) {
                        C1005x.e("Unexpected IllegalStateException", e10);
                    }
                }
                C1441o1 c1441o1 = C1441o1.this;
                C1624d c1624d = c1441o1.f8851j;
                if (c1624d != null) {
                    f fVar = c1624d.f10537a;
                    if (fVar.f10552h == null) {
                        fVar.f10552h = new A.h(fVar.f10546b.getSessionToken(), null);
                    }
                    c1441o1.h().p0(new RunnableC1401g1(c1441o1, i10, fVar.f10552h));
                    c1441o1.h().f7998e.postDelayed(new RunnableC1379c(c1441o1, 1), 500L);
                }
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                b bVar = b.this;
                e eVar = bVar.f10541b;
                C1441o1.this.h().release();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                b bVar = b.this;
                e eVar = bVar.f10541b;
                if (eVar != null) {
                    eVar.f10550f = null;
                    eVar.f10551g = null;
                    eVar.f10552h = null;
                    a aVar = eVar.f10548d;
                    aVar.getClass();
                    aVar.f10539b = new WeakReference<>(null);
                }
                C1441o1.this.h().release();
            }
        }
    }

    /* JADX INFO: renamed from: K4.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
    }

    /* JADX INFO: renamed from: K4.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"RestrictedApi"})
    public static class C0091d extends p067d.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f10543d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C1493z f10544e;

        public C0091d(String str, Bundle bundle, C1493z c1493z, a aVar) {
            super(aVar);
            this.f10543d = bundle;
            this.f10544e = c1493z;
        }

        @Override // p067d.b
        public final void a(int i10, Bundle bundle) {
            C1493z c1493z = this.f10544e;
            Bundle bundleN = d0.n(bundle);
            Bundle bundle2 = this.f10543d;
            if (i10 == -1) {
                c1493z.a(bundle2, bundleN);
                return;
            }
            if (i10 == 0) {
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putAll(bundleN);
                c1493z.f9146a.l(new v4(0, bundle3));
                return;
            }
            if (i10 == 1) {
                if (bundle2 == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                if (bundleN == null) {
                    Bundle bundle5 = Bundle.EMPTY;
                    return;
                }
                return;
            }
            C1005x.g("Unknown result code: " + i10 + " (extras=" + bundle2 + ", resultData=" + bundleN + ")");
        }
    }

    /* JADX INFO: renamed from: K4.d$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaBrowser f10546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f10547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f10548d = new a(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C1093a<String, j> f10549e = new C1093a<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public i f10550f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Messenger f10551g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public A.h f10552h;

        public e(Context context, ComponentName componentName, C1441o1.a aVar, Bundle bundle) {
            this.f10545a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f10547c = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            aVar.f10541b = this;
            b.a aVar2 = aVar.f10540a;
            aVar2.getClass();
            this.f10546b = new MediaBrowser(context, componentName, aVar2, bundle2);
        }

        @Override // K4.C1624d.g
        public final void a(Messenger messenger, String str, Bundle bundle) {
            if (this.f10551g != messenger) {
                return;
            }
            j jVar = str == null ? null : this.f10549e.get(str);
            if (jVar == null) {
                C1005x.b("onLoadChildren for id that isn't subscribed id=" + str);
                return;
            }
            int i10 = 0;
            while (true) {
                ArrayList arrayList = jVar.f10558b;
                if (i10 >= arrayList.size()) {
                    return;
                }
                if (k0.e((Bundle) arrayList.get(i10), bundle)) {
                    return;
                }
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: K4.d$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
    }

    /* JADX INFO: renamed from: K4.d$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void a(Messenger messenger, String str, Bundle bundle);
    }

    /* JADX INFO: renamed from: K4.d$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Messenger f10555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f10556b;

        public i(IBinder iBinder, Bundle bundle) {
            this.f10555a = new Messenger(iBinder);
            this.f10556b = bundle;
        }

        public final void a(int i10, Bundle bundle, Messenger messenger) throws RemoteException {
            Messenger messenger2 = this.f10555a;
            if (messenger2.getBinder().isBinderAlive()) {
                Message messageObtain = Message.obtain();
                messageObtain.what = i10;
                messageObtain.arg1 = 1;
                if (bundle != null) {
                    messageObtain.setData(bundle);
                }
                messageObtain.replyTo = messenger;
                messenger2.send(messageObtain);
            }
        }
    }

    /* JADX INFO: renamed from: K4.d$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f10557a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f10558b = new ArrayList();
    }

    /* JADX INFO: renamed from: K4.d$k */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class k {

        /* JADX INFO: renamed from: K4.d$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends MediaBrowser.SubscriptionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list) {
                h.a(list);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(String str) {
                k.this.getClass();
            }
        }

        /* JADX INFO: renamed from: K4.d$k$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b extends a {
            public b() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list, Bundle bundle) {
                d0.n(bundle);
                h.a(list);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(String str, Bundle bundle) {
                d0.n(bundle);
                k.this.getClass();
            }
        }

        public k() {
            new Binder();
            new b();
        }
    }

    public C1624d(Context context, ComponentName componentName, C1441o1.a aVar, Bundle bundle) {
        this.f10537a = new f(context, componentName, aVar, bundle);
    }

    public final void a() {
        Messenger messenger;
        f fVar = this.f10537a;
        i iVar = fVar.f10550f;
        if (iVar != null && (messenger = fVar.f10551g) != null) {
            try {
                iVar.a(7, null, messenger);
            } catch (RemoteException unused) {
                C1005x.f("Remote error unregistering client messenger.");
            }
        }
        fVar.f10546b.disconnect();
    }

    /* JADX INFO: renamed from: K4.d$h */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class h implements Parcelable {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y f10554b;

        /* JADX INFO: renamed from: K4.d$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<h> {
            @Override // android.os.Parcelable.Creator
            public final h createFromParcel(Parcel parcel) {
                return new h(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final h[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(y yVar, int i10) {
            if (TextUtils.isEmpty(yVar.f10672a)) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.f10553a = i10;
            this.f10554b = yVar;
        }

        public static void a(List list) {
            h hVar;
            if (list == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) it.next();
                if (mediaItem == null) {
                    hVar = null;
                } else {
                    hVar = new h(y.a(mediaItem.getDescription()), mediaItem.getFlags());
                }
                if (hVar != null) {
                    arrayList.add(hVar);
                }
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "MediaItem{mFlags=" + this.f10553a + ", mDescription=" + this.f10554b + '}';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f10553a);
            this.f10554b.writeToParcel(parcel, i10);
        }

        public h(Parcel parcel) {
            this.f10553a = parcel.readInt();
            this.f10554b = y.CREATOR.createFromParcel(parcel);
        }
    }
}
