package K4;

import C3.C1005x;
import C3.d0;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.media.Rating;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f10471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f10472b;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(B.b bVar);

        b getCallback();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaSession f10479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f10480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f10481c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f10483e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C f10485g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ArrayList f10486h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public z f10487i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f10488j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f10489k;
        public b l;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f10482d = new Object();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final RemoteCallbackList<InterfaceC1621a> f10484f = new RemoteCallbackList<>();

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends InterfaceC1622b.a {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final WeakReference<d> f10490g;

            public a(e eVar) {
                attachInterface(this, "android.support.v4.media.session.IMediaSession");
                this.f10490g = new WeakReference<>(eVar);
            }

            @Override // K4.InterfaceC1622b
            public final void O1(InterfaceC1621a interfaceC1621a) {
                d dVar = this.f10490g.get();
                if (dVar == null || interfaceC1621a == null) {
                    return;
                }
                dVar.f10484f.register(interfaceC1621a, new B.b("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (dVar.f10482d) {
                }
            }

            @Override // K4.InterfaceC1622b
            public final C getPlaybackState() {
                int i10;
                long j10;
                d dVar = this.f10490g.get();
                if (dVar == null) {
                    return null;
                }
                C c10 = dVar.f10485g;
                z zVar = dVar.f10487i;
                if (c10 != null) {
                    long j11 = c10.f10508b;
                    long jA = -1;
                    if (j11 != -1 && ((i10 = c10.f10507a) == 3 || i10 == 4 || i10 == 5)) {
                        long j12 = c10.f10514h;
                        if (j12 > 0) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            long j13 = ((long) (c10.f10510d * (jElapsedRealtime - j12))) + j11;
                            if (zVar != null && zVar.f10684a.containsKey("android.media.metadata.DURATION")) {
                                jA = zVar.a("android.media.metadata.DURATION");
                            }
                            if (jA < 0 || j13 <= jA) {
                                j10 = j13 < 0 ? 0L : j13;
                            } else {
                                j10 = jA;
                            }
                            ArrayList arrayList = new ArrayList();
                            AbstractCollection abstractCollection = c10.f10515j;
                            if (abstractCollection != null) {
                                arrayList.addAll(abstractCollection);
                            }
                            return new C(c10.f10507a, j10, c10.f10509c, c10.f10510d, c10.f10511e, c10.f10512f, c10.f10513g, jElapsedRealtime, arrayList, c10.f10516k, c10.l);
                        }
                    }
                }
                return c10;
            }

            @Override // K4.InterfaceC1622b
            public final int getRepeatMode() {
                d dVar = this.f10490g.get();
                if (dVar != null) {
                    return dVar.f10488j;
                }
                return -1;
            }

            @Override // K4.InterfaceC1622b
            public final int getShuffleMode() {
                d dVar = this.f10490g.get();
                if (dVar != null) {
                    return dVar.f10489k;
                }
                return -1;
            }

            @Override // K4.InterfaceC1622b
            public final void n1(InterfaceC1621a interfaceC1621a) {
                d dVar = this.f10490g.get();
                if (dVar == null || interfaceC1621a == null) {
                    return;
                }
                dVar.f10484f.unregister(interfaceC1621a);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (dVar.f10482d) {
                }
            }

            @Override // K4.InterfaceC1622b
            public final boolean r() {
                this.f10490g.get();
                return false;
            }
        }

        public d(Context context, String str, Bundle bundle) {
            MediaSession mediaSessionB = b(context, str, bundle);
            this.f10479a = mediaSessionB;
            a aVar = new a((e) this);
            this.f10480b = aVar;
            this.f10481c = new h(mediaSessionB.getSessionToken(), aVar);
            this.f10483e = bundle;
            mediaSessionB.setFlags(3);
        }

        @Override // K4.A.c
        public void a(B.b bVar) {
            synchronized (this.f10482d) {
            }
        }

        public MediaSession b(Context context, String str, Bundle bundle) {
            return new MediaSession(context, str);
        }

        @Override // K4.A.c
        public final b getCallback() {
            b bVar;
            synchronized (this.f10482d) {
                bVar = this.l;
            }
            return bVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
        @Override // K4.A.d
        public final MediaSession b(Context context, String str, Bundle bundle) {
            return new MediaSession(context, str, bundle);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class h implements Parcelable {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaSession.Token f10495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public InterfaceC1622b f10496c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f10494a = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p471x5.d f10497d = null;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<h> {
            @Override // android.os.Parcelable.Creator
            public final h createFromParcel(Parcel parcel) {
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new h(token, null);
            }

            @Override // android.os.Parcelable.Creator
            public final h[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(MediaSession.Token token, InterfaceC1622b interfaceC1622b) {
            this.f10495b = token;
            this.f10496c = interfaceC1622b;
        }

        public final InterfaceC1622b a() {
            InterfaceC1622b interfaceC1622b;
            synchronized (this.f10494a) {
                interfaceC1622b = this.f10496c;
            }
            return interfaceC1622b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof h) {
                return this.f10495b.equals(((h) obj).f10495b);
            }
            return false;
        }

        public final int hashCode() {
            return this.f10495b.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f10495b, i10);
        }
    }

    public A(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null) {
            int i10 = w.f10649a;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else {
                if (listQueryBroadcastReceivers.size() > 1) {
                    C1005x.g("More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = null;
            }
            if (componentName == null) {
                C1005x.f("Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        f fVar = new f(context, str, bundle);
        this.f10471a = fVar;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper);
        a aVar = new a();
        synchronized (fVar.f10482d) {
            fVar.l = aVar;
            fVar.f10479a.setCallback(aVar.f10474b, handler);
            synchronized (aVar.f10473a) {
                try {
                    aVar.f10475c = new WeakReference<>(fVar);
                    b.a aVar2 = aVar.f10476d;
                    if (aVar2 != null) {
                        aVar2.removeCallbacksAndMessages(null);
                    }
                    aVar.f10476d = new b.a(handler.getLooper());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        fVar.f10479a.setMediaButtonReceiver(pendingIntent);
        this.f10472b = new x(context, fVar.f10481c);
    }

    public final B.b a() {
        return new B.b(this.f10471a.f10479a.getCurrentControllerInfo());
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.AbstractCollection, java.util.List] */
    public final void b(C c10) {
        f fVar = this.f10471a;
        fVar.f10485g = c10;
        synchronized (fVar.f10482d) {
            for (int iBeginBroadcast = fVar.f10484f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((InterfaceC1621a) fVar.f10484f.getBroadcastItem(iBeginBroadcast)).n3(c10);
                } catch (RemoteException | SecurityException e10) {
                    C1005x.e("Dead object in setPlaybackState.", e10);
                }
            }
            fVar.f10484f.finishBroadcast();
        }
        MediaSession mediaSession = fVar.f10479a;
        if (c10.f10517x == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(c10.f10507a, c10.f10508b, c10.f10510d, c10.f10514h);
            builder.setBufferedPosition(c10.f10509c);
            builder.setActions(c10.f10511e);
            builder.setErrorMessage(c10.f10513g);
            for (C.b bVar : c10.f10515j) {
                PlaybackState.CustomAction customActionBuild = bVar.f10522e;
                if (customActionBuild == null) {
                    PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(bVar.f10518a, bVar.f10519b, bVar.f10520c);
                    builder2.setExtras(bVar.f10521d);
                    customActionBuild = builder2.build();
                }
                if (customActionBuild != null) {
                    builder.addCustomAction(customActionBuild);
                }
            }
            builder.setActiveQueueItemId(c10.f10516k);
            builder.setExtras(c10.l);
            c10.f10517x = builder.build();
        }
        mediaSession.setPlaybackState(c10.f10517x);
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f10491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MediaSession.QueueItem f10493c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public final g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(MediaSession.QueueItem queueItem, y yVar, long j10) {
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f10491a = yVar;
            this.f10492b = j10;
            this.f10493c = queueItem;
        }

        public static ArrayList a(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaSession.QueueItem queueItem = (MediaSession.QueueItem) it.next();
                arrayList.add(new g(queueItem, y.a(queueItem.getDescription()), queueItem.getQueueId()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MediaSession.QueueItem { Description=");
            sb2.append(this.f10491a);
            sb2.append(", Id=");
            return F9.k.b(this.f10492b, " }", sb2);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            this.f10491a.writeToParcel(parcel, i10);
            parcel.writeLong(this.f10492b);
        }

        public g(Parcel parcel) {
            this.f10491a = y.CREATOR.createFromParcel(parcel);
            this.f10492b = parcel.readLong();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f10473a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C0087b f10474b = new C0087b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WeakReference<c> f10475c = new WeakReference<>(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a f10476d;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends Handler {
            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                c cVar;
                b bVar;
                a aVar;
                if (message.what == 1) {
                    synchronized (b.this.f10473a) {
                        cVar = b.this.f10475c.get();
                        bVar = b.this;
                        aVar = bVar.f10476d;
                    }
                    if (cVar == null || bVar != cVar.getCallback() || aVar == null) {
                        return;
                    }
                    cVar.a((B.b) message.obj);
                    cVar.a(null);
                }
            }
        }

        /* JADX INFO: renamed from: K4.A$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0087b extends MediaSession.Callback {
            public C0087b() {
            }

            public final d a() {
                d dVar;
                synchronized (b.this.f10473a) {
                    dVar = (d) b.this.f10475c.get();
                }
                if (dVar == null || b.this != dVar.getCallback()) {
                    return null;
                }
                return dVar;
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                p471x5.d dVar;
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                Bundle bundleN = d0.n(bundle);
                try {
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        if (resultReceiver != null) {
                            Bundle bundle2 = new Bundle();
                            h hVar = dVarA.f10481c;
                            InterfaceC1622b interfaceC1622bA = hVar.a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", interfaceC1622bA == null ? null : interfaceC1622bA.asBinder());
                            synchronized (hVar.f10494a) {
                                dVar = hVar.f10497d;
                            }
                            p471x5.a.b(bundle2, dVar);
                            resultReceiver.send(0, bundle2);
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        if (bundleN != null) {
                            b.this.a((y) C1623c.a(bundleN.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), y.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        if (bundleN != null) {
                            b.this.b((y) C1623c.a(bundleN.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), y.CREATOR), bundleN.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        if (bundleN != null) {
                            b.this.p((y) C1623c.a(bundleN.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), y.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        ArrayList arrayList = dVarA.f10486h;
                        if (arrayList != null && bundleN != null) {
                            int i10 = bundleN.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                            g gVar = (i10 < 0 || i10 >= arrayList.size()) ? null : (g) arrayList.get(i10);
                            if (gVar != null) {
                                b.this.p(gVar.f10491a);
                            }
                        }
                    } else {
                        b.this.c(str, bundleN, resultReceiver);
                    }
                } catch (BadParcelableException unused) {
                    C1005x.d("Could not unparcel the extra data.");
                }
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCustomAction(String str, Bundle bundle) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                Bundle bundleN = d0.n(bundle);
                try {
                    boolean zEquals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
                    b bVar = b.this;
                    if (zEquals) {
                        if (bundleN != null) {
                            bVar.k((Uri) bundleN.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), d0.n(bundleN.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        bVar.l();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        if (bundleN != null) {
                            bVar.m(bundleN.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), d0.n(bundleN.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        if (bundleN != null) {
                            bVar.n(bundleN.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), d0.n(bundleN.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        if (bundleN != null) {
                            bVar.o((Uri) bundleN.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), d0.n(bundleN.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        if (bundleN != null) {
                            bundleN.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            bVar.getClass();
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        if (bundleN != null) {
                            bVar.v(bundleN.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        if (bundleN != null) {
                            bVar.w(bundleN.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        if (bundleN != null) {
                            D d10 = (D) C1623c.a(bundleN.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), D.CREATOR);
                            d0.n(bundleN.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            bVar.u(d10);
                        }
                    } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        bVar.d(str, bundleN);
                    } else if (bundleN != null) {
                        bVar.s(bundleN.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                    }
                } catch (BadParcelableException unused) {
                    C1005x.d("Could not unparcel the data.");
                }
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onFastForward() {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.e();
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final boolean onMediaButtonEvent(Intent intent) {
                d dVarA = a();
                if (dVarA == null) {
                    return false;
                }
                boolean zF = b.this.f(intent);
                dVarA.a(null);
                return zF || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPause() {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.g();
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlay() {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.h();
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromMediaId(String str, Bundle bundle) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.i(str, d0.n(bundle));
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromSearch(String str, Bundle bundle) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.j(str, d0.n(bundle));
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromUri(Uri uri, Bundle bundle) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.k(uri, d0.n(bundle));
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepare() {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.l();
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromMediaId(String str, Bundle bundle) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.m(str, d0.n(bundle));
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromSearch(String str, Bundle bundle) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.n(str, d0.n(bundle));
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromUri(Uri uri, Bundle bundle) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.o(uri, d0.n(bundle));
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onRewind() {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.q();
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSeekTo(long j10) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.r(j10);
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetPlaybackSpeed(float f10) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.s(f10);
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetRating(Rating rating) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.t(D.a(rating));
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToNext() {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.x();
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToPrevious() {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.y();
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToQueueItem(long j10) {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.z(j10);
                dVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onStop() {
                d dVarA = a();
                if (dVarA == null) {
                    return;
                }
                b.this.A();
                dVarA.a(null);
            }
        }

        public boolean f(Intent intent) {
            return false;
        }

        public void A() {
        }

        public void e() {
        }

        public void g() {
        }

        public void h() {
        }

        public void l() {
        }

        public void q() {
        }

        public void x() {
        }

        public void y() {
        }

        public void a(y yVar) {
        }

        public void p(y yVar) {
        }

        public void r(long j10) {
        }

        public void s(float f10) {
        }

        public void t(D d10) {
        }

        public void u(D d10) {
        }

        public void v(int i10) {
        }

        public void w(int i10) {
        }

        public void z(long j10) {
        }

        public void b(y yVar, int i10) {
        }

        public void d(String str, Bundle bundle) {
        }

        public void i(String str, Bundle bundle) {
        }

        public void j(String str, Bundle bundle) {
        }

        public void k(Uri uri, Bundle bundle) {
        }

        public void m(String str, Bundle bundle) {
        }

        public void n(String str, Bundle bundle) {
        }

        public void o(Uri uri, Bundle bundle) {
        }

        public void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends d {
        @Override // K4.A.d, K4.A.c
        public final void a(B.b bVar) {
        }
    }
}
