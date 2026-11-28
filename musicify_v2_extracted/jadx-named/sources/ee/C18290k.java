package ee;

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
import com.google.android.gms.internal.cast.C16873t3;
import com.google.android.gms.internal.cast.EnumC16598N2;
import de.C18120a;
import de.C18121b;
import de.C18122c;
import de.C18124e;
import de.C18126g;
import de.InterfaceC18108L;
import ge.C18732b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import ne.C20856m;
import p582ce.C10309b;
import p582ce.C10310c;
import p725k2.C19649i;
import p725k2.C19650j;
import p725k2.C19653m;
import p944x3.C24906b;

/* JADX INFO: renamed from: ee.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18290k {

    /* JADX INFO: renamed from: w */
    public static final C18732b f58784w = new C18732b("MediaNotificationProxy", null);

    /* JADX INFO: renamed from: a */
    public final Context f58785a;

    /* JADX INFO: renamed from: b */
    public final NotificationManager f58786b;

    /* JADX INFO: renamed from: c */
    public final C18126g f58787c;

    /* JADX INFO: renamed from: d */
    public final C18122c f58788d;

    /* JADX INFO: renamed from: e */
    public final ComponentName f58789e;

    /* JADX INFO: renamed from: f */
    public final ComponentName f58790f;

    /* JADX INFO: renamed from: g */
    public ArrayList f58791g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public int[] f58792h;

    /* JADX INFO: renamed from: i */
    public final long f58793i;

    /* JADX INFO: renamed from: j */
    public final C18281b f58794j;

    /* JADX INFO: renamed from: k */
    public final C18121b f58795k;

    /* JADX INFO: renamed from: l */
    public final Resources f58796l;

    /* JADX INFO: renamed from: m */
    public C18288i f58797m;

    /* JADX INFO: renamed from: n */
    public C18289j f58798n;

    /* JADX INFO: renamed from: o */
    public C19650j f58799o;

    /* JADX INFO: renamed from: p */
    public C19650j f58800p;

    /* JADX INFO: renamed from: q */
    public C19650j f58801q;

    /* JADX INFO: renamed from: r */
    public C19650j f58802r;

    /* JADX INFO: renamed from: s */
    public C19650j f58803s;

    /* JADX INFO: renamed from: t */
    public C19650j f58804t;

    /* JADX INFO: renamed from: u */
    public C19650j f58805u;

    /* JADX INFO: renamed from: v */
    public C19650j f58806v;

    public C18290k(Context context) {
        this.f58785a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.f58786b = notificationManager;
        C18732b c18732b = C10309b.f37800n;
        C20856m.m27423d("Must be called from the main thread.");
        C10309b c10309b = C10309b.f37802p;
        C20856m.m27427h(c10309b);
        C20856m.m27423d("Must be called from the main thread.");
        C10310c c10310c = c10309b.f37807e;
        C20856m.m27427h(c10310c);
        C18120a c18120a = c10310c.f37829f;
        C20856m.m27427h(c18120a);
        C18126g c18126g = c18120a.f58279d;
        C20856m.m27427h(c18126g);
        this.f58787c = c18126g;
        this.f58788d = c18120a.m24088a0();
        Resources resources = context.getResources();
        this.f58796l = resources;
        this.f58789e = new ComponentName(context.getApplicationContext(), c18120a.f58276a);
        String str = c18126g.f58322d;
        if (TextUtils.isEmpty(str)) {
            this.f58790f = null;
        } else {
            this.f58790f = new ComponentName(context.getApplicationContext(), str);
        }
        this.f58793i = c18126g.f58320c;
        int dimensionPixelSize = resources.getDimensionPixelSize(c18126g.f58309T);
        C18121b c18121b = new C18121b(1, dimensionPixelSize, dimensionPixelSize);
        this.f58795k = c18121b;
        this.f58794j = new C18281b(context.getApplicationContext(), c18121b);
        if (notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(R.string.media_notification_channel_name), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        C16873t3.m20686a(EnumC16598N2.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    /* JADX INFO: renamed from: a */
    public final void m24302a() {
        Bitmap bitmap;
        PendingIntent activities;
        int[] iArrMo24087h;
        C19650j c19650jM24303b;
        NotificationManager notificationManager = this.f58786b;
        if (notificationManager == null || this.f58797m == null) {
            return;
        }
        C18289j c18289j = this.f58798n;
        if (c18289j == null || (bitmap = (Bitmap) c18289j.f58783b) == null || bitmap.getWidth() <= 1 || bitmap.getHeight() <= 1) {
            bitmap = null;
        }
        Context context = this.f58785a;
        C19653m c19653m = new C19653m(context, "cast_media_notification");
        c19653m.m26229e(bitmap);
        C18126g c18126g = this.f58787c;
        c19653m.f63409w.icon = c18126g.f58324e;
        c19653m.f63391e = C19653m.m26225b(this.f58797m.f58778d);
        c19653m.f63392f = C19653m.m26225b(this.f58796l.getString(c18126g.f58310U, this.f58797m.f58779e));
        c19653m.m26228d(2, true);
        c19653m.f63397k = false;
        c19653m.f63405s = 1;
        ComponentName componentName = this.f58790f;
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
                    for (Intent intentM26216a = C19649i.m26216a(context, component); intentM26216a != null; intentM26216a = C19649i.m26216a(context, intentM26216a.getComponent())) {
                        arrayList.add(size, intentM26216a);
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
            c19653m.f63393g = activities;
        }
        C18732b c18732b = f58784w;
        InterfaceC18108L interfaceC18108L = c18126g.f58331h0;
        if (interfaceC18108L != null) {
            c18732b.m24856a("actionsProvider != null", new Object[0]);
            C18732b c18732b2 = C18298s.f58831a;
            try {
                iArrMo24087h = interfaceC18108L.mo24087h();
            } catch (RemoteException unused) {
                C18298s.f58831a.m24858c("Unable to call %s on %s.", "getCompactViewActionIndices", InterfaceC18108L.class.getSimpleName());
                iArrMo24087h = null;
            }
            this.f58792h = iArrMo24087h == null ? null : (int[]) iArrMo24087h.clone();
            List<C18124e> listM24322a = C18298s.m24322a(interfaceC18108L);
            this.f58791g = new ArrayList();
            if (listM24322a != null) {
                for (C18124e c18124e : listM24322a) {
                    String str = c18124e.f58299a;
                    boolean zEquals = str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    String str2 = c18124e.f58299a;
                    if (zEquals || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        c19650jM24303b = m24303b(str2);
                    } else {
                        Intent intent2 = new Intent(str2);
                        intent2.setComponent(this.f58789e);
                        c19650jM24303b = new C19650j.a(c18124e.f58300b, PendingIntent.getBroadcast(context, 0, intent2, 67108864), c18124e.f58301c).m26219a();
                    }
                    if (c19650jM24303b != null) {
                        this.f58791g.add(c19650jM24303b);
                    }
                }
            }
        } else {
            c18732b.m24856a("actionsProvider == null", new Object[0]);
            this.f58791g = new ArrayList();
            Iterator it = c18126g.f58316a.iterator();
            while (it.hasNext()) {
                C19650j c19650jM24303b2 = m24303b((String) it.next());
                if (c19650jM24303b2 != null) {
                    this.f58791g.add(c19650jM24303b2);
                }
            }
            int[] iArr = c18126g.f58318b;
            this.f58792h = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        for (C19650j c19650j : this.f58791g) {
            if (c19650j != null) {
                c19653m.f63388b.add(c19650j);
            }
        }
        C24906b c24906b = new C24906b();
        c24906b.f84747b = null;
        int[] iArr2 = this.f58792h;
        if (iArr2 != null) {
            c24906b.f84747b = iArr2;
        }
        MediaSessionCompat.Token token = this.f58797m.f58775a;
        if (token != null) {
            c24906b.f84748c = token;
        }
        c19653m.m26230f(c24906b);
        notificationManager.notify("castMediaNotification", 1, c19653m.m26226a());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX INFO: renamed from: b */
    public final C19650j m24303b(String str) {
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
        long j10 = this.f58793i;
        PendingIntent broadcast = null;
        Resources resources = this.f58796l;
        Context context = this.f58785a;
        ComponentName componentName = this.f58789e;
        C18126g c18126g = this.f58787c;
        switch (b10) {
            case 0:
                C18288i c18288i = this.f58797m;
                int i14 = c18288i.f58777c;
                if (!c18288i.f58776b) {
                    if (this.f58799o == null) {
                        Intent intent = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent.setComponent(componentName);
                        this.f58799o = new C19650j.a(c18126g.f58330h, PendingIntent.getBroadcast(context, 0, intent, 67108864), resources.getString(c18126g.f58313X)).m26219a();
                    }
                    return this.f58799o;
                }
                if (this.f58800p == null) {
                    if (i14 == 2) {
                        i10 = c18126g.f58326f;
                        i11 = c18126g.f58311V;
                    } else {
                        i10 = c18126g.f58328g;
                        i11 = c18126g.f58312W;
                    }
                    Intent intent2 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent2.setComponent(componentName);
                    this.f58800p = new C19650j.a(i10, PendingIntent.getBroadcast(context, 0, intent2, 67108864), resources.getString(i11)).m26219a();
                }
                return this.f58800p;
            case 1:
                boolean z10 = this.f58797m.f58780f;
                if (this.f58801q == null) {
                    if (z10) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent3.setComponent(componentName);
                        broadcast = PendingIntent.getBroadcast(context, 0, intent3, 67108864);
                    }
                    this.f58801q = new C19650j.a(c18126g.f58333j, broadcast, resources.getString(c18126g.f58314Y)).m26219a();
                }
                return this.f58801q;
            case 2:
                boolean z11 = this.f58797m.f58781g;
                if (this.f58802r == null) {
                    if (z11) {
                        Intent intent4 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent4.setComponent(componentName);
                        broadcast = PendingIntent.getBroadcast(context, 0, intent4, 67108864);
                    }
                    this.f58802r = new C19650j.a(c18126g.f58335k, broadcast, resources.getString(c18126g.f58315Z)).m26219a();
                }
                return this.f58802r;
            case 3:
                if (this.f58803s == null) {
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent5.setComponent(componentName);
                    intent5.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j10);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent5, 201326592);
                    C18732b c18732b = C18298s.f58831a;
                    int i15 = c18126g.f58336l;
                    if (j10 == 10000) {
                        i15 = c18126g.f58337x;
                    } else if (j10 == 30000) {
                        i15 = c18126g.f58338y;
                    }
                    if (j10 == 10000) {
                        i12 = c18126g.f58319b0;
                    } else {
                        i12 = j10 != 30000 ? c18126g.f58317a0 : c18126g.f58321c0;
                    }
                    this.f58803s = new C19650j.a(i15, broadcast2, resources.getString(i12)).m26219a();
                }
                return this.f58803s;
            case 4:
                if (this.f58804t == null) {
                    Intent intent6 = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent6.setComponent(componentName);
                    intent6.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j10);
                    PendingIntent broadcast3 = PendingIntent.getBroadcast(context, 0, intent6, 201326592);
                    C18732b c18732b2 = C18298s.f58831a;
                    int i16 = c18126g.f58305H;
                    if (j10 == 10000) {
                        i16 = c18126g.f58306L;
                    } else if (j10 == 30000) {
                        i16 = c18126g.f58307M;
                    }
                    if (j10 == 10000) {
                        i13 = c18126g.f58325e0;
                    } else {
                        i13 = j10 != 30000 ? c18126g.f58323d0 : c18126g.f58327f0;
                    }
                    this.f58804t = new C19650j.a(i16, broadcast3, resources.getString(i13)).m26219a();
                }
                return this.f58804t;
            case 5:
                if (this.f58806v == null) {
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent7.setComponent(componentName);
                    this.f58806v = new C19650j.a(c18126g.f58308Q, PendingIntent.getBroadcast(context, 0, intent7, 67108864), resources.getString(c18126g.f58329g0)).m26219a();
                }
                return this.f58806v;
            case 6:
                if (this.f58805u == null) {
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent8.setComponent(componentName);
                    this.f58805u = new C19650j.a(c18126g.f58308Q, PendingIntent.getBroadcast(context, 0, intent8, 67108864), resources.getString(c18126g.f58329g0, "")).m26219a();
                }
                return this.f58805u;
            default:
                f58784w.m24858c("Action: %s is not a pre-defined action.", str);
                return null;
        }
    }
}
