package Re;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17640c;

    public /* synthetic */ T1(Object obj, int i10, Object obj2) {
        this.f17638a = i10;
        this.f17639b = obj2;
        this.f17640c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17638a) {
            case 0:
                synchronized (((AtomicReference) this.f17639b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.f17639b;
                            R0 r10 = ((I1) this.f17640c).f18141a;
                            C1931j c1931j = r10.f17595g;
                            String strP = r10.o().p();
                            c1931j.getClass();
                            atomicReference.set(Boolean.valueOf(c1931j.r(strP, I.f17344Y)));
                            ((AtomicReference) this.f17639b).notify();
                        } catch (Throwable th2) {
                            ((AtomicReference) this.f17639b).notify();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case 1:
                synchronized (((ServiceConnectionC1955n3) this.f17640c)) {
                    try {
                        ((ServiceConnectionC1955n3) this.f17640c).f18014a = false;
                        if (!((ServiceConnectionC1955n3) this.f17640c).f18016c.w()) {
                            ((ServiceConnectionC1955n3) this.f17640c).f18016c.j().f17997y.b("Connected to remote service");
                            K2 k10 = ((ServiceConnectionC1955n3) this.f17640c).f18016c;
                            U u9 = (U) this.f17639b;
                            k10.g();
                            k10.f17447d = u9;
                            k10.A();
                            k10.z();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
            default:
                View view = (View) this.f17639b;
                int left = view.getLeft();
                androidx.appcompat.widget.b bVar = (androidx.appcompat.widget.b) this.f17640c;
                bVar.smoothScrollTo(left - ((bVar.getWidth() - view.getWidth()) / 2), 0);
                bVar.f29812a = null;
                return;
        }
    }
}
