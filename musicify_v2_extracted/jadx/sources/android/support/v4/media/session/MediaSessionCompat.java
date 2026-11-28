package android.support.v4.media.session;

import F9.k;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.media.MediaDescription;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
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
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f29220d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f29221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaControllerCompat f29222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<g> f29223c = new ArrayList<>();

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ResultReceiver f29226a;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<ResultReceiverWrapper> {
            @Override // android.os.Parcelable.Creator
            public final ResultReceiverWrapper createFromParcel(Parcel parcel) {
                ResultReceiverWrapper resultReceiverWrapper = new ResultReceiverWrapper();
                resultReceiverWrapper.f29226a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return resultReceiverWrapper;
            }

            @Override // android.os.Parcelable.Creator
            public final ResultReceiverWrapper[] newArray(int i10) {
                return new ResultReceiverWrapper[i10];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            this.f29226a.writeToParcel(parcel, i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f29228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.support.v4.media.session.b f29229c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f29227a = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p471x5.d f29230d = null;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<Token> {
            @Override // android.os.Parcelable.Creator
            public final Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null), null);
            }

            @Override // android.os.Parcelable.Creator
            public final Token[] newArray(int i10) {
                return new Token[i10];
            }
        }

        public Token(Object obj, c.a aVar) {
            this.f29228b = obj;
            this.f29229c = aVar;
        }

        public final android.support.v4.media.session.b a() {
            android.support.v4.media.session.b bVar;
            synchronized (this.f29227a) {
                bVar = this.f29229c;
            }
            return bVar;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.f29228b;
            if (obj2 == null) {
                return token.f29228b == null;
            }
            Object obj3 = token.f29228b;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public final int hashCode() {
            Object obj = this.f29228b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable((Parcelable) this.f29228b, i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(p449w3.a aVar);

        a getCallback();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
        @Override // android.support.v4.media.session.MediaSessionCompat.c
        public final MediaSession b(Context context) {
            return new MediaSession(context, "CastMediaSession", null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void a();
    }

    public MediaSessionCompat(Context context, ComponentName componentName, PendingIntent pendingIntent) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty("CastMediaSession")) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null) {
            int i10 = p489y3.a.f84823a;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else {
                listQueryBroadcastReceivers.size();
                componentName = null;
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
        }
        f fVar = new f(context);
        this.f29221a = fVar;
        c(new android.support.v4.media.session.c(), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        fVar.f29237a.setMediaButtonReceiver(pendingIntent);
        this.f29222b = new MediaControllerCompat(context, this);
        if (f29220d == 0) {
            f29220d = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    public final void b(boolean z10) {
        this.f29221a.f29237a.setActive(z10);
        Iterator<g> it = this.f29223c.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public final void c(a aVar, Handler handler) {
        f fVar = this.f29221a;
        if (aVar == null) {
            fVar.c(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        fVar.c(aVar, handler);
    }

    public final void d(MediaMetadataCompat mediaMetadataCompat) {
        f fVar = this.f29221a;
        fVar.f29243g = mediaMetadataCompat;
        if (mediaMetadataCompat.f29200b == null) {
            Parcel parcelObtain = Parcel.obtain();
            mediaMetadataCompat.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            mediaMetadataCompat.f29200b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
        }
        fVar.f29237a.setMetadata(mediaMetadataCompat.f29200b);
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaDescriptionCompat f29224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29225b;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<QueueItem> {
            @Override // android.os.Parcelable.Creator
            public final QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final QueueItem[] newArray(int i10) {
                return new QueueItem[i10];
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class b {
            public static MediaSession.QueueItem a(MediaDescription mediaDescription, long j10) {
                return new MediaSession.QueueItem(mediaDescription, j10);
            }

            public static MediaDescription b(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            public static long c(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }
        }

        public QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j10) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f29224a = mediaDescriptionCompat;
            this.f29225b = j10;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MediaSession.QueueItem {Description=");
            sb2.append(this.f29224a);
            sb2.append(", Id=");
            return k.b(this.f29225b, " }", sb2);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            this.f29224a.writeToParcel(parcel, i10);
            parcel.writeLong(this.f29225b);
        }

        public QueueItem(Parcel parcel) {
            this.f29224a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f29225b = parcel.readLong();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaSession f29237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Token f29238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f29239c = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29240d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final RemoteCallbackList<android.support.v4.media.session.a> f29241e = new RemoteCallbackList<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PlaybackStateCompat f29242f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public MediaMetadataCompat f29243g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public a f29244h;

        public c(Context context) {
            MediaSession mediaSessionB = b(context);
            this.f29237a = mediaSessionB;
            this.f29238b = new Token(mediaSessionB.getSessionToken(), new a((d) this));
            mediaSessionB.setFlags(3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public void a(p449w3.a aVar) {
            synchronized (this.f29239c) {
            }
        }

        public MediaSession b(Context context) {
            return new MediaSession(context, "CastMediaSession");
        }

        public final void c(a aVar, Handler handler) {
            synchronized (this.f29239c) {
                this.f29244h = aVar;
                this.f29237a.setCallback(aVar == null ? null : aVar.f29232b, handler);
                if (aVar != null) {
                    synchronized (aVar.f29231a) {
                        try {
                            aVar.f29233c = new WeakReference<>(this);
                            a.HandlerC0338a handlerC0338a = aVar.f29234d;
                            a.HandlerC0338a handlerC0338a2 = null;
                            if (handlerC0338a != null) {
                                handlerC0338a.removeCallbacksAndMessages(null);
                            }
                            if (handler != null) {
                                handlerC0338a2 = aVar.new HandlerC0338a(handler.getLooper());
                            }
                            aVar.f29234d = handlerC0338a2;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.b
        public final a getCallback() {
            a aVar;
            synchronized (this.f29239c) {
                aVar = this.f29244h;
            }
            return aVar;
        }

        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.support.v4.media.session.b.a {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ d f29245g;

            public a(d dVar) {
                this.f29245g = dVar;
                attachInterface(this, "android.support.v4.media.session.IMediaSession");
            }

            @Override // android.support.v4.media.session.b
            public final long D() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void D2(int i10, int i11) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void F2() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void K(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void N(Uri uri, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final boolean S0(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void X0(RatingCompat ratingCompat, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void X1(android.support.v4.media.session.a aVar) {
                if (this.f29245g.f29240d) {
                    return;
                }
                this.f29245g.f29241e.register(aVar, new p449w3.a("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (this.f29245g.f29239c) {
                }
            }

            @Override // android.support.v4.media.session.b
            public final PendingIntent Z() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void Z0(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void a3(boolean z10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void b2(RatingCompat ratingCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void f2(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final boolean g2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final MediaMetadataCompat getMetadata() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final PlaybackStateCompat getPlaybackState() {
                long j10;
                d dVar = this.f29245g;
                PlaybackStateCompat playbackStateCompat = dVar.f29242f;
                MediaMetadataCompat mediaMetadataCompat = dVar.f29243g;
                if (playbackStateCompat == null) {
                    return playbackStateCompat;
                }
                long j11 = playbackStateCompat.f29252b;
                long j12 = -1;
                if (j11 == -1) {
                    return playbackStateCompat;
                }
                int i10 = playbackStateCompat.f29251a;
                if (i10 != 3 && i10 != 4 && i10 != 5) {
                    return playbackStateCompat;
                }
                long j13 = playbackStateCompat.f29258h;
                if (j13 <= 0) {
                    return playbackStateCompat;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j14 = ((long) (playbackStateCompat.f29254d * (jElapsedRealtime - j13))) + j11;
                if (mediaMetadataCompat != null) {
                    Bundle bundle = mediaMetadataCompat.f29199a;
                    if (bundle.containsKey("android.media.metadata.DURATION")) {
                        j12 = bundle.getLong("android.media.metadata.DURATION", 0L);
                    }
                }
                if (j12 < 0 || j14 <= j12) {
                    j10 = j14 < 0 ? 0L : j14;
                } else {
                    j10 = j12;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = playbackStateCompat.f29259j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                return new PlaybackStateCompat(playbackStateCompat.f29251a, j10, playbackStateCompat.f29253c, playbackStateCompat.f29254d, playbackStateCompat.f29255e, playbackStateCompat.f29256f, playbackStateCompat.f29257g, jElapsedRealtime, arrayList, playbackStateCompat.f29260k, playbackStateCompat.l);
            }

            @Override // android.support.v4.media.session.b
            public final String getTag() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void h2(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void i1(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void j(float f10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void j2(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void next() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void o1(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void pause() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void play() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void prepare() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void previous() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void q0(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void q2(int i10, int i11) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final Bundle r0() {
                return null;
            }

            @Override // android.support.v4.media.session.b
            public final void seekTo(long j10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void setRepeatMode(int i10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void setShuffleMode(int i10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void stop() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void t() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final Bundle u() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void u0(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final String v() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void v0(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final CharSequence v2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final ParcelableVolumeInfo v3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void w2(android.support.v4.media.session.a aVar) {
                this.f29245g.f29241e.unregister(aVar);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (this.f29245g.f29239c) {
                }
            }

            @Override // android.support.v4.media.session.b
            public final void x1(long j10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void z0(Uri uri, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void c0() {
            }

            @Override // android.support.v4.media.session.b
            public final void getRepeatMode() {
            }

            @Override // android.support.v4.media.session.b
            public final void getShuffleMode() {
            }

            @Override // android.support.v4.media.session.b
            public final void q3() {
            }

            @Override // android.support.v4.media.session.b
            public final void r() {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f29231a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f29232b = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WeakReference<b> f29233c = new WeakReference<>(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public HandlerC0338a f29234d;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class HandlerC0338a extends Handler {
            public HandlerC0338a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                b bVar;
                a aVar;
                HandlerC0338a handlerC0338a;
                if (message.what == 1) {
                    synchronized (a.this.f29231a) {
                        bVar = a.this.f29233c.get();
                        aVar = a.this;
                        handlerC0338a = aVar.f29234d;
                    }
                    if (bVar == null || aVar != bVar.getCallback() || handlerC0338a == null) {
                        return;
                    }
                    bVar.a((p449w3.a) message.obj);
                    a.this.getClass();
                    bVar.a(null);
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b extends MediaSession.Callback {
            public b() {
            }

            public final c a() {
                c cVar;
                synchronized (a.this.f29231a) {
                    cVar = (c) a.this.f29233c.get();
                }
                if (cVar == null || a.this != cVar.getCallback()) {
                    return null;
                }
                return cVar;
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                p471x5.d dVar;
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                try {
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        Bundle bundle2 = new Bundle();
                        Token token = cVarA.f29238b;
                        android.support.v4.media.session.b bVarA = token.a();
                        bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", bVarA == null ? null : bVarA.asBinder());
                        synchronized (token.f29227a) {
                            dVar = token.f29230d;
                        }
                        p471x5.a.b(bundle2, dVar);
                        resultReceiver.send(0, bundle2);
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        a aVar = a.this;
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        a aVar2 = a.this;
                        bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                        aVar2.getClass();
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        a aVar3 = a.this;
                        aVar3.getClass();
                    } else if (!str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        a.this.getClass();
                    }
                } catch (BadParcelableException unused) {
                }
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCustomAction(String str, Bundle bundle) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                try {
                    boolean zEquals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
                    a aVar = a.this;
                    if (zEquals) {
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE");
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE");
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        aVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                        aVar.getClass();
                    } else {
                        aVar.a(str);
                    }
                } catch (BadParcelableException unused) {
                }
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onFastForward() {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final boolean onMediaButtonEvent(Intent intent) {
                c cVarA = a();
                if (cVarA == null) {
                    return false;
                }
                boolean zB = a.this.b(intent);
                cVarA.a(null);
                return zB || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPause() {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.c();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlay() {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.d();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromMediaId(String str, Bundle bundle) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromSearch(String str, Bundle bundle) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromUri(Uri uri, Bundle bundle) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepare() {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromMediaId(String str, Bundle bundle) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromSearch(String str, Bundle bundle) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromUri(Uri uri, Bundle bundle) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                MediaSessionCompat.a(bundle);
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onRewind() {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSeekTo(long j10) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.e(j10);
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetPlaybackSpeed(float f10) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetRating(Rating rating) {
                float f10;
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                RatingCompat ratingCompat = null;
                if (rating != null) {
                    int iB = RatingCompat.b.b(rating);
                    if (RatingCompat.b.e(rating)) {
                        switch (iB) {
                            case 1:
                                ratingCompat = new RatingCompat(1, RatingCompat.b.d(rating) ? 1.0f : 0.0f);
                                break;
                            case 2:
                                ratingCompat = new RatingCompat(2, RatingCompat.b.f(rating) ? 1.0f : 0.0f);
                                break;
                            case 3:
                            case 4:
                            case 5:
                                float fC = RatingCompat.b.c(rating);
                                if (iB == 3) {
                                    f10 = 3.0f;
                                } else if (iB == 4) {
                                    f10 = 4.0f;
                                } else if (iB == 5) {
                                    f10 = 5.0f;
                                }
                                if (fC >= 0.0f && fC <= f10) {
                                    ratingCompat = new RatingCompat(iB, fC);
                                }
                                break;
                            case 6:
                                float fA = RatingCompat.b.a(rating);
                                if (fA >= 0.0f && fA <= 100.0f) {
                                    ratingCompat = new RatingCompat(6, fA);
                                }
                                break;
                        }
                    } else {
                        switch (iB) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                ratingCompat = new RatingCompat(iB, -1.0f);
                                break;
                        }
                    }
                    ratingCompat.getClass();
                }
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToNext() {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.f();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToPrevious() {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.g();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToQueueItem(long j10) {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.getClass();
                cVarA.a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onStop() {
                c cVarA = a();
                if (cVarA == null) {
                    return;
                }
                a.this.getClass();
                cVarA.a(null);
            }
        }

        public boolean b(Intent intent) {
            return false;
        }

        public void c() {
        }

        public void d() {
        }

        public void f() {
        }

        public void g() {
        }

        public void a(String str) {
        }

        public void e(long j10) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends d {
        @Override // android.support.v4.media.session.MediaSessionCompat.c, android.support.v4.media.session.MediaSessionCompat.b
        public final void a(p449w3.a aVar) {
        }
    }
}
