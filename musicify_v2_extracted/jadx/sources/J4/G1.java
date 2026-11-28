package J4;

import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8070c;

    public /* synthetic */ G1(Object obj, int i10, Object obj2) {
        this.f8068a = i10;
        this.f8069b = obj;
        this.f8070c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8068a) {
            case 0:
                Zf.v vVar = (Zf.v) this.f8069b;
                ArrayList arrayList = (ArrayList) this.f8070c;
                if (vVar.f28391a instanceof Zf.b.C0323b) {
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        if (arrayList.get(i10) != null) {
                            ((Zf.q) arrayList.get(i10)).cancel(false);
                        }
                    }
                }
                break;
            default:
                Callable callable = (Callable) this.f8069b;
                p345qg.j jVar = p345qg.j.this;
                try {
                    jVar.u(callable.call());
                } catch (Exception e10) {
                    jVar.v(e10);
                }
                break;
        }
    }
}
