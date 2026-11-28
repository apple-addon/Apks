package androidx.car.app;

import androidx.lifecycle.AbstractC9187u;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class CarContext$1 extends IOnRequestPermissionsListener.Stub {
    final /* synthetic */ C8789p this$0;
    final /* synthetic */ Executor val$executor;
    final /* synthetic */ AbstractC9187u val$lifecycle;
    final /* synthetic */ InterfaceC8792s val$listener;

    public CarContext$1(C8789p c8789p, AbstractC9187u abstractC9187u, Executor executor, InterfaceC8792s interfaceC8792s) {
        this.this$0 = c8789p;
        this.val$lifecycle = abstractC9187u;
        this.val$executor = executor;
    }

    @Override // androidx.car.app.IOnRequestPermissionsListener
    public void onRequestPermissionsResult(String[] strArr, String[] strArr2) {
        if (this.val$lifecycle.mo12770b().m12827a(AbstractC9187u.b.CREATED)) {
            final List listAsList = Arrays.asList(strArr);
            final List listAsList2 = Arrays.asList(strArr2);
            this.val$executor.execute(new Runnable() { // from class: androidx.car.app.o
                @Override // java.lang.Runnable
                public final void run() {
                    List list = listAsList;
                    List list2 = listAsList2;
                    ((InterfaceC8792s) null).m11424a();
                }
            });
        }
    }
}
