package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import kotlin.Metadata;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/F;", "Landroid/app/Service;", "Landroidx/lifecycle/C;", "<init>", "()V", "lifecycle-service"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class F extends Service implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f31440a = new Y(this);

    @Override // androidx.lifecycle.C
    public final AbstractC2922u getLifecycle() {
        return this.f31440a.f31514a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        kotlin.jvm.internal.l.g(intent, "intent");
        Y y10 = this.f31440a;
        y10.getClass();
        y10.a(AbstractC2922u.a.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        Y y10 = this.f31440a;
        y10.getClass();
        y10.a(AbstractC2922u.a.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Y y10 = this.f31440a;
        y10.getClass();
        y10.a(AbstractC2922u.a.ON_STOP);
        y10.a(AbstractC2922u.a.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    @InterfaceC2824d
    public final void onStart(Intent intent, int i10) {
        Y y10 = this.f31440a;
        y10.getClass();
        y10.a(AbstractC2922u.a.ON_START);
        super.onStart(intent, i10);
    }
}
