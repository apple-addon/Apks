package p217K4;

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
import p047C3.C0519d0;
import p047C3.C0550x;
import p108F.C1199a;
import p112F3.C1255m;
import p118F9.C1364j;
import p946x5.C24910a;
import p946x5.InterfaceC24913d;
import p987z3.C25727f;

/* JADX INFO: renamed from: K4.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3231x {

    /* JADX INFO: renamed from: a */
    public final c f10772a;

    /* JADX INFO: renamed from: b */
    public final Set<a> f10773b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: K4.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final MediaController f10781a;

        /* JADX INFO: renamed from: b */
        public final Object f10782b = new Object();

        /* JADX INFO: renamed from: c */
        public final ArrayList f10783c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public final HashMap<a, a.BinderC25978a> f10784d = new HashMap<>();

        /* JADX INFO: renamed from: e */
        public final C3202A.h f10785e;

        /* JADX INFO: renamed from: K4.x$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends ResultReceiver {

            /* JADX INFO: renamed from: a */
            public final WeakReference<b> f10786a;

            public a(c cVar) {
                super(null);
                this.f10786a = new WeakReference<>(cVar);
            }

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i10, Bundle bundle) {
                InterfaceC3209b interfaceC3209b;
                b bVar = this.f10786a.get();
                if (bVar == null || bundle == null) {
                    return;
                }
                synchronized (bVar.f10782b) {
                    C3202A.h hVar = bVar.f10785e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i11 = InterfaceC3209b.a.f10657f;
                    if (binder == null) {
                        interfaceC3209b = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3209b)) {
                            InterfaceC3209b.a.C25977a c25977a = new InterfaceC3209b.a.C25977a();
                            c25977a.f10658f = binder;
                            interfaceC3209b = c25977a;
                        } else {
                            interfaceC3209b = (InterfaceC3209b) iInterfaceQueryLocalInterface;
                        }
                    }
                    synchronized (hVar.f10615a) {
                        hVar.f10617c = interfaceC3209b;
                    }
                    C3202A.h hVar2 = bVar.f10785e;
                    InterfaceC24913d interfaceC24913dM31079a = C24910a.m31079a(bundle);
                    synchronized (hVar2.f10615a) {
                        hVar2.f10618d = interfaceC24913dM31079a;
                    }
                    bVar.m5087a();
                }
            }
        }

        public b(Context context, C3202A.h hVar) {
            this.f10785e = hVar;
            MediaController mediaController = new MediaController(context, hVar.f10616b);
            this.f10781a = mediaController;
            if (hVar.m5050a() == null) {
                mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new a((c) this));
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m5087a() {
            InterfaceC3209b interfaceC3209bM5050a = this.f10785e.m5050a();
            if (interfaceC3209bM5050a == null) {
                return;
            }
            ArrayList<a> arrayList = this.f10783c;
            for (a aVar : arrayList) {
                a.BinderC25978a binderC25978a = new a.BinderC25978a(aVar);
                this.f10784d.put(aVar, binderC25978a);
                aVar.f10776c = binderC25978a;
                try {
                    interfaceC3209bM5050a.mo5046O1(binderC25978a);
                    aVar.m5085m(13, null);
                } catch (RemoteException | SecurityException e10) {
                    C0550x.m1060e("Dead object in registerCallback.", e10);
                }
            }
            arrayList.clear();
        }

        /* JADX INFO: renamed from: b */
        public final void m5088b(a aVar) {
            MediaController mediaController = this.f10781a;
            a.b bVar = aVar.f10774a;
            bVar.getClass();
            mediaController.unregisterCallback(bVar);
            synchronized (this.f10782b) {
                InterfaceC3209b interfaceC3209bM5050a = this.f10785e.m5050a();
                if (interfaceC3209bM5050a != null) {
                    a.BinderC25978a binderC25978aRemove = this.f10784d.remove(aVar);
                    if (binderC25978aRemove != null) {
                        aVar.f10776c = null;
                        if (interfaceC3209bM5050a.asBinder().isBinderAlive()) {
                            try {
                                interfaceC3209bM5050a.mo5047n1(binderC25978aRemove);
                            } catch (RemoteException | SecurityException e10) {
                                C0550x.m1063h("Dead object in unregisterCallbackListener.", e10);
                            }
                        }
                    }
                } else {
                    this.f10783c.remove(aVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: K4.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends b {
    }

    /* JADX INFO: renamed from: K4.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f10787a;

        /* JADX INFO: renamed from: b */
        public final C25727f f10788b;

        /* JADX INFO: renamed from: c */
        public final int f10789c;

        /* JADX INFO: renamed from: d */
        public final int f10790d;

        /* JADX INFO: renamed from: e */
        public final int f10791e;

        /* JADX INFO: renamed from: f */
        public final String f10792f;

        public d(int i10, C25727f c25727f, int i11, int i12, int i13, String str) {
            this.f10787a = i10;
            this.f10788b = c25727f;
            this.f10789c = i11;
            this.f10790d = i12;
            this.f10791e = i13;
            this.f10792f = str;
        }
    }

    /* JADX INFO: renamed from: K4.x$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {
    }

    /* JADX INFO: renamed from: K4.x$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {

        /* JADX INFO: renamed from: a */
        public final MediaController.TransportControls f10793a;

        public f(MediaController.TransportControls transportControls) {
            this.f10793a = transportControls;
        }

        /* JADX INFO: renamed from: a */
        public final void m5089a(String str, Bundle bundle) {
            if (str != null && ((str.equals("android.support.v4.media.session.action.FOLLOW") || str.equals("android.support.v4.media.session.action.UNFOLLOW")) && (bundle == null || !bundle.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE")))) {
                throw new IllegalArgumentException(C1364j.m2297c("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action ", str, "."));
            }
            this.f10793a.sendCustomAction(str, bundle);
        }
    }

    /* JADX INFO: renamed from: K4.x$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends f {
    }

    /* JADX INFO: renamed from: K4.x$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends g {
    }

    public C3231x(Context context, C3202A.h hVar) {
        this.f10772a = new c(context, hVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m5080a(C3232y c3232y, int i10) {
        c cVar = this.f10772a;
        if ((cVar.f10781a.getFlags() & 4) == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", C3210c.m5062a(c3232y, MediaDescriptionCompat.CREATOR));
        bundle.putInt("android.support.v4.media.session.command.ARGUMENT_INDEX", i10);
        cVar.f10781a.sendCommand("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT", bundle, null);
    }

    /* JADX INFO: renamed from: b */
    public final d m5081b() {
        MediaController.PlaybackInfo playbackInfo = this.f10772a.f10781a.getPlaybackInfo();
        if (playbackInfo != null) {
            return new d(playbackInfo.getPlaybackType(), C25727f.m32129b(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume(), playbackInfo.getVolumeControlId());
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final C3204C m5082c() {
        c cVar = this.f10772a;
        InterfaceC3209b interfaceC3209bM5050a = cVar.f10785e.m5050a();
        if (interfaceC3209bM5050a != null) {
            try {
                return interfaceC3209bM5050a.getPlaybackState();
            } catch (RemoteException | SecurityException e10) {
                C0550x.m1060e("Dead object in getPlaybackState.", e10);
            }
        }
        PlaybackState playbackState = cVar.f10781a.getPlaybackState();
        if (playbackState != null) {
            return C3204C.m5054a(playbackState);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final h m5083d() {
        return new h(this.f10772a.f10781a.getTransportControls());
    }

    /* JADX INFO: renamed from: e */
    public final void m5084e(C3232y c3232y) {
        c cVar = this.f10772a;
        if ((cVar.f10781a.getFlags() & 4) == 0) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION", C3210c.m5062a(c3232y, MediaDescriptionCompat.CREATOR));
        cVar.f10781a.sendCommand("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM", bundle, null);
    }

    /* JADX INFO: renamed from: K4.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a */
        public final b f10774a = new b(this);

        /* JADX INFO: renamed from: b */
        public c f10775b;

        /* JADX INFO: renamed from: c */
        public BinderC25978a f10776c;

        /* JADX INFO: renamed from: K4.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class BinderC25978a extends InterfaceC3208a.a {

            /* JADX INFO: renamed from: g */
            public final WeakReference<a> f10777g;

            public BinderC25978a(a aVar) {
                attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
                this.f10777g = new WeakReference<>(aVar);
            }

            @Override // p217K4.InterfaceC3208a
            /* JADX INFO: renamed from: l1 */
            public final void mo5060l1(int i10) {
                a aVar = this.f10777g.get();
                if (aVar != null) {
                    aVar.m5085m(12, Integer.valueOf(i10));
                }
            }

            @Override // p217K4.InterfaceC3208a
            /* JADX INFO: renamed from: n3 */
            public final void mo5061n3(C3204C c3204c) {
                a aVar = this.f10777g.get();
                if (aVar != null) {
                    aVar.m5085m(2, c3204c);
                }
            }

            @Override // p217K4.InterfaceC3208a
            public final void onRepeatModeChanged(int i10) {
                a aVar = this.f10777g.get();
                if (aVar != null) {
                    aVar.m5085m(9, Integer.valueOf(i10));
                }
            }
        }

        /* JADX INFO: renamed from: K4.x$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static class b extends MediaController.Callback {

            /* JADX INFO: renamed from: a */
            public final WeakReference<a> f10778a;

            public b(a aVar) {
                this.f10778a = new WeakReference<>(aVar);
            }

            @Override // android.media.session.MediaController.Callback
            public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                a aVar = this.f10778a.get();
                if (aVar == null || playbackInfo == null) {
                    return;
                }
                int playbackType = playbackInfo.getPlaybackType();
                String volumeControlId = playbackInfo.getVolumeControlId();
                boolean z10 = true;
                if (playbackType == 1 && volumeControlId != null) {
                    z10 = false;
                }
                C1255m.m2200n(z10);
                aVar.mo4541a(new d(playbackType, C25727f.m32129b(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume(), volumeControlId));
            }

            @Override // android.media.session.MediaController.Callback
            public final void onExtrasChanged(Bundle bundle) {
                Bundle bundleM1000n = C0519d0.m1000n(bundle);
                a aVar = this.f10778a.get();
                if (aVar != null) {
                    aVar.mo4543c(bundleM1000n);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                C3233z c3233zCreateFromParcel;
                a aVar = this.f10778a.get();
                if (aVar != null) {
                    C1199a<String, Integer> c1199a = C3233z.f10804d;
                    if (mediaMetadata != null) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaMetadata.writeToParcel(parcelObtain, 0);
                        parcelObtain.setDataPosition(0);
                        c3233zCreateFromParcel = C3233z.CREATOR.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        c3233zCreateFromParcel.f10807b = mediaMetadata;
                    } else {
                        c3233zCreateFromParcel = null;
                    }
                    aVar.mo4544d(c3233zCreateFromParcel);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                a aVar = this.f10778a.get();
                if (aVar == null || aVar.f10776c != null) {
                    return;
                }
                aVar.mo4545e(C3204C.m5054a(playbackState));
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueChanged(List<MediaSession.QueueItem> list) {
                a aVar = this.f10778a.get();
                if (aVar != null) {
                    aVar.mo4546f(C3202A.g.m5049a(list));
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueTitleChanged(CharSequence charSequence) {
                a aVar = this.f10778a.get();
                if (aVar != null) {
                    aVar.mo4547g(charSequence);
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                a aVar = this.f10778a.get();
                if (aVar != null) {
                    aVar.mo4549i();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionEvent(String str, Bundle bundle) {
                Bundle bundleM1000n = C0519d0.m1000n(bundle);
                a aVar = this.f10778a.get();
                if (aVar != null) {
                    aVar.mo4550j(str, bundleM1000n);
                }
            }
        }

        /* JADX INFO: renamed from: K4.x$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public class c extends Handler {

            /* JADX INFO: renamed from: a */
            public boolean f10779a;

            public c(Looper looper) {
                super(looper);
                this.f10779a = false;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (this.f10779a) {
                    int i10 = message.what;
                    a aVar = a.this;
                    if (i10 == 2) {
                        aVar.mo4545e((C3204C) message.obj);
                        return;
                    }
                    if (i10 == 8) {
                        aVar.mo4549i();
                        return;
                    }
                    if (i10 == 9) {
                        aVar.mo4548h(((Integer) message.obj).intValue());
                        return;
                    }
                    switch (i10) {
                        case 11:
                            aVar.mo4542b(((Boolean) message.obj).booleanValue());
                            break;
                        case 12:
                            aVar.mo4552l(((Integer) message.obj).intValue());
                            break;
                        case 13:
                            aVar.mo4551k();
                            break;
                    }
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            m5085m(8, null);
        }

        /* JADX INFO: renamed from: m */
        public final void m5085m(int i10, Object obj) {
            c cVar = this.f10775b;
            if (cVar != null) {
                cVar.obtainMessage(i10, obj).sendToTarget();
            }
        }

        /* JADX INFO: renamed from: n */
        public final void m5086n(Handler handler) {
            if (handler != null) {
                c cVar = new c(handler.getLooper());
                this.f10775b = cVar;
                cVar.f10779a = true;
            } else {
                c cVar2 = this.f10775b;
                if (cVar2 != null) {
                    cVar2.f10779a = false;
                    cVar2.removeCallbacksAndMessages(null);
                    this.f10775b = null;
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public void mo4549i() {
        }

        /* JADX INFO: renamed from: k */
        public void mo4551k() {
        }

        /* JADX INFO: renamed from: a */
        public void mo4541a(d dVar) {
        }

        /* JADX INFO: renamed from: b */
        public void mo4542b(boolean z10) {
        }

        /* JADX INFO: renamed from: c */
        public void mo4543c(Bundle bundle) {
        }

        /* JADX INFO: renamed from: d */
        public void mo4544d(C3233z c3233z) {
        }

        /* JADX INFO: renamed from: e */
        public void mo4545e(C3204C c3204c) {
        }

        /* JADX INFO: renamed from: f */
        public void mo4546f(ArrayList arrayList) {
        }

        /* JADX INFO: renamed from: g */
        public void mo4547g(CharSequence charSequence) {
        }

        /* JADX INFO: renamed from: h */
        public void mo4548h(int i10) {
        }

        /* JADX INFO: renamed from: l */
        public void mo4552l(int i10) {
        }

        /* JADX INFO: renamed from: j */
        public void mo4550j(String str, Bundle bundle) {
        }
    }
}
