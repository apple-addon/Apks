package p217K4;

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
import p047C3.C0519d0;
import p047C3.C0550x;
import p118F9.C1365k;
import p946x5.C24910a;
import p946x5.InterfaceC24913d;

/* JADX INFO: renamed from: K4.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3202A {

    /* JADX INFO: renamed from: a */
    public final f f10591a;

    /* JADX INFO: renamed from: b */
    public final C3231x f10592b;

    /* JADX INFO: renamed from: K4.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends b {
    }

    /* JADX INFO: renamed from: K4.A$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo5044a(C3203B.b bVar);

        b getCallback();
    }

    /* JADX INFO: renamed from: K4.A$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements c {

        /* JADX INFO: renamed from: a */
        public final MediaSession f10599a;

        /* JADX INFO: renamed from: b */
        public final a f10600b;

        /* JADX INFO: renamed from: c */
        public final h f10601c;

        /* JADX INFO: renamed from: e */
        public final Bundle f10603e;

        /* JADX INFO: renamed from: g */
        public C3204C f10605g;

        /* JADX INFO: renamed from: h */
        public ArrayList f10606h;

        /* JADX INFO: renamed from: i */
        public C3233z f10607i;

        /* JADX INFO: renamed from: j */
        public int f10608j;

        /* JADX INFO: renamed from: k */
        public int f10609k;

        /* JADX INFO: renamed from: l */
        public b f10610l;

        /* JADX INFO: renamed from: d */
        public final Object f10602d = new Object();

        /* JADX INFO: renamed from: f */
        public final RemoteCallbackList<InterfaceC3208a> f10604f = new RemoteCallbackList<>();

        /* JADX INFO: renamed from: K4.A$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends InterfaceC3209b.a {

            /* JADX INFO: renamed from: g */
            public final WeakReference<d> f10611g;

            public a(e eVar) {
                attachInterface(this, "android.support.v4.media.session.IMediaSession");
                this.f10611g = new WeakReference<>(eVar);
            }

            @Override // p217K4.InterfaceC3209b
            /* JADX INFO: renamed from: O1 */
            public final void mo5046O1(InterfaceC3208a interfaceC3208a) {
                d dVar = this.f10611g.get();
                if (dVar == null || interfaceC3208a == null) {
                    return;
                }
                dVar.f10604f.register(interfaceC3208a, new C3203B.b("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (dVar.f10602d) {
                }
            }

            @Override // p217K4.InterfaceC3209b
            public final C3204C getPlaybackState() {
                int i10;
                long j10;
                d dVar = this.f10611g.get();
                if (dVar == null) {
                    return null;
                }
                C3204C c3204c = dVar.f10605g;
                C3233z c3233z = dVar.f10607i;
                if (c3204c != null) {
                    long j11 = c3204c.f10629b;
                    long jM5092a = -1;
                    if (j11 != -1 && ((i10 = c3204c.f10628a) == 3 || i10 == 4 || i10 == 5)) {
                        long j12 = c3204c.f10635h;
                        if (j12 > 0) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            long j13 = ((long) (c3204c.f10631d * (jElapsedRealtime - j12))) + j11;
                            if (c3233z != null && c3233z.f10806a.containsKey("android.media.metadata.DURATION")) {
                                jM5092a = c3233z.m5092a("android.media.metadata.DURATION");
                            }
                            if (jM5092a < 0 || j13 <= jM5092a) {
                                j10 = j13 < 0 ? 0L : j13;
                            } else {
                                j10 = jM5092a;
                            }
                            ArrayList arrayList = new ArrayList();
                            AbstractCollection abstractCollection = c3204c.f10636j;
                            if (abstractCollection != null) {
                                arrayList.addAll(abstractCollection);
                            }
                            return new C3204C(c3204c.f10628a, j10, c3204c.f10630c, c3204c.f10631d, c3204c.f10632e, c3204c.f10633f, c3204c.f10634g, jElapsedRealtime, arrayList, c3204c.f10637k, c3204c.f10638l);
                        }
                    }
                }
                return c3204c;
            }

            @Override // p217K4.InterfaceC3209b
            public final int getRepeatMode() {
                d dVar = this.f10611g.get();
                if (dVar != null) {
                    return dVar.f10608j;
                }
                return -1;
            }

            @Override // p217K4.InterfaceC3209b
            public final int getShuffleMode() {
                d dVar = this.f10611g.get();
                if (dVar != null) {
                    return dVar.f10609k;
                }
                return -1;
            }

            @Override // p217K4.InterfaceC3209b
            /* JADX INFO: renamed from: n1 */
            public final void mo5047n1(InterfaceC3208a interfaceC3208a) {
                d dVar = this.f10611g.get();
                if (dVar == null || interfaceC3208a == null) {
                    return;
                }
                dVar.f10604f.unregister(interfaceC3208a);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (dVar.f10602d) {
                }
            }

            @Override // p217K4.InterfaceC3209b
            /* JADX INFO: renamed from: r */
            public final boolean mo5048r() {
                this.f10611g.get();
                return false;
            }
        }

        public d(Context context, String str, Bundle bundle) {
            MediaSession mediaSessionMo5045b = mo5045b(context, str, bundle);
            this.f10599a = mediaSessionMo5045b;
            a aVar = new a((e) this);
            this.f10600b = aVar;
            this.f10601c = new h(mediaSessionMo5045b.getSessionToken(), aVar);
            this.f10603e = bundle;
            mediaSessionMo5045b.setFlags(3);
        }

        @Override // p217K4.C3202A.c
        /* JADX INFO: renamed from: a */
        public void mo5044a(C3203B.b bVar) {
            synchronized (this.f10602d) {
            }
        }

        /* JADX INFO: renamed from: b */
        public MediaSession mo5045b(Context context, String str, Bundle bundle) {
            return new MediaSession(context, str);
        }

        @Override // p217K4.C3202A.c
        public final b getCallback() {
            b bVar;
            synchronized (this.f10602d) {
                bVar = this.f10610l;
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: K4.A$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
        @Override // p217K4.C3202A.d
        /* JADX INFO: renamed from: b */
        public final MediaSession mo5045b(Context context, String str, Bundle bundle) {
            return new MediaSession(context, str, bundle);
        }
    }

    /* JADX INFO: renamed from: K4.A$h */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class h implements Parcelable {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: b */
        public final MediaSession.Token f10616b;

        /* JADX INFO: renamed from: c */
        public InterfaceC3209b f10617c;

        /* JADX INFO: renamed from: a */
        public final Object f10615a = new Object();

        /* JADX INFO: renamed from: d */
        public InterfaceC24913d f10618d = null;

        /* JADX INFO: renamed from: K4.A$h$a */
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

        public h(MediaSession.Token token, InterfaceC3209b interfaceC3209b) {
            this.f10616b = token;
            this.f10617c = interfaceC3209b;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC3209b m5050a() {
            InterfaceC3209b interfaceC3209b;
            synchronized (this.f10615a) {
                interfaceC3209b = this.f10617c;
            }
            return interfaceC3209b;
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
                return this.f10616b.equals(((h) obj).f10616b);
            }
            return false;
        }

        public final int hashCode() {
            return this.f10616b.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f10616b, i10);
        }
    }

    public C3202A(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null) {
            int i10 = C3230w.f10771a;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else {
                if (listQueryBroadcastReceivers.size() > 1) {
                    C0550x.m1062g("More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = null;
            }
            if (componentName == null) {
                C0550x.m1061f("Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        f fVar = new f(context, str, bundle);
        this.f10591a = fVar;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper);
        a aVar = new a();
        synchronized (fVar.f10602d) {
            fVar.f10610l = aVar;
            fVar.f10599a.setCallback(aVar.f10594b, handler);
            synchronized (aVar.f10593a) {
                try {
                    aVar.f10595c = new WeakReference<>(fVar);
                    b.a aVar2 = aVar.f10596d;
                    if (aVar2 != null) {
                        aVar2.removeCallbacksAndMessages(null);
                    }
                    aVar.f10596d = new b.a(handler.getLooper());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        fVar.f10599a.setMediaButtonReceiver(pendingIntent);
        this.f10592b = new C3231x(context, fVar.f10601c);
    }

    /* JADX INFO: renamed from: a */
    public final C3203B.b m5041a() {
        return new C3203B.b(this.f10591a.f10599a.getCurrentControllerInfo());
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX INFO: renamed from: b */
    public final void m5042b(C3204C c3204c) {
        f fVar = this.f10591a;
        fVar.f10605g = c3204c;
        synchronized (fVar.f10602d) {
            for (int iBeginBroadcast = fVar.f10604f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((InterfaceC3208a) fVar.f10604f.getBroadcastItem(iBeginBroadcast)).mo5061n3(c3204c);
                } catch (RemoteException | SecurityException e10) {
                    C0550x.m1060e("Dead object in setPlaybackState.", e10);
                }
            }
            fVar.f10604f.finishBroadcast();
        }
        MediaSession mediaSession = fVar.f10599a;
        if (c3204c.f10639x == null) {
            PlaybackState.Builder builder = new PlaybackState.Builder();
            builder.setState(c3204c.f10628a, c3204c.f10629b, c3204c.f10631d, c3204c.f10635h);
            builder.setBufferedPosition(c3204c.f10630c);
            builder.setActions(c3204c.f10632e);
            builder.setErrorMessage(c3204c.f10634g);
            for (C3204C.b bVar : c3204c.f10636j) {
                PlaybackState.CustomAction customActionBuild = bVar.f10644e;
                if (customActionBuild == null) {
                    PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder(bVar.f10640a, bVar.f10641b, bVar.f10642c);
                    builder2.setExtras(bVar.f10643d);
                    customActionBuild = builder2.build();
                }
                if (customActionBuild != null) {
                    builder.addCustomAction(customActionBuild);
                }
            }
            builder.setActiveQueueItemId(c3204c.f10637k);
            builder.setExtras(c3204c.f10638l);
            c3204c.f10639x = builder.build();
        }
        mediaSession.setPlaybackState(c3204c.f10639x);
    }

    /* JADX INFO: renamed from: K4.A$g */
    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public final C3232y f10612a;

        /* JADX INFO: renamed from: b */
        public final long f10613b;

        /* JADX INFO: renamed from: c */
        public MediaSession.QueueItem f10614c;

        /* JADX INFO: renamed from: K4.A$g$a */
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

        public g(MediaSession.QueueItem queueItem, C3232y c3232y, long j10) {
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f10612a = c3232y;
            this.f10613b = j10;
            this.f10614c = queueItem;
        }

        /* JADX INFO: renamed from: a */
        public static ArrayList m5049a(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaSession.QueueItem queueItem = (MediaSession.QueueItem) it.next();
                arrayList.add(new g(queueItem, C3232y.m5090a(queueItem.getDescription()), queueItem.getQueueId()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MediaSession.QueueItem { Description=");
            sb2.append(this.f10612a);
            sb2.append(", Id=");
            return C1365k.m2298b(this.f10613b, " }", sb2);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            this.f10612a.writeToParcel(parcel, i10);
            parcel.writeLong(this.f10613b);
        }

        public g(Parcel parcel) {
            this.f10612a = C3232y.CREATOR.createFromParcel(parcel);
            this.f10613b = parcel.readLong();
        }
    }

    /* JADX INFO: renamed from: K4.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public final Object f10593a = new Object();

        /* JADX INFO: renamed from: b */
        public final C25975b f10594b = new C25975b();

        /* JADX INFO: renamed from: c */
        public WeakReference<c> f10595c = new WeakReference<>(null);

        /* JADX INFO: renamed from: d */
        public a f10596d;

        /* JADX INFO: renamed from: K4.A$b$a */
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
                    synchronized (b.this.f10593a) {
                        cVar = b.this.f10595c.get();
                        bVar = b.this;
                        aVar = bVar.f10596d;
                    }
                    if (cVar == null || bVar != cVar.getCallback() || aVar == null) {
                        return;
                    }
                    cVar.mo5044a((C3203B.b) message.obj);
                    cVar.mo5044a(null);
                }
            }
        }

        /* JADX INFO: renamed from: K4.A$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C25975b extends MediaSession.Callback {
            public C25975b() {
            }

            /* JADX INFO: renamed from: a */
            public final d m5043a() {
                d dVar;
                synchronized (b.this.f10593a) {
                    dVar = (d) b.this.f10595c.get();
                }
                if (dVar == null || b.this != dVar.getCallback()) {
                    return null;
                }
                return dVar;
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                InterfaceC24913d interfaceC24913d;
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                Bundle bundleM1000n = C0519d0.m1000n(bundle);
                try {
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        if (resultReceiver != null) {
                            Bundle bundle2 = new Bundle();
                            h hVar = dVarM5043a.f10601c;
                            InterfaceC3209b interfaceC3209bM5050a = hVar.m5050a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", interfaceC3209bM5050a == null ? null : interfaceC3209bM5050a.asBinder());
                            synchronized (hVar.f10615a) {
                                interfaceC24913d = hVar.f10618d;
                            }
                            C24910a.m31080b(bundle2, interfaceC24913d);
                            resultReceiver.send(0, bundle2);
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        if (bundleM1000n != null) {
                            b.this.mo4268a((C3232y) C3210c.m5062a(bundleM1000n.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), C3232y.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        if (bundleM1000n != null) {
                            b.this.mo4269b((C3232y) C3210c.m5062a(bundleM1000n.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), C3232y.CREATOR), bundleM1000n.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        if (bundleM1000n != null) {
                            b.this.mo4283p((C3232y) C3210c.m5062a(bundleM1000n.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), C3232y.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        ArrayList arrayList = dVarM5043a.f10606h;
                        if (arrayList != null && bundleM1000n != null) {
                            int i10 = bundleM1000n.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                            g gVar = (i10 < 0 || i10 >= arrayList.size()) ? null : (g) arrayList.get(i10);
                            if (gVar != null) {
                                b.this.mo4283p(gVar.f10612a);
                            }
                        }
                    } else {
                        b.this.mo4270c(str, bundleM1000n, resultReceiver);
                    }
                } catch (BadParcelableException unused) {
                    C0550x.m1059d("Could not unparcel the extra data.");
                }
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCustomAction(String str, Bundle bundle) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                Bundle bundleM1000n = C0519d0.m1000n(bundle);
                try {
                    boolean zEquals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
                    b bVar = b.this;
                    if (zEquals) {
                        if (bundleM1000n != null) {
                            bVar.mo4278k((Uri) bundleM1000n.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), C0519d0.m1000n(bundleM1000n.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        bVar.mo4279l();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        if (bundleM1000n != null) {
                            bVar.mo4280m(bundleM1000n.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), C0519d0.m1000n(bundleM1000n.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        if (bundleM1000n != null) {
                            bVar.mo4281n(bundleM1000n.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), C0519d0.m1000n(bundleM1000n.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        if (bundleM1000n != null) {
                            bVar.mo4282o((Uri) bundleM1000n.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), C0519d0.m1000n(bundleM1000n.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        if (bundleM1000n != null) {
                            bundleM1000n.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            bVar.getClass();
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        if (bundleM1000n != null) {
                            bVar.mo4289v(bundleM1000n.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        if (bundleM1000n != null) {
                            bVar.mo4290w(bundleM1000n.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                        }
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        if (bundleM1000n != null) {
                            C3205D c3205d = (C3205D) C3210c.m5062a(bundleM1000n.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), C3205D.CREATOR);
                            C0519d0.m1000n(bundleM1000n.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            bVar.mo4288u(c3205d);
                        }
                    } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        bVar.mo4271d(str, bundleM1000n);
                    } else if (bundleM1000n != null) {
                        bVar.mo4286s(bundleM1000n.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                    }
                } catch (BadParcelableException unused) {
                    C0550x.m1059d("Could not unparcel the data.");
                }
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onFastForward() {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4272e();
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final boolean onMediaButtonEvent(Intent intent) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return false;
                }
                boolean zMo4273f = b.this.mo4273f(intent);
                dVarM5043a.mo5044a(null);
                return zMo4273f || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPause() {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4274g();
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlay() {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4275h();
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromMediaId(String str, Bundle bundle) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4276i(str, C0519d0.m1000n(bundle));
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromSearch(String str, Bundle bundle) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4277j(str, C0519d0.m1000n(bundle));
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromUri(Uri uri, Bundle bundle) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4278k(uri, C0519d0.m1000n(bundle));
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepare() {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4279l();
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromMediaId(String str, Bundle bundle) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4280m(str, C0519d0.m1000n(bundle));
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromSearch(String str, Bundle bundle) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4281n(str, C0519d0.m1000n(bundle));
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromUri(Uri uri, Bundle bundle) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4282o(uri, C0519d0.m1000n(bundle));
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onRewind() {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4284q();
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSeekTo(long j10) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4285r(j10);
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetPlaybackSpeed(float f10) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4286s(f10);
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetRating(Rating rating) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4287t(C3205D.m5055a(rating));
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToNext() {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4291x();
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToPrevious() {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4292y();
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToQueueItem(long j10) {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4293z(j10);
                dVarM5043a.mo5044a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onStop() {
                d dVarM5043a = m5043a();
                if (dVarM5043a == null) {
                    return;
                }
                b.this.mo4258A();
                dVarM5043a.mo5044a(null);
            }
        }

        /* JADX INFO: renamed from: f */
        public boolean mo4273f(Intent intent) {
            return false;
        }

        /* JADX INFO: renamed from: A */
        public void mo4258A() {
        }

        /* JADX INFO: renamed from: e */
        public void mo4272e() {
        }

        /* JADX INFO: renamed from: g */
        public void mo4274g() {
        }

        /* JADX INFO: renamed from: h */
        public void mo4275h() {
        }

        /* JADX INFO: renamed from: l */
        public void mo4279l() {
        }

        /* JADX INFO: renamed from: q */
        public void mo4284q() {
        }

        /* JADX INFO: renamed from: x */
        public void mo4291x() {
        }

        /* JADX INFO: renamed from: y */
        public void mo4292y() {
        }

        /* JADX INFO: renamed from: a */
        public void mo4268a(C3232y c3232y) {
        }

        /* JADX INFO: renamed from: p */
        public void mo4283p(C3232y c3232y) {
        }

        /* JADX INFO: renamed from: r */
        public void mo4285r(long j10) {
        }

        /* JADX INFO: renamed from: s */
        public void mo4286s(float f10) {
        }

        /* JADX INFO: renamed from: t */
        public void mo4287t(C3205D c3205d) {
        }

        /* JADX INFO: renamed from: u */
        public void mo4288u(C3205D c3205d) {
        }

        /* JADX INFO: renamed from: v */
        public void mo4289v(int i10) {
        }

        /* JADX INFO: renamed from: w */
        public void mo4290w(int i10) {
        }

        /* JADX INFO: renamed from: z */
        public void mo4293z(long j10) {
        }

        /* JADX INFO: renamed from: b */
        public void mo4269b(C3232y c3232y, int i10) {
        }

        /* JADX INFO: renamed from: d */
        public void mo4271d(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: i */
        public void mo4276i(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: j */
        public void mo4277j(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: k */
        public void mo4278k(Uri uri, Bundle bundle) {
        }

        /* JADX INFO: renamed from: m */
        public void mo4280m(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: n */
        public void mo4281n(String str, Bundle bundle) {
        }

        /* JADX INFO: renamed from: o */
        public void mo4282o(Uri uri, Bundle bundle) {
        }

        /* JADX INFO: renamed from: c */
        public void mo4270c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        }
    }

    /* JADX INFO: renamed from: K4.A$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends d {
        @Override // p217K4.C3202A.d, p217K4.C3202A.c
        /* JADX INFO: renamed from: a */
        public final void mo5044a(C3203B.b bVar) {
        }
    }
}
