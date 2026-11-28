package Zg;

import android.content.Context;
import android.content.Intent;
import android.os.Messenger;
import android.os.Process;
import com.google.firebase.sessions.SessionLifecycleService;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p229kg.f f28471a;

    public J(p229kg.f fVar) {
        this.f28471a = fVar;
    }

    @Override // Zg.I
    public final void a(Messenger messenger, F.b serviceConnection) {
        boolean zBindService;
        kotlin.jvm.internal.l.g(serviceConnection, "serviceConnection");
        p229kg.f fVar = this.f28471a;
        fVar.a();
        Context applicationContext = fVar.f62893a.getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext, "firebaseApp.applicationContext.applicationContext");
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
            Unit unit = Unit.f62964a;
        } catch (IllegalArgumentException unused2) {
        }
    }
}
