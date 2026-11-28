package p196J4;

import android.os.ResultReceiver;
import androidx.car.app.utils.RemoteUtils;
import androidx.lifecycle.AbstractC9187u;
import com.apple.android.music.radio2.RadioEpoxyController;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p000A.C0005f;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p112F3.C1255m;
import p533Zf.InterfaceFutureC8297q;
import p829q8.AbstractC22088Me;

/* JADX INFO: renamed from: J4.U2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2641U2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8380a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8381b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8382c;

    public /* synthetic */ RunnableC2641U2(AbstractC9187u abstractC9187u, RemoteUtils.InterfaceC8797a interfaceC8797a, String str) {
        this.f8380a = 2;
        this.f8381b = abstractC9187u;
        this.f8382c = interfaceC8797a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C2799v4 c2799v4;
        switch (this.f8380a) {
            case 0:
                try {
                    c2799v4 = (C2799v4) ((InterfaceFutureC8297q) this.f8381b).get();
                    C1255m.m2207u(c2799v4, "SessionResult must not be null");
                } catch (InterruptedException | ExecutionException e10) {
                    C0550x.m1063h("Custom command failed", e10);
                    c2799v4 = new C2799v4(-1);
                } catch (CancellationException e11) {
                    C0550x.m1063h("Custom command cancelled", e11);
                    c2799v4 = new C2799v4(1);
                }
                ((ResultReceiver) this.f8382c).send(c2799v4.f9188a, c2799v4.f9189b);
                break;
            case 1:
                ((InterfaceC0540o) this.f8381b).accept(this.f8382c);
                break;
            case 2:
                RemoteUtils.InterfaceC8797a interfaceC8797a = (RemoteUtils.InterfaceC8797a) this.f8382c;
                AbstractC9187u abstractC9187u = (AbstractC9187u) this.f8381b;
                if (abstractC9187u != null) {
                    try {
                        if (abstractC9187u.mo12770b().m12827a(AbstractC9187u.b.CREATED)) {
                            interfaceC8797a.mo3986a();
                        } else {
                            Objects.toString(interfaceC8797a);
                        }
                    } catch (C0005f unused) {
                        return;
                    }
                } else {
                    Objects.toString(interfaceC8797a);
                }
                break;
            default:
                AbstractC22088Me abstractC22088Me = (AbstractC22088Me) this.f8382c;
                Integer numValueOf = Integer.valueOf(abstractC22088Me.f72295d0.getLineCount());
                RadioEpoxyController.C14194M c14194m = (RadioEpoxyController.C14194M) this.f8381b;
                c14194m.f49337a = numValueOf;
                if (c14194m.f49338b != null) {
                    c14194m.m17685a(abstractC22088Me);
                }
                break;
        }
    }

    public /* synthetic */ RunnableC2641U2(Object obj, int i10, Object obj2) {
        this.f8380a = i10;
        this.f8381b = obj;
        this.f8382c = obj2;
    }
}
