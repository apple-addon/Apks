package androidx.work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.ServiceC9136F;
import androidx.work.impl.utils.C9569m;
import com.google.android.exoplayer2.C16311C;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0729z0;
import p258M5.AbstractC3639r;
import p258M5.C3624c;
import p258M5.C3647z;
import p279N5.C3870Z;
import p371Re.RunnableC5180N1;
import p403T5.C6360b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends ServiceC9136F {

    /* JADX INFO: renamed from: b */
    public boolean f34600b;

    /* JADX INFO: renamed from: c */
    public C6360b f34601c;

    /* JADX INFO: renamed from: d */
    public NotificationManager f34602d;

    static {
        AbstractC3639r.m5644b("SystemFgService");
    }

    /* JADX INFO: renamed from: a */
    public final void m13945a() {
        this.f34602d = (NotificationManager) getApplicationContext().getSystemService("notification");
        C6360b c6360b = new C6360b(getApplicationContext());
        this.f34601c = c6360b;
        if (c6360b.f21413j != null) {
            AbstractC3639r.m5643a().getClass();
        } else {
            c6360b.f21413j = this;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13946b(int i10, int i11, Notification notification) {
        if (Build.VERSION.SDK_INT < 31) {
            startForeground(i10, notification, i11);
            return;
        }
        try {
            startForeground(i10, notification, i11);
        } catch (ForegroundServiceStartNotAllowedException unused) {
            AbstractC3639r.m5643a().getClass();
        } catch (SecurityException unused2) {
            AbstractC3639r.m5643a().getClass();
        }
    }

    @Override // androidx.lifecycle.ServiceC9136F, android.app.Service
    public final void onCreate() {
        super.onCreate();
        m13945a();
    }

    @Override // androidx.lifecycle.ServiceC9136F, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f34601c.m8647e();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f34600b) {
            AbstractC3639r.m5643a().getClass();
            this.f34601c.m8647e();
            m13945a();
            this.f34600b = false;
        }
        if (intent == null) {
            return 3;
        }
        C6360b c6360b = this.f34601c;
        c6360b.getClass();
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            Objects.toString(intent);
            abstractC3639rM5643a.getClass();
            c6360b.f21406b.m9554c(new RunnableC5180N1(c6360b, 2, intent.getStringExtra("KEY_WORKSPEC_ID")));
            c6360b.m8646b(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            c6360b.m8646b(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            AbstractC3639r.m5643a().getClass();
            SystemForegroundService systemForegroundService = c6360b.f21413j;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.f34600b = true;
            AbstractC3639r.m5643a().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i11);
            return 3;
        }
        AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
        Objects.toString(intent);
        abstractC3639rM5643a2.getClass();
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        UUID id2 = UUID.fromString(stringExtra);
        C3870Z c3870z = c6360b.f21405a;
        c3870z.getClass();
        C19981l.m26525g(id2, "id");
        C3624c c3624c = c3870z.f13174b.f34582m;
        C9569m c9569mMo9553b = c3870z.f13176d.mo9553b();
        C19981l.m26524f(c9569mMo9553b, "getSerialTaskExecutor(...)");
        C3647z.m5645a(c3624c, "CancelWorkById", c9569mMo9553b, new C0729z0(c3870z, 1, id2));
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i10) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f34601c.m8648f(i10, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY);
    }

    public final void onTimeout(int i10, int i11) {
        this.f34601c.m8648f(i10, i11);
    }
}
