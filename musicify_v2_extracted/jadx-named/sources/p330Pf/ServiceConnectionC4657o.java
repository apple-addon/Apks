package p330Pf;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: Pf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC4657o implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4658p f15635a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C4658p c4658p = this.f15635a;
        c4658p.f15638b.m6914a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        c4658p.m6916a().post(new C4655m(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C4658p c4658p = this.f15635a;
        c4658p.f15638b.m6914a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        c4658p.m6916a().post(new C4656n(this));
    }
}
