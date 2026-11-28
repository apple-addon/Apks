package Me;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f12470a;

    public /* synthetic */ m(n nVar) {
        Objects.requireNonNull(nVar);
        this.f12470a = nVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        n nVar = this.f12470a;
        nVar.f12473b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        nVar.a().post(new k(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        n nVar = this.f12470a;
        nVar.f12473b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        nVar.a().post(new l(this));
    }
}
