package p005A5;

import android.os.Handler;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;

/* JADX INFO: renamed from: A5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0069e implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Handler f285a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RunnableC0068d f286b;

    public C0069e(Handler handler, RunnableC0068d runnableC0068d) {
        this.f285a = handler;
        this.f286b = runnableC0068d;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        if (aVar == AbstractC9187u.a.ON_DESTROY) {
            this.f285a.removeCallbacks(this.f286b);
            interfaceC9131C.getLifecycle().mo12772d(this);
        }
    }
}
