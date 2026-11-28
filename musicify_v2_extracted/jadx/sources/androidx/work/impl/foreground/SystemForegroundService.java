package androidx.work.impl.foreground;

import Ck.z0;
import M5.C1643c;
import M5.r;
import M5.z;
import N5.Z;
import Re.N1;
import T5.b;
import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.F;
import androidx.work.impl.utils.m;
import com.google.android.exoplayer2.C;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends F {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f34080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public NotificationManager f34081d;

    static {
        r.b("SystemFgService");
    }

    public final void a() {
        this.f34081d = (NotificationManager) getApplicationContext().getSystemService("notification");
        b bVar = new b(getApplicationContext());
        this.f34080c = bVar;
        if (bVar.f21148j != null) {
            r.a().getClass();
        } else {
            bVar.f21148j = this;
        }
    }

    public final void b(int i10, int i11, Notification notification) {
        if (Build.VERSION.SDK_INT < 31) {
            startForeground(i10, notification, i11);
            return;
        }
        try {
            startForeground(i10, notification, i11);
        } catch (ForegroundServiceStartNotAllowedException unused) {
            r.a().getClass();
        } catch (SecurityException unused2) {
            r.a().getClass();
        }
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // androidx.lifecycle.F, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f34080c.e();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f34079b) {
            r.a().getClass();
            this.f34080c.e();
            a();
            this.f34079b = false;
        }
        if (intent == null) {
            return 3;
        }
        b bVar = this.f34080c;
        bVar.getClass();
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            r rVarA = r.a();
            Objects.toString(intent);
            rVarA.getClass();
            bVar.f21141b.c(new N1(bVar, 2, intent.getStringExtra("KEY_WORKSPEC_ID")));
            bVar.b(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            bVar.b(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            r.a().getClass();
            SystemForegroundService systemForegroundService = bVar.f21148j;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f34079b = true;
            r.a().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i11);
            return 3;
        }
        r rVarA2 = r.a();
        Objects.toString(intent);
        rVarA2.getClass();
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        UUID id2 = UUID.fromString(stringExtra);
        Z z10 = bVar.f21140a;
        z10.getClass();
        l.g(id2, "id");
        C1643c c1643c = z10.f13010b.f34061m;
        m mVarB = z10.f13012d.b();
        l.f(mVarB, "getSerialTaskExecutor(...)");
        z.a(c1643c, "CancelWorkById", mVarB, new z0(z10, 1, id2));
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i10) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f34080c.f(i10, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
    }

    public final void onTimeout(int i10, int i11) {
        this.f34080c.f(i10, i11);
    }
}
