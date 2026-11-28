package android.support.v4.media.session;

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
import p108F.C1199a;
import p946x5.C24910a;
import p946x5.InterfaceC24913d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MediaControllerCompat {

    /* JADX INFO: renamed from: a */
    public final MediaControllerImplApi21 f29621a;

    /* JADX INFO: renamed from: b */
    @SuppressLint({"BanConcurrentHashMap"})
    public final ConcurrentHashMap<AbstractC8568a, Boolean> f29622b = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static class MediaControllerImplApi21 {

        /* JADX INFO: renamed from: a */
        public final MediaController f29623a;

        /* JADX INFO: renamed from: b */
        public final Object f29624b = new Object();

        /* JADX INFO: renamed from: c */
        public final ArrayList f29625c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public final HashMap<AbstractC8568a, BinderC8567a> f29626d = new HashMap<>();

        /* JADX INFO: renamed from: e */
        public final MediaSessionCompat.Token f29627e;

        /* JADX INFO: compiled from: MusicApp */
        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {

            /* JADX INFO: renamed from: a */
            public WeakReference<MediaControllerImplApi21> f29628a;

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i10, Bundle bundle) {
                InterfaceC8589b interfaceC8589b;
                MediaControllerImplApi21 mediaControllerImplApi21 = this.f29628a.get();
                if (mediaControllerImplApi21 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi21.f29624b) {
                    MediaSessionCompat.Token token = mediaControllerImplApi21.f29627e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i11 = InterfaceC8589b.a.f29693f;
                    if (binder == null) {
                        interfaceC8589b = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC8589b)) {
                            InterfaceC8589b.a.C26086a c26086a = new InterfaceC8589b.a.C26086a();
                            c26086a.f29694f = binder;
                            interfaceC8589b = c26086a;
                        } else {
                            interfaceC8589b = (InterfaceC8589b) iInterfaceQueryLocalInterface;
                        }
                    }
                    synchronized (token.f29643a) {
                        token.f29645c = interfaceC8589b;
                    }
                    MediaSessionCompat.Token token2 = mediaControllerImplApi21.f29627e;
                    InterfaceC24913d interfaceC24913dM31079a = C24910a.m31079a(bundle);
                    synchronized (token2.f29643a) {
                        token2.f29646d = interfaceC24913dM31079a;
                    }
                    mediaControllerImplApi21.m11091a();
                }
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class BinderC8567a extends AbstractC8568a.c {
            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: P1 */
            public final void mo11093P1(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: W2 */
            public final void mo11094W2(CharSequence charSequence) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: Y0 */
            public final void mo11095Y0() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: a1 */
            public final void mo11096a1(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: n2 */
            public final void mo11097n2(Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: p2 */
            public final void mo11098p2(ArrayList arrayList) throws RemoteException {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) {
            this.f29627e = token;
            MediaController mediaController = new MediaController(context, (MediaSession.Token) token.f29644b);
            this.f29623a = mediaController;
            if (token.m11112a() == null) {
                ExtraBinderRequestResultReceiver extraBinderRequestResultReceiver = new ExtraBinderRequestResultReceiver(null);
                extraBinderRequestResultReceiver.f29628a = new WeakReference<>(this);
                mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, extraBinderRequestResultReceiver);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m11091a() {
            MediaSessionCompat.Token token = this.f29627e;
            if (token.m11112a() == null) {
                return;
            }
            ArrayList<AbstractC8568a> arrayList = this.f29625c;
            for (AbstractC8568a abstractC8568a : arrayList) {
                BinderC8567a binderC8567a = new BinderC8567a(abstractC8568a);
                this.f29626d.put(abstractC8568a, binderC8567a);
                abstractC8568a.f29631c = binderC8567a;
                try {
                    token.m11112a().mo11131X1(binderC8567a);
                    abstractC8568a.m11102d(13, null, null);
                } catch (RemoteException unused) {
                }
            }
            arrayList.clear();
        }

        /* JADX INFO: renamed from: b */
        public final void m11092b(AbstractC8568a abstractC8568a) {
            this.f29623a.unregisterCallback(abstractC8568a.f29629a);
            synchronized (this.f29624b) {
                if (this.f29627e.m11112a() != null) {
                    try {
                        BinderC8567a binderC8567aRemove = this.f29626d.remove(abstractC8568a);
                        if (binderC8567aRemove != null) {
                            abstractC8568a.f29631c = null;
                            this.f29627e.m11112a().mo11156w2(binderC8567aRemove);
                        }
                    } catch (RemoteException unused) {
                    }
                } else {
                    this.f29625c.remove(abstractC8568a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8569b extends MediaControllerImplApi21 {
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8570c {
    }

    public MediaControllerCompat(Context context, MediaSessionCompat mediaSessionCompat) {
        if (mediaSessionCompat == null) {
            throw new IllegalArgumentException("session must not be null");
        }
        this.f29621a = new C8569b(context, mediaSessionCompat.f29637a.f29654b);
    }

    /* JADX INFO: renamed from: a */
    public static MediaControllerCompat m11086a(Activity activity) {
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

    /* JADX INFO: renamed from: b */
    public final MediaMetadataCompat m11087b() {
        MediaMetadata metadata = this.f29621a.f29623a.getMetadata();
        if (metadata == null) {
            return null;
        }
        C1199a<String, Integer> c1199a = MediaMetadataCompat.f29611d;
        Parcel parcelObtain = Parcel.obtain();
        metadata.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        mediaMetadataCompatCreateFromParcel.f29616b = metadata;
        return mediaMetadataCompatCreateFromParcel;
    }

    /* JADX INFO: renamed from: c */
    public final PlaybackStateCompat m11088c() {
        MediaControllerImplApi21 mediaControllerImplApi21 = this.f29621a;
        MediaSessionCompat.Token token = mediaControllerImplApi21.f29627e;
        if (token.m11112a() != null) {
            try {
                return token.m11112a().getPlaybackState();
            } catch (RemoteException unused) {
            }
        }
        PlaybackState playbackState = mediaControllerImplApi21.f29623a.getPlaybackState();
        if (playbackState != null) {
            return PlaybackStateCompat.m11160a(playbackState);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m11089d(AbstractC8568a abstractC8568a, Handler handler) {
        if (abstractC8568a == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (this.f29622b.putIfAbsent(abstractC8568a, Boolean.TRUE) != null) {
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        abstractC8568a.m11103e(handler);
        MediaControllerImplApi21 mediaControllerImplApi21 = this.f29621a;
        mediaControllerImplApi21.f29623a.registerCallback(abstractC8568a.f29629a, handler);
        synchronized (mediaControllerImplApi21.f29624b) {
            if (mediaControllerImplApi21.f29627e.m11112a() != null) {
                MediaControllerImplApi21.BinderC8567a binderC8567a = new MediaControllerImplApi21.BinderC8567a(abstractC8568a);
                mediaControllerImplApi21.f29626d.put(abstractC8568a, binderC8567a);
                abstractC8568a.f29631c = binderC8567a;
                try {
                    mediaControllerImplApi21.f29627e.m11112a().mo11131X1(binderC8567a);
                    abstractC8568a.m11102d(13, null, null);
                } catch (RemoteException unused) {
                }
            } else {
                abstractC8568a.f29631c = null;
                mediaControllerImplApi21.f29625c.add(abstractC8568a);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11090e(AbstractC8568a abstractC8568a) {
        if (abstractC8568a == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (this.f29622b.remove(abstractC8568a) == null) {
            return;
        }
        try {
            this.f29621a.m11092b(abstractC8568a);
        } finally {
            abstractC8568a.m11103e(null);
        }
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) {
        if (token != null) {
            this.f29621a = new MediaControllerImplApi21(context, token);
            return;
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC8568a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a */
        public final a f29629a = new a(this);

        /* JADX INFO: renamed from: b */
        public b f29630b;

        /* JADX INFO: renamed from: c */
        public MediaControllerImplApi21.BinderC8567a f29631c;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends MediaController.Callback {

            /* JADX INFO: renamed from: a */
            public final WeakReference<AbstractC8568a> f29632a;

            public a(AbstractC8568a abstractC8568a) {
                this.f29632a = new WeakReference<>(abstractC8568a);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                if (this.f29632a.get() != null) {
                    playbackInfo.getPlaybackType();
                    playbackInfo.getAudioAttributes();
                    playbackInfo.getVolumeControl();
                    playbackInfo.getMaxVolume();
                    playbackInfo.getCurrentVolume();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onExtrasChanged(Bundle bundle) {
                MediaSessionCompat.m11105a(bundle);
                this.f29632a.get();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
                AbstractC8568a abstractC8568a = this.f29632a.get();
                if (abstractC8568a != null) {
                    C1199a<String, Integer> c1199a = MediaMetadataCompat.f29611d;
                    if (mediaMetadata != null) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaMetadata.writeToParcel(parcelObtain, 0);
                        parcelObtain.setDataPosition(0);
                        mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        mediaMetadataCompatCreateFromParcel.f29616b = mediaMetadata;
                    } else {
                        mediaMetadataCompatCreateFromParcel = null;
                    }
                    abstractC8568a.mo11099a(mediaMetadataCompatCreateFromParcel);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                AbstractC8568a abstractC8568a = this.f29632a.get();
                if (abstractC8568a == null || abstractC8568a.f29631c != null) {
                    return;
                }
                abstractC8568a.mo11100b(PlaybackStateCompat.m11160a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueChanged(List<MediaSession.QueueItem> list) {
                MediaSessionCompat.QueueItem queueItem;
                if (this.f29632a.get() == null || list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(list.size());
                for (MediaSession.QueueItem queueItem2 : list) {
                    if (queueItem2 != null) {
                        MediaSession.QueueItem queueItem3 = queueItem2;
                        queueItem = new MediaSessionCompat.QueueItem(MediaDescriptionCompat.m11054a(MediaSessionCompat.QueueItem.C8572b.m11110b(queueItem3)), MediaSessionCompat.QueueItem.C8572b.m11111c(queueItem3));
                    } else {
                        queueItem = null;
                    }
                    arrayList.add(queueItem);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueTitleChanged(CharSequence charSequence) {
                this.f29632a.get();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                AbstractC8568a abstractC8568a = this.f29632a.get();
                if (abstractC8568a != null) {
                    abstractC8568a.mo11101c();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionEvent(String str, Bundle bundle) {
                MediaSessionCompat.m11105a(bundle);
                this.f29632a.get();
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b extends Handler {

            /* JADX INFO: renamed from: a */
            public boolean f29633a;

            public b(Looper looper) {
                super(looper);
                this.f29633a = false;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (this.f29633a) {
                    int i10 = message.what;
                    AbstractC8568a abstractC8568a = AbstractC8568a.this;
                    switch (i10) {
                        case 1:
                            MediaSessionCompat.m11105a(message.getData());
                            abstractC8568a.getClass();
                            break;
                        case 2:
                            abstractC8568a.mo11100b((PlaybackStateCompat) message.obj);
                            break;
                        case 3:
                            abstractC8568a.mo11099a((MediaMetadataCompat) message.obj);
                            break;
                        case 4:
                            abstractC8568a.getClass();
                            break;
                        case 5:
                            abstractC8568a.getClass();
                            break;
                        case 6:
                            abstractC8568a.getClass();
                            break;
                        case 7:
                            MediaSessionCompat.m11105a((Bundle) message.obj);
                            abstractC8568a.getClass();
                            break;
                        case 8:
                            abstractC8568a.mo11101c();
                            break;
                        case 9:
                            ((Integer) message.obj).getClass();
                            abstractC8568a.getClass();
                            break;
                        case 11:
                            ((Boolean) message.obj).getClass();
                            abstractC8568a.getClass();
                            break;
                        case 12:
                            ((Integer) message.obj).getClass();
                            abstractC8568a.getClass();
                            break;
                        case 13:
                            abstractC8568a.getClass();
                            break;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static class c extends InterfaceC8588a.a {

            /* JADX INFO: renamed from: g */
            public final WeakReference<AbstractC8568a> f29635g;

            public c(AbstractC8568a abstractC8568a) {
                attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
                this.f29635g = new WeakReference<>(abstractC8568a);
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: I3 */
            public final void mo11104I3(PlaybackStateCompat playbackStateCompat) throws RemoteException {
                AbstractC8568a abstractC8568a = this.f29635g.get();
                if (abstractC8568a != null) {
                    abstractC8568a.m11102d(2, playbackStateCompat, null);
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            m11102d(8, null, null);
        }

        /* JADX INFO: renamed from: d */
        public final void m11102d(int i10, Object obj, Bundle bundle) {
            b bVar = this.f29630b;
            if (bVar != null) {
                Message messageObtainMessage = bVar.obtainMessage(i10, obj);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m11103e(Handler handler) {
            if (handler != null) {
                b bVar = new b(handler.getLooper());
                this.f29630b = bVar;
                bVar.f29633a = true;
            } else {
                b bVar2 = this.f29630b;
                if (bVar2 != null) {
                    bVar2.f29633a = false;
                    bVar2.removeCallbacksAndMessages(null);
                    this.f29630b = null;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void mo11101c() {
        }

        /* JADX INFO: renamed from: a */
        public void mo11099a(MediaMetadataCompat mediaMetadataCompat) {
        }

        /* JADX INFO: renamed from: b */
        public void mo11100b(PlaybackStateCompat playbackStateCompat) {
        }
    }
}
