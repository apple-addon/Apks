package ee;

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
import android.support.v4.media.session.InterfaceC8588a;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import be.C10004n;
import be.C10006p;
import be.C9998k;
import com.apple.android.music.R;
import com.apple.android.music.player.fragment.RunnableC13772d;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import com.google.android.gms.internal.cast.BinderC16690Z;
import com.google.android.gms.internal.cast.HandlerC16861s0;
import de.AbstractC18125f;
import de.C18120a;
import de.C18122c;
import de.C18124e;
import de.C18126g;
import de.C18127h;
import de.InterfaceC18108L;
import ge.C18731a;
import ge.C18732b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.C20653a;
import ne.C20856m;
import p096E8.C1032c;
import p108F.C1199a;
import p118F9.C1364j;
import p582ce.C10309b;
import p582ce.C10310c;
import p582ce.C10317j;
import p753lh.C20394f;

/* JADX INFO: renamed from: ee.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18297r {

    /* JADX INFO: renamed from: v */
    public static final C18732b f58809v = new C18732b("MediaSessionManager", null);

    /* JADX INFO: renamed from: a */
    public final Context f58810a;

    /* JADX INFO: renamed from: b */
    public final C10310c f58811b;

    /* JADX INFO: renamed from: c */
    public final BinderC16690Z f58812c;

    /* JADX INFO: renamed from: d */
    public final C10317j f58813d;

    /* JADX INFO: renamed from: e */
    public final C18126g f58814e;

    /* JADX INFO: renamed from: f */
    public final ComponentName f58815f;

    /* JADX INFO: renamed from: g */
    public final ComponentName f58816g;

    /* JADX INFO: renamed from: h */
    public final C18281b f58817h;

    /* JADX INFO: renamed from: i */
    public final C18281b f58818i;

    /* JADX INFO: renamed from: j */
    public final C18290k f58819j;

    /* JADX INFO: renamed from: k */
    public final HandlerC16861s0 f58820k;

    /* JADX INFO: renamed from: l */
    public final RunnableC13772d f58821l;

    /* JADX INFO: renamed from: m */
    public final C18296q f58822m;

    /* JADX INFO: renamed from: n */
    public C18127h f58823n;

    /* JADX INFO: renamed from: o */
    public CastDevice f58824o;

    /* JADX INFO: renamed from: p */
    public MediaSessionCompat f58825p;

    /* JADX INFO: renamed from: q */
    public boolean f58826q;

    /* JADX INFO: renamed from: r */
    public PlaybackStateCompat.CustomAction f58827r;

    /* JADX INFO: renamed from: s */
    public PlaybackStateCompat.CustomAction f58828s;

    /* JADX INFO: renamed from: t */
    public PlaybackStateCompat.CustomAction f58829t;

    /* JADX INFO: renamed from: u */
    public PlaybackStateCompat.CustomAction f58830u;

    public C18297r(Context context, C10310c c10310c, BinderC16690Z binderC16690Z) {
        C18126g c18126g;
        int[] iArrMo24087h;
        int i10 = 1;
        this.f58810a = context;
        this.f58811b = c10310c;
        this.f58812c = binderC16690Z;
        C18732b c18732b = C10309b.f37800n;
        C20856m.m27423d("Must be called from the main thread.");
        C10309b c10309b = C10309b.f37802p;
        C18290k c18290k = null;
        this.f58813d = c10309b != null ? c10309b.m14783c() : null;
        C18120a c18120a = c10310c.f37829f;
        this.f58814e = c18120a == null ? null : c18120a.f58279d;
        this.f58822m = new C18296q(this);
        String str = c18120a == null ? null : c18120a.f58277b;
        this.f58815f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = c18120a == null ? null : c18120a.f58276a;
        this.f58816g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        C18281b c18281b = new C18281b(context);
        this.f58817h = c18281b;
        c18281b.f58767e = new C1032c(this);
        C18281b c18281b2 = new C18281b(context);
        this.f58818i = c18281b2;
        C20394f c20394f = new C20394f();
        Objects.requireNonNull(this);
        c20394f.f66154a = this;
        c18281b2.f58767e = c20394f;
        this.f58820k = new HandlerC16861s0(Looper.getMainLooper());
        C18732b c18732b2 = C18290k.f58784w;
        C18120a c18120a2 = c10310c.f37829f;
        if (c18120a2 != null && (c18126g = c18120a2.f58279d) != null) {
            InterfaceC18108L interfaceC18108L = c18126g.f58331h0;
            if (interfaceC18108L == null) {
                c18290k = new C18290k(context);
            } else {
                List listM24322a = C18298s.m24322a(interfaceC18108L);
                try {
                    iArrMo24087h = interfaceC18108L.mo24087h();
                } catch (RemoteException unused) {
                    C18298s.f58831a.m24858c("Unable to call %s on %s.", "getCompactViewActionIndices", InterfaceC18108L.class.getSimpleName());
                    iArrMo24087h = null;
                }
                int size = listM24322a == null ? 0 : listM24322a.size();
                C18732b c18732b3 = C18290k.f58784w;
                if (listM24322a == null || listM24322a.isEmpty()) {
                    c18732b3.m24858c(AbstractC18125f.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]);
                } else if (listM24322a.size() > 5) {
                    c18732b3.m24858c(AbstractC18125f.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]);
                } else if (iArrMo24087h == null || (iArrMo24087h.length) == 0) {
                    c18732b3.m24858c(AbstractC18125f.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]);
                } else {
                    for (int i11 : iArrMo24087h) {
                        if (i11 < 0 || i11 >= size) {
                            c18732b3.m24858c(AbstractC18125f.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]);
                        }
                    }
                    c18290k = new C18290k(context);
                }
            }
        }
        this.f58819j = c18290k;
        this.f58821l = new RunnableC13772d(this, i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m24312a(C18127h c18127h, CastDevice castDevice) {
        ComponentName componentName;
        C10310c c10310c = this.f58811b;
        C18120a c18120a = c10310c == null ? null : c10310c.f37829f;
        if (this.f58826q || c10310c == null || c18120a == null || this.f58814e == null || c18127h == null || castDevice == null || (componentName = this.f58816g) == null) {
            f58809v.m24856a("skip attaching media session", new Object[0]);
            return;
        }
        this.f58823n = c18127h;
        c18127h.m24145t(this.f58822m);
        this.f58824o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.f58810a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        if (c18120a.f58281f) {
            MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(context, componentName, broadcast);
            this.f58825p = mediaSessionCompat;
            m24315d(0, null);
            CastDevice castDevice2 = this.f58824o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.f54184d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(R.string.cast_casting_to_device, this.f58824o.f54184d);
                C1199a<String, Integer> c1199a = MediaMetadataCompat.f29611d;
                if (c1199a.containsKey("android.media.metadata.ALBUM_ARTIST") && c1199a.get("android.media.metadata.ALBUM_ARTIST").intValue() != 1) {
                    throw new IllegalArgumentException("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                }
                bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                mediaSessionCompat.m11108d(new MediaMetadataCompat(bundle));
            }
            mediaSessionCompat.m11107c(new C18295p(this), null);
            mediaSessionCompat.m11106b(true);
            this.f58812c.m20477j1(mediaSessionCompat);
        }
        this.f58826q = true;
        m24313b();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX INFO: renamed from: b */
    public final void m24313b() {
        MediaInfo mediaInfoM24130e;
        C9998k c9998k;
        boolean z10;
        boolean z11;
        C20653a c20653aM24089a;
        C10004n c10004nM24129d;
        MediaInfo mediaInfo;
        C18127h c18127h = this.f58823n;
        if (c18127h == null) {
            return;
        }
        int iM24151z = c18127h.m24151z();
        MediaInfo mediaInfoM24130e2 = c18127h.m24130e();
        if (c18127h.m24138m() && (c10004nM24129d = c18127h.m24129d()) != null && (mediaInfo = c10004nM24129d.f36600a) != null) {
            mediaInfoM24130e2 = mediaInfo;
        }
        m24315d(iM24151z, mediaInfoM24130e2);
        if (!c18127h.m24135j()) {
            m24319h();
            m24321j();
            return;
        }
        if (iM24151z != 0) {
            C18290k c18290k = this.f58819j;
            if (c18290k != null) {
                f58809v.m24856a("Update media notification.", new Object[0]);
                CastDevice castDevice = this.f58824o;
                C18127h c18127h2 = this.f58823n;
                MediaSessionCompat mediaSessionCompat = this.f58825p;
                if (castDevice != null && c18127h2 != null && mediaSessionCompat != null && (mediaInfoM24130e = c18127h2.m24130e()) != null && (c9998k = mediaInfoM24130e.f54208d) != null) {
                    C10006p c10006pM24132g = c18127h2.m24132g();
                    if (c10006pM24132g == null) {
                        z10 = false;
                        z11 = z10;
                    } else {
                        int i10 = c10006pM24132g.f36615M;
                        if (i10 == 1 || i10 == 2 || i10 == 3) {
                            z10 = true;
                            z11 = z10;
                        } else {
                            Integer num = (Integer) c10006pM24132g.f36623Z.get(c10006pM24132g.f36626c);
                            if (num != null) {
                                boolean z12 = num.intValue() > 0;
                                z10 = num.intValue() < c10006pM24132g.f36616Q.size() + (-1);
                                z11 = z12;
                            } else {
                                z10 = false;
                                z11 = z10;
                            }
                        }
                    }
                    boolean z13 = c18127h2.m24133h() == 2;
                    C9998k.m14235b0(1, "com.google.android.gms.cast.metadata.TITLE");
                    String string = c9998k.f36581b.getString("com.google.android.gms.cast.metadata.TITLE");
                    MediaSessionCompat.Token token = mediaSessionCompat.f29637a.f29654b;
                    int i11 = mediaInfoM24130e.f54206b;
                    String str = castDevice.f54184d;
                    C18288i c18288i = new C18288i(z13, i11, string, str, token, z10, z11);
                    boolean z14 = z10;
                    boolean z15 = z11;
                    C18288i c18288i2 = c18290k.f58797m;
                    if (c18288i2 == null || z13 != c18288i2.f58776b || i11 != c18288i2.f58777c || !C18731a.m24853d(string, c18288i2.f58778d) || !C18731a.m24853d(str, c18288i2.f58779e) || z14 != c18288i2.f58780f || z15 != c18288i2.f58781g) {
                        c18290k.f58797m = c18288i;
                        c18290k.m24302a();
                    }
                    if (c18290k.f58788d != null) {
                        int i12 = c18290k.f58795k.f58282a;
                        c20653aM24089a = C18122c.m24089a(c9998k);
                    } else {
                        ArrayList arrayList = c9998k.f36580a;
                        c20653aM24089a = (arrayList == null || arrayList.isEmpty()) ? null : (C20653a) arrayList.get(0);
                    }
                    C18289j c18289j = new C18289j(c20653aM24089a);
                    C18289j c18289j2 = c18290k.f58798n;
                    Uri uri = (Uri) c18289j.f58782a;
                    if (c18289j2 == null || !C18731a.m24853d(uri, (Uri) c18289j2.f58782a)) {
                        C18287h c18287h = new C18287h(c18290k, c18289j);
                        C18281b c18281b = c18290k.f58794j;
                        c18281b.f58767e = c18287h;
                        c18281b.m24297a(uri);
                    }
                }
            }
            if (c18127h.m24138m()) {
                return;
            }
            m24320i(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m24314c(Bitmap bitmap, int i10) {
        MediaSessionCompat mediaSessionCompat = this.f58825p;
        if (mediaSessionCompat == null) {
            return;
        }
        if (bitmap == null || bitmap.getWidth() <= 1 || bitmap.getHeight() <= 1) {
            bitmap = Bitmap.createBitmap(2, 2, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        MediaSessionCompat mediaSessionCompat2 = this.f58825p;
        MediaMetadataCompat mediaMetadataCompatM11087b = mediaSessionCompat2 == null ? null : mediaSessionCompat2.f29638b.m11087b();
        MediaMetadataCompat.C8564b c8564b = mediaMetadataCompatM11087b == null ? new MediaMetadataCompat.C8564b() : new MediaMetadataCompat.C8564b(mediaMetadataCompatM11087b);
        String str = i10 == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART";
        C1199a<String, Integer> c1199a = MediaMetadataCompat.f29611d;
        if (c1199a.containsKey(str) && c1199a.get(str).intValue() != 2) {
            throw new IllegalArgumentException(C1364j.m2297c("The ", str, " key cannot be used to put a Bitmap"));
        }
        Bundle bundle = c8564b.f29618a;
        bundle.putParcelable(str, bitmap);
        mediaSessionCompat.m11108d(new MediaMetadataCompat(bundle));
    }

    /* JADX INFO: renamed from: d */
    public final void m24315d(int i10, MediaInfo mediaInfo) {
        PlaybackStateCompat playbackStateCompatM11187a;
        MediaSessionCompat mediaSessionCompat;
        C9998k c9998k;
        PendingIntent activity;
        MediaSessionCompat mediaSessionCompat2 = this.f58825p;
        if (mediaSessionCompat2 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        PlaybackStateCompat.C8587d c8587d = new PlaybackStateCompat.C8587d();
        C18127h c18127h = this.f58823n;
        if (c18127h == null || this.f58819j == null) {
            playbackStateCompatM11187a = c8587d.m11187a();
        } else {
            long jM24127b = (c18127h.m24151z() == 0 || c18127h.m24137l()) ? 0L : c18127h.m24127b();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c8587d.f29685b = i10;
            c8587d.f29686c = jM24127b;
            c8587d.f29689f = jElapsedRealtime;
            c8587d.f29687d = 1.0f;
            if (i10 == 0) {
                playbackStateCompatM11187a = c8587d.m11187a();
            } else {
                C18126g c18126g = this.f58814e;
                InterfaceC18108L interfaceC18108L = c18126g != null ? c18126g.f58331h0 : null;
                C18127h c18127h2 = this.f58823n;
                long jM24316e = (c18127h2 == null || c18127h2.m24137l() || this.f58823n.m24141p()) ? 0L : 256L;
                if (interfaceC18108L != null) {
                    List<C18124e> listM24322a = C18298s.m24322a(interfaceC18108L);
                    if (listM24322a != null) {
                        for (C18124e c18124e : listM24322a) {
                            String str = c18124e.f58299a;
                            if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                jM24316e |= m24316e(str, i10, bundle);
                            } else {
                                m24317f(c8587d, str, c18124e);
                            }
                        }
                    }
                } else if (c18126g != null) {
                    for (String str2 : c18126g.f58316a) {
                        if (TextUtils.equals(str2, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                            jM24316e |= m24316e(str2, i10, bundle);
                        } else {
                            m24317f(c8587d, str2, null);
                        }
                    }
                }
                c8587d.f29688e = jM24316e;
                playbackStateCompatM11187a = c8587d.m11187a();
            }
        }
        MediaSessionCompat.C8580f c8580f = mediaSessionCompat2.f29637a;
        c8580f.f29658f = playbackStateCompatM11187a;
        synchronized (c8580f.f29655c) {
            for (int iBeginBroadcast = c8580f.f29657e.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                try {
                    ((InterfaceC8588a) c8580f.f29657e.getBroadcastItem(iBeginBroadcast)).mo11104I3(playbackStateCompatM11187a);
                } catch (RemoteException unused) {
                }
            }
            c8580f.f29657e.finishBroadcast();
        }
        MediaSession mediaSession = c8580f.f29653a;
        if (playbackStateCompatM11187a.f29678x == null) {
            PlaybackState.Builder builderM11164d = PlaybackStateCompat.C8585b.m11164d();
            PlaybackStateCompat.C8585b.m11184x(builderM11164d, playbackStateCompatM11187a.f29667a, playbackStateCompatM11187a.f29668b, playbackStateCompatM11187a.f29670d, playbackStateCompatM11187a.f29674h);
            PlaybackStateCompat.C8585b.m11181u(builderM11164d, playbackStateCompatM11187a.f29669c);
            PlaybackStateCompat.C8585b.m11179s(builderM11164d, playbackStateCompatM11187a.f29671e);
            PlaybackStateCompat.C8585b.m11182v(builderM11164d, playbackStateCompatM11187a.f29673g);
            for (PlaybackStateCompat.CustomAction customAction : playbackStateCompatM11187a.f29675j) {
                PlaybackState.CustomAction customActionM11162b = customAction.f29683e;
                if (customActionM11162b == null) {
                    PlaybackState.CustomAction.Builder builderM11165e = PlaybackStateCompat.C8585b.m11165e(customAction.f29679a, customAction.f29680b, customAction.f29681c);
                    PlaybackStateCompat.C8585b.m11183w(builderM11165e, customAction.f29682d);
                    customActionM11162b = PlaybackStateCompat.C8585b.m11162b(builderM11165e);
                }
                PlaybackStateCompat.C8585b.m11161a(builderM11164d, customActionM11162b);
            }
            PlaybackStateCompat.C8585b.m11180t(builderM11164d, playbackStateCompatM11187a.f29676k);
            PlaybackStateCompat.C8586c.m11186b(builderM11164d, playbackStateCompatM11187a.f29677l);
            playbackStateCompatM11187a.f29678x = PlaybackStateCompat.C8585b.m11163c(builderM11164d);
        }
        mediaSession.setPlaybackState(playbackStateCompatM11187a.f29678x);
        C18126g c18126g2 = this.f58814e;
        if (c18126g2 != null && c18126g2.f58332i0) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        }
        if (c18126g2 != null && c18126g2.f58334j0) {
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
            mediaSessionCompat2.f29637a.f29653a.setExtras(bundle);
        }
        if (i10 == 0) {
            mediaSessionCompat2.m11108d(new MediaMetadataCompat(new Bundle()));
            return;
        }
        if (this.f58823n != null) {
            ComponentName componentName = this.f58815f;
            if (componentName == null) {
                activity = null;
            } else {
                Intent intent = new Intent();
                intent.setComponent(componentName);
                activity = PendingIntent.getActivity(this.f58810a, 0, intent, 201326592);
            }
            if (activity != null) {
                mediaSessionCompat2.f29637a.f29653a.setSessionActivity(activity);
            }
        }
        C18127h c18127h3 = this.f58823n;
        if (c18127h3 == null || (mediaSessionCompat = this.f58825p) == null || mediaInfo == null || (c9998k = mediaInfo.f54208d) == null) {
            return;
        }
        long j10 = c18127h3.m24137l() ? 0L : mediaInfo.f54209e;
        C9998k.m14235b0(1, "com.google.android.gms.cast.metadata.TITLE");
        String string = c9998k.f36581b.getString("com.google.android.gms.cast.metadata.TITLE");
        C9998k.m14235b0(1, "com.google.android.gms.cast.metadata.SUBTITLE");
        String string2 = c9998k.f36581b.getString("com.google.android.gms.cast.metadata.SUBTITLE");
        MediaSessionCompat mediaSessionCompat3 = this.f58825p;
        MediaMetadataCompat mediaMetadataCompatM11087b = mediaSessionCompat3 == null ? null : mediaSessionCompat3.f29638b.m11087b();
        MediaMetadataCompat.C8564b c8564b = mediaMetadataCompatM11087b == null ? new MediaMetadataCompat.C8564b() : new MediaMetadataCompat.C8564b(mediaMetadataCompatM11087b);
        C1199a<String, Integer> c1199a = MediaMetadataCompat.f29611d;
        if (c1199a.containsKey("android.media.metadata.DURATION") && c1199a.get("android.media.metadata.DURATION").intValue() != 0) {
            throw new IllegalArgumentException("The android.media.metadata.DURATION key cannot be used to put a long");
        }
        c8564b.f29618a.putLong("android.media.metadata.DURATION", j10);
        if (string != null) {
            c8564b.m11074a("android.media.metadata.TITLE", string);
            c8564b.m11074a("android.media.metadata.DISPLAY_TITLE", string);
        }
        if (string2 != null) {
            c8564b.m11074a("android.media.metadata.DISPLAY_SUBTITLE", string2);
        }
        mediaSessionCompat.m11108d(new MediaMetadataCompat(c8564b.f29618a));
        Uri uriM24318g = m24318g(c9998k);
        if (uriM24318g != null) {
            this.f58817h.m24297a(uriM24318g);
        } else {
            m24314c(null, 0);
        }
        Uri uriM24318g2 = m24318g(c9998k);
        if (uriM24318g2 != null) {
            this.f58818i.m24297a(uriM24318g2);
        } else {
            m24314c(null, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX INFO: renamed from: e */
    public final long m24316e(String str, int i10, Bundle bundle) {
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
            C18127h c18127h = this.f58823n;
            if (c18127h != null && c18127h.m24135j()) {
                C10006p c10006pM24132g = c18127h.m24132g();
                C20856m.m27427h(c10006pM24132g);
                if ((c10006pM24132g.f36631h & 128) != 0 || c10006pM24132g.f36615M != 0) {
                    return 16L;
                }
                Integer num = (Integer) c10006pM24132g.f36623Z.get(c10006pM24132g.f36626c);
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
        C18127h c18127h2 = this.f58823n;
        if (c18127h2 != null && c18127h2.m24135j()) {
            C10006p c10006pM24132g2 = c18127h2.m24132g();
            C20856m.m27427h(c10006pM24132g2);
            if ((c10006pM24132g2.f36631h & 64) != 0 || c10006pM24132g2.f36615M != 0) {
                return 32L;
            }
            Integer num2 = (Integer) c10006pM24132g2.f36623Z.get(c10006pM24132g2.f36626c);
            if (num2 != null && num2.intValue() < c10006pM24132g2.f36616Q.size() - 1) {
                return 32L;
            }
        }
        bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        return 0L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX INFO: renamed from: f */
    public final void m24317f(PlaybackStateCompat.C8587d c8587d, String str, C18124e c18124e) {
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
        Context context = this.f58810a;
        C18126g c18126g = this.f58814e;
        PlaybackStateCompat.CustomAction customAction = null;
        if (b10 == 0) {
            if (this.f58827r == null && c18126g != null) {
                C18732b c18732b = C18298s.f58831a;
                long j10 = c18126g.f58320c;
                if (j10 == 10000) {
                    i10 = c18126g.f58319b0;
                } else {
                    i10 = j10 != 30000 ? c18126g.f58317a0 : c18126g.f58321c0;
                }
                if (j10 == 10000) {
                    i11 = c18126g.f58337x;
                } else {
                    i11 = j10 != 30000 ? c18126g.f58336l : c18126g.f58338y;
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
                this.f58827r = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string, i11, null);
            }
            customAction = this.f58827r;
        } else if (b10 == 1) {
            if (this.f58828s == null && c18126g != null) {
                C18732b c18732b2 = C18298s.f58831a;
                long j11 = c18126g.f58320c;
                if (j11 == 10000) {
                    i12 = c18126g.f58325e0;
                } else {
                    i12 = j11 != 30000 ? c18126g.f58323d0 : c18126g.f58327f0;
                }
                if (j11 == 10000) {
                    i13 = c18126g.f58306L;
                } else {
                    i13 = j11 != 30000 ? c18126g.f58305H : c18126g.f58307M;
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
                this.f58828s = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_REWIND, string2, i13, null);
            }
            customAction = this.f58828s;
        } else if (b10 == 2) {
            if (this.f58829t == null && c18126g != null) {
                String string3 = context.getResources().getString(c18126g.f58329g0);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string3)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                int i14 = c18126g.f58308Q;
                if (i14 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f58829t = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string3, i14, null);
            }
            customAction = this.f58829t;
        } else if (b10 == 3) {
            if (this.f58830u == null && c18126g != null) {
                String string4 = context.getResources().getString(c18126g.f58329g0);
                if (TextUtils.isEmpty(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                }
                if (TextUtils.isEmpty(string4)) {
                    throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                }
                int i15 = c18126g.f58308Q;
                if (i15 == 0) {
                    throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                }
                this.f58830u = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string4, i15, null);
            }
            customAction = this.f58830u;
        } else if (c18124e != null) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("You must specify an action to build a CustomAction");
            }
            String str2 = c18124e.f58301c;
            if (TextUtils.isEmpty(str2)) {
                throw new IllegalArgumentException("You must specify a name to build a CustomAction");
            }
            int i16 = c18124e.f58300b;
            if (i16 == 0) {
                throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
            }
            customAction = new PlaybackStateCompat.CustomAction(str, str2, i16, null);
        }
        if (customAction != null) {
            c8587d.f29684a.add(customAction);
        }
    }

    /* JADX INFO: renamed from: g */
    public final Uri m24318g(C9998k c9998k) {
        C20653a c20653aM24089a;
        C18120a c18120a = this.f58811b.f37829f;
        if ((c18120a == null ? null : c18120a.m24088a0()) != null) {
            c20653aM24089a = C18122c.m24089a(c9998k);
        } else {
            ArrayList arrayList = c9998k.f36580a;
            c20653aM24089a = (arrayList == null || arrayList.isEmpty()) ? null : (C20653a) c9998k.f36580a.get(0);
        }
        if (c20653aM24089a == null) {
            return null;
        }
        return c20653aM24089a.f67123b;
    }

    /* JADX INFO: renamed from: h */
    public final void m24319h() {
        C18290k c18290k = this.f58819j;
        if (c18290k != null) {
            f58809v.m24856a("Stopping media notification.", new Object[0]);
            C18281b c18281b = c18290k.f58794j;
            c18281b.m24298b();
            c18281b.f58767e = null;
            NotificationManager notificationManager = c18290k.f58786b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m24320i(boolean z10) {
        if (this.f58811b.f37830g) {
            RunnableC13772d runnableC13772d = this.f58821l;
            HandlerC16861s0 handlerC16861s0 = this.f58820k;
            if (runnableC13772d != null) {
                handlerC16861s0.removeCallbacks(runnableC13772d);
            }
            Context context = this.f58810a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z10) {
                    handlerC16861s0.postDelayed(runnableC13772d, 1000L);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m24321j() {
        if (this.f58811b.f37830g) {
            this.f58820k.removeCallbacks(this.f58821l);
            Context context = this.f58810a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
        }
    }
}
