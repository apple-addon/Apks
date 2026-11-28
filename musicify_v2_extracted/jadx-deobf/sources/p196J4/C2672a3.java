package p196J4;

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
import com.google.android.exoplayer2.C16311C;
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
import p003A3.RunnableC0046a;
import p006A6.C0079e;
import p047C3.C0496J;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p118F9.C1357c;
import p138G8.C1601v;
import p138G8.C1602w;
import p174I3.C2181B;
import p174I3.C2186F;
import p174I3.C2187G;
import p174I3.C2189I;
import p174I3.C2252x;
import p195J3.C2495e;
import p196J4.C2672a3.a;
import p216K3.ExecutorC3153A;
import p217K4.C3202A;
import p217K4.C3203B;
import p217K4.C3204C;
import p217K4.C3205D;
import p217K4.C3206E;
import p217K4.C3232y;
import p217K4.C3233z;
import p217K4.InterfaceC3208a;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p434Uf.C6809l0;
import p434Uf.C6811m0;
import p533Zf.C8293m;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceC8292l;
import p533Zf.InterfaceFutureC8297q;
import p987z3.AbstractC25706G;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25727f;
import p987z3.C25736o;
import p987z3.C25738q;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.a3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2672a3 extends C3202A.b {

    /* JADX INFO: renamed from: z */
    public static final int f8480z;

    /* JADX INFO: renamed from: e */
    public final C2728k<C3203B.b> f8481e;

    /* JADX INFO: renamed from: f */
    public final C2572G2 f8482f;

    /* JADX INFO: renamed from: g */
    public final C3203B f8483g;

    /* JADX INFO: renamed from: h */
    public final d f8484h;

    /* JADX INFO: renamed from: i */
    public final b f8485i;

    /* JADX INFO: renamed from: j */
    public final boolean f8486j;

    /* JADX INFO: renamed from: k */
    public final C2686d f8487k;

    /* JADX INFO: renamed from: l */
    public final C3202A f8488l;

    /* JADX INFO: renamed from: m */
    public final f f8489m;

    /* JADX INFO: renamed from: n */
    public final ComponentName f8490n;

    /* JADX INFO: renamed from: o */
    public C2702f3 f8491o;

    /* JADX INFO: renamed from: p */
    public final boolean f8492p;

    /* JADX INFO: renamed from: q */
    public volatile long f8493q;

    /* JADX INFO: renamed from: r */
    public d.a f8494r;

    /* JADX INFO: renamed from: s */
    public int f8495s;

    /* JADX INFO: renamed from: t */
    public e f8496t;

    /* JADX INFO: renamed from: u */
    public Bundle f8497u;

    /* JADX INFO: renamed from: v */
    public AbstractC6765E<C2698f> f8498v;

    /* JADX INFO: renamed from: w */
    public AbstractC6765E<C2698f> f8499w;

    /* JADX INFO: renamed from: x */
    public C2781s4 f8500x;

    /* JADX INFO: renamed from: y */
    public InterfaceC25705F.a f8501y;

    /* JADX INFO: renamed from: J4.a3$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Handler {

        /* JADX INFO: renamed from: a */
        public final C2728k<C3203B.b> f8506a;

        public b(Looper looper, C2728k<C3203B.b> c2728k) {
            super(looper);
            this.f8506a = c2728k;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            C2767q2.e eVar = (C2767q2.e) message.obj;
            C2728k<C3203B.b> c2728k = this.f8506a;
            if (c2728k.m4469k(eVar)) {
                C2767q2.d dVar = eVar.f9068d;
                dVar.getClass();
                dVar.mo4294B();
                c2728k.m4473o(eVar);
            }
        }
    }

    /* JADX INFO: renamed from: J4.a3$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements C2767q2.d {

        /* JADX INFO: renamed from: a */
        public final C3203B.b f8507a;

        public c(C3203B.b bVar) {
            this.f8507a = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != c.class) {
                return false;
            }
            return Objects.equals(this.f8507a, ((c) obj).f8507a);
        }

        public final int hashCode() {
            return Objects.hash(this.f8507a);
        }
    }

    /* JADX INFO: renamed from: J4.a3$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final boolean f8518a;

        /* JADX INFO: renamed from: b */
        public final int f8519b;

        /* JADX INFO: renamed from: c */
        public final String f8520c;

        /* JADX INFO: renamed from: d */
        public final Bundle f8521d;

        public e(boolean z10, int i10, String str, Bundle bundle) {
            this.f8518a = z10;
            this.f8519b = i10;
            this.f8520c = str;
            this.f8521d = bundle == null ? Bundle.EMPTY : bundle;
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
                C2672a3.this.f8488l.f10592b.f10772a.f10781a.dispatchMediaButtonEvent(keyEvent);
            }
        }
    }

    /* JADX INFO: renamed from: J4.a3$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        /* JADX INFO: renamed from: f */
        void mo219f(C2767q2.e eVar) throws RemoteException;
    }

    static {
        f8480z = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0058  */
    public C2672a3(C2572G2 c2572g2, Uri uri, Handler handler, Bundle bundle, boolean z10, C6809l0 c6809l0, C6809l0 c6809l1, C2781s4 c2781s4, InterfaceC25705F.a aVar, Bundle bundle2) {
        boolean z11;
        ComponentName componentName;
        ComponentName componentNameM4257H;
        boolean z12;
        PendingIntent foregroundService;
        this.f8482f = c2572g2;
        this.f8492p = z10;
        this.f8498v = c6809l0;
        this.f8499w = c6809l1;
        this.f8500x = c2781s4;
        this.f8501y = aVar;
        this.f8497u = new Bundle(bundle2);
        Context context = c2572g2.f8173f;
        this.f8483g = C3203B.m5051a(context);
        this.f8484h = new d();
        C2728k<C3203B.b> c2728k = new C2728k<>(c2572g2);
        this.f8481e = c2728k;
        this.f8493q = 300000L;
        this.f8485i = new b(c2572g2.f8179l.getLooper(), c2728k);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33) {
            z11 = false;
        } else {
            int i11 = C0519d0.f1713a;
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
        this.f8486j = z11;
        if (!c6809l1.isEmpty()) {
            m4265L();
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
        this.f8490n = componentName;
        if (componentName == null || i10 < 31) {
            componentNameM4257H = m4257H(context, "androidx.media3.session.MediaLibraryService");
            componentNameM4257H = componentNameM4257H == null ? m4257H(context, "androidx.media3.session.MediaSessionService") : componentNameM4257H;
            z12 = (componentNameM4257H == null || componentNameM4257H.equals(componentName)) ? false : true;
        } else {
            z12 = false;
            componentNameM4257H = componentName;
        }
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON", uri);
        if (componentNameM4257H == null) {
            f fVar = new f();
            this.f8489m = fVar;
            IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
            String scheme = uri.getScheme();
            int i12 = C0519d0.f1713a;
            intentFilter.addDataScheme(scheme);
            if (i10 < 33) {
                context.registerReceiver(fVar, intentFilter);
            } else {
                context.registerReceiver(fVar, intentFilter, 4);
            }
            intent2.setPackage(context.getPackageName());
            foregroundService = PendingIntent.getBroadcast(context, 0, intent2, f8480z);
            componentNameM4257H = new ComponentName(context, context.getClass());
        } else {
            intent2.setComponent(componentNameM4257H);
            foregroundService = z12 ? PendingIntent.getForegroundService(context, 0, intent2, f8480z) : PendingIntent.getBroadcast(context, 0, intent2, f8480z);
            this.f8489m = null;
        }
        C3202A c3202a = new C3202A(context, TextUtils.join(".", new String[]{"androidx.media3.session.id", c2572g2.f8176i}), i10 >= 31 ? null : componentNameM4257H, i10 < 31 ? foregroundService : null, bundle);
        this.f8488l = c3202a;
        if (i10 >= 31 && componentName != null) {
            try {
                MediaSession mediaSession = c3202a.f10591a.f10599a;
                mediaSession.getClass();
                mediaSession.setMediaButtonBroadcastReceiver(componentName);
            } catch (IllegalArgumentException e10) {
                if (!Build.MANUFACTURER.equals("motorola")) {
                    throw e10;
                }
                C0550x.m1060e("caught IllegalArgumentException on a motorola device when attempting to set the media button broadcast receiver. See https://github.com/androidx/media/issues/1730 for details.", e10);
            }
        }
        PendingIntent pendingIntent = c2572g2.f8188u;
        if (pendingIntent != null) {
            this.f8488l.f10591a.f10599a.setSessionActivity(pendingIntent);
        }
        C3202A.f fVar2 = this.f8488l.f10591a;
        synchronized (fVar2.f10602d) {
            fVar2.f10610l = this;
            fVar2.f10599a.setCallback(this.f10594b, handler);
            synchronized (this.f10593a) {
                try {
                    this.f10595c = new WeakReference<>(fVar2);
                    C3202A.b.a aVar2 = this.f10596d;
                    if (aVar2 != null) {
                        aVar2.removeCallbacksAndMessages(null);
                    }
                    this.f10596d = new C3202A.b.a(handler.getLooper());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.f8487k = this.f8486j ? new C2686d(context, new RunnableC0046a(this, 1)) : null;
    }

    /* JADX INFO: renamed from: B */
    public static void m4254B(C3202A c3202a, ArrayList arrayList) {
        if (arrayList != null) {
            c3202a.getClass();
            HashSet hashSet = new HashSet();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C3202A.g gVar = (C3202A.g) it.next();
                boolean zContains = hashSet.contains(Long.valueOf(gVar.f10613b));
                long j10 = gVar.f10613b;
                if (zContains) {
                    C0550x.m1060e(C0496J.m865b(j10, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                }
                hashSet.add(Long.valueOf(j10));
            }
        }
        C3202A.f fVar = c3202a.f10591a;
        fVar.f10606h = arrayList;
        MediaSession mediaSession = fVar.f10599a;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C3202A.g gVar2 = (C3202A.g) it2.next();
            MediaSession.QueueItem queueItem = gVar2.f10614c;
            if (queueItem == null) {
                MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(gVar2.f10612a.m5091b(), gVar2.f10613b);
                gVar2.f10614c = queueItem2;
                queueItem = queueItem2;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    /* JADX INFO: renamed from: C */
    public static void m4255C(C3202A c3202a, C3233z c3233z) {
        C3202A.f fVar = c3202a.f10591a;
        fVar.f10607i = c3233z;
        if (c3233z.f10807b == null) {
            MediaMetadata.Builder builder = new MediaMetadata.Builder();
            Bundle bundle = c3233z.f10806a;
            for (String str : bundle.keySet()) {
                Integer num = C3233z.f10804d.get(str);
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
            c3233z.f10807b = builder.build();
        }
        fVar.f10599a.setMetadata(c3233z.f10807b);
    }

    /* JADX INFO: renamed from: D */
    public static C25744w m4256D(String str, Uri uri, String str2, Bundle bundle) {
        C25744w.c.a aVar = new C25744w.c.a();
        C6811m0 c6811m0 = C6811m0.f23115g;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        List list = Collections.EMPTY_LIST;
        C6809l0 c6809l1 = C6809l0.f23112e;
        C25744w.f.a aVar2 = new C25744w.f.a();
        C25744w.h hVar = C25744w.h.f89030d;
        if (str == null) {
            str = "";
        }
        String str3 = str;
        C25744w.h.a aVar3 = new C25744w.h.a();
        aVar3.f89037a = uri;
        aVar3.f89038b = str2;
        aVar3.f89039c = bundle;
        return new C25744w(str3, new C25744w.d(aVar), null, new C25744w.f(aVar2), C25746y.f89063L, new C25744w.h(aVar3));
    }

    /* JADX INFO: renamed from: H */
    public static ComponentName m4257H(Context context, String str) {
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

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: A */
    public final void mo4258A() {
        m4260F(3, new C2181B(this), this.f8488l.m5041a(), true);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX INFO: renamed from: E */
    public final C3204C m4259E(C2751n4 c2751n4) {
        long j10;
        String str;
        int i10;
        int iM4624g;
        String message;
        int i11;
        int i12;
        int i13;
        long j11;
        C2672a3 c2672a3 = this;
        int i14 = 1;
        e eVar = c2672a3.f8496t;
        if (eVar != null && eVar.f8518a) {
            new Bundle(eVar.f8521d).putAll(c2672a3.f8497u);
            ArrayList arrayList = new ArrayList();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String str2 = eVar.f8520c;
            str2.getClass();
            return new C3204C(7, -1L, 0L, 0.0f, 0L, eVar.f8519b, str2, jElapsedRealtime, arrayList, -1L, eVar.f8521d);
        }
        C25703D c25703dMo4096a = c2751n4.mo4096a();
        boolean z10 = c2751n4.mo4110h(16) && !c2751n4.mo4119l0();
        boolean z11 = c25703dMo4096a != null || C0519d0.m979X(c2751n4, c2672a3.f8492p);
        int i15 = 7;
        if (c25703dMo4096a == null) {
            AbstractC6772L<String> abstractC6772L = C2782t.f9111a;
            if (c2751n4.mo4096a() == null) {
                int playbackState = c2751n4.getPlaybackState();
                if (playbackState == 1) {
                    i15 = 0;
                } else if (playbackState != 2) {
                    if (playbackState != 3) {
                        if (playbackState != 4) {
                            throw new IllegalArgumentException(C1357c.m2282a(playbackState, "Unrecognized State: "));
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
        InterfaceC25705F.a aVarM4488d = C2733k4.m4488d(c2672a3.f8501y, c2751n4.mo4081L());
        long j12 = 128;
        int i17 = 0;
        while (i17 < aVarM4488d.f88377a.f88763a.size()) {
            int iM32149b = aVarM4488d.f88377a.m32149b(i17);
            if (iM32149b == i14) {
                i13 = i14;
                j11 = z11 ? 516L : 514L;
            } else if (iM32149b == 2) {
                i13 = i14;
                j11 = 16384;
            } else if (iM32149b != 3) {
                i13 = i14;
                if (iM32149b != 31) {
                    switch (iM32149b) {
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
        if (!c2672a3.f8499w.isEmpty() && C2698f.m4358c(2, c2672a3.f8498v)) {
            j12 &= -17;
        }
        if (!c2672a3.f8499w.isEmpty() && C2698f.m4358c(3, c2672a3.f8498v)) {
            j12 &= -33;
        }
        if (!z10) {
            j12 &= -257;
        }
        long j13 = j12;
        int i19 = -1;
        if (c2751n4.mo4110h(17)) {
            int iMo4095Z = c2751n4.mo4095Z();
            AbstractC6772L<String> abstractC6772L2 = C2782t.f9111a;
            j10 = iMo4095Z == -1 ? -1L : iMo4095Z;
        } else {
            j10 = -1;
        }
        float f10 = c2751n4.getPlaybackParameters().f88372a;
        float f11 = (c2751n4.isPlaying() && z10) ? f10 : 0.0f;
        Bundle bundle = c25703dMo4096a != null ? new Bundle(c25703dMo4096a.f88368c) : new Bundle();
        if (c25703dMo4096a == null && eVar != null) {
            bundle.putAll(eVar.f8521d);
        }
        bundle.putAll(c2672a3.f8497u);
        bundle.putFloat("EXO_SPEED", f10);
        C25744w c25744wM4525m0 = c2751n4.m4525m0();
        if (c25744wM4525m0 != null) {
            String str3 = c25744wM4525m0.f88925a;
            if (!"".equals(str3)) {
                bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str3);
            }
        }
        long currentPosition = z10 ? c2751n4.getCurrentPosition() : -1L;
        long bufferedPosition = z10 ? c2751n4.getBufferedPosition() : -1L;
        ArrayList arrayList2 = new ArrayList();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        int i20 = 0;
        while (i20 < c2672a3.f8498v.size()) {
            C2698f c2698f = c2672a3.f8498v.get(i20);
            C2775r4 c2775r4 = c2698f.f8641a;
            if (c2775r4 != null && c2698f.f8649i && c2775r4.f9097a == 0) {
                C2781s4 c2781s4 = c2672a3.f8500x;
                if (c2775r4 != null) {
                    c2781s4.getClass();
                    if (c2781s4.f9110a.contains(c2775r4)) {
                        i12 = i18;
                    } else {
                        i11 = c2698f.f8642b;
                        if (i11 == i19 && aVarM4488d.m32077a(i11)) {
                            i12 = i18;
                        } else {
                            i12 = 0;
                        }
                    }
                } else {
                    i11 = c2698f.f8642b;
                    if (i11 == i19) {
                    }
                    i12 = 0;
                }
                String str4 = c2775r4.f9098b;
                if (i12 != 0 || C2698f.m4366n(str4)) {
                    int i21 = c2698f.f8643c;
                    int i22 = i21 != 0 ? i18 : 0;
                    Uri uri = c2698f.f8645e;
                    int i23 = uri != null ? i18 : 0;
                    Bundle bundle2 = c2698f.f8647g;
                    Bundle bundle3 = c2775r4.f9099c;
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
                    CharSequence charSequence = c2698f.f8646f;
                    if (TextUtils.isEmpty(charSequence)) {
                        throw new IllegalArgumentException("You must specify a name to build a CustomAction");
                    }
                    int i24 = c2698f.f8644d;
                    if (i24 == 0) {
                        throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
                    }
                    arrayList2.add(new C3204C.b(str4, charSequence, i24, bundle3));
                } else {
                    i20 = i20;
                }
            } else {
                i20 = i20;
            }
            i20++;
            c2672a3 = this;
            i19 = -1;
        }
        if (c25703dMo4096a == null) {
            if (eVar != null) {
                iM4624g = eVar.f8519b;
                message = eVar.f8520c;
            } else {
                str = null;
                i10 = 0;
            }
            return new C3204C(i16, currentPosition, bufferedPosition, f11, j13, i10, str, jElapsedRealtime2, arrayList2, j10, bundle);
        }
        AbstractC6772L<String> abstractC6772L3 = C2782t.f9111a;
        iM4624g = C2782t.m4624g(c25703dMo4096a.f88366a);
        message = c25703dMo4096a.getMessage();
        str = message;
        i10 = iM4624g;
        return new C3204C(i16, currentPosition, bufferedPosition, f11, j13, i10, str, jElapsedRealtime2, arrayList2, j10, bundle);
    }

    /* JADX INFO: renamed from: F */
    public final void m4260F(final int i10, final g gVar, final C3203B.b bVar, final boolean z10) {
        C2572G2 c2572g2 = this.f8482f;
        if (c2572g2.m4226p()) {
            return;
        }
        if (bVar != null) {
            C0519d0.m974S(c2572g2.f8179l, new Runnable() { // from class: J4.Y2
                @Override // java.lang.Runnable
                public final void run() {
                    C2672a3 c2672a3 = this.f8446a;
                    C2572G2 c2572g3 = c2672a3.f8482f;
                    if (c2572g3.m4226p()) {
                        return;
                    }
                    boolean zIsActive = c2672a3.f8488l.f10591a.f10599a.isActive();
                    int i11 = i10;
                    C3203B.b bVar2 = bVar;
                    if (!zIsActive) {
                        StringBuilder sbM3981c = C2495e.m3981c(i11, "Ignore incoming player command before initialization. command=", ", pid=");
                        sbM3981c.append(bVar2.f10624a.f10626b);
                        C0550x.m1062g(sbM3981c.toString());
                        return;
                    }
                    C2767q2.e eVarM4264K = c2672a3.m4264K(bVar2);
                    if (!c2672a3.f8481e.m4470l(eVarM4264K, i11)) {
                        if (i11 != 1 || c2572g3.f8187t.getPlayWhenReady()) {
                            return;
                        }
                        C0550x.m1062g("Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
                        return;
                    }
                    c2572g3.m4235z(eVarM4264K);
                    c2572g3.f8172e.getClass();
                    try {
                        gVar.mo219f(eVarM4264K);
                    } catch (RemoteException e10) {
                        C0550x.m1063h("Exception in " + eVarM4264K, e10);
                    }
                    if (z10) {
                        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                        sparseBooleanArray.append(i11, true);
                        c2572g3.m4232w(eVarM4264K, new InterfaceC25705F.a(new C25738q(sparseBooleanArray)));
                    }
                }
            });
            return;
        }
        C0550x.m1057b("RemoteUserInfo is null, ignoring command=" + i10);
    }

    /* JADX INFO: renamed from: G */
    public final void m4261G(final C2775r4 c2775r4, final int i10, final g gVar, final C3203B.b bVar) {
        if (bVar != null) {
            C0519d0.m974S(this.f8482f.f8179l, new Runnable() { // from class: J4.S2
                @Override // java.lang.Runnable
                public final void run() {
                    C2672a3.g gVar2 = gVar;
                    C2672a3 c2672a3 = this.f8356a;
                    if (c2672a3.f8482f.m4226p()) {
                        return;
                    }
                    boolean zIsActive = c2672a3.f8488l.f10591a.f10599a.isActive();
                    C2775r4 c2775r5 = c2775r4;
                    int i11 = i10;
                    C3203B.b bVar2 = bVar;
                    if (!zIsActive) {
                        StringBuilder sb2 = new StringBuilder("Ignore incoming session command before initialization. command=");
                        sb2.append(c2775r5 == null ? Integer.valueOf(i11) : c2775r5.f9098b);
                        sb2.append(", pid=");
                        sb2.append(bVar2.f10624a.f10626b);
                        C0550x.m1062g(sb2.toString());
                        return;
                    }
                    C2767q2.e eVarM4264K = c2672a3.m4264K(bVar2);
                    C2728k<C3203B.b> c2728k = c2672a3.f8481e;
                    if (c2775r5 != null) {
                        if (!c2728k.m4472n(eVarM4264K, c2775r5)) {
                            return;
                        }
                    } else if (!c2728k.m4471m(eVarM4264K, i11)) {
                        return;
                    }
                    try {
                        gVar2.mo219f(eVarM4264K);
                    } catch (RemoteException e10) {
                        C0550x.m1063h("Exception in " + eVarM4264K, e10);
                    }
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder("RemoteUserInfo is null, ignoring command=");
        Object objValueOf = c2775r4;
        if (c2775r4 == null) {
            objValueOf = Integer.valueOf(i10);
        }
        sb2.append(objValueOf);
        C0550x.m1057b(sb2.toString());
    }

    /* JADX INFO: renamed from: I */
    public final void m4262I(final C25744w c25744w, final boolean z10, final boolean z11) {
        m4260F(31, new g() { // from class: J4.L2
            @Override // p196J4.C2672a3.g
            /* JADX INFO: renamed from: f */
            public final void mo219f(C2767q2.e eVar) {
                C2672a3 c2672a3 = this.f8267a;
                c2672a3.getClass();
                InterfaceFutureC8297q interfaceFutureC8297qM4233x = c2672a3.f8482f.m4233x(eVar, AbstractC6765E.m9119E(c25744w), -1, C16311C.TIME_UNSET);
                C2672a3.a aVar = c2672a3.new a(eVar, z10, z11);
                interfaceFutureC8297qM4233x.mo8594o(new C8293m.a(interfaceFutureC8297qM4233x, aVar), EnumC8288h.INSTANCE);
            }
        }, this.f8488l.m5041a(), false);
    }

    /* JADX INFO: renamed from: J */
    public final void m4263J(C2781s4 c2781s4, InterfaceC25705F.a aVar) {
        boolean z10 = this.f8501y.m32077a(17) != aVar.m32077a(17);
        this.f8500x = c2781s4;
        this.f8501y = aVar;
        if (!this.f8499w.isEmpty()) {
            m4266M();
        }
        C2572G2 c2572g2 = this.f8482f;
        if (z10) {
            C0519d0.m974S(c2572g2.f8179l, new RunnableC2646V2(this, 0, c2572g2.f8187t));
        } else {
            m4267N(c2572g2.f8187t);
        }
    }

    /* JADX INFO: renamed from: K */
    public final C2767q2.e m4264K(C3203B.b bVar) {
        C2767q2.e eVarM4465g = this.f8481e.m4465g(bVar);
        if (eVarM4465g == null) {
            C2767q2.e eVar = new C2767q2.e(bVar, 0, 0, this.f8483g.m5052b(bVar), new c(bVar), Bundle.EMPTY);
            C2767q2.c cVarM4228s = this.f8482f.m4228s(eVar);
            this.f8481e.m4459a(bVar, eVar, cVarM4228s.f9061a, cVarM4228s.f9062b);
            C2572G2 c2572g2 = this.f8482f;
            if (!c2572g2.f8164A || !C2572G2.m4210q(eVar)) {
                c2572g2.f8172e.mo4605p(c2572g2.f8178k, eVar);
            }
            eVarM4465g = eVar;
        }
        b bVar2 = this.f8485i;
        long j10 = this.f8493q;
        bVar2.removeMessages(1001, eVarM4465g);
        bVar2.sendMessageDelayed(bVar2.obtainMessage(1001, eVarM4465g), j10);
        return eVarM4465g;
    }

    /* JADX INFO: renamed from: L */
    public final void m4265L() {
        C2686d c2686d;
        this.f8498v = C2698f.m4362j(C2698f.m4360g(this.f8499w, this.f8500x, this.f8501y), true, true, 9);
        if (this.f8486j && ((c2686d = this.f8487k) == null || !c2686d.f8566e.get())) {
            this.f8497u.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", (this.f8498v.isEmpty() || C2698f.m4358c(2, this.f8498v)) ? false : true);
            this.f8497u.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        } else {
            this.f8497u.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", !C2698f.m4358c(2, this.f8498v));
            this.f8497u.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", !C2698f.m4358c(3, this.f8498v));
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m4266M() {
        boolean z10 = this.f8497u.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false);
        boolean z11 = this.f8497u.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false);
        m4265L();
        if (this.f8497u.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", false) == z10 && this.f8497u.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", false) == z11) {
            return;
        }
        this.f8488l.f10591a.f10599a.setExtras(this.f8497u);
    }

    /* JADX INFO: renamed from: N */
    public final void m4267N(C2751n4 c2751n4) {
        C0519d0.m974S(this.f8482f.f8179l, new RunnableC2556D1(this, 1, c2751n4));
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: a */
    public final void mo4268a(C3232y c3232y) {
        if (c3232y != null) {
            m4260F(20, new C2612O2(this, c3232y, -1), this.f8488l.m5041a(), false);
        }
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: b */
    public final void mo4269b(C3232y c3232y, int i10) {
        if (c3232y != null) {
            if (i10 == -1 || i10 >= 0) {
                m4260F(20, new C2612O2(this, c3232y, i10), this.f8488l.m5041a(), false);
            }
        }
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: c */
    public final void mo4270c(String str, final Bundle bundle, final ResultReceiver resultReceiver) {
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (str.equals("androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN") && resultReceiver != null) {
            resultReceiver.send(0, this.f8482f.f8177j.m4657b());
        } else {
            final C2775r4 c2775r4 = new C2775r4(str, Bundle.EMPTY);
            m4261G(c2775r4, 0, new g() { // from class: J4.Q2
                @Override // p196J4.C2672a3.g
                /* JADX INFO: renamed from: f */
                public final void mo219f(C2767q2.e eVar) {
                    C2672a3 c2672a3 = this.f8328a;
                    Bundle bundle2 = bundle;
                    if (bundle2 == null) {
                        c2672a3.getClass();
                        bundle2 = Bundle.EMPTY;
                    }
                    InterfaceFutureC8297q interfaceFutureC8297qM4229t = c2672a3.f8482f.m4229t(eVar, c2775r4, bundle2);
                    ResultReceiver resultReceiver2 = resultReceiver;
                    if (resultReceiver2 != null) {
                        interfaceFutureC8297qM4229t.mo8594o(new RunnableC2641U2(interfaceFutureC8297qM4229t, 0, resultReceiver2), EnumC8288h.INSTANCE);
                    }
                }
            }, this.f8488l.m5041a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: d */
    public final void mo4271d(String str, Bundle bundle) {
        boolean zBooleanValue;
        if (str.equals("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST")) {
            return;
        }
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        C2775r4 c2775r4 = new C2775r4(str, bundle);
        boolean zM4366n = C2698f.m4366n(str);
        C3202A c3202a = this.f8488l;
        if (!zM4366n) {
            m4261G(c2775r4, 0, new C2607N2(this, c2775r4, bundle), c3202a.m5041a());
            return;
        }
        try {
            C2698f c2698fM4359d = C2698f.m4359d(c2775r4);
            if (!c2698fM4359d.m4367b()) {
                C0550x.m1062g("Can't execute predefined custom command: ".concat(str));
                return;
            }
            Object obj = c2698fM4359d.f8650j;
            C2775r4 c2775r5 = c2698fM4359d.f8641a;
            if (c2775r5 != null) {
                C1255m.m2211y(c2775r5.f9097a == 40010);
                obj.getClass();
                m4261G(null, 40010, new C2620Q0(this, (AbstractC25706G) obj), c3202a.m5041a());
                return;
            }
            C2751n4 c2751n4 = this.f8482f.f8187t;
            int i10 = c2698fM4359d.f8642b;
            if (i10 != 1) {
                zBooleanValue = false;
            } else if (obj != null) {
                zBooleanValue = ((Boolean) obj).booleanValue();
            } else if (c2751n4.getPlayWhenReady()) {
                zBooleanValue = false;
            } else {
                zBooleanValue = true;
            }
            if (zBooleanValue) {
                m4260F(1, new C2617P2(this), c3202a.m5041a(), false);
            } else if (i10 != 31) {
                m4260F(i10, new C2636T2(this, c2698fM4359d), c3202a.m5041a(), true);
            } else {
                obj.getClass();
                m4262I((C25744w) obj, false, false);
            }
        } catch (RuntimeException e10) {
            C0550x.m1063h("Failed to convert predefined custom command: " + c2775r4.f9098b, e10);
        }
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: e */
    public final void mo4272e() {
        m4260F(12, new C2187G(this, 2), this.f8488l.m5041a(), true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: f */
    public final boolean mo4273f(Intent intent) {
        return this.f8482f.m4231v(new C2767q2.e(this.f8488l.m5041a(), 0, 0, false, null, Bundle.EMPTY), intent);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: g */
    public final void mo4274g() {
        m4260F(1, new C2663Z(this, 1), this.f8488l.m5041a(), true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: h */
    public final void mo4275h() {
        m4260F(1, new C2617P2(this), this.f8488l.m5041a(), false);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: i */
    public final void mo4276i(String str, Bundle bundle) {
        m4262I(m4256D(str, null, null, bundle), true, true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: j */
    public final void mo4277j(String str, Bundle bundle) {
        m4262I(m4256D(null, null, str, bundle), true, true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: k */
    public final void mo4278k(Uri uri, Bundle bundle) {
        m4262I(m4256D(null, uri, null, bundle), true, true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: l */
    public final void mo4279l() {
        m4260F(2, new C2626R2(this), this.f8488l.m5041a(), true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: m */
    public final void mo4280m(String str, Bundle bundle) {
        m4262I(m4256D(str, null, null, bundle), true, false);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: n */
    public final void mo4281n(String str, Bundle bundle) {
        m4262I(m4256D(null, null, str, bundle), true, false);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: o */
    public final void mo4282o(Uri uri, Bundle bundle) {
        m4262I(m4256D(null, uri, null, bundle), true, false);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: p */
    public final void mo4283p(C3232y c3232y) {
        if (c3232y == null) {
            return;
        }
        m4260F(20, new C2651W2(this, c3232y), this.f8488l.m5041a(), true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: q */
    public final void mo4284q() {
        m4260F(11, new C2252x(this, 2), this.f8488l.m5041a(), true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: r */
    public final void mo4285r(long j10) {
        m4260F(5, new C2656X2(this, j10), this.f8488l.m5041a(), true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: s */
    public final void mo4286s(final float f10) {
        if (f10 <= 0.0f) {
            return;
        }
        m4260F(13, new g() { // from class: J4.K2
            @Override // p196J4.C2672a3.g
            /* JADX INFO: renamed from: f */
            public final void mo219f(C2767q2.e eVar) {
                this.f8258a.f8482f.f8187t.mo4114j(f10);
            }
        }, this.f8488l.m5041a(), true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: t */
    public final void mo4287t(C3205D c3205d) {
        mo4288u(c3205d);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: u */
    public final void mo4288u(C3205D c3205d) {
        AbstractC25706G abstractC25706GM4634q = C2782t.m4634q(c3205d);
        if (abstractC25706GM4634q != null) {
            m4261G(null, 40010, new C2620Q0(this, abstractC25706GM4634q), this.f8488l.m5041a());
            return;
        }
        C0550x.m1062g("Ignoring invalid RatingCompat " + c3205d);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: v */
    public final void mo4289v(int i10) {
        m4260F(15, new C2699f0(this, i10), this.f8488l.m5041a(), true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: w */
    public final void mo4290w(int i10) {
        m4260F(14, new C2189I(this, i10), this.f8488l.m5041a(), true);
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: x */
    public final void mo4291x() {
        boolean zMo4110h = this.f8482f.f8187t.mo4110h(9);
        C3202A c3202a = this.f8488l;
        if (zMo4110h) {
            m4260F(9, new C0079e(this, 1), c3202a.m5041a(), true);
        } else {
            m4260F(8, new C2186F(this, 2), c3202a.m5041a(), true);
        }
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: y */
    public final void mo4292y() {
        boolean zMo4110h = this.f8482f.f8187t.mo4110h(7);
        C3202A c3202a = this.f8488l;
        if (zMo4110h) {
            m4260F(7, new C1601v(this), c3202a.m5041a(), true);
        } else {
            m4260F(6, new C1602w(this, 2), c3202a.m5041a(), true);
        }
    }

    @Override // p217K4.C3202A.b
    /* JADX INFO: renamed from: z */
    public final void mo4293z(final long j10) {
        if (j10 < 0) {
            return;
        }
        m4260F(10, new g() { // from class: J4.M2
            @Override // p196J4.C2672a3.g
            /* JADX INFO: renamed from: f */
            public final void mo219f(C2767q2.e eVar) {
                this.f8282a.f8482f.f8187t.seekToDefaultPosition((int) j10);
            }
        }, this.f8488l.m5041a(), true);
    }

    /* JADX INFO: renamed from: J4.a3$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d implements C2767q2.d {

        /* JADX INFO: renamed from: c */
        public Uri f8510c;

        /* JADX INFO: renamed from: a */
        public C25746y f8508a = C25746y.f89063L;

        /* JADX INFO: renamed from: b */
        public String f8509b = "";

        /* JADX INFO: renamed from: d */
        public long f8511d = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: J4.a3$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements InterfaceC8292l<Bitmap> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C25746y f8513a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f8514b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Uri f8515c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ long f8516d;

            public a(C25746y c25746y, String str, Uri uri, long j10) {
                this.f8513a = c25746y;
                this.f8514b = str;
                this.f8515c = uri;
                this.f8516d = j10;
            }

            @Override // p533Zf.InterfaceC8292l
            /* JADX INFO: renamed from: a */
            public final void mo4236a(Throwable th2) {
                if (this != C2672a3.this.f8494r) {
                    return;
                }
                C0550x.m1062g("Failed to load bitmap: " + th2.getMessage());
            }

            @Override // p533Zf.InterfaceC8292l
            public final void onSuccess(Bitmap bitmap) {
                Bitmap bitmap2 = bitmap;
                d dVar = d.this;
                C2672a3 c2672a3 = C2672a3.this;
                if (this != c2672a3.f8494r) {
                    return;
                }
                C2672a3.m4255C(c2672a3.f8488l, C2782t.m4631n(this.f8513a, this.f8514b, this.f8515c, this.f8516d, bitmap2));
                C2572G2 c2572g2 = C2672a3.this.f8482f;
                C0519d0.m974S(c2572g2.f8182o, new RunnableC2821z2(c2572g2, 0));
            }
        }

        public d() {
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: a */
        public final void mo4295a(int i10, List<C2698f> list) {
            C2672a3 c2672a3 = C2672a3.this;
            c2672a3.m4267N(c2672a3.f8482f.f8187t);
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: b */
        public final void mo4296b(int i10, C2793u4 c2793u4, boolean z10, boolean z11, int i11) {
            m4308t();
            C2672a3 c2672a3 = C2672a3.this;
            c2672a3.m4267N(c2672a3.f8482f.f8187t);
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: e */
        public final void mo4297e(int i10, C2775r4 c2775r4, Bundle bundle) {
            boolean zIsEmpty = bundle.isEmpty();
            Bundle bundle2 = c2775r4.f9099c;
            if (zIsEmpty) {
                bundle = bundle2;
            } else if (!bundle2.isEmpty()) {
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putAll(bundle);
                bundle = bundle3;
            }
            C3202A c3202a = C2672a3.this.f8488l;
            c3202a.getClass();
            String str = c2775r4.f9098b;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("event cannot be null or empty");
            }
            c3202a.f10591a.f10599a.sendSessionEvent(str, bundle);
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: f */
        public final void mo4298f(int i10, Bundle bundle) {
            C1255m.m2200n(!bundle.containsKey("EXO_SPEED"));
            C1255m.m2200n(!bundle.containsKey("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID"));
            Bundle bundle2 = new Bundle(bundle);
            C2672a3 c2672a3 = C2672a3.this;
            c2672a3.f8497u = bundle2;
            if (!c2672a3.f8499w.isEmpty()) {
                c2672a3.m4265L();
            }
            c2672a3.f8488l.f10591a.f10599a.setExtras(c2672a3.f8497u);
            c2672a3.m4267N(c2672a3.f8482f.f8187t);
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: h */
        public final void mo4299h(int i10, InterfaceC25705F.a aVar) {
            m4308t();
            C2672a3 c2672a3 = C2672a3.this;
            C2751n4 c2751n4 = c2672a3.f8482f.f8187t;
            int i11 = c2751n4.mo4110h(20) ? 4 : 0;
            if (c2672a3.f8495s != i11) {
                c2672a3.f8495s = i11;
                c2672a3.f8488l.f10591a.f10599a.setFlags(i11 | 3);
            }
            c2672a3.m4267N(c2751n4);
        }

        /* JADX INFO: renamed from: l */
        public final void m4300l() {
            int i10;
            C2702f3 c2702f3;
            C2672a3 c2672a3 = C2672a3.this;
            C2751n4 c2751n4 = c2672a3.f8482f.f8187t;
            if (c2751n4.mo4086Q().f88743a == 0) {
                c2702f3 = null;
            } else {
                InterfaceC25705F.a aVarMo4081L = c2751n4.mo4081L();
                if (aVarMo4081L.f88377a.m32148a(26, 34)) {
                    i10 = aVarMo4081L.f88377a.m32148a(25, 33) ? 2 : 1;
                } else {
                    i10 = 0;
                }
                Handler handler = new Handler(c2751n4.f88906a.getApplicationLooper());
                int iMo4079J = c2751n4.mo4110h(23) ? c2751n4.mo4079J() : 0;
                C25736o c25736oMo4086Q = c2751n4.mo4086Q();
                c2702f3 = new C2702f3(i10, c25736oMo4086Q.f88745c, iMo4079J, c25736oMo4086Q.f88746d, handler, c2751n4);
            }
            c2672a3.f8491o = c2702f3;
            C3202A c3202a = c2672a3.f8488l;
            if (c2702f3 == null) {
                c3202a.f10591a.f10599a.setPlaybackToLocal((c2751n4.mo4110h(21) ? c2751n4.getAudioAttributes() : C25727f.f88664i).m32130c());
                return;
            }
            C3202A.f fVar = c3202a.f10591a;
            fVar.getClass();
            if (c2702f3.f10654e == null) {
                c2702f3.f10654e = new C3206E(c2702f3, c2702f3.f10650a, c2702f3.f10651b, c2702f3.f10653d, c2702f3.f10652c, 0);
            }
            fVar.f10599a.setPlaybackToRemote(c2702f3.f10654e);
        }

        /* JADX INFO: renamed from: m */
        public final void m4301m(C25744w c25744w) {
            m4308t();
            m4309u();
            C2672a3 c2672a3 = C2672a3.this;
            if (c25744w == null) {
                c2672a3.f8488l.f10591a.f10599a.setRatingType(0);
            } else {
                C3202A c3202a = c2672a3.f8488l;
                c3202a.f10591a.f10599a.setRatingType(C2782t.m4640w(c25744w.f88928d.f89118i));
            }
            c2672a3.m4267N(c2672a3.f8482f.f8187t);
        }

        /* JADX INFO: renamed from: n */
        public final void m4302n() {
            m4308t();
            m4309u();
        }

        /* JADX INFO: renamed from: o */
        public final void m4303o(int i10, C2751n4 c2751n4) throws RemoteException {
            m4307s(c2751n4.m4526n0());
            m4304p(c2751n4.mo4110h(18) ? c2751n4.mo4093X() : C25746y.f89063L);
            c2751n4.m4527o0();
            m4302n();
            m4306r(c2751n4.getShuffleModeEnabled());
            m4305q(c2751n4.getRepeatMode());
            c2751n4.mo4086Q();
            m4300l();
            C2672a3 c2672a3 = C2672a3.this;
            c2672a3.getClass();
            int i11 = c2751n4.mo4110h(20) ? 4 : 0;
            if (c2672a3.f8495s != i11) {
                c2672a3.f8495s = i11;
                c2672a3.f8488l.f10591a.f10599a.setFlags(i11 | 3);
            }
            m4301m(c2751n4.m4525m0());
        }

        /* JADX INFO: renamed from: p */
        public final void m4304p(C25746y c25746y) {
            m4308t();
            C2672a3 c2672a3 = C2672a3.this;
            CharSequence queueTitle = c2672a3.f8488l.f10592b.f10772a.f10781a.getQueueTitle();
            CharSequence charSequence = c25746y.f89110a;
            if (TextUtils.equals(queueTitle, charSequence)) {
                return;
            }
            C2751n4 c2751n4 = c2672a3.f8482f.f8187t;
            if (!c2672a3.f8501y.m32077a(17) || !c2751n4.mo4081L().m32077a(17)) {
                charSequence = null;
            }
            c2672a3.f8488l.f10591a.f10599a.setQueueTitle(charSequence);
        }

        /* JADX INFO: renamed from: q */
        public final void m4305q(int i10) throws RemoteException {
            C3202A c3202a = C2672a3.this.f8488l;
            int iM4633p = C2782t.m4633p(i10);
            C3202A.f fVar = c3202a.f10591a;
            if (fVar.f10608j != iM4633p) {
                fVar.f10608j = iM4633p;
                synchronized (fVar.f10602d) {
                    for (int iBeginBroadcast = fVar.f10604f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                        try {
                            ((InterfaceC3208a) fVar.f10604f.getBroadcastItem(iBeginBroadcast)).onRepeatModeChanged(iM4633p);
                        } catch (RemoteException | SecurityException e10) {
                            C0550x.m1060e("Dead object in setRepeatMode.", e10);
                        }
                    }
                    fVar.f10604f.finishBroadcast();
                }
            }
        }

        /* JADX INFO: renamed from: r */
        public final void m4306r(boolean z10) {
            C3202A c3202a = C2672a3.this.f8488l;
            AbstractC6772L<String> abstractC6772L = C2782t.f9111a;
            C3202A.f fVar = c3202a.f10591a;
            if (fVar.f10609k != z10) {
                fVar.f10609k = z10 ? 1 : 0;
                synchronized (fVar.f10602d) {
                    for (int iBeginBroadcast = fVar.f10604f.beginBroadcast() - 1; iBeginBroadcast >= 0; iBeginBroadcast--) {
                        try {
                            ((InterfaceC3208a) fVar.f10604f.getBroadcastItem(iBeginBroadcast)).mo5060l1(z10 ? 1 : 0);
                        } catch (RemoteException | SecurityException e10) {
                            C0550x.m1060e("Dead object in setShuffleMode.", e10);
                        }
                    }
                    fVar.f10604f.finishBroadcast();
                }
            }
        }

        /* JADX INFO: renamed from: s */
        public final void m4307s(AbstractC25712M abstractC25712M) {
            m4308t();
            m4310v(abstractC25712M);
            m4309u();
        }

        /* JADX INFO: renamed from: t */
        public final void m4308t() {
            C2672a3.this.getClass();
        }

        /* JADX INFO: renamed from: u */
        public final void m4309u() {
            long j10;
            Uri uri;
            C25746y c25746y;
            Bitmap bitmap;
            Uri uri2;
            C2672a3 c2672a3 = C2672a3.this;
            C2751n4 c2751n4 = c2672a3.f8482f.f8187t;
            C25744w c25744wM4525m0 = c2751n4.m4525m0();
            C25746y c25746yM4527o0 = c2751n4.m4527o0();
            boolean zMo4110h = c2751n4.mo4110h(16);
            long duration = C16311C.TIME_UNSET;
            if ((!zMo4110h || !c2751n4.mo4119l0()) && c2751n4.mo4110h(16)) {
                duration = c2751n4.getDuration();
            }
            String str = c25744wM4525m0 != null ? c25744wM4525m0.f88925a : "";
            Uri uri3 = (c25744wM4525m0 == null || (uri2 = c25744wM4525m0.f88930f.f89034a) == null) ? null : uri2;
            if (Objects.equals(this.f8508a, c25746yM4527o0) && Objects.equals(this.f8509b, str) && Objects.equals(this.f8510c, uri3) && this.f8511d == duration) {
                return;
            }
            this.f8509b = str;
            this.f8510c = uri3;
            this.f8508a = c25746yM4527o0;
            this.f8511d = duration;
            C2572G2 c2572g2 = c2672a3.f8482f;
            InterfaceFutureC8297q<Bitmap> interfaceFutureC8297qMo1016a = c2572g2.f8180m.mo1016a(c25746yM4527o0);
            if (interfaceFutureC8297qMo1016a != null) {
                c2672a3.f8494r = null;
                if (interfaceFutureC8297qMo1016a.isDone()) {
                    try {
                        bitmap = (Bitmap) C8293m.m10848i1(interfaceFutureC8297qMo1016a);
                    } catch (CancellationException | ExecutionException e10) {
                        C0550x.m1062g("Failed to load bitmap: " + e10.getMessage());
                        j10 = duration;
                        uri = uri3;
                        c25746y = c25746yM4527o0;
                        c25746yM4527o0 = c25746y;
                        uri3 = uri;
                        duration = j10;
                        bitmap = null;
                    }
                } else {
                    j10 = duration;
                    uri = uri3;
                    c25746y = c25746yM4527o0;
                    a aVar = new a(c25746y, str, uri, j10);
                    str = str;
                    c2672a3.f8494r = aVar;
                    Handler handler = c2572g2.f8179l;
                    Objects.requireNonNull(handler);
                    interfaceFutureC8297qMo1016a.mo8594o(new C8293m.a(interfaceFutureC8297qMo1016a, aVar), new ExecutorC3153A(handler));
                    c25746yM4527o0 = c25746y;
                    uri3 = uri;
                    duration = j10;
                    bitmap = null;
                }
            } else {
                j10 = duration;
                uri = uri3;
                c25746y = c25746yM4527o0;
                c25746yM4527o0 = c25746y;
                uri3 = uri;
                duration = j10;
                bitmap = null;
            }
            C2672a3.m4255C(c2672a3.f8488l, C2782t.m4631n(c25746yM4527o0, str, uri3, duration, bitmap));
        }

        /* JADX INFO: renamed from: v */
        public final void m4310v(AbstractC25712M abstractC25712M) {
            C2672a3 c2672a3 = C2672a3.this;
            if (!(c2672a3.f8501y.m32077a(17) && c2672a3.f8482f.f8187t.mo4081L().m32077a(17)) || abstractC25712M.m32091p()) {
                C2672a3.m4254B(c2672a3.f8488l, null);
                return;
            }
            AbstractC6772L<String> abstractC6772L = C2782t.f9111a;
            final ArrayList arrayList = new ArrayList();
            AbstractC25712M.d dVar = new AbstractC25712M.d();
            for (int i10 = 0; i10 < abstractC25712M.mo3618o(); i10++) {
                arrayList.add(abstractC25712M.mo3571m(i10, dVar, 0L).f88455c);
            }
            final ArrayList arrayList2 = new ArrayList();
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            Runnable runnable = new Runnable() { // from class: J4.h3
                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmap;
                    C2672a3.d dVar2 = this.f8703a;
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
                            C2672a3.m4254B(C2672a3.this.f8488l, arrayList4);
                            return;
                        }
                        InterfaceFutureC8297q interfaceFutureC8297q = (InterfaceFutureC8297q) arrayList5.get(i11);
                        if (interfaceFutureC8297q != null) {
                            try {
                                bitmap = (Bitmap) C8293m.m10848i1(interfaceFutureC8297q);
                            } catch (CancellationException | ExecutionException e10) {
                                C0550x.m1058c("Failed to get bitmap", e10);
                                bitmap = null;
                            }
                        } else {
                            bitmap = null;
                        }
                        arrayList4.add(new C3202A.g(null, C2782t.m4626i((C25744w) arrayList3.get(i11), bitmap), i11 == -1 ? -1L : i11));
                        i11++;
                    }
                }
            };
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                byte[] bArr = ((C25744w) arrayList.get(i11)).f88928d.f89120k;
                if (bArr == null) {
                    arrayList2.add(null);
                    runnable.run();
                } else {
                    C2572G2 c2572g2 = c2672a3.f8482f;
                    InterfaceFutureC8297q<Bitmap> interfaceFutureC8297qMo1018c = c2572g2.f8180m.mo1018c(bArr);
                    arrayList2.add(interfaceFutureC8297qMo1018c);
                    Handler handler = c2572g2.f8179l;
                    Objects.requireNonNull(handler);
                    interfaceFutureC8297qMo1018c.mo8594o(runnable, new ExecutorC3153A(handler));
                }
            }
        }

        @Override // p196J4.C2767q2.d
        /* JADX INFO: renamed from: B */
        public final void mo4294B() {
        }
    }

    /* JADX INFO: renamed from: J4.a3$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC8292l<C2767q2.f> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2767q2.e f8502a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f8503b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f8504c;

        public a(C2767q2.e eVar, boolean z10, boolean z11) {
            this.f8502a = eVar;
            this.f8503b = z10;
            this.f8504c = z11;
        }

        @Override // p533Zf.InterfaceC8292l
        public final void onSuccess(C2767q2.f fVar) {
            final C2767q2.f fVar2 = fVar;
            C2572G2 c2572g2 = C2672a3.this.f8482f;
            Handler handler = c2572g2.f8179l;
            final C2767q2.e eVar = this.f8502a;
            final boolean z10 = this.f8503b;
            final boolean z11 = this.f8504c;
            C0519d0.m974S(handler, new RunnableC2542A2(c2572g2, eVar, new Runnable() { // from class: J4.Z2
                @Override // java.lang.Runnable
                public final void run() {
                    C2672a3 c2672a3 = C2672a3.this;
                    C2751n4 c2751n4 = c2672a3.f8482f.f8187t;
                    C2733k4.m4490f(c2751n4, fVar2);
                    int playbackState = c2751n4.getPlaybackState();
                    if (z10) {
                        if (playbackState == 1) {
                            if (c2751n4.mo4110h(2)) {
                                c2751n4.prepare();
                            }
                        } else if (playbackState == 4 && c2751n4.mo4110h(4)) {
                            c2751n4.seekToDefaultPosition();
                        }
                    }
                    boolean z12 = z11;
                    if (z12 && c2751n4.mo4110h(1)) {
                        c2751n4.play();
                    }
                    SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
                    for (int i10 : new int[]{31, 2}) {
                        C1255m.m2211y(!false);
                        sparseBooleanArray.append(i10, true);
                    }
                    if (z12) {
                        C1255m.m2211y(!false);
                        sparseBooleanArray.append(1, true);
                    }
                    C1255m.m2211y(true);
                    c2672a3.f8482f.m4232w(eVar, new InterfaceC25705F.a(new C25738q(sparseBooleanArray)));
                }
            }));
        }

        @Override // p533Zf.InterfaceC8292l
        /* JADX INFO: renamed from: a */
        public final void mo4236a(Throwable th2) {
        }
    }
}
