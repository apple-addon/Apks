package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/F;", "Landroid/app/Service;", "Landroidx/lifecycle/C;", "<init>", "()V", "lifecycle-service"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class F extends android.app.Service implements androidx.lifecycle.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.Y f31440a;

    public F() {
            r1 = this;
            r1.<init>()
            androidx.lifecycle.Y r0 = new androidx.lifecycle.Y
            r0.<init>(r1)
            r1.f31440a = r0
            return
    }

    @Override // androidx.lifecycle.C
    public final androidx.lifecycle.AbstractC2922u getLifecycle() {
            r0 = this;
            androidx.lifecycle.Y r0 = r0.f31440a
            androidx.lifecycle.D r0 = r0.f31514a
            return r0
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent r2) {
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.Y r1 = r1.f31440a
            r1.getClass()
            androidx.lifecycle.u$a r2 = androidx.lifecycle.AbstractC2922u.a.ON_START
            r1.a(r2)
            r1 = 0
            return r1
    }

    @Override // android.app.Service
    public void onCreate() {
            r2 = this;
            androidx.lifecycle.Y r0 = r2.f31440a
            r0.getClass()
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            r0.a(r1)
            super.onCreate()
            return
    }

    @Override // android.app.Service
    public void onDestroy() {
            r2 = this;
            androidx.lifecycle.Y r0 = r2.f31440a
            r0.getClass()
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_STOP
            r0.a(r1)
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
            r0.a(r1)
            super.onDestroy()
            return
    }

    @Override // android.app.Service
    @p020ai.InterfaceC2824d
    public final void onStart(android.content.Intent r3, int r4) {
            r2 = this;
            androidx.lifecycle.Y r0 = r2.f31440a
            r0.getClass()
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_START
            r0.a(r1)
            super.onStart(r3, r4)
            return
    }
}
