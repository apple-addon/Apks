package p186ie;

import F.b0;
import He.a;
import Ve.F;
import Ve.InterfaceC2602e;
import Ve.k;
import Ve.l;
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

/* JADX INFO: renamed from: ie.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5065c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f59790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static PendingIntent f59791i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f59792j = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f59794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f59795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f59796d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Messenger f59798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l f59799g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f59793a = new b0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Messenger f59797e = new Messenger(new i(this, Looper.getMainLooper()));

    public C5065c(Context context) {
        this.f59794b = context;
        this.f59795c = new A(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f59796d = scheduledThreadPoolExecutor;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    public final F a(Bundle bundle) {
        final String string;
        synchronized (C5065c.class) {
            int i10 = f59790h;
            f59790h = i10 + 1;
            string = Integer.toString(i10);
        }
        final l lVar = new l();
        synchronized (this.f59793a) {
            this.f59793a.put(string, lVar);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f59795c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        Context context = this.f59794b;
        synchronized (C5065c.class) {
            try {
                if (f59791i == null) {
                    Intent intent2 = new Intent();
                    intent2.setPackage("com.google.example.invalidpackage");
                    f59791i = PendingIntent.getBroadcast(context, 0, intent2, a.f6309a);
                }
                intent.putExtra("app", f59791i);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        intent.putExtra("kid", "|ID|" + string + "|");
        if (Log.isLoggable("Rpc", 3)) {
            "Sending ".concat(String.valueOf(intent.getExtras()));
        }
        intent.putExtra("google.messenger", this.f59797e);
        if (this.f59798f != null || this.f59799g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f59798f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    Messenger messenger2 = this.f59799g.f59807a;
                    messenger2.getClass();
                    messenger2.send(messageObtain);
                }
            } catch (RemoteException unused) {
                Log.isLoggable("Rpc", 3);
                if (this.f59795c.b() == 2) {
                    this.f59794b.sendBroadcast(intent);
                } else {
                    this.f59794b.startService(intent);
                }
            }
        } else if (this.f59795c.b() == 2) {
            this.f59794b.sendBroadcast(intent);
        } else {
            this.f59794b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f59796d.schedule(new Runnable() { // from class: ie.g
            @Override // java.lang.Runnable
            public final void run() {
                lVar.c(new IOException("TIMEOUT"));
            }
        }, 30L, TimeUnit.SECONDS);
        lVar.f24187a.c(C.f59786a, new InterfaceC2602e() { // from class: ie.h
            @Override // Ve.InterfaceC2602e
            public final void b(k kVar) {
                C5065c c5065c = this.f59803a;
                String str = string;
                ScheduledFuture scheduledFuture = scheduledFutureSchedule;
                synchronized (c5065c.f59793a) {
                    c5065c.f59793a.remove(str);
                }
                scheduledFuture.cancel(false);
            }
        });
        return lVar.f24187a;
    }

    public final void b(String str, Bundle bundle) {
        synchronized (this.f59793a) {
            try {
                l lVar = (l) this.f59793a.remove(str);
                if (lVar == null) {
                    return;
                }
                lVar.b(bundle);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
