package Pf;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f15444a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        p pVar = this.f15444a;
        pVar.f15447b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        pVar.a().post(new m(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        p pVar = this.f15444a;
        pVar.f15447b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        pVar.a().post(new n(this));
    }
}
