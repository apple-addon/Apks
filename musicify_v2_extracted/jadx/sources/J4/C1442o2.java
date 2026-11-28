package J4;

import C3.C1005x;
import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: J4.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1442o2 implements Handler.Callback {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f8877H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final long f8878L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f8879M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractServiceC1423k3 f8880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1434n f8881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NotificationManager f8882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f8883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorC1392e2 f8884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Intent f8885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f8886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f8887h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1382c2.a f8888j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8889k;
    public C1382c2 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f8890x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8891y;

    /* JADX INFO: renamed from: J4.o2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D f8892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f8893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8894c;

        public a(D d10) {
            this.f8892a = d10;
        }
    }

    /* JADX INFO: renamed from: J4.o2$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements B.a, z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractServiceC1423k3 f8895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1452q2 f8896b;

        public b(AbstractServiceC1423k3 abstractServiceC1423k3, C1452q2 c1452q2) {
            this.f8895a = abstractServiceC1423k3;
            this.f8896b = c1452q2;
        }

        @Override // J4.B.a
        public final Zf.q<v4> i(B b10, r4 r4Var, Bundle bundle) {
            int i10;
            if (r4Var.f8990b.equals("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY")) {
                a aVar = (a) C1442o2.this.f8887h.get(this.f8896b);
                if (aVar != null) {
                    aVar.f8893b = true;
                }
                i10 = 0;
            } else {
                i10 = -6;
            }
            return F9.i.e(i10);
        }

        @Override // J4.B.a
        public final void j() {
            this.f8895a.g(this.f8896b, false);
        }

        @Override // J4.B.a
        public final void l(B b10) {
            C1452q2 c1452q2 = this.f8896b;
            AbstractServiceC1423k3 abstractServiceC1423k3 = this.f8895a;
            if (abstractServiceC1423k3.e(c1452q2)) {
                abstractServiceC1423k3.h(c1452q2);
            }
            abstractServiceC1423k3.g(c1452q2, false);
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F f10, z3.F.b bVar) {
            if (bVar.f86462a.a(4, 5, 14, 0)) {
                this.f8895a.g(this.f8896b, false);
            }
        }

        @Override // J4.B.a
        public final void y() {
            this.f8895a.g(this.f8896b, false);
        }
    }

    public C1442o2(AbstractServiceC1423k3 abstractServiceC1423k3, C1382c2.a aVar, C1434n c1434n) {
        this.f8880a = abstractServiceC1423k3;
        this.f8888j = aVar;
        this.f8881b = c1434n;
        NotificationManager notificationManager = (NotificationManager) abstractServiceC1423k3.getSystemService("notification");
        notificationManager.getClass();
        this.f8882c = notificationManager;
        Looper mainLooper = Looper.getMainLooper();
        int i10 = C3.d0.f1720a;
        this.f8883d = new Handler(mainLooper, this);
        this.f8884e = new ExecutorC1392e2(this);
        Intent intent = new Intent(abstractServiceC1423k3, abstractServiceC1423k3.getClass());
        this.f8885f = intent;
        String string = UUID.randomUUID().toString();
        this.f8886g = string;
        intent.putExtra("androidx.media3.session.intent.uid", string);
        this.f8887h = new HashMap();
        this.f8890x = false;
        this.f8877H = true;
        this.f8878L = 600000L;
        this.f8879M = 3;
    }

    public final Pair a(AbstractServiceC1423k3 abstractServiceC1423k3) {
        C1444p c1444p = (C1444p) this.f8888j;
        String string = c1444p.f8908a.getString(c1444p.f8909b);
        int i10 = C3.d0.f1720a;
        NotificationManager notificationManager = this.f8882c;
        if (notificationManager.getNotificationChannel("default_channel_id") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("default_channel_id", string, 2));
        }
        p215k2.m mVar = new p215k2.m(abstractServiceC1423k3, "default_channel_id");
        if (Build.VERSION.SDK_INT >= 31) {
            mVar.f61804u = 2;
        }
        mVar.d(8, true);
        mVar.w.icon = R.drawable.media3_notification_small_icon;
        mVar.f61802s = -1;
        mVar.d(2, false);
        return new Pair(20938, mVar.a());
    }

    public final void b() {
        this.f8877H = false;
        Handler handler = this.f8883d;
        if (handler.hasMessages(1)) {
            handler.removeMessages(1);
            AbstractServiceC1423k3 abstractServiceC1423k3 = this.f8880a;
            ArrayList arrayListD = abstractServiceC1423k3.d();
            for (int i10 = 0; i10 < arrayListD.size(); i10++) {
                abstractServiceC1423k3.g((C1452q2) arrayListD.get(i10), false);
            }
        }
    }

    public final B c(C1452q2 c1452q2) {
        a aVar = (a) this.f8887h.get(c1452q2);
        if (aVar == null) {
            return null;
        }
        D d10 = aVar.f8892a;
        if (!d10.isDone()) {
            return null;
        }
        try {
            return (B) Zf.m.i1(d10);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public final boolean d(boolean z10) {
        boolean z11;
        ArrayList arrayListD = this.f8880a.d();
        int i10 = 0;
        while (true) {
            if (i10 >= arrayListD.size()) {
                z11 = false;
                break;
            }
            B bC = c((C1452q2) arrayListD.get(i10));
            if (bC != null && ((bC.getPlayWhenReady() || z10) && (bC.getPlaybackState() == 3 || bC.getPlaybackState() == 2))) {
                z11 = true;
                break;
            }
            i10++;
        }
        boolean z12 = this.f8877H;
        long j10 = this.f8878L;
        boolean z13 = z12 && j10 > 0;
        boolean z14 = this.f8891y;
        Handler handler = this.f8883d;
        if (z14 && !z11 && z13) {
            handler.sendEmptyMessageDelayed(1, j10);
        } else if (z11) {
            handler.removeMessages(1);
        }
        this.f8891y = z11;
        return z11 || handler.hasMessages(1);
    }

    public final boolean e(C1452q2 c1452q2) {
        B bC = c(c1452q2);
        if (bC != null && !bC.getCurrentTimeline().p()) {
            a aVar = (a) this.f8887h.get(c1452q2);
            aVar.getClass();
            if (bC.getPlaybackState() != 1) {
                aVar.f8893b = false;
                aVar.f8894c = true;
                return true;
            }
            int i10 = this.f8879M;
            if (i10 == 1) {
                return !aVar.f8893b;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                if (!aVar.f8893b && aVar.f8894c) {
                    return true;
                }
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public final void f(C1452q2 c1452q2, C1382c2 c1382c2, boolean z10) {
        MediaSession.Token tokenJ = c1452q2.f8937a.j();
        Notification notification = c1382c2.f8458a;
        notification.extras.putParcelable("android.mediaSession", tokenJ);
        this.l = c1382c2;
        AbstractServiceC1423k3 abstractServiceC1423k3 = this.f8880a;
        if (!z10) {
            this.f8882c.notify(1001, notification);
            int i10 = C3.d0.f1720a;
            abstractServiceC1423k3.stopForeground(2);
            return;
        }
        abstractServiceC1423k3.startForegroundService(this.f8885f);
        int i11 = C3.d0.f1720a;
        try {
            abstractServiceC1423k3.startForeground(1001, notification, 2);
            this.f8890x = true;
        } catch (RuntimeException e10) {
            C1005x.d("The service must be declared with a foregroundServiceType that includes mediaPlayback");
            throw e10;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        AbstractServiceC1423k3 abstractServiceC1423k3 = this.f8880a;
        ArrayList arrayListD = abstractServiceC1423k3.d();
        for (int i10 = 0; i10 < arrayListD.size(); i10++) {
            abstractServiceC1423k3.g((C1452q2) arrayListD.get(i10), false);
        }
        return true;
    }
}
