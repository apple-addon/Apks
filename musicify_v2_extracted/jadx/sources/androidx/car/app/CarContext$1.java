package androidx.car.app;

import androidx.lifecycle.AbstractC2922u;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class CarContext$1 extends IOnRequestPermissionsListener.Stub {
    final /* synthetic */ p this$0;
    final /* synthetic */ Executor val$executor;
    final /* synthetic */ AbstractC2922u val$lifecycle;
    final /* synthetic */ s val$listener;

    public CarContext$1(p pVar, AbstractC2922u abstractC2922u, Executor executor, s sVar) {
        this.this$0 = pVar;
        this.val$lifecycle = abstractC2922u;
        this.val$executor = executor;
    }

    @Override // androidx.car.app.IOnRequestPermissionsListener
    public void onRequestPermissionsResult(String[] strArr, String[] strArr2) {
        if (this.val$lifecycle.b().a(AbstractC2922u.b.CREATED)) {
            final List listAsList = Arrays.asList(strArr);
            final List listAsList2 = Arrays.asList(strArr2);
            this.val$executor.execute(new Runnable() { // from class: androidx.car.app.o
                @Override // java.lang.Runnable
                public final void run() {
                    List list = listAsList;
                    List list2 = listAsList2;
                    ((s) null).a();
                }
            });
        }
    }
}
