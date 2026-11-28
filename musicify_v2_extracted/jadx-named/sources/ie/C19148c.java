package ie;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p108F.C1202b0;
import p164He.C1964a;
import p452Ve.AbstractC7201k;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p452Ve.InterfaceC7195e;

/* JADX INFO: renamed from: ie.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19148c {

    /* JADX INFO: renamed from: h */
    public static int f61358h;

    /* JADX INFO: renamed from: i */
    public static PendingIntent f61359i;

    /* JADX INFO: renamed from: j */
    public static final Pattern f61360j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b */
    public final Context f61362b;

    /* JADX INFO: renamed from: c */
    public final C19143A f61363c;

    /* JADX INFO: renamed from: d */
    public final ScheduledThreadPoolExecutor f61364d;

    /* JADX INFO: renamed from: f */
    public Messenger f61366f;

    /* JADX INFO: renamed from: g */
    public C19157l f61367g;

    /* JADX INFO: renamed from: a */
    public final C1202b0 f61361a = new C1202b0();

    /* JADX INFO: renamed from: e */
    public final Messenger f61365e = new Messenger(new HandlerC19154i(this, Looper.getMainLooper()));

    public C19148c(Context context) {
        this.f61362b = context;
        this.f61363c = new C19143A(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f61364d = scheduledThreadPoolExecutor;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX INFO: renamed from: a */
    public final C7190F m25383a(Bundle bundle) {
        final String string;
        synchronized (C19148c.class) {
            int i10 = f61358h;
            f61358h = i10 + 1;
            string = Integer.toString(i10);
        }
        final C7202l c7202l = new C7202l();
        synchronized (this.f61361a) {
            this.f61361a.put(string, c7202l);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f61363c.m25382b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.f61362b;
        synchronized (C19148c.class) {
            try {
                if (f61359i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f61359i = PendingIntent.getBroadcast(context, 0, intent2, C1964a.f6363a);
                }
                intent.putExtra("app", f61359i);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        intent.putExtra("kid", "|ID|" + string + "|");
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.f61365e);
        if (this.f61366f != null || this.f61367g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f61366f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    Messenger messenger2 = this.f61367g.f61375a;
                    messenger2.getClass();
                    messenger2.send(messageObtain);
                }
            } catch (RemoteException unused) {
                Log.isLoggable("Rpc", 3);
                if (this.f61363c.m25382b() == 2) {
                    this.f61362b.sendBroadcast(intent);
                } else {
                    this.f61362b.startService(intent);
                }
            }
        } else if (this.f61363c.m25382b() == 2) {
            this.f61362b.sendBroadcast(intent);
        } else {
            this.f61362b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f61364d.schedule(new Runnable() { // from class: ie.g
            @Override // java.lang.Runnable
            public final void run() {
                c7202l.m9687c(new IOException("TIMEOUT"));
            }
        }, 30L, TimeUnit.SECONDS);
        c7202l.f24506a.mo9663c(ExecutorC19145C.f61354a, new InterfaceC7195e() { // from class: ie.h
            @Override // p452Ve.InterfaceC7195e
            /* JADX INFO: renamed from: b */
            public final void mo388b(AbstractC7201k abstractC7201k) {
                C19148c c19148c = this.f61371a;
                String str = string;
                ScheduledFuture scheduledFuture = scheduledFutureSchedule;
                synchronized (c19148c.f61361a) {
                    c19148c.f61361a.remove(str);
                }
                scheduledFuture.cancel(false);
            }
        });
        return c7202l.f24506a;
    }

    /* JADX INFO: renamed from: b */
    public final void m25384b(String str, Bundle bundle) {
        synchronized (this.f61361a) {
            try {
                C7202l c7202l = (C7202l) this.f61361a.remove(str);
                if (c7202l == null) {
                    return;
                }
                c7202l.m9686b(bundle);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
