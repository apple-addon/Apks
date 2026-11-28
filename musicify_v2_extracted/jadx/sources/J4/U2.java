package J4;

import C3.C1005x;
import C3.InterfaceC0997o;
import android.os.ResultReceiver;
import androidx.car.app.utils.RemoteUtils;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.radio2.RadioEpoxyController;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p338q8.Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8289c;

    public /* synthetic */ U2(AbstractC2922u abstractC2922u, RemoteUtils.a aVar, String str) {
        this.f8287a = 2;
        this.f8288b = abstractC2922u;
        this.f8289c = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        v4 v4Var;
        switch (this.f8287a) {
            case 0:
                try {
                    v4Var = (v4) ((Zf.q) this.f8288b).get();
                    F3.m.u(v4Var, "SessionResult must not be null");
                } catch (InterruptedException | ExecutionException e10) {
                    C1005x.h("Custom command failed", e10);
                    v4Var = new v4(-1);
                } catch (CancellationException e11) {
                    C1005x.h("Custom command cancelled", e11);
                    v4Var = new v4(1);
                }
                ((ResultReceiver) this.f8289c).send(v4Var.f9078a, v4Var.f9079b);
                break;
            case 1:
                ((InterfaceC0997o) this.f8288b).accept(this.f8289c);
                break;
            case 2:
                RemoteUtils.a aVar = (RemoteUtils.a) this.f8289c;
                AbstractC2922u abstractC2922u = (AbstractC2922u) this.f8288b;
                if (abstractC2922u != null) {
                    try {
                        if (abstractC2922u.b().a(AbstractC2922u.b.CREATED)) {
                            aVar.a();
                        } else {
                            Objects.toString(aVar);
                        }
                    } catch (A.f unused) {
                        return;
                    }
                } else {
                    Objects.toString(aVar);
                }
                break;
            default:
                Me me2 = (Me) this.f8289c;
                Integer numValueOf = Integer.valueOf(me2.f70587d0.getLineCount());
                RadioEpoxyController.M m10 = (RadioEpoxyController.M) this.f8288b;
                m10.f48037a = numValueOf;
                if (m10.f48038b != null) {
                    m10.a(me2);
                }
                break;
        }
    }

    public /* synthetic */ U2(Object obj, int i10, Object obj2) {
        this.f8287a = i10;
        this.f8288b = obj;
        this.f8289c = obj2;
    }
}
