package J4;

import C3.C1005x;
import I3.C1302x;
import J3.C1334e;
import J4.C1373a3.a;
import K4.InterfaceC1621a;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import android.view.KeyEvent;
import com.apple.android.music.playback.model.PlaybackSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7054q;
import p509z3.C7059w;

/* JADX INFO: renamed from: J4.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1373a3 extends K4.A.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f8387z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1419k<K4.B.b> f8388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G2 f8389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K4.B f8390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f8391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f8392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f8393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C1384d f8394k;
    public final K4.A l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f f8395m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ComponentName f8396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public C1398f3 f8397o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f8398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f8399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public d.a f8400r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8401s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public e f8402t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Bundle f8403u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Uf.E<C1394f> f8404v;
    public Uf.E<C1394f> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public s4 f8405x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public z3.F.a f8406y;

    /* JADX INFO: renamed from: J4.a3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1419k<K4.B.b> f8411a;

        public b(Looper looper, C1419k<K4.B.b> c1419k) {
            super(looper);
            this.f8411a = c1419k;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            C1452q2.e eVar = (C1452q2.e) message.obj;
            C1419k<K4.B.b> c1419k = this.f8411a;
            if (c1419k.k(eVar)) {
                C1452q2.d dVar = eVar.f8960d;
                dVar.getClass();
                dVar.B();
                c1419k.o(eVar);
            }
        }
    }

    /* JADX INFO: renamed from: J4.a3$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements C1452q2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.B.b f8412a;

        public c(K4.B.b bVar) {
            this.f8412a = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != c.class) {
                return false;
            }
            return Objects.equals(this.f8412a, ((c) obj).f8412a);
        }

        public final int hashCode() {
            return Objects.hash(this.f8412a);
        }
    }

    /* JADX INFO: renamed from: J4.a3$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f8423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f8425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f8426d;

        public e(boolean z10, int i10, String str, Bundle bundle) {
            this.f8423a = z10;
            this.f8424b = i10;
            this.f8425c = str;
            this.f8426d = bundle == null ? Bundle.EMPTY : bundle;
        }
    }

    /* JADX INFO: renamed from: J4.a3$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f extends BroadcastReceiver {
        public f() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            KeyEvent keyEvent;
            if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                C1373a3.this.l.f10472b.f10650a.f10659a.dispatchMediaButtonEvent(keyEvent);
            }
        }
    }

    /* JADX INFO: renamed from: J4.a3$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void f(C1452q2.e eVar) throws RemoteException;
    }

    static {
        f8387z = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0058  */
    public C1373a3(G2 g10, Uri uri, Handler handler, Bundle bundle, boolean z10, Uf.l0 l0Var, Uf.l0 l0Var2, s4 s4Var, z3.F.a aVar, Bundle bundle2) {
        boolean z11;
        ComponentName componentName;
        ComponentName componentNameH;
        boolean z12;
        PendingIntent foregroundService;
        this.f8389f = g10;
        this.f8398p = z10;
        this.f8404v = l0Var;
        this.w = l0Var2;
        this.f8405x = s4Var;
        this.f8406y = aVar;
        this.f8403u = new Bundle(bundle2);
        Context context = g10.f8082f;
        this.f8390g = K4.B.a(context);
        this.f8391h = new d();
        C1419k<K4.B.b> c1419k = new C1419k<>(g10);
        this.f8388e = c1419k;
        this.f8399q = 300000L;
        this.f8392i = new b(g10.l.getLooper(), c1419k);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33) {
            z11 = false;
        } else {
            int i11 = C3.d0.f1720a;
            if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                z11 = false;
            } else {
                String str = Build.MANUFACTURER;
                if (str.equals("Google") || str.equals("motorola") || str.equals("vivo") || str.equals("Sony") || str.equals("Nothing") || str.equals(PlaybackSource.UNKNOWN)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
        }
        this.f8393j = z11;
        if (!l0Var2.isEmpty()) {
            L();
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers.size() == 1) {
            ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
            componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
        } else {
            if (!listQueryBroadcastReceivers.isEmpty()) {
                throw new IllegalStateException("Expected 1 broadcast receiver that handles android.intent.action.MEDIA_BUTTON, found " + listQueryBroadcastReceivers.size());
            }
            componentName = null;
        }
        this.f8396n = componentName;
        if (componentName == null || i10 < 31) {
            componentNameH = H(context, "androidx.media3.session.MediaLibraryService");
            componentNameH = componentNameH == null ? H(context, "androidx.media3.session.MediaSessionService") : componentNameH;
            z12 = (componentNameH == null || componentNameH.equals(componentName)) ? false : true;
        } else {
            z12 = false;
            componentNameH = componentName;
        }
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (componentNameH == null) {
            f fVar = new f();
            this.f8395m = fVar;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            String scheme = uri.getScheme();
            int i12 = C3.d0.f1720a;
            intentFilter.addDataScheme(scheme);
            if (i10 < 33) {
                context.registerReceiver(fVar, intentFilter);
            } else {
                context.registerReceiver(fVar, intentFilter, 4);
            }
            intent2.setPackage(context.getPackageName());
            foregroundService = PendingIntent.getBroadcast(context, 0, intent2, f8387z);
            componentNameH = new ComponentName(context, context.getClass());
        } else {
            intent2.setComponent(componentNameH);
            foregroundService = z12 ? PendingIntent.getForegroundService(context, 0, intent2, f8387z) : PendingIntent.getBroadcast(context, 0, intent2, f8387z);
            this.f8395m = null;
        }
        K4.A a10 = new K4.A(context, TextUtils.join(".", new String[]{"androidx.media3.session.id", g10.f8085i}), i10 >= 31 ? null : componentNameH, i10 < 31 ? foregroundService : null, bundle);
        this.l = a10;
        if (i10 >= 31 && componentName != null) {
            try {
                MediaSession mediaSession = a10.f10471a.f10479a;
                mediaSession.getClass();
                mediaSession.setMediaButtonBroadcastReceiver(componentName);
            } catch (IllegalArgumentException e10) {
                if (!Build.MANUFACTURER.equals("motorola")) {
                    throw e10;
                }
                C1005x.e("caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e10);
            }
        }
        PendingIntent pendingIntent = g10.f8096u;
        if (pendingIntent != null) {
            this.l.f10471a.f10479a.setSessionActivity(pendingIntent);
        }
        K4.A.f fVar2 = this.l.f10471a;
        synchronized (fVar2.f10482d) {
            fVar2.l = this;
            fVar2.f10479a.setCallback(this.f10474b, handler);
            synchronized (this.f10473a) {
                try {
                    this.f10475c = new WeakReference<>(fVar2);
                    K4.A.b.a aVar2 = this.f10476d;
                    if (aVar2 != null) {
                        aVar2.removeCallbacksAndMessages(null);
                    }
                    this.f10476d = new K4.A.b.a(handler.getLooper());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f8394k = this.f8393j ? new C1384d(context, new A3.a(this, 1)) : null;
    }

    public static void B(K4.A a10, ArrayList arrayList) {
        if (arrayList != null) {
            a10.getClass();
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                K4.A.g gVar = (K4.A.g) it.next();
                boolean zContains = hashSet.contains(Long.valueOf(gVar.f10492b));
                long j10 = gVar.f10492b;
                if (zContains) {
                    C1005x.e(C3.J.b(j10, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j10));
            }
        }
        K4.A.f fVar = a10.f10471a;
        fVar.f10486h = arrayList;
        MediaSession mediaSession = fVar.f10479a;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            K4.A.g gVar2 = (K4.A.g) it2.next();
            MediaSession.QueueItem queueItem = gVar2.f10493c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(gVar2.f10491a.b(), gVar2.f10492b);
                gVar2.f10493c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public static void C(K4.A a10, K4.z zVar) {
        K4.A.f fVar = a10.f10471a;
        fVar.f10487i = zVar;
        if (zVar.f10685b == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            Bundle bundle = zVar.f10684a;
            for (String str : bundle.keySet()) {
                Integer num = K4.z.f10682d.get(str);
                if (num == null) {
                    num = -1;
                }
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    builder.putLong(str, bundle.getLong(str));
                } else if (iIntValue == 1) {
                    builder.putText(str, bundle.getCharSequence(str));
                } else if (iIntValue == 2) {
                    builder.putBitmap(str, (Bitmap) bundle.getParcelable(str));
                } else if (iIntValue != 3) {
                    Object obj = bundle.get(str);
                    if (obj == null || (obj instanceof CharSequence)) {
                        builder.putText(str, (CharSequence) obj);
                    } else if (obj instanceof Long) {
                        builder.putLong(str, ((Long) obj).longValue());
                    }
                } else {
                    builder.putRating(str, (Rating) bundle.getParcelable(str));
                }
            }
            zVar.f10685b = builder.build();
        }
        fVar.f10479a.setMetadata(zVar.f10685b);
    }

    public static C7059w D(String str, Uri uri, String str2, Bundle bundle) {
        C7059w.c.a aVar = new C7059w.c.a();
        Uf.m0 m0Var = Uf.m0.f22823g;
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.l0 l0Var = Uf.l0.f22820e;
        List list = Collections.EMPTY_LIST;
        Uf.l0 l0Var2 = Uf.l0.f22820e;
        C7059w.f.a aVar2 = new C7059w.f.a();
        C7059w.h hVar = C7059w.h.f87090d;
        if (str == null) {
            str = "";
        }
        String str3 = str;
        C7059w.h.a aVar3 = new C7059w.h.a();
        aVar3.f87097a = uri;
        aVar3.f87098b = str2;
        aVar3.f87099c = bundle;
        return new C7059w(str3, new C7059w.d(aVar), null, new C7059w.f(aVar2), p509z3.y.f87122L, new C7059w.h(aVar3));
    }

    public static ComponentName H(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        return new ComponentName(serviceInfo.packageName, serviceInfo.name);
    }

    @Override // K4.A.b
    public final void A() {
        F(3, new I3.B(this), this.l.a(), true);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    public final K4.C E(n4 n4Var) {
        long j10;
        String str;
        int i10;
        int iG;
        String message;
        int i11;
        int i12;
        int i13;
        long j11;
        C1373a3 c1373a3 = this;
        int i14 = 1;
        e eVar = c1373a3.f8402t;
        if (eVar != null && eVar.f8423a) {
            new Bundle(eVar.f8426d).putAll(c1373a3.f8403u);
            ArrayList arrayList = new ArrayList();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String str2 = eVar.f8425c;
            str2.getClass();
            return new K4.C(7, -1L, 0L, 0.0f, 0L, eVar.f8424b, str2, jElapsedRealtime, arrayList, -1L, eVar.f8426d);
        }
        p509z3.D dA = n4Var.a();
        boolean z10 = n4Var.h(16) && !n4Var.l0();
        boolean z11 = dA != null || C3.d0.X(n4Var, c1373a3.f8398p);
        int i15 = 7;
        if (dA == null) {
            Uf.L<String> l = C1463t.f9003a;
            if (n4Var.a() == null) {
                int playbackState = n4Var.getPlaybackState();
                if (playbackState == 1) {
                    i15 = 0;
                } else if (playbackState != 2) {
                    if (playbackState != 3) {
                        if (playbackState != 4) {
                            throw new IllegalArgumentException(F9.c.a(playbackState, "Unrecognized State: "));
                        }
                        i15 = 1;
                    } else if (z11) {
                        i15 = 2;
                    } else {
                        i15 = 3;
                    }
                } else if (z11) {
                    i15 = 2;
                } else {
                    i15 = 6;
                }
            }
        }
        int i16 = i15;
        z3.F.a aVarD = k4.d(c1373a3.f8406y, n4Var.L());
        long j12 = 128;
        int i17 = 0;
        while (i17 < aVarD.f86459a.f86832a.size()) {
            int iB = aVarD.f86459a.b(i17);
            if (iB == i14) {
                i13 = i14;
                j11 = z11 ? 516L : 514L;
            } else if (iB == 2) {
                i13 = i14;
                j11 = 16384;
            } else if (iB != 3) {
                i13 = i14;
                if (iB != 31) {
                    switch (iB) {
                        case 5:
                            j11 = 256;
                            break;
                        case 6:
                        case 7:
                            j11 = 16;
                            break;
                        case 8:
                        case 9:
                            j11 = 32;
                            break;
                        case 10:
                            j11 = 4096;
                            break;
                        case 11:
                            j11 = 8;
                            break;
                        case 12:
                            j11 = 64;
                            break;
                        case 13:
                            j11 = 4194304;
                            break;
                        case 14:
                            j11 = 2621440;
                            break;
                        case 15:
                            j11 = 262144;
                            break;
                        default:
                            j11 = 0;
                            break;
                    }
                } else {
                    j11 = 240640;
                }
            } else {
                i13 = i14;
                j11 = 1;
            }
            j12 |= j11;
            i17++;
            i14 = i13;
        }
        int i18 = i14;
        if (!c1373a3.w.isEmpty() && C1394f.c(2, c1373a3.f8404v)) {
            j12 &= -17;
        }
        if (!c1373a3.w.isEmpty() && C1394f.c(3, c1373a3.f8404v)) {
            j12 &= -33;
        }
        if (!z10) {
            j12 &= -257;
        }
        long j13 = j12;
        int i19 = -1;
        if (n4Var.h(17)) {
            int iZ = n4Var.Z();
            Uf.L<String> l10 = C1463t.f9003a;
            j10 = iZ == -1 ? -1L : iZ;
        } else {
            j10 = -1;
        }
        float f10 = n4Var.getPlaybackParameters().f86454a;
        float f11 = (n4Var.isPlaying() && z10) ? f10 : 0.0f;
        Bundle bundle = dA != null ? new Bundle(dA.f86450c) : new Bundle();
        if (dA == null && eVar != null) {
            bundle.putAll(eVar.f8426d);
        }
        bundle.putAll(c1373a3.f8403u);
        bundle.putFloat("EXO_SPEED", f10);
        C7059w c7059wM0 = n4Var.m0();
        if (c7059wM0 != null) {
            String str3 = c7059wM0.f86989a;
            if (!"".equals(str3)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str3);
            }
        }
        long currentPosition = z10 ? n4Var.getCurrentPosition() : -1L;
        long bufferedPosition = z10 ? n4Var.getBufferedPosition() : -1L;
        ArrayList arrayList2 = new ArrayList();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        int i20 = 0;
        while (i20 < c1373a3.f8404v.size()) {
            C1394f c1394f = c1373a3.f8404v.get(i20);
            r4 r4Var = c1394f.f8543a;
            if (r4Var != null && c1394f.f8551i && r4Var.f8989a == 0) {
                s4 s4Var = c1373a3.f8405x;
                if (r4Var != null) {
                    s4Var.getClass();
                    if (s4Var.f9002a.contains(r4Var)) {
                        i12 = i18;
                    } else {
                        i11 = c1394f.f8544b;
                        if (i11 == i19 && aVarD.a(i11)) {
                            i12 = i18;
                        } else {
                            i12 = 0;
                        }
                    }
                } else {
                    i11 = c1394f.f8544b;
                    if (i11 == i19) {
                    }
                    i12 = 0;
                }
                String str4 = r4Var.f8990b;
                if (i12 != 0 || C1394f.n(str4)) {
                    int i21 = c1394f.f8545c;
                    int i22 = i21 != 0 ? i18 : 0;
                    Uri uri = c1394f.f8547e;
                    int i23 = uri != null ? i18 : 0;
                    Bundle bundle2 = c1394f.f8549g;
                    Bundle bundle3 = r4Var.f8991c;
                    if (i22 != 0 || i23 != 0 || !bundle2.isEmpty()) {
                        bundle3 = new Bundle(bundle3);
                    }
                    if (!bundle2.isEmpty()) {
                        bundle3.putAll(bundle2);
                    }
                    if (i22 != 0) {
                        bundle3.putInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", i21);
                    }
                    if (i23 != 0) {
                        uri.getClass();
                        bundle3.putString("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_URI_COMPAT", uri.toString());
                    }
                    if (TextUtils.isEmpty(str4)) {
                        throw new IllegalArgumentException("You must specify an action to build a CustomAction");
                    }
                    CharSequence charSequence = c1394f.f8548f;
                    if (TextUtils.isEmpty(charSequence)) {
                        throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                    }
                    int i24 = c1394f.f8546d;
                    if (i24 == 0) {
                        throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                    }
                    arrayList2.add(new K4.C.b(str4, charSequence, i24, bundle3));
                } else {
                    i20 = i20;
                }
            } else {
                i20 = i20;
            }
            i20++;
            c1373a3 = this;
            i19 = -1;
        }
        if (dA == null) {
            if (eVar != null) {
                iG = eVar.f8424b;
                message = eVar.f8425c;
            } else {
                str = null;
                i10 = 0;
            }
            return new K4.C(i16, currentPosition, bufferedPosition, f11, j13, i10, str, jElapsedRealtime2, arrayList2, j10, bundle);
        }
        Uf.L<String> l11 = C1463t.f9003a;
        iG = C1463t.g(dA.f86448a);
        message = dA.getMessage();
        str = message;
        i10 = iG;
        return new K4.C(i16, currentPosition, bufferedPosition, f11, j13, i10, str, jElapsedRealtime2, arrayList2, j10, bundle);
    }

    public final void F(final int i10, final g gVar, final K4.B.b bVar, final boolean z10) {
        G2 g10 = this.f8389f;
        if (g10.p()) {
            return;
        }
        if (bVar != null) {
            C3.d0.S(g10.l, new Runnable() { // from class: J4.Y2
                @Override // java.lang.Runnable
                public final void run() {
                    C1373a3 c1373a3 = this.f8353a;
                    G2 g11 = c1373a3.f8389f;
                    if (g11.p()) {
                        return;
                    }
                    boolean zIsActive = c1373a3.l.f10471a.f10479a.isActive();
                    int i11 = i10;
                    K4.B.b bVar2 = bVar;
                    if (!zIsActive) {
                        StringBuilder sbC = C1334e.c(i11, "Ignore incoming player command before initialization. command=", ", pid=");
                        sbC.append(bVar2.f10503a.f10505b);
                        C1005x.g(sbC.toString());
                        return;
                    }
                    C1452q2.e eVarK = c1373a3.K(bVar2);
                    if (!c1373a3.f8388e.l(eVarK, i11)) {
                        if (i11 != 1 || g11.f8095t.getPlayWhenReady()) {
                            return;
                        }
                        C1005x.g("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                        return;
                    }
                    g11.z(eVarK);
                    g11.f8081e.getClass();
                    try {
                        gVar.f(eVarK);
                    } catch (RemoteException e10) {
                        C1005x.h("Exception in " + eVarK, e10);
                    }
                    if (z10) {
                        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                        sparseBooleanArray.append(i11, true);
                        g11.w(eVarK, new z3.F.a(new C7054q(sparseBooleanArray)));
                    }
                }
            });
            return;
        }
        C1005x.b("RemoteUserInfo is null, ignoring command=" + i10);
    }

    public final void G(final r4 r4Var, final int i10, final g gVar, final K4.B.b bVar) {
        if (bVar != null) {
            C3.d0.S(this.f8389f.l, new Runnable() { // from class: J4.S2
                @Override // java.lang.Runnable
                public final void run() {
                    C1373a3.g gVar2 = gVar;
                    C1373a3 c1373a3 = this.f8263a;
                    if (c1373a3.f8389f.p()) {
                        return;
                    }
                    boolean zIsActive = c1373a3.l.f10471a.f10479a.isActive();
                    r4 r4Var2 = r4Var;
                    int i11 = i10;
                    K4.B.b bVar2 = bVar;
                    if (!zIsActive) {
                        StringBuilder sb2 = new StringBuilder("Ignore incoming session command before initialization. command=");
                        sb2.append(r4Var2 == null ? Integer.valueOf(i11) : r4Var2.f8990b);
                        sb2.append(", pid=");
                        sb2.append(bVar2.f10503a.f10505b);
                        C1005x.g(sb2.toString());
                        return;
                    }
                    C1452q2.e eVarK = c1373a3.K(bVar2);
                    C1419k<K4.B.b> c1419k = c1373a3.f8388e;
                    if (r4Var2 != null) {
                        if (!c1419k.n(eVarK, r4Var2)) {
                            return;
                        }
                    } else if (!c1419k.m(eVarK, i11)) {
                        return;
                    }
                    try {
                        gVar2.f(eVarK);
                    } catch (RemoteException e10) {
                        C1005x.h("Exception in " + eVarK, e10);
                    }
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object objValueOf = r4Var;
        if (r4Var == null) {
            objValueOf = Integer.valueOf(i10);
        }
        sb2.append(objValueOf);
        C1005x.b(sb2.toString());
    }

    public final void I(final C7059w c7059w, final boolean z10, final boolean z11) {
        F(31, new g() { // from class: J4.L2
            @Override // J4.C1373a3.g
            public final void f(C1452q2.e eVar) {
                C1373a3 c1373a3 = this.f8174a;
                c1373a3.getClass();
                Zf.q qVarX = c1373a3.f8389f.x(eVar, Uf.E.E(c7059w), -1, com.google.android.exoplayer2.C.TIME_UNSET);
                C1373a3.a aVar = c1373a3.new a(eVar, z10, z11);
                qVarX.o(new Zf.m.a(qVarX, aVar), Zf.h.INSTANCE);
            }
        }, this.l.a(), false);
    }

    public final void J(s4 s4Var, z3.F.a aVar) {
        boolean z10 = this.f8406y.a(17) != aVar.a(17);
        this.f8405x = s4Var;
        this.f8406y = aVar;
        if (!this.w.isEmpty()) {
            M();
        }
        G2 g10 = this.f8389f;
        if (z10) {
            C3.d0.S(g10.l, new V2(this, 0, g10.f8095t));
        } else {
            N(g10.f8095t);
        }
    }

    public final C1452q2.e K(K4.B.b bVar) {
        C1452q2.e eVarG = this.f8388e.g(bVar);
        if (eVarG == null) {
            C1452q2.e eVar = new C1452q2.e(bVar, 0, 0, this.f8390g.b(bVar), new c(bVar), Bundle.EMPTY);
            C1452q2.c cVarS = this.f8389f.s(eVar);
            this.f8388e.a(bVar, eVar, cVarS.f8953a, cVarS.f8954b);
            G2 g10 = this.f8389f;
            if (!g10.f8073A || !G2.q(eVar)) {
                g10.f8081e.p(g10.f8087k, eVar);
            }
            eVarG = eVar;
        }
        b bVar2 = this.f8392i;
        long j10 = this.f8399q;
        bVar2.removeMessages(1001, eVarG);
        bVar2.sendMessageDelayed(bVar2.obtainMessage(1001, eVarG), j10);
        return eVarG;
    }

    public final void L() {
        C1384d c1384d;
        this.f8404v = C1394f.j(C1394f.g(this.w, this.f8405x, this.f8406y), true, true, 9);
        if (this.f8393j && ((c1384d = this.f8394k) == null || !c1384d.f8471e.get())) {
            this.f8403u.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.f8404v.isEmpty() || C1394f.c(2, this.f8404v)) ? false : true);
            this.f8403u.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        } else {
            this.f8403u.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !C1394f.c(2, this.f8404v));
            this.f8403u.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !C1394f.c(3, this.f8404v));
        }
    }

    public final void M() {
        boolean z10 = this.f8403u.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z11 = this.f8403u.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        L();
        if (this.f8403u.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z10 && this.f8403u.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z11) {
            return;
        }
        this.l.f10471a.f10479a.setExtras(this.f8403u);
    }

    public final void N(n4 n4Var) {
        C3.d0.S(this.f8389f.l, new D1(this, 1, n4Var));
    }

    @Override // K4.A.b
    public final void a(K4.y yVar) {
        if (yVar != null) {
            F(20, new O2(this, yVar, -1), this.l.a(), false);
        }
    }

    @Override // K4.A.b
    public final void b(K4.y yVar, int i10) {
        if (yVar != null) {
            if (i10 == -1 || i10 >= 0) {
                F(20, new O2(this, yVar, i10), this.l.a(), false);
            }
        }
    }

    @Override // K4.A.b
    public final void c(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            resultReceiver.send(0, this.f8389f.f8086j.b());
        } else {
            final r4 r4Var = new r4(str, Bundle.EMPTY);
            G(r4Var, 0, new g() { // from class: J4.Q2
                @Override // J4.C1373a3.g
                public final void f(C1452q2.e eVar) {
                    C1373a3 c1373a3 = this.f8235a;
                    Bundle bundle2 = bundle;
                    if (bundle2 == null) {
                        c1373a3.getClass();
                        bundle2 = Bundle.EMPTY;
                    }
                    Zf.q qVarT = c1373a3.f8389f.t(eVar, r4Var, bundle2);
                    ResultReceiver resultReceiver2 = resultReceiver;
                    if (resultReceiver2 != null) {
                        qVarT.o(new U2(qVarT, 0, resultReceiver2), Zf.h.INSTANCE);
                    }
                }
            }, this.l.a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    @Override // K4.A.b
    public final void d(String str, Bundle bundle) {
        boolean zBooleanValue;
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        r4 r4Var = new r4(str, bundle);
        boolean zN = C1394f.n(str);
        K4.A a10 = this.l;
        if (!zN) {
            G(r4Var, 0, new N2(this, r4Var, bundle), a10.a());
            return;
        }
        try {
            C1394f c1394fD = C1394f.d(r4Var);
            if (!c1394fD.b()) {
                C1005x.g("Can't execute predefined custom command: ".concat(str));
                return;
            }
            Object obj = c1394fD.f8552j;
            r4 r4Var2 = c1394fD.f8543a;
            if (r4Var2 != null) {
                F3.m.y(r4Var2.f8989a == 40010);
                obj.getClass();
                G(null, 40010, new Q0(this, (p509z3.G) obj), a10.a());
                return;
            }
            n4 n4Var = this.f8389f.f8095t;
            int i10 = c1394fD.f8544b;
            if (i10 != 1) {
                zBooleanValue = false;
            } else if (obj != null) {
                zBooleanValue = ((Boolean) obj).booleanValue();
            } else if (n4Var.getPlayWhenReady()) {
                zBooleanValue = false;
            } else {
                zBooleanValue = true;
            }
            if (zBooleanValue) {
                F(1, new P2(this), a10.a(), false);
            } else if (i10 != 31) {
                F(i10, new T2(this, c1394fD), a10.a(), true);
            } else {
                obj.getClass();
                I((C7059w) obj, false, false);
            }
        } catch (RuntimeException e10) {
            C1005x.h("Failed to convert predefined custom command: " + r4Var.f8990b, e10);
        }
    }

    @Override // K4.A.b
    public final void e() {
        F(12, new I3.G(this, 2), this.l.a(), true);
    }

    @Override // K4.A.b
    public final boolean f(Intent intent) {
        return this.f8389f.v(new C1452q2.e(this.l.a(), 0, 0, false, null, Bundle.EMPTY), intent);
    }

    @Override // K4.A.b
    public final void g() {
        F(1, new Z(this, 1), this.l.a(), true);
    }

    @Override // K4.A.b
    public final void h() {
        F(1, new P2(this), this.l.a(), false);
    }

    @Override // K4.A.b
    public final void i(String str, Bundle bundle) {
        I(D(str, null, null, bundle), true, true);
    }

    @Override // K4.A.b
    public final void j(String str, Bundle bundle) {
        I(D(null, null, str, bundle), true, true);
    }

    @Override // K4.A.b
    public final void k(Uri uri, Bundle bundle) {
        I(D(null, uri, null, bundle), true, true);
    }

    @Override // K4.A.b
    public final void l() {
        F(2, new R2(this), this.l.a(), true);
    }

    @Override // K4.A.b
    public final void m(String str, Bundle bundle) {
        I(D(str, null, null, bundle), true, false);
    }

    @Override // K4.A.b
    public final void n(String str, Bundle bundle) {
        I(D(null, null, str, bundle), true, false);
    }

    @Override // K4.A.b
    public final void o(Uri uri, Bundle bundle) {
        I(D(null, uri, null, bundle), true, false);
    }

    @Override // K4.A.b
    public final void p(K4.y yVar) {
        if (yVar == null) {
            return;
        }
        F(20, new W2(this, yVar), this.l.a(), true);
    }

    @Override // K4.A.b
    public final void q() {
        F(11, new C1302x(this, 2), this.l.a(), true);
    }

    @Override // K4.A.b
    public final void r(long j10) {
        F(5, new X2(this, j10), this.l.a(), true);
    }

    @Override // K4.A.b
    public final void s(final float f10) {
        if (f10 <= 0.0f) {
            return;
        }
        F(13, new g() { // from class: J4.K2
            @Override // J4.C1373a3.g
            public final void f(C1452q2.e eVar) {
                this.f8165a.f8389f.f8095t.j(f10);
            }
        }, this.l.a(), true);
    }

    @Override // K4.A.b
    public final void t(K4.D d10) {
        u(d10);
    }

    @Override // K4.A.b
    public final void u(K4.D d10) {
        p509z3.G gQ = C1463t.q(d10);
        if (gQ != null) {
            G(null, 40010, new Q0(this, gQ), this.l.a());
            return;
        }
        C1005x.g("Ignoring invalid RatingCompat " + d10);
    }

    @Override // K4.A.b
    public final void v(int i10) {
        F(15, new C1395f0(this, i10), this.l.a(), true);
    }

    @Override // K4.A.b
    public final void w(int i10) {
        F(14, new I3.I(this, i10), this.l.a(), true);
    }

    @Override // K4.A.b
    public final void x() {
        boolean zH = this.f8389f.f8095t.h(9);
        K4.A a10 = this.l;
        if (zH) {
            F(9, new A6.e(this, 1), a10.a(), true);
        } else {
            F(8, new I3.F(this, 2), a10.a(), true);
        }
    }

    @Override // K4.A.b
    public final void y() {
        boolean zH = this.f8389f.f8095t.h(7);
        K4.A a10 = this.l;
        if (zH) {
            F(7, new G8.v(this), a10.a(), true);
        } else {
            F(6, new G8.w(this, 2), a10.a(), true);
        }
    }

    @Override // K4.A.b
    public final void z(final long j10) {
        if (j10 < 0) {
            return;
        }
        F(10, new g() { // from class: J4.M2
            @Override // J4.C1373a3.g
            public final void f(C1452q2.e eVar) {
                this.f8189a.f8389f.f8095t.seekToDefaultPosition((int) j10);
            }
        }, this.l.a(), true);
    }

    /* JADX INFO: renamed from: J4.a3$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d implements C1452q2.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f8415c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p509z3.y f8413a = p509z3.y.f87122L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f8414b = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f8416d = com.google.android.exoplayer2.C.TIME_UNSET;

        /* JADX INFO: renamed from: J4.a3$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Zf.l<Bitmap> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p509z3.y f8418a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f8419b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Uri f8420c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ long f8421d;

            public a(p509z3.y yVar, String str, Uri uri, long j10) {
                this.f8418a = yVar;
                this.f8419b = str;
                this.f8420c = uri;
                this.f8421d = j10;
            }

            @Override // Zf.l
            public final void a(Throwable th2) {
                if (this != C1373a3.this.f8400r) {
                    return;
                }
                C1005x.g("Failed to load bitmap: " + th2.getMessage());
            }

            @Override // Zf.l
            public final void onSuccess(Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                d dVar = d.this;
                C1373a3 c1373a3 = C1373a3.this;
                if (this != c1373a3.f8400r) {
                    return;
                }
                C1373a3.C(c1373a3.l, C1463t.n(this.f8418a, this.f8419b, this.f8420c, this.f8421d, bitmap2));
                G2 g10 = C1373a3.this.f8389f;
                C3.d0.S(g10.f8090o, new RunnableC1496z2(g10, 0));
            }
        }

        public d() {
        }

        @Override // J4.C1452q2.d
        public final void a(int i10, List<C1394f> list) {
            C1373a3 c1373a3 = C1373a3.this;
            c1373a3.N(c1373a3.f8389f.f8095t);
        }

        @Override // J4.C1452q2.d
        public final void b(int i10, u4 u4Var, boolean z10, boolean z11, int i11) {
            t();
            C1373a3 c1373a3 = C1373a3.this;
            c1373a3.N(c1373a3.f8389f.f8095t);
        }

        @Override // J4.C1452q2.d
        public final void e(int i10, r4 r4Var, Bundle bundle) {
            boolean zIsEmpty = bundle.isEmpty();
            Bundle bundle2 = r4Var.f8991c;
            if (zIsEmpty) {
                bundle = bundle2;
            } else if (!bundle2.isEmpty()) {
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putAll(bundle);
                bundle = bundle3;
            }
            K4.A a10 = C1373a3.this.l;
            a10.getClass();
            String str = r4Var.f8990b;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("event cannot be null or empty");
            }
            a10.f10471a.f10479a.sendSessionEvent(str, bundle);
        }

        @Override // J4.C1452q2.d
        public final void f(int i10, Bundle bundle) {
            F3.m.n(!bundle.containsKey("EXO_SPEED"));
            F3.m.n(!bundle.containsKey("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID"));
            Bundle bundle2 = new Bundle(bundle);
            C1373a3 c1373a3 = C1373a3.this;
            c1373a3.f8403u = bundle2;
            if (!c1373a3.w.isEmpty()) {
                c1373a3.L();
            }
            c1373a3.l.f10471a.f10479a.setExtras(c1373a3.f8403u);
            c1373a3.N(c1373a3.f8389f.f8095t);
        }

        @Override // J4.C1452q2.d
        public final void h(int i10, z3.F.a aVar) {
            t();
            C1373a3 c1373a3 = C1373a3.this;
            n4 n4Var = c1373a3.f8389f.f8095t;
            int i11 = n4Var.h(20) ? 4 : 0;
            if (c1373a3.f8401s != i11) {
                c1373a3.f8401s = i11;
                c1373a3.l.f10471a.f10479a.setFlags(i11 | 3);
            }
            c1373a3.N(n4Var);
        }

        public final void l() {
            int i10;
            C1398f3 c1398f3;
            C1373a3 c1373a3 = C1373a3.this;
            n4 n4Var = c1373a3.f8389f.f8095t;
            if (n4Var.Q().f86812a == 0) {
                c1398f3 = null;
            } else {
                z3.F.a aVarL = n4Var.L();
                if (aVarL.f86459a.a(26, 34)) {
                    i10 = aVarL.f86459a.a(25, 33) ? 2 : 1;
                } else {
                    i10 = 0;
                }
                Handler handler = new Handler(n4Var.f86971a.getApplicationLooper());
                int iJ = n4Var.h(23) ? n4Var.J() : 0;
                C7052o c7052oQ = n4Var.Q();
                c1398f3 = new C1398f3(i10, c7052oQ.f86814c, iJ, c7052oQ.f86815d, handler, n4Var);
            }
            c1373a3.f8397o = c1398f3;
            K4.A a10 = c1373a3.l;
            if (c1398f3 == null) {
                a10.f10471a.f10479a.setPlaybackToLocal((n4Var.h(21) ? n4Var.getAudioAttributes() : C7043f.f86736i).c());
                return;
            }
            K4.A.f fVar = a10.f10471a;
            fVar.getClass();
            if (c1398f3.f10532e == null) {
                c1398f3.f10532e = new K4.E(c1398f3, c1398f3.f10528a, c1398f3.f10529b, c1398f3.f10531d, c1398f3.f10530c, 0);
            }
            fVar.f10479a.setPlaybackToRemote(c1398f3.f10532e);
        }

        public final void m(C7059w c7059w) {
            t();
            u();
            C1373a3 c1373a3 = C1373a3.this;
            if (c7059w == null) {
                c1373a3.l.f10471a.f10479a.setRatingType(0);
            } else {
                K4.A a10 = c1373a3.l;
                a10.f10471a.f10479a.setRatingType(C1463t.w(c7059w.f86992d.f87177i));
            }
            c1373a3.N(c1373a3.f8389f.f8095t);
        }

        public final void n() {
            t();
            u();
        }

        public final void o(int i10, n4 n4Var) throws RemoteException {
            s(n4Var.n0());
            p(n4Var.h(18) ? n4Var.X() : p509z3.y.f87122L);
            n4Var.o0();
            n();
            r(n4Var.getShuffleModeEnabled());
            q(n4Var.getRepeatMode());
            n4Var.Q();
            l();
            C1373a3 c1373a3 = C1373a3.this;
            c1373a3.getClass();
            int i11 = n4Var.h(20) ? 4 : 0;
            if (c1373a3.f8401s != i11) {
                c1373a3.f8401s = i11;
                c1373a3.l.f10471a.f10479a.setFlags(i11 | 3);
            }
            m(n4Var.m0());
        }

        public final void p(p509z3.y yVar) {
            t();
            C1373a3 c1373a3 = C1373a3.this;
            CharSequence queueTitle = c1373a3.l.f10472b.f10650a.f10659a.getQueueTitle();
            CharSequence charSequence = yVar.f87169a;
            if (TextUtils.equals(queueTitle, charSequence)) {
                return;
            }
            n4 n4Var = c1373a3.f8389f.f8095t;
            if (!c1373a3.f8406y.a(17) || !n4Var.L().a(17)) {
                charSequence = null;
            }
            c1373a3.l.f10471a.f10479a.setQueueTitle(charSequence);
        }

        public final void q(int i10) throws RemoteException {
            K4.A a10 = C1373a3.this.l;
            int iP = C1463t.p(i10);
            K4.A.f fVar = a10.f10471a;
            if (fVar.f10488j != iP) {
                fVar.f10488j = iP;
                synchronized (fVar.f10482d) {
                    for (int iBeginBroadcast = fVar.f10484f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                        try {
                            ((InterfaceC1621a) fVar.f10484f.getBroadcastItem(iBeginBroadcast)).onRepeatModeChanged(iP);
                        } catch (RemoteException | SecurityException e10) {
                            C1005x.e("Dead object in setRepeatMode.", e10);
                        }
                    }
                    fVar.f10484f.finishBroadcast();
                }
            }
        }

        public final void r(boolean z10) {
            K4.A a10 = C1373a3.this.l;
            Uf.L<String> l = C1463t.f9003a;
            K4.A.f fVar = a10.f10471a;
            if (fVar.f10489k != z10) {
                fVar.f10489k = z10 ? 1 : 0;
                synchronized (fVar.f10482d) {
                    for (int iBeginBroadcast = fVar.f10484f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                        try {
                            ((InterfaceC1621a) fVar.f10484f.getBroadcastItem(iBeginBroadcast)).l1(z10 ? 1 : 0);
                        } catch (RemoteException | SecurityException e10) {
                            C1005x.e("Dead object in setShuffleMode.", e10);
                        }
                    }
                    fVar.f10484f.finishBroadcast();
                }
            }
        }

        public final void s(p509z3.M m10) {
            t();
            v(m10);
            u();
        }

        public final void t() {
            C1373a3.this.getClass();
        }

        public final void u() {
            long j10;
            Uri uri;
            p509z3.y yVar;
            Bitmap bitmap;
            Uri uri2;
            C1373a3 c1373a3 = C1373a3.this;
            n4 n4Var = c1373a3.f8389f.f8095t;
            C7059w c7059wM0 = n4Var.m0();
            p509z3.y yVarO0 = n4Var.o0();
            boolean zH = n4Var.h(16);
            long duration = com.google.android.exoplayer2.C.TIME_UNSET;
            if ((!zH || !n4Var.l0()) && n4Var.h(16)) {
                duration = n4Var.getDuration();
            }
            String str = c7059wM0 != null ? c7059wM0.f86989a : "";
            Uri uri3 = (c7059wM0 == null || (uri2 = c7059wM0.f86994f.f87094a) == null) ? null : uri2;
            if (Objects.equals(this.f8413a, yVarO0) && Objects.equals(this.f8414b, str) && Objects.equals(this.f8415c, uri3) && this.f8416d == duration) {
                return;
            }
            this.f8414b = str;
            this.f8415c = uri3;
            this.f8413a = yVarO0;
            this.f8416d = duration;
            G2 g10 = c1373a3.f8389f;
            Zf.q<Bitmap> qVarA = g10.f8088m.a(yVarO0);
            if (qVarA != null) {
                c1373a3.f8400r = null;
                if (qVarA.isDone()) {
                    try {
                        bitmap = (Bitmap) Zf.m.i1(qVarA);
                    } catch (CancellationException | ExecutionException e10) {
                        C1005x.g("Failed to load bitmap: " + e10.getMessage());
                        j10 = duration;
                        uri = uri3;
                        yVar = yVarO0;
                        yVarO0 = yVar;
                        uri3 = uri;
                        duration = j10;
                        bitmap = null;
                    }
                } else {
                    j10 = duration;
                    uri = uri3;
                    yVar = yVarO0;
                    a aVar = new a(yVar, str, uri, j10);
                    str = str;
                    c1373a3.f8400r = aVar;
                    Handler handler = g10.l;
                    Objects.requireNonNull(handler);
                    qVarA.o(new Zf.m.a(qVarA, aVar), new K3.A(handler));
                    yVarO0 = yVar;
                    uri3 = uri;
                    duration = j10;
                    bitmap = null;
                }
            } else {
                j10 = duration;
                uri = uri3;
                yVar = yVarO0;
                yVarO0 = yVar;
                uri3 = uri;
                duration = j10;
                bitmap = null;
            }
            C1373a3.C(c1373a3.l, C1463t.n(yVarO0, str, uri3, duration, bitmap));
        }

        public final void v(p509z3.M m10) {
            C1373a3 c1373a3 = C1373a3.this;
            if (!(c1373a3.f8406y.a(17) && c1373a3.f8389f.f8095t.L().a(17)) || m10.p()) {
                C1373a3.B(c1373a3.l, null);
                return;
            }
            Uf.L<String> l = C1463t.f9003a;
            final ArrayList arrayList = new ArrayList();
            z3.M.d dVar = new z3.M.d();
            for (int i10 = 0; i10 < m10.o(); i10++) {
                arrayList.add(m10.m(i10, dVar, 0L).f86534c);
            }
            final ArrayList arrayList2 = new ArrayList();
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            Runnable runnable = new Runnable() { // from class: J4.h3
                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmap;
                    C1373a3.d dVar2 = this.f8605a;
                    dVar2.getClass();
                    int iIncrementAndGet = atomicInteger.incrementAndGet();
                    ArrayList arrayList3 = arrayList;
                    if (iIncrementAndGet != arrayList3.size()) {
                        return;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int i11 = 0;
                    while (true) {
                        ArrayList arrayList5 = arrayList2;
                        if (i11 >= arrayList5.size()) {
                            C1373a3.B(C1373a3.this.l, arrayList4);
                            return;
                        }
                        Zf.q qVar = (Zf.q) arrayList5.get(i11);
                        if (qVar != null) {
                            try {
                                bitmap = (Bitmap) Zf.m.i1(qVar);
                            } catch (CancellationException | ExecutionException e10) {
                                C1005x.c("Failed to get bitmap", e10);
                                bitmap = null;
                            }
                        } else {
                            bitmap = null;
                        }
                        arrayList4.add(new K4.A.g(null, C1463t.i((C7059w) arrayList3.get(i11), bitmap), i11 == -1 ? -1L : i11));
                        i11++;
                    }
                }
            };
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                byte[] bArr = ((C7059w) arrayList.get(i11)).f86992d.f87179k;
                if (bArr == null) {
                    arrayList2.add(null);
                    runnable.run();
                } else {
                    G2 g10 = c1373a3.f8389f;
                    Zf.q<Bitmap> qVarC = g10.f8088m.c(bArr);
                    arrayList2.add(qVarC);
                    Handler handler = g10.l;
                    Objects.requireNonNull(handler);
                    qVarC.o(runnable, new K3.A(handler));
                }
            }
        }

        @Override // J4.C1452q2.d
        public final void B() {
        }
    }

    /* JADX INFO: renamed from: J4.a3$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Zf.l<C1452q2.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1452q2.e f8407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f8408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f8409c;

        public a(C1452q2.e eVar, boolean z10, boolean z11) {
            this.f8407a = eVar;
            this.f8408b = z10;
            this.f8409c = z11;
        }

        @Override // Zf.l
        public final void onSuccess(C1452q2.f fVar) {
            final C1452q2.f fVar2 = fVar;
            G2 g10 = C1373a3.this.f8389f;
            Handler handler = g10.l;
            final C1452q2.e eVar = this.f8407a;
            final boolean z10 = this.f8408b;
            final boolean z11 = this.f8409c;
            C3.d0.S(handler, new A2(g10, eVar, new Runnable() { // from class: J4.Z2
                @Override // java.lang.Runnable
                public final void run() {
                    C1373a3 c1373a3 = C1373a3.this;
                    n4 n4Var = c1373a3.f8389f.f8095t;
                    k4.f(n4Var, fVar2);
                    int playbackState = n4Var.getPlaybackState();
                    if (z10) {
                        if (playbackState == 1) {
                            if (n4Var.h(2)) {
                                n4Var.prepare();
                            }
                        } else if (playbackState == 4 && n4Var.h(4)) {
                            n4Var.seekToDefaultPosition();
                        }
                    }
                    boolean z12 = z11;
                    if (z12 && n4Var.h(1)) {
                        n4Var.play();
                    }
                    SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                    for (int i10 : new int[]{31, 2}) {
                        F3.m.y(!false);
                        sparseBooleanArray.append(i10, true);
                    }
                    if (z12) {
                        F3.m.y(!false);
                        sparseBooleanArray.append(1, true);
                    }
                    F3.m.y(true);
                    c1373a3.f8389f.w(eVar, new z3.F.a(new C7054q(sparseBooleanArray)));
                }
            }));
        }

        @Override // Zf.l
        public final void a(Throwable th2) {
        }
    }
}
