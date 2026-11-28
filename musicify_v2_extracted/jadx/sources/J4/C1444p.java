package J4;

import C3.C1005x;
import C3.InterfaceC0989g;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.core.graphics.drawable.IconCompat;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: renamed from: J4.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1444p implements C1382c2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Tf.r<Integer> f8907h = Tf.s.a(new C1439o());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NotificationManager f8910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f8911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC0989g f8913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C1389e f8914g;

    /* JADX INFO: renamed from: J4.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f8915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F9.g f8916b = new F9.g(8);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f8917c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f8918d;

        public a(Context context) {
            this.f8915a = context;
            Tf.r<Integer> rVar = C1444p.f8907h;
            this.f8917c = R.string.default_notification_channel_name;
        }
    }

    /* JADX INFO: renamed from: J4.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Zf.l<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p215k2.m f8919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1417j2 f8920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8921c;

        public b(p215k2.m mVar, C1417j2 c1417j2) {
            this.f8919a = mVar;
            this.f8920b = c1417j2;
        }

        @Override // Zf.l
        public final void a(Throwable th2) {
            if (this.f8921c) {
                return;
            }
            C1005x.g("Failed to load bitmap: " + th2.getMessage());
        }

        @Override // Zf.l
        public final void onSuccess(Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            if (this.f8921c) {
                return;
            }
            p215k2.m mVar = this.f8919a;
            mVar.e(bitmap2);
            final C1382c2 c1382c2 = new C1382c2(mVar.a());
            C1417j2 c1417j2 = this.f8920b;
            final C1442o2 c1442o2 = c1417j2.f8644a;
            final int i10 = c1417j2.f8645b;
            final C1452q2 c1452q2 = c1417j2.f8646c;
            c1442o2.f8884e.execute(new Runnable() { // from class: J4.m2
                @Override // java.lang.Runnable
                public final void run() {
                    C1452q2 c1452q3 = c1452q2;
                    C1382c2 c1382c3 = c1382c2;
                    C1442o2 c1442o3 = c1442o2;
                    if (i10 == c1442o3.f8889k) {
                        try {
                            c1442o3.f(c1452q3, c1382c3, c1442o3.d(false));
                        } catch (IllegalStateException e10) {
                            if (Build.VERSION.SDK_INT < 31 || !C1387d2.a(e10)) {
                                throw e10;
                            }
                            AbstractServiceC1423k3 abstractServiceC1423k3 = c1442o3.f8880a;
                            abstractServiceC1423k3.f8675c.post(new Gf.A(abstractServiceC1423k3, 2));
                        }
                    }
                }
            });
        }
    }

    public C1444p(a aVar) {
        F9.g gVar = aVar.f8916b;
        Context context = aVar.f8915a;
        this.f8908a = context;
        this.f8909b = aVar.f8917c;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.getClass();
        this.f8910c = notificationManager;
        this.f8912e = R.drawable.media3_notification_small_icon;
    }

    public final C1382c2 a(C1452q2 c1452q2, Uf.E e10, C1434n c1434n, C1417j2 c1417j2) {
        int i10;
        String str;
        C1444p c1444p;
        p215k2.m mVar;
        boolean z10;
        int i11 = 1;
        Context context = this.f8908a;
        String string = context.getString(this.f8909b);
        int i12 = C3.d0.f1720a;
        NotificationManager notificationManager = this.f8910c;
        if (notificationManager.getNotificationChannel("default_channel_id") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("default_channel_id", string, 2));
        }
        p509z3.F fC = c1452q2.c();
        p215k2.m mVar2 = new p215k2.m(context, "default_channel_id");
        ArrayList<p215k2.j> arrayList = mVar2.f61786b;
        Notification notification = mVar2.w;
        j4 j4Var = new j4(c1452q2);
        z3.F.a aVarL = fC.L();
        G2 g10 = c1452q2.f8937a;
        boolean zX = C3.d0.X(fC, g10.f8091p);
        Uf.l0 l0VarJ = C1394f.j(e10, true, true, 9);
        boolean zC = C1394f.c(2, l0VarJ);
        boolean zC2 = C1394f.c(3, l0VarJ);
        Uf.E.a aVar = new Uf.E.a();
        if (zC) {
            aVar.c((C1394f) l0VarJ.get(0));
            i10 = 1;
        } else {
            if (aVarL.f86459a.a(7, 6)) {
                C1394f.a aVar2 = new C1394f.a(57413);
                aVar2.c(6);
                aVar2.f8558f = context.getString(R.string.media3_controls_seek_to_previous_description);
                aVar.c(aVar2.a());
            }
            i11 = 0;
            i10 = 1;
        }
        if (aVarL.a(i10)) {
            if (zX) {
                C1394f.a aVar3 = new C1394f.a(57399);
                aVar3.c(1);
                aVar3.f8558f = context.getString(R.string.media3_controls_play_description);
                aVar.c(aVar3.a());
            } else {
                C1394f.a aVar4 = new C1394f.a(57396);
                aVar4.c(i10);
                aVar4.f8558f = context.getString(R.string.media3_controls_pause_description);
                aVar.c(aVar4.a());
            }
        }
        if (zC2) {
            aVar.c((C1394f) l0VarJ.get(i11));
            i11++;
        } else if (aVarL.f86459a.a(9, 8)) {
            C1394f.a aVar5 = new C1394f.a(57412);
            aVar5.c(8);
            aVar5.f8558f = context.getString(R.string.media3_controls_seek_to_next_description);
            aVar.c(aVar5.a());
        }
        while (i11 < l0VarJ.f22822d) {
            aVar.c((C1394f) l0VarJ.get(i11));
            i11++;
        }
        Uf.l0 l0VarG = aVar.g();
        int[] iArrCopyOf = new int[3];
        int[] iArr = new int[3];
        Arrays.fill(iArrCopyOf, -1);
        Arrays.fill(iArr, -1);
        boolean z11 = false;
        int i13 = 0;
        while (true) {
            int i14 = l0VarG.f22822d;
            str = g10.f8085i;
            if (i13 >= i14) {
                break;
            }
            C1394f c1394f = (C1394f) l0VarG.get(i13);
            Uf.l0 l0Var = l0VarG;
            r4 r4Var = c1394f.f8543a;
            int[] iArr2 = iArr;
            CharSequence charSequence = c1394f.f8548f;
            boolean z12 = z11;
            int i15 = c1394f.f8546d;
            if (r4Var != null) {
                c1434n.getClass();
                int i16 = r4Var.f8989a;
                F3.m.n(i16 == 0);
                AbstractServiceC1423k3 abstractServiceC1423k3 = (AbstractServiceC1423k3) c1434n.f8827a;
                IconCompat iconCompatB = IconCompat.b(abstractServiceC1423k3, i15);
                Class<?> cls = abstractServiceC1423k3.getClass();
                F3.m.n(i16 == 0);
                int iNextInt = ThreadLocalRandom.current().nextInt();
                F3.m.n(i16 == 0);
                Intent intent = new Intent("androidx.media3.session.CUSTOM_NOTIFICATION_ACTION");
                intent.setData(G2.d(str));
                intent.setComponent(new ComponentName(abstractServiceC1423k3, cls));
                intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION", r4Var.f8990b);
                intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS", r4Var.f8991c);
                arrayList.add(new p215k2.j(iconCompatB, charSequence, PendingIntent.getService(abstractServiceC1423k3, iNextInt, intent, 201326592)));
            } else {
                int i17 = c1394f.f8544b;
                F3.m.y(i17 != -1);
                IconCompat iconCompatB2 = IconCompat.b(context, i15);
                AbstractServiceC1423k3 abstractServiceC1423k4 = (AbstractServiceC1423k3) c1434n.f8827a;
                Class<?> cls2 = abstractServiceC1423k4.getClass();
                int iC = l4.c(i17);
                F3.m.n(l4.b(iC));
                Bundle bundle = Bundle.EMPTY;
                boolean playWhenReady = c1452q2.c().getPlayWhenReady();
                String str2 = g10.f8085i;
                arrayList.add(new p215k2.j(iconCompatB2, charSequence, (playWhenReady || i17 != 1) ? PendingIntent.getService(abstractServiceC1423k4, iC, l4.a(abstractServiceC1423k4, iC, bundle, str2, cls2), 201326592) : PendingIntent.getForegroundService(abstractServiceC1423k4, iC, l4.a(abstractServiceC1423k4, iC, bundle, str2, cls2), 201326592)));
            }
            int i18 = c1394f.f8549g.getInt("androidx.media3.session.command.COMPACT_VIEW_INDEX", -1);
            if (i18 < 0 || i18 >= 3) {
                Yf.a aVar6 = c1394f.f8550h;
                if (aVar6.a(0) == 2) {
                    iArr2[0] = i13;
                } else if (aVar6.a(0) == 1) {
                    iArr2[1] = i13;
                } else if (aVar6.a(0) == 3) {
                    iArr2[2] = i13;
                }
                z10 = z12;
            } else {
                iArrCopyOf[i18] = i13;
                z10 = true;
            }
            i13++;
            z11 = z10;
            l0VarG = l0Var;
            iArr = iArr2;
            mVar2 = mVar2;
            notification = notification;
            fC = fC;
            context = context;
        }
        p509z3.F f10 = fC;
        p215k2.m mVar3 = mVar2;
        Notification notification2 = notification;
        int[] iArr3 = iArr;
        if (!z11) {
            int i19 = 0;
            int i20 = 0;
            for (int i21 = 3; i20 < i21; i21 = 3) {
                int i22 = iArr3[i20];
                if (i22 != -1) {
                    iArrCopyOf[i19] = i22;
                    i19++;
                }
                i20++;
            }
        }
        for (int i23 = 0; i23 < 3; i23++) {
            if (iArrCopyOf[i23] == -1) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i23);
                break;
            }
        }
        j4Var.f8650c = iArrCopyOf;
        if (f10.h(18)) {
            p509z3.y yVarI0 = f10.i0();
            mVar = mVar3;
            mVar.f61789e = p215k2.m.b(yVarI0.f87169a);
            mVar.c(yVarI0.f87170b);
            c1444p = this;
            C1389e c1389e = c1444p.f8914g;
            InterfaceC0989g interfaceC0989g = g10.f8088m;
            if (c1389e == null || !interfaceC0989g.equals(c1444p.f8913f)) {
                c1444p.f8913f = interfaceC0989g;
                c1444p.f8914g = new C1389e(new z4(interfaceC0989g, f8907h.get().intValue()));
            }
            Zf.q<Bitmap> qVarA = c1444p.f8914g.a(yVarI0);
            if (qVarA != null) {
                b bVar = c1444p.f8911d;
                if (bVar != null) {
                    bVar.f8921c = true;
                }
                if (qVarA.isDone()) {
                    try {
                        mVar.e((Bitmap) Zf.m.i1(qVarA));
                    } catch (CancellationException | ExecutionException e11) {
                        C1005x.g("Failed to load bitmap: " + e11.getMessage());
                    }
                } else {
                    b bVar2 = new b(mVar, c1417j2);
                    c1444p.f8911d = bVar2;
                    Handler handler = c1452q2.b().l;
                    Objects.requireNonNull(handler);
                    qVarA.o(new Zf.m.a(qVarA, bVar2), new K3.A(handler));
                }
            }
        } else {
            c1444p = this;
            mVar = mVar3;
        }
        long jCurrentTimeMillis = (!f10.isPlaying() || f10.isPlayingAd() || f10.i() || f10.getPlaybackParameters().f86454a != 1.0f) ? -9223372036854775807L : System.currentTimeMillis() - f10.getContentPosition();
        boolean z13 = jCurrentTimeMillis != com.google.android.exoplayer2.C.TIME_UNSET;
        if (!z13) {
            jCurrentTimeMillis = 0;
        }
        notification2.when = jCurrentTimeMillis;
        mVar.f61795k = z13;
        mVar.l = z13;
        if (Build.VERSION.SDK_INT >= 31) {
            mVar.f61804u = 1;
        }
        mVar.f61791g = g10.f8096u;
        c1434n.getClass();
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", true);
        AbstractServiceC1423k3 abstractServiceC1423k5 = (AbstractServiceC1423k3) c1434n.f8827a;
        Class<?> cls3 = abstractServiceC1423k5.getClass();
        F3.m.n(l4.b(86));
        Bundle bundle3 = Bundle.EMPTY;
        notification2.deleteIntent = PendingIntent.getService(abstractServiceC1423k5, 86, l4.a(abstractServiceC1423k5, 86, bundle2, str, cls3), 201326592);
        mVar.d(8, true);
        notification2.icon = c1444p.f8912e;
        mVar.f(j4Var);
        mVar.f61802s = 1;
        mVar.d(2, false);
        mVar.f61797n = "media3_group_key";
        return new C1382c2(mVar.a());
    }
}
