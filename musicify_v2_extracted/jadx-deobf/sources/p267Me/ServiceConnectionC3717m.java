package p267Me;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: renamed from: Me.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC3717m implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3718n f12622a;

    public /* synthetic */ ServiceConnectionC3717m(C3718n c3718n) {
        Objects.requireNonNull(c3718n);
        this.f12622a = c3718n;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C3718n c3718n = this.f12622a;
        c3718n.f12625b.m5730c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        c3718n.m5734a().post(new C3715k(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C3718n c3718n = this.f12622a;
        c3718n.f12625b.m5730c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        c3718n.m5734a().post(new C3716l(this));
    }
}
