package p534Zg;

import android.content.Context;
import android.content.Intent;
import android.os.Messenger;
import android.os.Process;
import com.google.firebase.sessions.SessionLifecycleService;
import kg.C19945f;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Zg.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8314J implements InterfaceC8313I {

    /* JADX INFO: renamed from: a */
    public final C19945f f28878a;

    public C8314J(C19945f c19945f) {
        this.f28878a = c19945f;
    }

    @Override // p534Zg.InterfaceC8313I
    /* JADX INFO: renamed from: a */
    public final void mo10863a(Messenger messenger, C8310F.b serviceConnection) {
        boolean zBindService;
        C19981l.m26525g(serviceConnection, "serviceConnection");
        C19945f c19945f = this.f28878a;
        c19945f.m26416a();
        Context applicationContext = c19945f.f64510a.getApplicationContext();
        C19981l.m26524f(applicationContext, "firebaseApp.applicationContext.applicationContext");
        Intent intent = new Intent(applicationContext, (Class<?>) SessionLifecycleService.class);
        intent.setAction(String.valueOf(Process.myPid()));
        intent.putExtra("ClientCallbackMessenger", messenger);
        intent.setPackage(applicationContext.getPackageName());
        try {
            zBindService = applicationContext.bindService(intent, serviceConnection, 65);
        } catch (SecurityException unused) {
            zBindService = false;
        }
        if (zBindService) {
            return;
        }
        try {
            applicationContext.unbindService(serviceConnection);
            Unit unit = Unit.f64582a;
        } catch (IllegalArgumentException unused2) {
        }
    }
}
