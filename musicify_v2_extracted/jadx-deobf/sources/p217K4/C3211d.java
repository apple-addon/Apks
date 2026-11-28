package p217K4;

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
import p047C3.C0519d0;
import p047C3.C0550x;
import p106Ei.C1151k0;
import p108F.C1199a;
import p196J4.C2754o1;
import p196J4.C2799v4;
import p196J4.C2818z;
import p196J4.RunnableC2680c;
import p196J4.RunnableC2706g1;
import p590d.C18028b;

/* JADX INFO: renamed from: K4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3211d {

    /* JADX INFO: renamed from: a */
    public final f f10659a;

    /* JADX INFO: renamed from: K4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Handler {

        /* JADX INFO: renamed from: a */
        public final WeakReference<g> f10660a;

        /* JADX INFO: renamed from: b */
        public WeakReference<Messenger> f10661b;

        public a(e eVar) {
            this.f10660a = new WeakReference<>(eVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            WeakReference<Messenger> weakReference = this.f10661b;
            if (weakReference == null) {
                return;
            }
            Messenger messenger = weakReference.get();
            g gVar = this.f10660a.get();
            if (messenger == null || gVar == null) {
                return;
            }
            Bundle data = message.getData();
            if (data != null) {
                ClassLoader classLoader = C3202A.class.getClassLoader();
                classLoader.getClass();
                data.setClassLoader(classLoader);
            }
            try {
                if (message.what != 3) {
                    C0550x.m1062g("Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                    return;
                }
                Bundle bundleM1000n = C0519d0.m1000n(data.getBundle("data_options"));
                C0519d0.m1000n(data.getBundle("data_notify_children_changed_options"));
                String string = data.getString("data_media_item_id");
                C3210c.m5063b(data.getParcelableArrayList("data_media_item_list"), h.CREATOR);
                gVar.mo5066a(messenger, string, bundleM1000n);
            } catch (BadParcelableException unused) {
                C0550x.m1059d("Could not unparcel the data.");
            }
        }
    }

    /* JADX INFO: renamed from: K4.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final a f10662a = new a();

        /* JADX INFO: renamed from: b */
        public e f10663b;

        /* JADX INFO: renamed from: K4.d$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() {
                InterfaceC3209b interfaceC3209b;
                int i10 = 0;
                b bVar = b.this;
                e eVar = bVar.f10663b;
                if (eVar != null) {
                    MediaBrowser mediaBrowser = eVar.f10668b;
                    try {
                        Bundle bundleM1000n = C0519d0.m1000n(mediaBrowser.getExtras());
                        if (bundleM1000n != null) {
                            bundleM1000n.getInt("extra_service_version", 0);
                            IBinder binder = bundleM1000n.getBinder("extra_messenger");
                            if (binder != null) {
                                i iVar = new i(binder, eVar.f10669c);
                                eVar.f10672f = iVar;
                                a aVar = eVar.f10670d;
                                Messenger messenger = new Messenger(aVar);
                                eVar.f10673g = messenger;
                                aVar.getClass();
                                aVar.f10661b = new WeakReference<>(messenger);
                                try {
                                    Context context = eVar.f10667a;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("data_package_name", context.getPackageName());
                                    bundle.putInt("data_calling_pid", Process.myPid());
                                    bundle.putBundle("data_root_hints", iVar.f10678b);
                                    iVar.m5068a(6, bundle, messenger);
                                } catch (RemoteException unused) {
                                    C0550x.m1061f("Remote error registering client messenger.");
                                }
                            }
                            IBinder binder2 = bundleM1000n.getBinder("extra_session_binder");
                            int i11 = InterfaceC3209b.a.f10657f;
                            if (binder2 == null) {
                                interfaceC3209b = null;
                            } else {
                                IInterface iInterfaceQueryLocalInterface = binder2.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3209b)) {
                                    InterfaceC3209b.a.C25977a c25977a = new InterfaceC3209b.a.C25977a();
                                    c25977a.f10658f = binder2;
                                    interfaceC3209b = c25977a;
                                } else {
                                    interfaceC3209b = (InterfaceC3209b) iInterfaceQueryLocalInterface;
                                }
                            }
                            if (interfaceC3209b != null) {
                                eVar.f10674h = new C3202A.h(mediaBrowser.getSessionToken(), interfaceC3209b);
                            }
                        }
                    } catch (IllegalStateException e10) {
                        C0550x.m1060e("Unexpected IllegalStateException", e10);
                    }
                }
                C2754o1 c2754o1 = C2754o1.this;
                C3211d c3211d = c2754o1.f8956j;
                if (c3211d != null) {
                    f fVar = c3211d.f10659a;
                    if (fVar.f10674h == null) {
                        fVar.f10674h = new C3202A.h(fVar.f10668b.getSessionToken(), null);
                    }
                    c2754o1.mo4053h().m4126p0(new RunnableC2706g1(c2754o1, i10, fVar.f10674h));
                    c2754o1.mo4053h().f8089e.postDelayed(new RunnableC2680c(c2754o1, 1), 500L);
                }
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                b bVar = b.this;
                e eVar = bVar.f10663b;
                C2754o1.this.mo4053h().release();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                b bVar = b.this;
                e eVar = bVar.f10663b;
                if (eVar != null) {
                    eVar.f10672f = null;
                    eVar.f10673g = null;
                    eVar.f10674h = null;
                    a aVar = eVar.f10670d;
                    aVar.getClass();
                    aVar.f10661b = new WeakReference<>(null);
                }
                C2754o1.this.mo4053h().release();
            }
        }
    }

    /* JADX INFO: renamed from: K4.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
    }

    /* JADX INFO: renamed from: K4.d$d */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"RestrictedApi"})
    public static class d extends C18028b {

        /* JADX INFO: renamed from: d */
        public final Bundle f10665d;

        /* JADX INFO: renamed from: e */
        public final C2818z f10666e;

        public d(String str, Bundle bundle, C2818z c2818z, a aVar) {
            super(aVar);
            this.f10665d = bundle;
            this.f10666e = c2818z;
        }

        @Override // p590d.C18028b
        /* JADX INFO: renamed from: a */
        public final void mo5065a(int i10, Bundle bundle) {
            C2818z c2818z = this.f10666e;
            Bundle bundleM1000n = C0519d0.m1000n(bundle);
            Bundle bundle2 = this.f10665d;
            if (i10 == -1) {
                c2818z.m4667a(bundle2, bundleM1000n);
                return;
            }
            if (i10 == 0) {
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putAll(bundleM1000n);
                c2818z.f9257a.m10833l(new C2799v4(0, bundle3));
                return;
            }
            if (i10 == 1) {
                if (bundle2 == null) {
                    Bundle bundle4 = Bundle.EMPTY;
                }
                if (bundleM1000n == null) {
                    Bundle bundle5 = Bundle.EMPTY;
                    return;
                }
                return;
            }
            C0550x.m1062g("Unknown result code: " + i10 + " (extras=" + bundle2 + ", resultData=" + bundleM1000n + ")");
        }
    }

    /* JADX INFO: renamed from: K4.d$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e implements g {

        /* JADX INFO: renamed from: a */
        public final Context f10667a;

        /* JADX INFO: renamed from: b */
        public final MediaBrowser f10668b;

        /* JADX INFO: renamed from: c */
        public final Bundle f10669c;

        /* JADX INFO: renamed from: d */
        public final a f10670d = new a(this);

        /* JADX INFO: renamed from: e */
        public final C1199a<String, j> f10671e = new C1199a<>();

        /* JADX INFO: renamed from: f */
        public i f10672f;

        /* JADX INFO: renamed from: g */
        public Messenger f10673g;

        /* JADX INFO: renamed from: h */
        public C3202A.h f10674h;

        public e(Context context, ComponentName componentName, C2754o1.a aVar, Bundle bundle) {
            this.f10667a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f10669c = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            aVar.f10663b = this;
            b.a aVar2 = aVar.f10662a;
            aVar2.getClass();
            this.f10668b = new MediaBrowser(context, componentName, aVar2, bundle2);
        }

        @Override // p217K4.C3211d.g
        /* JADX INFO: renamed from: a */
        public final void mo5066a(Messenger messenger, String str, Bundle bundle) {
            if (this.f10673g != messenger) {
                return;
            }
            j jVar = str == null ? null : this.f10671e.get(str);
            if (jVar == null) {
                C0550x.m1057b("onLoadChildren for id that isn't subscribed id=" + str);
                return;
            }
            int i10 = 0;
            while (true) {
                ArrayList arrayList = jVar.f10680b;
                if (i10 >= arrayList.size()) {
                    return;
                }
                if (C1151k0.m1882e((Bundle) arrayList.get(i10), bundle)) {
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
        /* JADX INFO: renamed from: a */
        void mo5066a(Messenger messenger, String str, Bundle bundle);
    }

    /* JADX INFO: renamed from: K4.d$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i {

        /* JADX INFO: renamed from: a */
        public final Messenger f10677a;

        /* JADX INFO: renamed from: b */
        public final Bundle f10678b;

        public i(IBinder iBinder, Bundle bundle) {
            this.f10677a = new Messenger(iBinder);
            this.f10678b = bundle;
        }

        /* JADX INFO: renamed from: a */
        public final void m5068a(int i10, Bundle bundle, Messenger messenger) throws RemoteException {
            Messenger messenger2 = this.f10677a;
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

        /* JADX INFO: renamed from: a */
        public final ArrayList f10679a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final ArrayList f10680b = new ArrayList();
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
                h.m5067a(list);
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
                C0519d0.m1000n(bundle);
                h.m5067a(list);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(String str, Bundle bundle) {
                C0519d0.m1000n(bundle);
                k.this.getClass();
            }
        }

        public k() {
            new Binder();
            new b();
        }
    }

    public C3211d(Context context, ComponentName componentName, C2754o1.a aVar, Bundle bundle) {
        this.f10659a = new f(context, componentName, aVar, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final void m5064a() {
        Messenger messenger;
        f fVar = this.f10659a;
        i iVar = fVar.f10672f;
        if (iVar != null && (messenger = fVar.f10673g) != null) {
            try {
                iVar.m5068a(7, null, messenger);
            } catch (RemoteException unused) {
                C0550x.m1061f("Remote error unregistering client messenger.");
            }
        }
        fVar.f10668b.disconnect();
    }

    /* JADX INFO: renamed from: K4.d$h */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static class h implements Parcelable {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public final int f10675a;

        /* JADX INFO: renamed from: b */
        public final C3232y f10676b;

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

        public h(C3232y c3232y, int i10) {
            if (TextUtils.isEmpty(c3232y.f10794a)) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.f10675a = i10;
            this.f10676b = c3232y;
        }

        /* JADX INFO: renamed from: a */
        public static void m5067a(List list) {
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
                    hVar = new h(C3232y.m5090a(mediaItem.getDescription()), mediaItem.getFlags());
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
            return "MediaItem{mFlags=" + this.f10675a + ", mDescription=" + this.f10676b + '}';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f10675a);
            this.f10676b.writeToParcel(parcel, i10);
        }

        public h(Parcel parcel) {
            this.f10675a = parcel.readInt();
            this.f10676b = C3232y.CREATOR.createFromParcel(parcel);
        }
    }
}
