package androidx.lifecycle;

import ai.InterfaceC8527d;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: androidx.lifecycle.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Landroidx/lifecycle/F;", "Landroid/app/Service;", "Landroidx/lifecycle/C;", "<init>", "()V", "lifecycle-service"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class ServiceC9136F extends Service implements InterfaceC9131C {

    /* JADX INFO: renamed from: a */
    public final C9154Y f31905a = new C9154Y(this);

    @Override // androidx.lifecycle.InterfaceC9131C
    public final AbstractC9187u getLifecycle() {
        return this.f31905a.f31979a;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C19981l.m26525g(intent, "intent");
        C9154Y c9154y = this.f31905a;
        c9154y.getClass();
        c9154y.m12807a(AbstractC9187u.a.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        C9154Y c9154y = this.f31905a;
        c9154y.getClass();
        c9154y.m12807a(AbstractC9187u.a.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        C9154Y c9154y = this.f31905a;
        c9154y.getClass();
        c9154y.m12807a(AbstractC9187u.a.ON_STOP);
        c9154y.m12807a(AbstractC9187u.a.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    @InterfaceC8527d
    public final void onStart(Intent intent, int i10) {
        C9154Y c9154y = this.f31905a;
        c9154y.getClass();
        c9154y.m12807a(AbstractC9187u.a.ON_START);
        super.onStart(intent, i10);
    }
}
