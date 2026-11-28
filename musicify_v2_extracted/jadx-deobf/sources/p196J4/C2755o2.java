package p196J4;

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
import p047C3.C0519d0;
import p047C3.C0550x;
import p118F9.C1363i;
import p533Zf.C8293m;
import p533Zf.InterfaceFutureC8297q;
import p725k2.C19653m;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.o2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2755o2 implements Handler.Callback {

    /* JADX INFO: renamed from: H */
    public boolean f8983H;

    /* JADX INFO: renamed from: L */
    public final long f8984L;

    /* JADX INFO: renamed from: M */
    public final int f8985M;

    /* JADX INFO: renamed from: a */
    public final AbstractServiceC2732k3 f8986a;

    /* JADX INFO: renamed from: b */
    public final C2746n f8987b;

    /* JADX INFO: renamed from: c */
    public final NotificationManager f8988c;

    /* JADX INFO: renamed from: d */
    public final Handler f8989d;

    /* JADX INFO: renamed from: e */
    public final ExecutorC2695e2 f8990e;

    /* JADX INFO: renamed from: f */
    public final Intent f8991f;

    /* JADX INFO: renamed from: g */
    public final String f8992g;

    /* JADX INFO: renamed from: h */
    public final HashMap f8993h;

    /* JADX INFO: renamed from: j */
    public final C2683c2.a f8994j;

    /* JADX INFO: renamed from: k */
    public int f8995k;

    /* JADX INFO: renamed from: l */
    public C2683c2 f8996l;

    /* JADX INFO: renamed from: x */
    public boolean f8997x;

    /* JADX INFO: renamed from: y */
    public boolean f8998y;

    /* JADX INFO: renamed from: J4.o2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C2554D f8999a;

        /* JADX INFO: renamed from: b */
        public boolean f9000b;

        /* JADX INFO: renamed from: c */
        public boolean f9001c;

        public a(C2554D c2554d) {
            this.f8999a = c2554d;
        }
    }

    /* JADX INFO: renamed from: J4.o2$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements C2544B.a, InterfaceC25705F.c {

        /* JADX INFO: renamed from: a */
        public final AbstractServiceC2732k3 f9002a;

        /* JADX INFO: renamed from: b */
        public final C2767q2 f9003b;

        public b(AbstractServiceC2732k3 abstractServiceC2732k3, C2767q2 c2767q2) {
            this.f9002a = abstractServiceC2732k3;
            this.f9003b = c2767q2;
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: i */
        public final InterfaceFutureC8297q<C2799v4> mo4140i(C2544B c2544b, C2775r4 c2775r4, Bundle bundle) {
            int i10;
            if (c2775r4.f9098b.equals("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY")) {
                a aVar = (a) C2755o2.this.f8993h.get(this.f9003b);
                if (aVar != null) {
                    aVar.f9000b = true;
                }
                i10 = 0;
            } else {
                i10 = -6;
            }
            return C1363i.m2294e(i10);
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: j */
        public final void mo4141j() {
            this.f9002a.m4480g(this.f9003b, false);
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: l */
        public final void mo4142l(C2544B c2544b) {
            C2767q2 c2767q2 = this.f9003b;
            AbstractServiceC2732k3 abstractServiceC2732k3 = this.f9002a;
            if (abstractServiceC2732k3.m4479e(c2767q2)) {
                abstractServiceC2732k3.m4481h(c2767q2);
            }
            abstractServiceC2732k3.m4480g(c2767q2, false);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F interfaceC25705F, InterfaceC25705F.b bVar) {
            if (bVar.f88380a.m32148a(4, 5, 14, 0)) {
                this.f9002a.m4480g(this.f9003b, false);
            }
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: y */
        public final void mo4144y() {
            this.f9002a.m4480g(this.f9003b, false);
        }
    }

    public C2755o2(AbstractServiceC2732k3 abstractServiceC2732k3, C2683c2.a aVar, C2746n c2746n) {
        this.f8986a = abstractServiceC2732k3;
        this.f8994j = aVar;
        this.f8987b = c2746n;
        NotificationManager notificationManager = (NotificationManager) abstractServiceC2732k3.getSystemService("notification");
        notificationManager.getClass();
        this.f8988c = notificationManager;
        Looper mainLooper = Looper.getMainLooper();
        int i10 = C0519d0.f1713a;
        this.f8989d = new Handler(mainLooper, this);
        this.f8990e = new ExecutorC2695e2(this);
        Intent intent = new Intent(abstractServiceC2732k3, abstractServiceC2732k3.getClass());
        this.f8991f = intent;
        String string = UUID.randomUUID().toString();
        this.f8992g = string;
        intent.putExtra("androidx.media3.session.intent.uid", string);
        this.f8993h = new HashMap();
        this.f8997x = false;
        this.f8983H = true;
        this.f8984L = 600000L;
        this.f8985M = 3;
    }

    /* JADX INFO: renamed from: a */
    public final Pair m4554a(AbstractServiceC2732k3 abstractServiceC2732k3) {
        C2758p c2758p = (C2758p) this.f8994j;
        String string = c2758p.f9015a.getString(c2758p.f9016b);
        int i10 = C0519d0.f1713a;
        NotificationManager notificationManager = this.f8988c;
        if (notificationManager.getNotificationChannel("default_channel_id") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("default_channel_id", string, 2));
        }
        C19653m c19653m = new C19653m(abstractServiceC2732k3, "default_channel_id");
        if (Build.VERSION.SDK_INT >= 31) {
            c19653m.f63407u = 2;
        }
        c19653m.m26228d(8, true);
        c19653m.f63409w.icon = R.drawable.media3_notification_small_icon;
        c19653m.f63405s = -1;
        c19653m.m26228d(2, false);
        return new Pair(20938, c19653m.m26226a());
    }

    /* JADX INFO: renamed from: b */
    public final void m4555b() {
        this.f8983H = false;
        Handler handler = this.f8989d;
        if (handler.hasMessages(1)) {
            handler.removeMessages(1);
            AbstractServiceC2732k3 abstractServiceC2732k3 = this.f8986a;
            ArrayList arrayListM4478d = abstractServiceC2732k3.m4478d();
            for (int i10 = 0; i10 < arrayListM4478d.size(); i10++) {
                abstractServiceC2732k3.m4480g((C2767q2) arrayListM4478d.get(i10), false);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C2544B m4556c(C2767q2 c2767q2) {
        a aVar = (a) this.f8993h.get(c2767q2);
        if (aVar == null) {
            return null;
        }
        C2554D c2554d = aVar.f8999a;
        if (!c2554d.isDone()) {
            return null;
        }
        try {
            return (C2544B) C8293m.m10848i1(c2554d);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4557d(boolean z10) {
        boolean z11;
        ArrayList arrayListM4478d = this.f8986a.m4478d();
        int i10 = 0;
        while (true) {
            if (i10 >= arrayListM4478d.size()) {
                z11 = false;
                break;
            }
            C2544B c2544bM4556c = m4556c((C2767q2) arrayListM4478d.get(i10));
            if (c2544bM4556c != null && ((c2544bM4556c.getPlayWhenReady() || z10) && (c2544bM4556c.getPlaybackState() == 3 || c2544bM4556c.getPlaybackState() == 2))) {
                z11 = true;
                break;
            }
            i10++;
        }
        boolean z12 = this.f8983H;
        long j10 = this.f8984L;
        boolean z13 = z12 && j10 > 0;
        boolean z14 = this.f8998y;
        Handler handler = this.f8989d;
        if (z14 && !z11 && z13) {
            handler.sendEmptyMessageDelayed(1, j10);
        } else if (z11) {
            handler.removeMessages(1);
        }
        this.f8998y = z11;
        return z11 || handler.hasMessages(1);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m4558e(C2767q2 c2767q2) {
        C2544B c2544bM4556c = m4556c(c2767q2);
        if (c2544bM4556c != null && !c2544bM4556c.getCurrentTimeline().m32091p()) {
            a aVar = (a) this.f8993h.get(c2767q2);
            aVar.getClass();
            if (c2544bM4556c.getPlaybackState() != 1) {
                aVar.f9000b = false;
                aVar.f9001c = true;
                return true;
            }
            int i10 = this.f8985M;
            if (i10 == 1) {
                return !aVar.f9000b;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                if (!aVar.f9000b && aVar.f9001c) {
                    return true;
                }
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: f */
    public final void m4559f(C2767q2 c2767q2, C2683c2 c2683c2, boolean z10) {
        MediaSession.Token tokenM4220j = c2767q2.f9044a.m4220j();
        Notification notification = c2683c2.f8553a;
        notification.extras.putParcelable("android.mediaSession", tokenM4220j);
        this.f8996l = c2683c2;
        AbstractServiceC2732k3 abstractServiceC2732k3 = this.f8986a;
        if (!z10) {
            this.f8988c.notify(1001, notification);
            int i10 = C0519d0.f1713a;
            abstractServiceC2732k3.stopForeground(2);
            return;
        }
        abstractServiceC2732k3.startForegroundService(this.f8991f);
        int i11 = C0519d0.f1713a;
        try {
            abstractServiceC2732k3.startForeground(1001, notification, 2);
            this.f8997x = true;
        } catch (RuntimeException e10) {
            C0550x.m1059d("The service must be declared with a foregroundServiceType that includes mediaPlayback");
            throw e10;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            return false;
        }
        AbstractServiceC2732k3 abstractServiceC2732k3 = this.f8986a;
        ArrayList arrayListM4478d = abstractServiceC2732k3.m4478d();
        for (int i10 = 0; i10 < arrayListM4478d.size(); i10++) {
            abstractServiceC2732k3.m4480g((C2767q2) arrayListM4478d.get(i10), false);
        }
        return true;
    }
}
