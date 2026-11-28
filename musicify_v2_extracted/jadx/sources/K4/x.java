package K4;

import C3.C1005x;
import C3.d0;
import F.C1093a;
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
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p509z3.C7043f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<a> f10651b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaController f10659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f10660b = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f10661c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HashMap<a, a.BinderC0093a> f10662d = new HashMap<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final A.h f10663e;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends ResultReceiver {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final WeakReference<b> f10664a;

            public a(c cVar) {
                super(null);
                this.f10664a = new WeakReference<>(cVar);
            }

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i10, Bundle bundle) {
                InterfaceC1622b interfaceC1622b;
                b bVar = this.f10664a.get();
                if (bVar == null || bundle == null) {
                    return;
                }
                synchronized (bVar.f10660b) {
                    A.h hVar = bVar.f10663e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i11 = InterfaceC1622b.a.f10535f;
                    if (binder == null) {
                        interfaceC1622b = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1622b)) {
                            InterfaceC1622b.a.C0090a c0090a = new InterfaceC1622b.a.C0090a();
                            c0090a.f10536f = binder;
                            interfaceC1622b = c0090a;
                        } else {
                            interfaceC1622b = (InterfaceC1622b) iInterfaceQueryLocalInterface;
                        }
                    }
                    synchronized (hVar.f10494a) {
                        hVar.f10496c = interfaceC1622b;
                    }
                    A.h hVar2 = bVar.f10663e;
                    p471x5.d dVarA = p471x5.a.a(bundle);
                    synchronized (hVar2.f10494a) {
                        hVar2.f10497d = dVarA;
                    }
                    bVar.a();
                }
            }
        }

        public b(Context context, A.h hVar) {
            this.f10663e = hVar;
            MediaController mediaController = new MediaController(context, hVar.f10495b);
            this.f10659a = mediaController;
            if (hVar.a() == null) {
                mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new a((c) this));
            }
        }

        public final void a() {
            InterfaceC1622b interfaceC1622bA = this.f10663e.a();
            if (interfaceC1622bA == null) {
                return;
            }
            ArrayList<a> arrayList = this.f10661c;
            for (a aVar : arrayList) {
                a.BinderC0093a binderC0093a = new a.BinderC0093a(aVar);
                this.f10662d.put(aVar, binderC0093a);
                aVar.f10654c = binderC0093a;
                try {
                    interfaceC1622bA.O1(binderC0093a);
                    aVar.m(13, null);
                } catch (RemoteException | SecurityException e10) {
                    C1005x.e("Dead object in registerCallback.", e10);
                }
            }
            arrayList.clear();
        }

        public final void b(a aVar) {
            MediaController mediaController = this.f10659a;
            a.b bVar = aVar.f10652a;
            bVar.getClass();
            mediaController.unregisterCallback(bVar);
            synchronized (this.f10660b) {
                InterfaceC1622b interfaceC1622bA = this.f10663e.a();
                if (interfaceC1622bA != null) {
                    a.BinderC0093a binderC0093aRemove = this.f10662d.remove(aVar);
                    if (binderC0093aRemove != null) {
                        aVar.f10654c = null;
                        if (interfaceC1622bA.asBinder().isBinderAlive()) {
                            try {
                                interfaceC1622bA.n1(binderC0093aRemove);
                            } catch (RemoteException | SecurityException e10) {
                                C1005x.h("Dead object in unregisterCallbackListener.", e10);
                            }
                        }
                    }
                } else {
                    this.f10661c.remove(aVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C7043f f10666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f10670f;

        public d(int i10, C7043f c7043f, int i11, int i12, int i13, String str) {
            this.f10665a = i10;
            this.f10666b = c7043f;
            this.f10667c = i11;
            this.f10668d = i12;
            this.f10669e = i13;
            this.f10670f = str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaController.TransportControls f10671a;

        public f(MediaController.TransportControls transportControls) {
            this.f10671a = transportControls;
        }

        public final void a(String str, Bundle bundle) {
            if (str != null && ((str.equals("android.support.v4.media.session.action.FOLLOW") || str.equals("android.support.v4.media.session.action.UNFOLLOW")) && (bundle == null || !bundle.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE")))) {
                throw new IllegalArgumentException(F9.j.c("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action ", str, "."));
            }
            this.f10671a.sendCustomAction(str, bundle);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends f {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends g {
    }

    public x(Context context, A.h hVar) {
        this.f10650a = new c(context, hVar);
    }

    public final void a(y yVar, int i10) {
        c cVar = this.f10650a;
        if ((cVar.f10659a.getFlags() & 4) == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", C1623c.a(yVar, MediaDescriptionCompat.CREATOR));
        bundle.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", i10);
        cVar.f10659a.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", bundle, null);
    }

    public final d b() {
        MediaController.PlaybackInfo playbackInfo = this.f10650a.f10659a.getPlaybackInfo();
        if (playbackInfo != null) {
            return new d(playbackInfo.getPlaybackType(), C7043f.b(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume(), playbackInfo.getVolumeControlId());
        }
        return null;
    }

    public final C c() {
        c cVar = this.f10650a;
        InterfaceC1622b interfaceC1622bA = cVar.f10663e.a();
        if (interfaceC1622bA != null) {
            try {
                return interfaceC1622bA.getPlaybackState();
            } catch (RemoteException | SecurityException e10) {
                C1005x.e("Dead object in getPlaybackState.", e10);
            }
        }
        PlaybackState playbackState = cVar.f10659a.getPlaybackState();
        if (playbackState != null) {
            return C.a(playbackState);
        }
        return null;
    }

    public final h d() {
        return new h(this.f10650a.f10659a.getTransportControls());
    }

    public final void e(y yVar) {
        c cVar = this.f10650a;
        if ((cVar.f10659a.getFlags() & 4) == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", C1623c.a(yVar, MediaDescriptionCompat.CREATOR));
        cVar.f10659a.sendCommand("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", bundle, null);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f10652a = new b(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c f10653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public BinderC0093a f10654c;

        /* JADX INFO: renamed from: K4.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class BinderC0093a extends InterfaceC1621a.AbstractBinderC0088a {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final WeakReference<a> f10655g;

            public BinderC0093a(a aVar) {
                attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
                this.f10655g = new WeakReference<>(aVar);
            }

            @Override // K4.InterfaceC1621a
            public final void l1(int i10) {
                a aVar = this.f10655g.get();
                if (aVar != null) {
                    aVar.m(12, Integer.valueOf(i10));
                }
            }

            @Override // K4.InterfaceC1621a
            public final void n3(C c10) {
                a aVar = this.f10655g.get();
                if (aVar != null) {
                    aVar.m(2, c10);
                }
            }

            @Override // K4.InterfaceC1621a
            public final void onRepeatModeChanged(int i10) {
                a aVar = this.f10655g.get();
                if (aVar != null) {
                    aVar.m(9, Integer.valueOf(i10));
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class b extends MediaController.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final WeakReference<a> f10656a;

            public b(a aVar) {
                this.f10656a = new WeakReference<>(aVar);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                a aVar = this.f10656a.get();
                if (aVar == null || playbackInfo == null) {
                    return;
                }
                int playbackType = playbackInfo.getPlaybackType();
                String volumeControlId = playbackInfo.getVolumeControlId();
                boolean z10 = true;
                if (playbackType == 1 && volumeControlId != null) {
                    z10 = false;
                }
                F3.m.n(z10);
                aVar.a(new d(playbackType, C7043f.b(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume(), volumeControlId));
            }

            @Override // android.media.session.MediaController.Callback
            public final void onExtrasChanged(Bundle bundle) {
                Bundle bundleN = d0.n(bundle);
                a aVar = this.f10656a.get();
                if (aVar != null) {
                    aVar.c(bundleN);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                z zVarCreateFromParcel;
                a aVar = this.f10656a.get();
                if (aVar != null) {
                    C1093a<String, Integer> c1093a = z.f10682d;
                    if (mediaMetadata != null) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaMetadata.writeToParcel(parcelObtain, 0);
                        parcelObtain.setDataPosition(0);
                        zVarCreateFromParcel = z.CREATOR.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        zVarCreateFromParcel.f10685b = mediaMetadata;
                    } else {
                        zVarCreateFromParcel = null;
                    }
                    aVar.d(zVarCreateFromParcel);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                a aVar = this.f10656a.get();
                if (aVar == null || aVar.f10654c != null) {
                    return;
                }
                aVar.e(C.a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueChanged(List<MediaSession.QueueItem> list) {
                a aVar = this.f10656a.get();
                if (aVar != null) {
                    aVar.f(A.g.a(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueTitleChanged(CharSequence charSequence) {
                a aVar = this.f10656a.get();
                if (aVar != null) {
                    aVar.g(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                a aVar = this.f10656a.get();
                if (aVar != null) {
                    aVar.i();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionEvent(String str, Bundle bundle) {
                Bundle bundleN = d0.n(bundle);
                a aVar = this.f10656a.get();
                if (aVar != null) {
                    aVar.j(str, bundleN);
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class c extends Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f10657a;

            public c(Looper looper) {
                super(looper);
                this.f10657a = false;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (this.f10657a) {
                    int i10 = message.what;
                    a aVar = a.this;
                    if (i10 == 2) {
                        aVar.e((C) message.obj);
                        return;
                    }
                    if (i10 == 8) {
                        aVar.i();
                        return;
                    }
                    if (i10 == 9) {
                        aVar.h(((Integer) message.obj).intValue());
                        return;
                    }
                    switch (i10) {
                        case 11:
                            aVar.b(((Boolean) message.obj).booleanValue());
                            break;
                        case 12:
                            aVar.l(((Integer) message.obj).intValue());
                            break;
                        case 13:
                            aVar.k();
                            break;
                    }
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            m(8, null);
        }

        public final void m(int i10, Object obj) {
            c cVar = this.f10653b;
            if (cVar != null) {
                cVar.obtainMessage(i10, obj).sendToTarget();
            }
        }

        public final void n(Handler handler) {
            if (handler != null) {
                c cVar = new c(handler.getLooper());
                this.f10653b = cVar;
                cVar.f10657a = true;
            } else {
                c cVar2 = this.f10653b;
                if (cVar2 != null) {
                    cVar2.f10657a = false;
                    cVar2.removeCallbacksAndMessages(null);
                    this.f10653b = null;
                }
            }
        }

        public void i() {
        }

        public void k() {
        }

        public void a(d dVar) {
        }

        public void b(boolean z10) {
        }

        public void c(Bundle bundle) {
        }

        public void d(z zVar) {
        }

        public void e(C c10) {
        }

        public void f(ArrayList arrayList) {
        }

        public void g(CharSequence charSequence) {
        }

        public void h(int i10) {
        }

        public void l(int i10) {
        }

        public void j(String str, Bundle bundle) {
        }
    }
}
