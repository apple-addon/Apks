package je;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import ne.C20856m;

/* JADX INFO: renamed from: je.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC19511a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public boolean f62726a = false;

    /* JADX INFO: renamed from: b */
    public final LinkedBlockingQueue f62727b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: a */
    public final IBinder m25880a() throws InterruptedException, TimeoutException {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C20856m.m27426g("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f62726a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f62726a = true;
        IBinder iBinder = (IBinder) this.f62727b.poll(10000L, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f62727b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
