package android.support.v4.media.session;

import F.C1093a;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p471x5.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MediaControllerCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaControllerImplApi21 f29205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public final ConcurrentHashMap<a, Boolean> f29206b = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static class MediaControllerImplApi21 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaController f29207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f29208b = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f29209c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HashMap<a, a> f29210d = new HashMap<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaSessionCompat.Token f29211e;

        /* JADX INFO: compiled from: MusicApp */
        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public WeakReference<MediaControllerImplApi21> f29212a;

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i10, Bundle bundle) {
                android.support.v4.media.session.b bVar;
                MediaControllerImplApi21 mediaControllerImplApi21 = this.f29212a.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.f29208b) {
                    MediaSessionCompat.Token token = mediaControllerImplApi21.f29211e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i11 = android.support.v4.media.session.b.a.f29276f;
                    if (binder == null) {
                        bVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof android.support.v4.media.session.b)) {
                            android.support.v4.media.session.b.a.C0341a c0341a = new android.support.v4.media.session.b.a.C0341a();
                            c0341a.f29277f = binder;
                            bVar = c0341a;
                        } else {
                            bVar = (android.support.v4.media.session.b) iInterfaceQueryLocalInterface;
                        }
                    }
                    synchronized (token.f29227a) {
                        token.f29229c = bVar;
                    }
                    MediaSessionCompat.Token token2 = mediaControllerImplApi21.f29211e;
                    d dVarA = p471x5.a.a(bundle);
                    synchronized (token2.f29227a) {
                        token2.f29230d = dVarA;
                    }
                    mediaControllerImplApi21.a();
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends a.c {
            @Override // android.support.v4.media.session.a
            public final void P1(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public final void W2(CharSequence charSequence) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public final void Y0() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public final void a1(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public final void n2(Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.a
            public final void p2(ArrayList arrayList) throws RemoteException {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.f29211e = token;
            MediaController mediaController = new MediaController(context, (MediaSession.Token) token.f29228b);
            this.f29207a = mediaController;
            if (token.a() == null) {
                ExtraBinderRequestResultReceiver extraBinderRequestResultReceiver = new ExtraBinderRequestResultReceiver(null);
                extraBinderRequestResultReceiver.f29212a = new WeakReference<>(this);
                mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, extraBinderRequestResultReceiver);
            }
        }

        public final void a() {
            MediaSessionCompat.Token token = this.f29211e;
            if (token.a() == null) {
                return;
            }
            ArrayList<a> arrayList = this.f29209c;
            for (a aVar : arrayList) {
                a aVar2 = new a(aVar);
                this.f29210d.put(aVar, aVar2);
                aVar.f29215c = aVar2;
                try {
                    token.a().X1(aVar2);
                    aVar.d(13, null, null);
                } catch (RemoteException unused) {
                }
            }
            arrayList.clear();
        }

        public final void b(a aVar) {
            this.f29207a.unregisterCallback(aVar.f29213a);
            synchronized (this.f29208b) {
                if (this.f29211e.a() != null) {
                    try {
                        a aVarRemove = this.f29210d.remove(aVar);
                        if (aVarRemove != null) {
                            aVar.f29215c = null;
                            this.f29211e.a().w2(aVarRemove);
                        }
                    } catch (RemoteException unused) {
                    }
                } else {
                    this.f29209c.remove(aVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends MediaControllerImplApi21 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
    }

    public MediaControllerCompat(Context context, MediaSessionCompat mediaSessionCompat) {
        if (mediaSessionCompat == null) {
            throw new IllegalArgumentException("session must not be null");
        }
        this.f29205a = new b(context, mediaSessionCompat.f29221a.f29238b);
    }

    public static MediaControllerCompat a(Activity activity) {
        Object tag = activity.getWindow().getDecorView().getTag(R.id.media_controller_compat_view_tag);
        if (tag instanceof MediaControllerCompat) {
            return (MediaControllerCompat) tag;
        }
        MediaController mediaController = activity.getMediaController();
        if (mediaController == null) {
            return null;
        }
        MediaSession.Token sessionToken = mediaController.getSessionToken();
        return new MediaControllerCompat(activity, sessionToken != null ? new MediaSessionCompat.Token(sessionToken, null) : null);
    }

    public final MediaMetadataCompat b() {
        MediaMetadata metadata = this.f29205a.f29207a.getMetadata();
        if (metadata == null) {
            return null;
        }
        C1093a<String, Integer> c1093a = MediaMetadataCompat.f29195d;
        Parcel parcelObtain = Parcel.obtain();
        metadata.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        mediaMetadataCompatCreateFromParcel.f29200b = metadata;
        return mediaMetadataCompatCreateFromParcel;
    }

    public final PlaybackStateCompat c() {
        MediaControllerImplApi21 mediaControllerImplApi21 = this.f29205a;
        MediaSessionCompat.Token token = mediaControllerImplApi21.f29211e;
        if (token.a() != null) {
            try {
                return token.a().getPlaybackState();
            } catch (RemoteException unused) {
            }
        }
        PlaybackState playbackState = mediaControllerImplApi21.f29207a.getPlaybackState();
        if (playbackState != null) {
            return PlaybackStateCompat.a(playbackState);
        }
        return null;
    }

    public final void d(a aVar, Handler handler) {
        if (aVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (this.f29206b.putIfAbsent(aVar, Boolean.TRUE) != null) {
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        aVar.e(handler);
        MediaControllerImplApi21 mediaControllerImplApi21 = this.f29205a;
        mediaControllerImplApi21.f29207a.registerCallback(aVar.f29213a, handler);
        synchronized (mediaControllerImplApi21.f29208b) {
            if (mediaControllerImplApi21.f29211e.a() != null) {
                MediaControllerImplApi21.a aVar2 = new MediaControllerImplApi21.a(aVar);
                mediaControllerImplApi21.f29210d.put(aVar, aVar2);
                aVar.f29215c = aVar2;
                try {
                    mediaControllerImplApi21.f29211e.a().X1(aVar2);
                    aVar.d(13, null, null);
                } catch (RemoteException unused) {
                }
            } else {
                aVar.f29215c = null;
                mediaControllerImplApi21.f29209c.add(aVar);
            }
        }
    }

    public final void e(a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (this.f29206b.remove(aVar) == null) {
            return;
        }
        try {
            this.f29205a.b(aVar);
        } finally {
            aVar.e(null);
        }
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) {
        if (token != null) {
            this.f29205a = new MediaControllerImplApi21(context, token);
            return;
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0337a f29213a = new C0337a(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f29214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MediaControllerImplApi21.a f29215c;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0337a extends MediaController.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final WeakReference<a> f29216a;

            public C0337a(a aVar) {
                this.f29216a = new WeakReference<>(aVar);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                if (this.f29216a.get() != null) {
                    playbackInfo.getPlaybackType();
                    playbackInfo.getAudioAttributes();
                    playbackInfo.getVolumeControl();
                    playbackInfo.getMaxVolume();
                    playbackInfo.getCurrentVolume();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.a(bundle);
                this.f29216a.get();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
                a aVar = this.f29216a.get();
                if (aVar != null) {
                    C1093a<String, Integer> c1093a = MediaMetadataCompat.f29195d;
                    if (mediaMetadata != null) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaMetadata.writeToParcel(parcelObtain, 0);
                        parcelObtain.setDataPosition(0);
                        mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        mediaMetadataCompatCreateFromParcel.f29200b = mediaMetadata;
                    } else {
                        mediaMetadataCompatCreateFromParcel = null;
                    }
                    aVar.a(mediaMetadataCompatCreateFromParcel);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                a aVar = this.f29216a.get();
                if (aVar == null || aVar.f29215c != null) {
                    return;
                }
                aVar.b(PlaybackStateCompat.a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueChanged(List<MediaSession.QueueItem> list) {
                MediaSessionCompat.QueueItem queueItem;
                if (this.f29216a.get() == null || list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(list.size());
                for (MediaSession.QueueItem queueItem2 : list) {
                    if (queueItem2 != null) {
                        MediaSession.QueueItem queueItem3 = queueItem2;
                        queueItem = new MediaSessionCompat.QueueItem(MediaDescriptionCompat.a(MediaSessionCompat.QueueItem.b.b(queueItem3)), MediaSessionCompat.QueueItem.b.c(queueItem3));
                    } else {
                        queueItem = null;
                    }
                    arrayList.add(queueItem);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueTitleChanged(CharSequence charSequence) {
                this.f29216a.get();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                a aVar = this.f29216a.get();
                if (aVar != null) {
                    aVar.c();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                this.f29216a.get();
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b extends Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f29217a;

            public b(Looper looper) {
                super(looper);
                this.f29217a = false;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (this.f29217a) {
                    int i10 = message.what;
                    a aVar = a.this;
                    switch (i10) {
                        case 1:
                            MediaSessionCompat.a(message.getData());
                            aVar.getClass();
                            break;
                        case 2:
                            aVar.b((PlaybackStateCompat) message.obj);
                            break;
                        case 3:
                            aVar.a((MediaMetadataCompat) message.obj);
                            break;
                        case 4:
                            aVar.getClass();
                            break;
                        case 5:
                            aVar.getClass();
                            break;
                        case 6:
                            aVar.getClass();
                            break;
                        case 7:
                            MediaSessionCompat.a((Bundle) message.obj);
                            aVar.getClass();
                            break;
                        case 8:
                            aVar.c();
                            break;
                        case 9:
                            ((Integer) message.obj).getClass();
                            aVar.getClass();
                            break;
                        case 11:
                            ((Boolean) message.obj).getClass();
                            aVar.getClass();
                            break;
                        case 12:
                            ((Integer) message.obj).getClass();
                            aVar.getClass();
                            break;
                        case 13:
                            aVar.getClass();
                            break;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class c extends android.support.v4.media.session.a.AbstractBinderC0339a {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final WeakReference<a> f29219g;

            public c(a aVar) {
                attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
                this.f29219g = new WeakReference<>(aVar);
            }

            @Override // android.support.v4.media.session.a
            public final void I3(PlaybackStateCompat playbackStateCompat) throws RemoteException {
                a aVar = this.f29219g.get();
                if (aVar != null) {
                    aVar.d(2, playbackStateCompat, null);
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            d(8, null, null);
        }

        public final void d(int i10, Object obj, Bundle bundle) {
            b bVar = this.f29214b;
            if (bVar != null) {
                Message messageObtainMessage = bVar.obtainMessage(i10, obj);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        }

        public final void e(Handler handler) {
            if (handler != null) {
                b bVar = new b(handler.getLooper());
                this.f29214b = bVar;
                bVar.f29217a = true;
            } else {
                b bVar2 = this.f29214b;
                if (bVar2 != null) {
                    bVar2.f29217a = false;
                    bVar2.removeCallbacksAndMessages(null);
                    this.f29214b = null;
                }
            }
        }

        public void c() {
        }

        public void a(MediaMetadataCompat mediaMetadataCompat) {
        }

        public void b(PlaybackStateCompat playbackStateCompat) {
        }
    }
}
