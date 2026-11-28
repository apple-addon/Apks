package p104ee;

import E8.c;
import F.C1093a;
import F9.j;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.apple.android.music.R;
import com.apple.android.music.player.fragment.RunnableC3900d;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import com.google.android.gms.internal.cast.HandlerC4496s0;
import com.google.android.gms.internal.cast.Z;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p038be.C3122k;
import p038be.C3125n;
import p038be.C3127p;
import p060ce.C3202b;
import p060ce.C3203c;
import p060ce.C3210j;
import p082de.AbstractC4927f;
import p082de.C4922a;
import p082de.C4924c;
import p082de.C4926e;
import p082de.C4928g;
import p082de.C4929h;
import p082de.L;
import p146ge.C4992a;
import p146ge.C4993b;
import p248lh.f;
import p265me.a;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C4993b f57290v = new C4993b("MediaSessionManager", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f57291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3203c f57292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z f57293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3210j f57294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C4928g f57295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ComponentName f57296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ComponentName f57297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f57298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f57299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f57300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HandlerC4496s0 f57301k;
    public final RunnableC3900d l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f57302m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C4929h f57303n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CastDevice f57304o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MediaSessionCompat f57305p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f57306q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public PlaybackStateCompat.CustomAction f57307r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PlaybackStateCompat.CustomAction f57308s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PlaybackStateCompat.CustomAction f57309t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PlaybackStateCompat.CustomAction f57310u;

    public r(Context context, C3203c c3203c, Z z10) {
        C4928g c4928g;
        int[] iArrH;
        int i10 = 1;
        this.f57291a = context;
        this.f57292b = c3203c;
        this.f57293c = z10;
        C4993b c4993b = C3202b.f37221n;
        C5538m.d("Must be called from the main thread.");
        C3202b c3202b = C3202b.f37223p;
        k kVar = null;
        this.f57294d = c3202b != null ? c3202b.c() : null;
        C4922a c4922a = c3203c.f37249f;
        this.f57295e = c4922a == null ? null : c4922a.f56773d;
        this.f57302m = new q(this);
        String str = c4922a == null ? null : c4922a.f56771b;
        this.f57296f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = c4922a == null ? null : c4922a.f56770a;
        this.f57297g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        b bVar = new b(context);
        this.f57298h = bVar;
        bVar.f57250e = new c(this);
        b bVar2 = new b(context);
        this.f57299i = bVar2;
        f fVar = new f();
        Objects.requireNonNull(this);
        fVar.f64508a = this;
        bVar2.f57250e = fVar;
        this.f57301k = new HandlerC4496s0(Looper.getMainLooper());
        C4993b c4993b2 = k.w;
        C4922a c4922a2 = c3203c.f37249f;
        if (c4922a2 != null && (c4928g = c4922a2.f56773d) != null) {
            L l = c4928g.f56824h0;
            if (l == null) {
                kVar = new k(context);
            } else {
                List listA = s.a(l);
                try {
                    iArrH = l.h();
                } catch (RemoteException unused) {
                    s.f57311a.c("Unable to call %s on %s.", "getCompactViewActionIndices", L.class.getSimpleName());
                    iArrH = null;
                }
                int size = listA == null ? 0 : listA.size();
                C4993b c4993b3 = k.w;
                if (listA == null || listA.isEmpty()) {
                    c4993b3.c(AbstractC4927f.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]);
                } else if (listA.size() > 5) {
                    c4993b3.c(AbstractC4927f.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]);
                } else if (iArrH == null || (iArrH.length) == 0) {
                    c4993b3.c(AbstractC4927f.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]);
                } else {
                    for (int i11 : iArrH) {
                        if (i11 < 0 || i11 >= size) {
                            c4993b3.c(AbstractC4927f.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]);
                        }
                    }
                    kVar = new k(context);
                }
            }
        }
        this.f57300j = kVar;
        this.l = new RunnableC3900d(this, i10);
    }

    public final void a(C4929h c4929h, CastDevice castDevice) {
        ComponentName componentName;
        C3203c c3203c = this.f57292b;
        C4922a c4922a = c3203c == null ? null : c3203c.f37249f;
        if (this.f57306q || c3203c == null || c4922a == null || this.f57295e == null || c4929h == null || castDevice == null || (componentName = this.f57297g) == null) {
            f57290v.a("skip attaching media session", new Object[0]);
            return;
        }
        this.f57303n = c4929h;
        c4929h.t(this.f57302m);
        this.f57304o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.f57291a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        if (c4922a.f56775f) {
            MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(context, componentName, broadcast);
            this.f57305p = mediaSessionCompat;
            d(0, null);
            CastDevice castDevice2 = this.f57304o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.f52752d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.f57304o.f52752d);
                C1093a<String, Integer> c1093a = MediaMetadataCompat.f29195d;
                if (c1093a.containsKey("android.media.metadata.ALBUM_ARTIST") && c1093a.get("android.media.metadata.ALBUM_ARTIST").intValue() != 1) {
                    throw new IllegalArgumentException("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                }
                bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                mediaSessionCompat.d(new MediaMetadataCompat(bundle));
            }
            mediaSessionCompat.c(new p(this), null);
            mediaSessionCompat.b(true);
            this.f57293c.j1(mediaSessionCompat);
        }
        this.f57306q = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    public final void b() {
        MediaInfo mediaInfoE;
        C3122k c3122k;
        boolean z10;
        boolean z11;
        a aVarA;
        C3125n c3125nD;
        MediaInfo mediaInfo;
        C4929h c4929h = this.f57303n;
        if (c4929h == null) {
            return;
        }
        int iZ = c4929h.z();
        MediaInfo mediaInfoE2 = c4929h.e();
        if (c4929h.m() && (c3125nD = c4929h.d()) != null && (mediaInfo = c3125nD.f36041a) != null) {
            mediaInfoE2 = mediaInfo;
        }
        d(iZ, mediaInfoE2);
        if (!c4929h.j()) {
            h();
            j();
            return;
        }
        if (iZ != 0) {
            k kVar = this.f57300j;
            if (kVar != null) {
                f57290v.a("Update media notification.", new Object[0]);
                CastDevice castDevice = this.f57304o;
                C4929h c4929h2 = this.f57303n;
                MediaSessionCompat mediaSessionCompat = this.f57305p;
                if (castDevice != null && c4929h2 != null && mediaSessionCompat != null && (mediaInfoE = c4929h2.e()) != null && (c3122k = mediaInfoE.f52775d) != null) {
                    C3127p c3127pG = c4929h2.g();
                    if (c3127pG == null) {
                        z10 = false;
                        z11 = z10;
                    } else {
                        int i10 = c3127pG.f36056M;
                        if (i10 == 1 || i10 == 2 || i10 == 3) {
                            z10 = true;
                            z11 = z10;
                        } else {
                            Integer num = (Integer) c3127pG.f36064Z.get(c3127pG.f36067c);
                            if (num != null) {
                                boolean z12 = num.intValue() > 0;
                                z10 = num.intValue() < c3127pG.f36057Q.size() + (-1);
                                z11 = z12;
                            } else {
                                z10 = false;
                                z11 = z10;
                            }
                        }
                    }
                    boolean z13 = c4929h2.h() == 2;
                    C3122k.b0(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = c3122k.f36022b.getString("com.google.android.gms.cast.metadata.TITLE");
                    MediaSessionCompat.Token token = mediaSessionCompat.f29221a.f29238b;
                    int i11 = mediaInfoE.f52773b;
                    String str = castDevice.f52752d;
                    i iVar = new i(z13, i11, string, str, token, z10, z11);
                    boolean z14 = z10;
                    boolean z15 = z11;
                    i iVar2 = kVar.f57278m;
                    if (iVar2 == null || z13 != iVar2.f57259b || i11 != iVar2.f57260c || !C4992a.d(string, iVar2.f57261d) || !C4992a.d(str, iVar2.f57262e) || z14 != iVar2.f57263f || z15 != iVar2.f57264g) {
                        kVar.f57278m = iVar;
                        kVar.a();
                    }
                    if (kVar.f57270d != null) {
                        int i12 = kVar.f57277k.f56776a;
                        aVarA = C4924c.a(c3122k);
                    } else {
                        ArrayList arrayList = c3122k.f36021a;
                        aVarA = (arrayList == null || arrayList.isEmpty()) ? null : (a) arrayList.get(0);
                    }
                    j jVar = new j(aVarA);
                    j jVar2 = kVar.f57279n;
                    Uri uri = (Uri) jVar.f57265a;
                    if (jVar2 == null || !C4992a.d(uri, (Uri) jVar2.f57265a)) {
                        h hVar = new h(kVar, jVar);
                        b bVar = kVar.f57276j;
                        bVar.f57250e = hVar;
                        bVar.a(uri);
                    }
                }
            }
            if (c4929h.m()) {
                return;
            }
            i(true);
        }
    }

    public final void c(Bitmap bitmap, int i10) {
        MediaSessionCompat mediaSessionCompat = this.f57305p;
        if (mediaSessionCompat == null) {
            return;
        }
        if (bitmap == null || bitmap.getWidth() <= 1 || bitmap.getHeight() <= 1) {
            bitmap = Bitmap.createBitmap(2, 2, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        MediaSessionCompat mediaSessionCompat2 = this.f57305p;
        MediaMetadataCompat mediaMetadataCompatB = mediaSessionCompat2 == null ? null : mediaSessionCompat2.f29222b.b();
        MediaMetadataCompat.b bVar = mediaMetadataCompatB == null ? new MediaMetadataCompat.b() : new MediaMetadataCompat.b(mediaMetadataCompatB);
        String str = i10 == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART";
        C1093a<String, Integer> c1093a = MediaMetadataCompat.f29195d;
        if (c1093a.containsKey(str) && c1093a.get(str).intValue() != 2) {
            throw new IllegalArgumentException(j.c("The ", str, " key cannot be used to put a Bitmap"));
        }
        Bundle bundle = bVar.f29202a;
        bundle.putParcelable(str, bitmap);
        mediaSessionCompat.d(new MediaMetadataCompat(bundle));
    }

    public final void d(int i10, MediaInfo mediaInfo) {
        PlaybackStateCompat playbackStateCompatA;
        MediaSessionCompat mediaSessionCompat;
        C3122k c3122k;
        PendingIntent activity;
        MediaSessionCompat mediaSessionCompat2 = this.f57305p;
        if (mediaSessionCompat2 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        PlaybackStateCompat.d dVar = new PlaybackStateCompat.d();
        C4929h c4929h = this.f57303n;
        if (c4929h == null || this.f57300j == null) {
            playbackStateCompatA = dVar.a();
        } else {
            long jB = (c4929h.z() == 0 || c4929h.l()) ? 0L : c4929h.b();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            dVar.f29268b = i10;
            dVar.f29269c = jB;
            dVar.f29272f = jElapsedRealtime;
            dVar.f29270d = 1.0f;
            if (i10 == 0) {
                playbackStateCompatA = dVar.a();
            } else {
                C4928g c4928g = this.f57295e;
                L l = c4928g != null ? c4928g.f56824h0 : null;
                C4929h c4929h2 = this.f57303n;
                long jE = (c4929h2 == null || c4929h2.l() || this.f57303n.p()) ? 0L : 256L;
                if (l != null) {
                    List<C4926e> listA = s.a(l);
                    if (listA != null) {
                        for (C4926e c4926e : listA) {
                            String str = c4926e.f56792a;
                            if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                jE |= e(str, i10, bundle);
                            } else {
                                f(dVar, str, c4926e);
                            }
                        }
                    }
                } else if (c4928g != null) {
                    for (String str2 : c4928g.f56809a) {
                        if (TextUtils.equals(str2, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                            jE |= e(str2, i10, bundle);
                        } else {
                            f(dVar, str2, null);
                        }
                    }
                }
                dVar.f29271e = jE;
                playbackStateCompatA = dVar.a();
            }
        }
        MediaSessionCompat.f fVar = mediaSessionCompat2.f29221a;
        fVar.f29242f = playbackStateCompatA;
        synchronized (fVar.f29239c) {
            for (int iBeginBroadcast = fVar.f29241e.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((android.support.v4.media.session.a) fVar.f29241e.getBroadcastItem(iBeginBroadcast)).I3(playbackStateCompatA);
                } catch (RemoteException unused) {
                }
            }
            fVar.f29241e.finishBroadcast();
        }
        MediaSession mediaSession = fVar.f29237a;
        if (playbackStateCompatA.f29261x == null) {
            PlaybackState.Builder builderD = PlaybackStateCompat.b.d();
            PlaybackStateCompat.b.x(builderD, playbackStateCompatA.f29251a, playbackStateCompatA.f29252b, playbackStateCompatA.f29254d, playbackStateCompatA.f29258h);
            PlaybackStateCompat.b.u(builderD, playbackStateCompatA.f29253c);
            PlaybackStateCompat.b.s(builderD, playbackStateCompatA.f29255e);
            PlaybackStateCompat.b.v(builderD, playbackStateCompatA.f29257g);
            for (PlaybackStateCompat.CustomAction customAction : playbackStateCompatA.f29259j) {
                PlaybackState.CustomAction customActionB = customAction.f29266e;
                if (customActionB == null) {
                    PlaybackState.CustomAction.Builder builderE = PlaybackStateCompat.b.e(customAction.f29262a, customAction.f29263b, customAction.f29264c);
                    PlaybackStateCompat.b.w(builderE, customAction.f29265d);
                    customActionB = PlaybackStateCompat.b.b(builderE);
                }
                PlaybackStateCompat.b.a(builderD, customActionB);
            }
            PlaybackStateCompat.b.t(builderD, playbackStateCompatA.f29260k);
            PlaybackStateCompat.c.b(builderD, playbackStateCompatA.l);
            playbackStateCompatA.f29261x = PlaybackStateCompat.b.c(builderD);
        }
        mediaSession.setPlaybackState(playbackStateCompatA.f29261x);
        C4928g c4928g2 = this.f57295e;
        if (c4928g2 != null && c4928g2.f56825i0) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        }
        if (c4928g2 != null && c4928g2.f56827j0) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            mediaSessionCompat2.f29221a.f29237a.setExtras(bundle);
        }
        if (i10 == 0) {
            mediaSessionCompat2.d(new MediaMetadataCompat(new Bundle()));
            return;
        }
        if (this.f57303n != null) {
            ComponentName componentName = this.f57296f;
            if (componentName == null) {
                activity = null;
            } else {
                Intent intent = new Intent();
                intent.setComponent(componentName);
                activity = PendingIntent.getActivity(this.f57291a, 0, intent, 201326592);
            }
            if (activity != null) {
                mediaSessionCompat2.f29221a.f29237a.setSessionActivity(activity);
            }
        }
        C4929h c4929h3 = this.f57303n;
        if (c4929h3 == null || (mediaSessionCompat = this.f57305p) == null || mediaInfo == null || (c3122k = mediaInfo.f52775d) == null) {
            return;
        }
        long j10 = c4929h3.l() ? 0L : mediaInfo.f52776e;
        C3122k.b0(1, "com.google.android.gms.cast.metadata.TITLE");
        String string = c3122k.f36022b.getString("com.google.android.gms.cast.metadata.TITLE");
        C3122k.b0(1, "com.google.android.gms.cast.metadata.SUBTITLE");
        String string2 = c3122k.f36022b.getString("com.google.android.gms.cast.metadata.SUBTITLE");
        MediaSessionCompat mediaSessionCompat3 = this.f57305p;
        MediaMetadataCompat mediaMetadataCompatB = mediaSessionCompat3 == null ? null : mediaSessionCompat3.f29222b.b();
        MediaMetadataCompat.b bVar = mediaMetadataCompatB == null ? new MediaMetadataCompat.b() : new MediaMetadataCompat.b(mediaMetadataCompatB);
        C1093a<String, Integer> c1093a = MediaMetadataCompat.f29195d;
        if (c1093a.containsKey("android.media.metadata.DURATION") && c1093a.get("android.media.metadata.DURATION").intValue() != 0) {
            throw new IllegalArgumentException("The android.media.metadata.DURATION key cannot be used to put a long");
        }
        bVar.f29202a.putLong("android.media.metadata.DURATION", j10);
        if (string != null) {
            bVar.a("android.media.metadata.TITLE", string);
            bVar.a("android.media.metadata.DISPLAY_TITLE", string);
        }
        if (string2 != null) {
            bVar.a("android.media.metadata.DISPLAY_SUBTITLE", string2);
        }
        mediaSessionCompat.d(new MediaMetadataCompat(bVar.f29202a));
        Uri uriG = g(c3122k);
        if (uriG != null) {
            this.f57298h.a(uriG);
        } else {
            c(null, 0);
        }
        Uri uriG2 = g(c3122k);
        if (uriG2 != null) {
            this.f57299i.a(uriG2);
        } else {
            c(null, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    public final long e(String str, int i10, Bundle bundle) {
        byte b10;
        long j10;
        int iHashCode = str.hashCode();
        if (iHashCode != -945151566) {
            if (iHashCode != -945080078) {
                if (iHashCode == 235550565 && str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
            b10 = 2;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            int i11 = 3;
            if (i10 == 3) {
                j10 = 514;
            } else {
                i11 = i10;
                j10 = 512;
            }
            if (i11 != 2) {
                return j10;
            }
            return 516L;
        }
        if (b10 == 1) {
            C4929h c4929h = this.f57303n;
            if (c4929h != null && c4929h.j()) {
                C3127p c3127pG = c4929h.g();
                C5538m.h(c3127pG);
                if ((c3127pG.f36072h & 128) != 0 || c3127pG.f36056M != 0) {
                    return 16L;
                }
                Integer num = (Integer) c3127pG.f36064Z.get(c3127pG.f36067c);
                if (num != null && num.intValue() > 0) {
                    return 16L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            return 0L;
        }
        if (b10 != 2) {
            return 0L;
        }
        C4929h c4929h2 = this.f57303n;
        if (c4929h2 != null && c4929h2.j()) {
            C3127p c3127pG2 = c4929h2.g();
            C5538m.h(c3127pG2);
            if ((c3127pG2.f36072h & 64) != 0 || c3127pG2.f36056M != 0) {
                return 32L;
            }
            Integer num2 = (Integer) c3127pG2.f36064Z.get(c3127pG2.f36067c);
            if (num2 != null && num2.intValue() < c3127pG2.f36057Q.size() - 1) {
                return 32L;
            }
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        return 0L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public final void f(PlaybackStateCompat.d dVar, String str, C4926e c4926e) {
        byte b10;
        int i10;
        int i11;
        int i12;
        int i13;
        switch (str) {
            case "com.google.android.gms.cast.framework.action.REWIND":
                b10 = 1;
                break;
            case "com.google.android.gms.cast.framework.action.STOP_CASTING":
                b10 = 2;
                break;
            case "com.google.android.gms.cast.framework.action.DISCONNECT":
                b10 = 3;
                break;
            case "com.google.android.gms.cast.framework.action.FORWARD":
                b10 = 0;
                break;
            default:
                b10 = -1;
                break;
        }
        Context context = this.f57291a;
        C4928g c4928g = this.f57295e;
        PlaybackStateCompat.CustomAction customAction = null;
        if (b10 == 0) {
            if (this.f57307r == null && c4928g != null) {
                C4993b c4993b = s.f57311a;
                long j10 = c4928g.f56813c;
                if (j10 == 10000) {
                    i10 = c4928g.f56812b0;
                } else {
                    i10 = j10 != 30000 ? c4928g.f56810a0 : c4928g.f56814c0;
                }
                if (j10 == 10000) {
                    i11 = c4928g.f56829x;
                } else {
                    i11 = j10 != 30000 ? c4928g.l : c4928g.f56830y;
                }
                String string = context.getResources().getString(i10);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_FORWARD)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                if (i11 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f57307r = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string, i11, null);
            }
            customAction = this.f57307r;
        } else if (b10 == 1) {
            if (this.f57308s == null && c4928g != null) {
                C4993b c4993b2 = s.f57311a;
                long j11 = c4928g.f56813c;
                if (j11 == 10000) {
                    i12 = c4928g.f56818e0;
                } else {
                    i12 = j11 != 30000 ? c4928g.f56816d0 : c4928g.f56820f0;
                }
                if (j11 == 10000) {
                    i13 = c4928g.f56799L;
                } else {
                    i13 = j11 != 30000 ? c4928g.f56798H : c4928g.f56800M;
                }
                String string2 = context.getResources().getString(i12);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_REWIND)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string2)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                if (i13 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f57308s = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_REWIND, string2, i13, null);
            }
            customAction = this.f57308s;
        } else if (b10 == 2) {
            if (this.f57309t == null && c4928g != null) {
                String string3 = context.getResources().getString(c4928g.f56822g0);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string3)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                int i14 = c4928g.f56801Q;
                if (i14 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f57309t = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string3, i14, null);
            }
            customAction = this.f57309t;
        } else if (b10 == 3) {
            if (this.f57310u == null && c4928g != null) {
                String string4 = context.getResources().getString(c4928g.f56822g0);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string4)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                int i15 = c4928g.f56801Q;
                if (i15 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f57310u = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string4, i15, null);
            }
            customAction = this.f57310u;
        } else if (c4926e != null) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("You must specify an action to build a CustomAction");
            }
            String str2 = c4926e.f56794c;
            if (TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("You must specify a name to build a CustomAction");
            }
            int i16 = c4926e.f56793b;
            if (i16 == 0) {
                throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
            }
            customAction = new PlaybackStateCompat.CustomAction(str, str2, i16, null);
        }
        if (customAction != null) {
            dVar.f29267a.add(customAction);
        }
    }

    public final Uri g(C3122k c3122k) {
        a aVarA;
        C4922a c4922a = this.f57292b.f37249f;
        if ((c4922a == null ? null : c4922a.a0()) != null) {
            aVarA = C4924c.a(c3122k);
        } else {
            ArrayList arrayList = c3122k.f36021a;
            aVarA = (arrayList == null || arrayList.isEmpty()) ? null : (a) c3122k.f36021a.get(0);
        }
        if (aVarA == null) {
            return null;
        }
        return aVarA.f65467b;
    }

    public final void h() {
        k kVar = this.f57300j;
        if (kVar != null) {
            f57290v.a("Stopping media notification.", new Object[0]);
            b bVar = kVar.f57276j;
            bVar.b();
            bVar.f57250e = null;
            NotificationManager notificationManager = kVar.f57268b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    public final void i(boolean z10) {
        if (this.f57292b.f37250g) {
            RunnableC3900d runnableC3900d = this.l;
            HandlerC4496s0 handlerC4496s0 = this.f57301k;
            if (runnableC3900d != null) {
                handlerC4496s0.removeCallbacks(runnableC3900d);
            }
            Context context = this.f57291a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z10) {
                    handlerC4496s0.postDelayed(runnableC3900d, 1000L);
                }
            }
        }
    }

    public final void j() {
        if (this.f57292b.f37250g) {
            this.f57301k.removeCallbacks(this.l);
            Context context = this.f57291a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
        }
    }
}
