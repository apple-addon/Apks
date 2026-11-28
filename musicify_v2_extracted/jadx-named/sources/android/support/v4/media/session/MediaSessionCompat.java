package android.support.v4.media.session;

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
import p118F9.C1365k;
import p923w3.C24291a;
import p946x5.C24910a;
import p946x5.InterfaceC24913d;
import p966y3.C25284a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSessionCompat {

    /* JADX INFO: renamed from: d */
    public static int f29636d;

    /* JADX INFO: renamed from: a */
    public final C8580f f29637a;

    /* JADX INFO: renamed from: b */
    public final MediaControllerCompat f29638b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<InterfaceC8581g> f29639c = new ArrayList<>();

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new C8573a();

        /* JADX INFO: renamed from: a */
        public ResultReceiver f29642a;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a */
        /* JADX INFO: compiled from: MusicApp */
        public class C8573a implements Parcelable.Creator<ResultReceiverWrapper> {
            @Override // android.os.Parcelable.Creator
            public final ResultReceiverWrapper createFromParcel(Parcel parcel) {
                ResultReceiverWrapper resultReceiverWrapper = new ResultReceiverWrapper();
                resultReceiverWrapper.f29642a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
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
            this.f29642a.writeToParcel(parcel, i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new C8574a();

        /* JADX INFO: renamed from: b */
        public final Object f29644b;

        /* JADX INFO: renamed from: c */
        public InterfaceC8589b f29645c;

        /* JADX INFO: renamed from: a */
        public final Object f29643a = new Object();

        /* JADX INFO: renamed from: d */
        public InterfaceC24913d f29646d = null;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$Token$a */
        /* JADX INFO: compiled from: MusicApp */
        public class C8574a implements Parcelable.Creator<Token> {
            @Override // android.os.Parcelable.Creator
            public final Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null), null);
            }

            @Override // android.os.Parcelable.Creator
            public final Token[] newArray(int i10) {
                return new Token[i10];
            }
        }

        public Token(Object obj, C8577c.a aVar) {
            this.f29644b = obj;
            this.f29645c = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC8589b m11112a() {
            InterfaceC8589b interfaceC8589b;
            synchronized (this.f29643a) {
                interfaceC8589b = this.f29645c;
            }
            return interfaceC8589b;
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
            Object obj2 = this.f29644b;
            if (obj2 == null) {
                return token.f29644b == null;
            }
            Object obj3 = token.f29644b;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public final int hashCode() {
            Object obj = this.f29644b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable((Parcelable) this.f29644b, i10);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8576b {
        /* JADX INFO: renamed from: a */
        void mo11121a(C24291a c24291a);

        AbstractC8575a getCallback();
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8578d extends C8577c {
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8580f extends C8579e {
        @Override // android.support.v4.media.session.MediaSessionCompat.C8577c
        /* JADX INFO: renamed from: b */
        public final MediaSession mo11122b(Context context) {
            return new MediaSession(context, "CastMediaSession", null);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8581g {
        /* JADX INFO: renamed from: a */
        void m11159a();
    }

    public MediaSessionCompat(Context context, ComponentName componentName, PendingIntent pendingIntent) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty("CastMediaSession")) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null) {
            int i10 = C25284a.f86709a;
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
        C8580f c8580f = new C8580f(context);
        this.f29637a = c8580f;
        m11107c(new C8590c(), new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()));
        c8580f.f29653a.setMediaButtonReceiver(pendingIntent);
        this.f29638b = new MediaControllerCompat(context, this);
        if (f29636d == 0) {
            f29636d = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m11105a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11106b(boolean z10) {
        this.f29637a.f29653a.setActive(z10);
        Iterator<InterfaceC8581g> it = this.f29639c.iterator();
        while (it.hasNext()) {
            it.next().m11159a();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11107c(AbstractC8575a abstractC8575a, Handler handler) {
        C8580f c8580f = this.f29637a;
        if (abstractC8575a == null) {
            c8580f.m11123c(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        c8580f.m11123c(abstractC8575a, handler);
    }

    /* JADX INFO: renamed from: d */
    public final void m11108d(MediaMetadataCompat mediaMetadataCompat) {
        C8580f c8580f = this.f29637a;
        c8580f.f29659g = mediaMetadataCompat;
        if (mediaMetadataCompat.f29616b == null) {
            Parcel parcelObtain = Parcel.obtain();
            mediaMetadataCompat.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            mediaMetadataCompat.f29616b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
        }
        c8580f.f29653a.setMetadata(mediaMetadataCompat.f29616b);
    }

    /* JADX INFO: compiled from: MusicApp */
    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new C8571a();

        /* JADX INFO: renamed from: a */
        public final MediaDescriptionCompat f29640a;

        /* JADX INFO: renamed from: b */
        public final long f29641b;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$a */
        /* JADX INFO: compiled from: MusicApp */
        public class C8571a implements Parcelable.Creator<QueueItem> {
            @Override // android.os.Parcelable.Creator
            public final QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final QueueItem[] newArray(int i10) {
                return new QueueItem[i10];
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$b */
        /* JADX INFO: compiled from: MusicApp */
        public static class C8572b {
            /* JADX INFO: renamed from: a */
            public static MediaSession.QueueItem m11109a(MediaDescription mediaDescription, long j10) {
                return new MediaSession.QueueItem(mediaDescription, j10);
            }

            /* JADX INFO: renamed from: b */
            public static MediaDescription m11110b(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            /* JADX INFO: renamed from: c */
            public static long m11111c(MediaSession.QueueItem queueItem) {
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
            this.f29640a = mediaDescriptionCompat;
            this.f29641b = j10;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MediaSession.QueueItem {Description=");
            sb2.append(this.f29640a);
            sb2.append(", Id=");
            return C1365k.m2298b(this.f29641b, " }", sb2);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            this.f29640a.writeToParcel(parcel, i10);
            parcel.writeLong(this.f29641b);
        }

        public QueueItem(Parcel parcel) {
            this.f29640a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f29641b = parcel.readLong();
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8577c implements InterfaceC8576b {

        /* JADX INFO: renamed from: a */
        public final MediaSession f29653a;

        /* JADX INFO: renamed from: b */
        public final Token f29654b;

        /* JADX INFO: renamed from: c */
        public final Object f29655c = new Object();

        /* JADX INFO: renamed from: d */
        public boolean f29656d = false;

        /* JADX INFO: renamed from: e */
        public final RemoteCallbackList<InterfaceC8588a> f29657e = new RemoteCallbackList<>();

        /* JADX INFO: renamed from: f */
        public PlaybackStateCompat f29658f;

        /* JADX INFO: renamed from: g */
        public MediaMetadataCompat f29659g;

        /* JADX INFO: renamed from: h */
        public AbstractC8575a f29660h;

        public C8577c(Context context) {
            MediaSession mediaSessionMo11122b = mo11122b(context);
            this.f29653a = mediaSessionMo11122b;
            this.f29654b = new Token(mediaSessionMo11122b.getSessionToken(), new a((C8578d) this));
            mediaSessionMo11122b.setFlags(3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC8576b
        /* JADX INFO: renamed from: a */
        public void mo11121a(C24291a c24291a) {
            synchronized (this.f29655c) {
            }
        }

        /* JADX INFO: renamed from: b */
        public MediaSession mo11122b(Context context) {
            return new MediaSession(context, "CastMediaSession");
        }

        /* JADX INFO: renamed from: c */
        public final void m11123c(AbstractC8575a abstractC8575a, Handler handler) {
            synchronized (this.f29655c) {
                this.f29660h = abstractC8575a;
                this.f29653a.setCallback(abstractC8575a == null ? null : abstractC8575a.f29648b, handler);
                if (abstractC8575a != null) {
                    synchronized (abstractC8575a.f29647a) {
                        try {
                            abstractC8575a.f29649c = new WeakReference<>(this);
                            AbstractC8575a.a aVar = abstractC8575a.f29650d;
                            AbstractC8575a.a aVar2 = null;
                            if (aVar != null) {
                                aVar.removeCallbacksAndMessages(null);
                            }
                            if (handler != null) {
                                aVar2 = abstractC8575a.new a(handler.getLooper());
                            }
                            abstractC8575a.f29650d = aVar2;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.InterfaceC8576b
        public final AbstractC8575a getCallback() {
            AbstractC8575a abstractC8575a;
            synchronized (this.f29655c) {
                abstractC8575a = this.f29660h;
            }
            return abstractC8575a;
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends InterfaceC8589b.a {

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C8578d f29661g;

            public a(C8578d c8578d) {
                this.f29661g = c8578d;
                attachInterface(this, "android.support.v4.media.session.IMediaSession");
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: D */
            public final long mo11124D() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: D2 */
            public final void mo11125D2(int i10, int i11) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: F2 */
            public final void mo11126F2() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: K */
            public final void mo11127K(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: N */
            public final void mo11128N(Uri uri, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: S0 */
            public final boolean mo11129S0(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: X0 */
            public final void mo11130X0(RatingCompat ratingCompat, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: X1 */
            public final void mo11131X1(InterfaceC8588a interfaceC8588a) {
                if (this.f29661g.f29656d) {
                    return;
                }
                this.f29661g.f29657e.register(interfaceC8588a, new C24291a("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
                synchronized (this.f29661g.f29655c) {
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: Z */
            public final PendingIntent mo11132Z() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: Z0 */
            public final void mo11133Z0(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: a3 */
            public final void mo11134a3(boolean z10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: b2 */
            public final void mo11135b2(RatingCompat ratingCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: f2 */
            public final void mo11137f2(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: g2 */
            public final boolean mo11138g2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final MediaMetadataCompat getMetadata() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final PlaybackStateCompat getPlaybackState() {
                long j10;
                C8578d c8578d = this.f29661g;
                PlaybackStateCompat playbackStateCompat = c8578d.f29658f;
                MediaMetadataCompat mediaMetadataCompat = c8578d.f29659g;
                if (playbackStateCompat == null) {
                    return playbackStateCompat;
                }
                long j11 = playbackStateCompat.f29668b;
                long j12 = -1;
                if (j11 == -1) {
                    return playbackStateCompat;
                }
                int i10 = playbackStateCompat.f29667a;
                if (i10 != 3 && i10 != 4 && i10 != 5) {
                    return playbackStateCompat;
                }
                long j13 = playbackStateCompat.f29674h;
                if (j13 <= 0) {
                    return playbackStateCompat;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j14 = ((long) (playbackStateCompat.f29670d * (jElapsedRealtime - j13))) + j11;
                if (mediaMetadataCompat != null) {
                    Bundle bundle = mediaMetadataCompat.f29615a;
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
                ArrayList arrayList2 = playbackStateCompat.f29675j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                return new PlaybackStateCompat(playbackStateCompat.f29667a, j10, playbackStateCompat.f29669c, playbackStateCompat.f29670d, playbackStateCompat.f29671e, playbackStateCompat.f29672f, playbackStateCompat.f29673g, jElapsedRealtime, arrayList, playbackStateCompat.f29676k, playbackStateCompat.f29677l);
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final String getTag() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: h2 */
            public final void mo11139h2(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: i1 */
            public final void mo11140i1(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: j */
            public final void mo11141j(float f10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: j2 */
            public final void mo11142j2(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void next() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: o1 */
            public final void mo11143o1(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void pause() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void play() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void prepare() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void previous() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: q0 */
            public final void mo11144q0(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: q2 */
            public final void mo11145q2(int i10, int i11) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: r0 */
            public final Bundle mo11148r0() {
                return null;
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void seekTo(long j10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void setRepeatMode(int i10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void setShuffleMode(int i10) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void stop() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: t */
            public final void mo11149t() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: u */
            public final Bundle mo11150u() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: u0 */
            public final void mo11151u0(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: v */
            public final String mo11152v() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: v0 */
            public final void mo11153v0(String str, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: v2 */
            public final CharSequence mo11154v2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: v3 */
            public final ParcelableVolumeInfo mo11155v3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: w2 */
            public final void mo11156w2(InterfaceC8588a interfaceC8588a) {
                this.f29661g.f29657e.unregister(interfaceC8588a);
                Binder.getCallingPid();
                Binder.getCallingUid();
                synchronized (this.f29661g.f29655c) {
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: x1 */
            public final void mo11157x1(long j10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: z0 */
            public final void mo11158z0(Uri uri, Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: c0 */
            public final void mo11136c0() {
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void getRepeatMode() {
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void getShuffleMode() {
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: q3 */
            public final void mo11146q3() {
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: r */
            public final void mo11147r() {
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC8575a {

        /* JADX INFO: renamed from: a */
        public final Object f29647a = new Object();

        /* JADX INFO: renamed from: b */
        public final b f29648b = new b();

        /* JADX INFO: renamed from: c */
        public WeakReference<InterfaceC8576b> f29649c = new WeakReference<>(null);

        /* JADX INFO: renamed from: d */
        public a f29650d;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends Handler {
            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                InterfaceC8576b interfaceC8576b;
                AbstractC8575a abstractC8575a;
                a aVar;
                if (message.what == 1) {
                    synchronized (AbstractC8575a.this.f29647a) {
                        interfaceC8576b = AbstractC8575a.this.f29649c.get();
                        abstractC8575a = AbstractC8575a.this;
                        aVar = abstractC8575a.f29650d;
                    }
                    if (interfaceC8576b == null || abstractC8575a != interfaceC8576b.getCallback() || aVar == null) {
                        return;
                    }
                    interfaceC8576b.mo11121a((C24291a) message.obj);
                    AbstractC8575a.this.getClass();
                    interfaceC8576b.mo11121a(null);
                }
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b extends MediaSession.Callback {
            public b() {
            }

            /* JADX INFO: renamed from: a */
            public final C8577c m11120a() {
                C8577c c8577c;
                synchronized (AbstractC8575a.this.f29647a) {
                    c8577c = (C8577c) AbstractC8575a.this.f29649c.get();
                }
                if (c8577c == null || AbstractC8575a.this != c8577c.getCallback()) {
                    return null;
                }
                return c8577c;
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                InterfaceC24913d interfaceC24913d;
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                MediaSessionCompat.m11105a(bundle);
                try {
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        Bundle bundle2 = new Bundle();
                        Token token = c8577cM11120a.f29654b;
                        InterfaceC8589b interfaceC8589bM11112a = token.m11112a();
                        bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", interfaceC8589bM11112a == null ? null : interfaceC8589bM11112a.asBinder());
                        synchronized (token.f29643a) {
                            interfaceC24913d = token.f29646d;
                        }
                        C24910a.m31080b(bundle2, interfaceC24913d);
                        resultReceiver.send(0, bundle2);
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        AbstractC8575a abstractC8575a = AbstractC8575a.this;
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        AbstractC8575a abstractC8575a2 = AbstractC8575a.this;
                        bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                        abstractC8575a2.getClass();
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        AbstractC8575a abstractC8575a3 = AbstractC8575a.this;
                        abstractC8575a3.getClass();
                    } else if (!str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        AbstractC8575a.this.getClass();
                    }
                } catch (BadParcelableException unused) {
                }
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCustomAction(String str, Bundle bundle) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                MediaSessionCompat.m11105a(bundle);
                try {
                    boolean zEquals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
                    AbstractC8575a abstractC8575a = AbstractC8575a.this;
                    if (zEquals) {
                        MediaSessionCompat.m11105a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                        bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                        MediaSessionCompat.m11105a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                        bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                        MediaSessionCompat.m11105a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                        MediaSessionCompat.m11105a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                        bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                        bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE");
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                        bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE");
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                        MediaSessionCompat.m11105a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        abstractC8575a.getClass();
                    } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                        bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                        abstractC8575a.getClass();
                    } else {
                        abstractC8575a.mo11113a(str);
                    }
                } catch (BadParcelableException unused) {
                }
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onFastForward() {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final boolean onMediaButtonEvent(Intent intent) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return false;
                }
                boolean zMo11114b = AbstractC8575a.this.mo11114b(intent);
                c8577cM11120a.mo11121a(null);
                return zMo11114b || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPause() {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.mo11115c();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlay() {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.mo11116d();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromMediaId(String str, Bundle bundle) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                MediaSessionCompat.m11105a(bundle);
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromSearch(String str, Bundle bundle) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                MediaSessionCompat.m11105a(bundle);
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromUri(Uri uri, Bundle bundle) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                MediaSessionCompat.m11105a(bundle);
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepare() {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromMediaId(String str, Bundle bundle) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                MediaSessionCompat.m11105a(bundle);
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromSearch(String str, Bundle bundle) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                MediaSessionCompat.m11105a(bundle);
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromUri(Uri uri, Bundle bundle) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                MediaSessionCompat.m11105a(bundle);
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onRewind() {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSeekTo(long j10) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.mo11117e(j10);
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetPlaybackSpeed(float f10) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetRating(Rating rating) {
                float f10;
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                RatingCompat ratingCompat = null;
                if (rating != null) {
                    int iM11076b = RatingCompat.C8566b.m11076b(rating);
                    if (RatingCompat.C8566b.m11079e(rating)) {
                        switch (iM11076b) {
                            case 1:
                                ratingCompat = new RatingCompat(1, RatingCompat.C8566b.m11078d(rating) ? 1.0f : 0.0f);
                                break;
                            case 2:
                                ratingCompat = new RatingCompat(2, RatingCompat.C8566b.m11080f(rating) ? 1.0f : 0.0f);
                                break;
                            case 3:
                            case 4:
                            case 5:
                                float fM11077c = RatingCompat.C8566b.m11077c(rating);
                                if (iM11076b == 3) {
                                    f10 = 3.0f;
                                } else if (iM11076b == 4) {
                                    f10 = 4.0f;
                                } else if (iM11076b == 5) {
                                    f10 = 5.0f;
                                }
                                if (fM11077c >= 0.0f && fM11077c <= f10) {
                                    ratingCompat = new RatingCompat(iM11076b, fM11077c);
                                }
                                break;
                            case 6:
                                float fM11075a = RatingCompat.C8566b.m11075a(rating);
                                if (fM11075a >= 0.0f && fM11075a <= 100.0f) {
                                    ratingCompat = new RatingCompat(6, fM11075a);
                                }
                                break;
                        }
                    } else {
                        switch (iM11076b) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                ratingCompat = new RatingCompat(iM11076b, -1.0f);
                                break;
                        }
                    }
                    ratingCompat.getClass();
                }
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToNext() {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.mo11118f();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToPrevious() {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.mo11119g();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToQueueItem(long j10) {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onStop() {
                C8577c c8577cM11120a = m11120a();
                if (c8577cM11120a == null) {
                    return;
                }
                AbstractC8575a.this.getClass();
                c8577cM11120a.mo11121a(null);
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean mo11114b(Intent intent) {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void mo11115c() {
        }

        /* JADX INFO: renamed from: d */
        public void mo11116d() {
        }

        /* JADX INFO: renamed from: f */
        public void mo11118f() {
        }

        /* JADX INFO: renamed from: g */
        public void mo11119g() {
        }

        /* JADX INFO: renamed from: a */
        public void mo11113a(String str) {
        }

        /* JADX INFO: renamed from: e */
        public void mo11117e(long j10) {
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaSessionCompat$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8579e extends C8578d {
        @Override // android.support.v4.media.session.MediaSessionCompat.C8577c, android.support.v4.media.session.MediaSessionCompat.InterfaceC8576b
        /* JADX INFO: renamed from: a */
        public final void mo11121a(C24291a c24291a) {
        }
    }
}
