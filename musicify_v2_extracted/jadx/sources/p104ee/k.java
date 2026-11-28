package p104ee;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import com.apple.android.music.R;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import com.google.android.gms.internal.cast.C4507t3;
import com.google.android.gms.internal.cast.N2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p060ce.C3202b;
import p060ce.C3203c;
import p082de.C4922a;
import p082de.C4923b;
import p082de.C4924c;
import p082de.C4926e;
import p082de.C4928g;
import p082de.L;
import p146ge.C4993b;
import p215k2.i;
import p215k2.j;
import p215k2.m;
import p283ne.C5538m;
import p469x3.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static final C4993b w = new C4993b("MediaNotificationProxy", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f57267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f57268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4928g f57269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4924c f57270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ComponentName f57271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ComponentName f57272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f57273g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f57274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f57275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f57276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C4923b f57277k;
    public final Resources l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f57278m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j f57279n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j f57280o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j f57281p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f57282q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j f57283r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j f57284s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j f57285t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public j f57286u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j f57287v;

    public k(Context context) {
        this.f57267a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.f57268b = notificationManager;
        C4993b c4993b = C3202b.f37221n;
        C5538m.d("Must be called from the main thread.");
        C3202b c3202b = C3202b.f37223p;
        C5538m.h(c3202b);
        C5538m.d("Must be called from the main thread.");
        C3203c c3203c = c3202b.f37228e;
        C5538m.h(c3203c);
        C4922a c4922a = c3203c.f37249f;
        C5538m.h(c4922a);
        C4928g c4928g = c4922a.f56773d;
        C5538m.h(c4928g);
        this.f57269c = c4928g;
        this.f57270d = c4922a.a0();
        Resources resources = context.getResources();
        this.l = resources;
        this.f57271e = new ComponentName(context.getApplicationContext(), c4922a.f56770a);
        String str = c4928g.f56815d;
        if (TextUtils.isEmpty(str)) {
            this.f57272f = null;
        } else {
            this.f57272f = new ComponentName(context.getApplicationContext(), str);
        }
        this.f57275i = c4928g.f56813c;
        int dimensionPixelSize = resources.getDimensionPixelSize(c4928g.f56802T);
        C4923b c4923b = new C4923b(1, dimensionPixelSize, dimensionPixelSize);
        this.f57277k = c4923b;
        this.f57276j = new b(context.getApplicationContext(), c4923b);
        if (notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        C4507t3.a(N2.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    public final void a() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArrH;
        j jVarB;
        NotificationManager notificationManager = this.f57268b;
        if (notificationManager == null || this.f57278m == null) {
            return;
        }
        j jVar = this.f57279n;
        if (jVar == null || (bitmap = (Bitmap) jVar.f57266b) == null || bitmap.getWidth() <= 1 || bitmap.getHeight() <= 1) {
            bitmap = null;
        }
        Context context = this.f57267a;
        m mVar = new m(context, "cast_media_notification");
        mVar.e(bitmap);
        C4928g c4928g = this.f57269c;
        mVar.w.icon = c4928g.f56817e;
        mVar.f61789e = m.b(this.f57278m.f57261d);
        mVar.f61790f = m.b(this.l.getString(c4928g.f56803U, this.f57278m.f57262e));
        mVar.d(2, true);
        mVar.f61795k = false;
        mVar.f61802s = 1;
        ComponentName componentName = this.f57272f;
        if (componentName == null) {
            activities = null;
        } else {
            Intent intent = new Intent();
            intent.putExtra("targetActivity", componentName);
            intent.setAction(componentName.flattenToString());
            intent.setComponent(componentName);
            ArrayList arrayList = new ArrayList();
            ComponentName component = intent.getComponent();
            if (component == null) {
                component = intent.resolveActivity(context.getPackageManager());
            }
            if (component != null) {
                int size = arrayList.size();
                try {
                    for (Intent intentA = i.a(context, component); intentA != null; intentA = i.a(context, intentA.getComponent())) {
                        arrayList.add(size, intentA);
                    }
                } catch (PackageManager.NameNotFoundException e10) {
                    throw new IllegalArgumentException(e10);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
        }
        if (activities != null) {
            mVar.f61791g = activities;
        }
        C4993b c4993b = w;
        L l = c4928g.f56824h0;
        if (l != null) {
            c4993b.a("actionsProvider != null", new Object[0]);
            C4993b c4993b2 = s.f57311a;
            try {
                iArrH = l.h();
            } catch (RemoteException unused) {
                s.f57311a.c("Unable to call %s on %s.", "getCompactViewActionIndices", L.class.getSimpleName());
                iArrH = null;
            }
            this.f57274h = iArrH == null ? null : (int[]) iArrH.clone();
            List<C4926e> listA = s.a(l);
            this.f57273g = new ArrayList();
            if (listA != null) {
                for (C4926e c4926e : listA) {
                    String str = c4926e.f56792a;
                    boolean zEquals = str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    String str2 = c4926e.f56792a;
                    if (zEquals || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        jVarB = b(str2);
                    } else {
                        Intent intent2 = new Intent(str2);
                        intent2.setComponent(this.f57271e);
                        jVarB = new j.a(c4926e.f56793b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), c4926e.f56794c).a();
                    }
                    if (jVarB != null) {
                        this.f57273g.add(jVarB);
                    }
                }
            }
        } else {
            c4993b.a("actionsProvider == null", new Object[0]);
            this.f57273g = new ArrayList();
            Iterator it = c4928g.f56809a.iterator();
            while (it.hasNext()) {
                j jVarB2 = b((String) it.next());
                if (jVarB2 != null) {
                    this.f57273g.add(jVarB2);
                }
            }
            int[] iArr = c4928g.f56811b;
            this.f57274h = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        for (j jVar2 : this.f57273g) {
            if (jVar2 != null) {
                mVar.f61786b.add(jVar2);
            }
        }
        b bVar = new b();
        bVar.f82898b = null;
        int[] iArr2 = this.f57274h;
        if (iArr2 != null) {
            bVar.f82898b = iArr2;
        }
        MediaSessionCompat.Token token = this.f57278m.f57258a;
        if (token != null) {
            bVar.f82899c = token;
        }
        mVar.f(bVar);
        notificationManager.notify("castMediaNotification", 1, mVar.a());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    public final j b(String str) {
        byte b10;
        int i10;
        int i11;
        int i12;
        int i13;
        switch (str) {
            case "com.google.android.gms.cast.framework.action.REWIND":
                b10 = 4;
                break;
            case "com.google.android.gms.cast.framework.action.SKIP_NEXT":
                b10 = 1;
                break;
            case "com.google.android.gms.cast.framework.action.SKIP_PREV":
                b10 = 2;
                break;
            case "com.google.android.gms.cast.framework.action.STOP_CASTING":
                b10 = 5;
                break;
            case "com.google.android.gms.cast.framework.action.DISCONNECT":
                b10 = 6;
                break;
            case "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK":
                b10 = 0;
                break;
            case "com.google.android.gms.cast.framework.action.FORWARD":
                b10 = 3;
                break;
            default:
                b10 = -1;
                break;
        }
        long j10 = this.f57275i;
        PendingIntent broadcast = null;
        Resources resources = this.l;
        Context context = this.f57267a;
        ComponentName componentName = this.f57271e;
        C4928g c4928g = this.f57269c;
        switch (b10) {
            case 0:
                i iVar = this.f57278m;
                int i14 = iVar.f57260c;
                if (!iVar.f57259b) {
                    if (this.f57280o == null) {
                        Intent intent = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent.setComponent(componentName);
                        this.f57280o = new j.a(c4928g.f56823h, PendingIntent.getBroadcast(context, 0, intent, 67108864), resources.getString(c4928g.f56806X)).a();
                    }
                    return this.f57280o;
                }
                if (this.f57281p == null) {
                    if (i14 == 2) {
                        i10 = c4928g.f56819f;
                        i11 = c4928g.f56804V;
                    } else {
                        i10 = c4928g.f56821g;
                        i11 = c4928g.f56805W;
                    }
                    Intent intent2 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent2.setComponent(componentName);
                    this.f57281p = new j.a(i10, PendingIntent.getBroadcast(context, 0, intent2, 67108864), resources.getString(i11)).a();
                }
                return this.f57281p;
            case 1:
                boolean z10 = this.f57278m.f57263f;
                if (this.f57282q == null) {
                    if (z10) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent3.setComponent(componentName);
                        broadcast = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    this.f57282q = new j.a(c4928g.f56826j, broadcast, resources.getString(c4928g.f56807Y)).a();
                }
                return this.f57282q;
            case 2:
                boolean z11 = this.f57278m.f57264g;
                if (this.f57283r == null) {
                    if (z11) {
                        Intent intent4 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent4.setComponent(componentName);
                        broadcast = PendingIntent.getBroadcast(context, 0, intent4, 67108864);
                    }
                    this.f57283r = new j.a(c4928g.f56828k, broadcast, resources.getString(c4928g.f56808Z)).a();
                }
                return this.f57283r;
            case 3:
                if (this.f57284s == null) {
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent5.setComponent(componentName);
                    intent5.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j10);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent5, 201326592);
                    C4993b c4993b = s.f57311a;
                    int i15 = c4928g.l;
                    if (j10 == 10000) {
                        i15 = c4928g.f56829x;
                    } else if (j10 == 30000) {
                        i15 = c4928g.f56830y;
                    }
                    if (j10 == 10000) {
                        i12 = c4928g.f56812b0;
                    } else {
                        i12 = j10 != 30000 ? c4928g.f56810a0 : c4928g.f56814c0;
                    }
                    this.f57284s = new j.a(i15, broadcast2, resources.getString(i12)).a();
                }
                return this.f57284s;
            case 4:
                if (this.f57285t == null) {
                    Intent intent6 = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent6.setComponent(componentName);
                    intent6.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j10);
                    PendingIntent broadcast3 = PendingIntent.getBroadcast(context, 0, intent6, 201326592);
                    C4993b c4993b2 = s.f57311a;
                    int i16 = c4928g.f56798H;
                    if (j10 == 10000) {
                        i16 = c4928g.f56799L;
                    } else if (j10 == 30000) {
                        i16 = c4928g.f56800M;
                    }
                    if (j10 == 10000) {
                        i13 = c4928g.f56818e0;
                    } else {
                        i13 = j10 != 30000 ? c4928g.f56816d0 : c4928g.f56820f0;
                    }
                    this.f57285t = new j.a(i16, broadcast3, resources.getString(i13)).a();
                }
                return this.f57285t;
            case 5:
                if (this.f57287v == null) {
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent7.setComponent(componentName);
                    this.f57287v = new j.a(c4928g.f56801Q, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(c4928g.f56822g0)).a();
                }
                return this.f57287v;
            case 6:
                if (this.f57286u == null) {
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent8.setComponent(componentName);
                    this.f57286u = new j.a(c4928g.f56801Q, PendingIntent.getBroadcast(context, 0, intent8, 67108864), resources.getString(c4928g.f56822g0, "")).a();
                }
                return this.f57286u;
            default:
                w.c("Action: %s is not a pre-defined action.", str);
                return null;
        }
    }
}
