package p372Rf;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: renamed from: Rf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC5404c implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5405d f18493a;

    public /* synthetic */ ServiceConnectionC5404c(C5405d c5405d) {
        Objects.requireNonNull(c5405d);
        this.f18493a = c5405d;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C5405d c5405d = this.f18493a;
        c5405d.f18496b.m8026b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        c5405d.m8029a().post(new C5402a(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C5405d c5405d = this.f18493a;
        c5405d.f18496b.m8026b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        c5405d.m8029a().post(new C5403b(this));
    }
}
