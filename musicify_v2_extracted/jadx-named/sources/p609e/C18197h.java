package p609e;

import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;

/* JADX INFO: renamed from: e.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18197h implements InterfaceC9129A {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18214y f58508a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActivityC18198i f58509b;

    public /* synthetic */ C18197h(C18214y c18214y, ActivityC18198i activityC18198i) {
        this.f58508a = c18214y;
        this.f58509b = activityC18198i;
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        int i10 = ActivityC18198i.f58510V;
        if (aVar == AbstractC9187u.a.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM24216a = ActivityC18198i.b.m24216a(this.f58509b);
            C18214y c18214y = this.f58508a;
            c18214y.f58563e = onBackInvokedDispatcherM24216a;
            c18214y.m24235e(c18214y.f58565g);
        }
    }
}
