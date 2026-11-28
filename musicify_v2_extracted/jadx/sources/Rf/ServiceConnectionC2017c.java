package Rf;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: renamed from: Rf.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC2017c implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2018d f18257a;

    public /* synthetic */ ServiceConnectionC2017c(C2018d c2018d) {
        Objects.requireNonNull(c2018d);
        this.f18257a = c2018d;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C2018d c2018d = this.f18257a;
        c2018d.f18260b.b("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        c2018d.a().post(new C2015a(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C2018d c2018d = this.f18257a;
        c2018d.f18260b.b("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        c2018d.a().post(new C2016b(this));
    }
}
