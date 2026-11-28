package p371Re;

import android.view.View;
import androidx.appcompat.widget.C8658b;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.T1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5209T1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17867a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17868b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17869c;

    public /* synthetic */ RunnableC5209T1(Object obj, int i10, Object obj2) {
        this.f17867a = i10;
        this.f17868b = obj2;
        this.f17869c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17867a) {
            case 0:
                synchronized (((AtomicReference) this.f17868b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.f17868b;
                            C5198R0 c5198r0 = ((C5155I1) this.f17869c).f18376a;
                            C5296j c5296j = c5198r0.f17823g;
                            String strM7642p = c5198r0.m7594o().m7642p();
                            c5296j.getClass();
                            atomicReference.set(Boolean.valueOf(c5296j.m7745r(strM7642p, C5153I.f17565Y)));
                            ((AtomicReference) this.f17868b).notify();
                        } catch (Throwable th2) {
                            ((AtomicReference) this.f17868b).notify();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case 1:
                synchronized (((ServiceConnectionC5324n3) this.f17869c)) {
                    try {
                        ((ServiceConnectionC5324n3) this.f17869c).f18248a = false;
                        if (!((ServiceConnectionC5324n3) this.f17869c).f18250c.m7497w()) {
                            ((ServiceConnectionC5324n3) this.f17869c).f18250c.mo7589j().f18231y.m7868b("Connected to remote service");
                            C5166K2 c5166k2 = ((ServiceConnectionC5324n3) this.f17869c).f18250c;
                            InterfaceC5212U interfaceC5212U = (InterfaceC5212U) this.f17868b;
                            c5166k2.mo7517g();
                            c5166k2.f17671d = interfaceC5212U;
                            c5166k2.m7488A();
                            c5166k2.m7500z();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return;
            default:
                View view = (View) this.f17868b;
                int left = view.getLeft();
                C8658b c8658b = (C8658b) this.f17869c;
                c8658b.smoothScrollTo(left - ((c8658b.getWidth() - view.getWidth()) / 2), 0);
                c8658b.f30248a = null;
                return;
        }
    }
}
