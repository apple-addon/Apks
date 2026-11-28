package p378S0;

import android.os.CancellationSignal;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p089E1.InterfaceInputConnectionC0988w;
import p438V0.InterfaceC6967M;
import p786o1.C20977O0;
import p803oi.InterfaceC21233l;
import p808p1.C21388F0;

/* JADX INFO: renamed from: S0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5671u extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19197a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19198b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5671u(Object obj, int i10) {
        super(1);
        this.f19197a = i10;
        this.f19198b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19197a) {
            case 0:
                InterfaceC6967M interfaceC6967M = (InterfaceC6967M) obj;
                C5672v c5672v = (C5672v) this.f19198b;
                interfaceC6967M.mo9347Q0(interfaceC6967M.mo6312A1(c5672v.f19199a));
                interfaceC6967M.mo9339B1(c5672v.f19200b);
                interfaceC6967M.mo9356v0(c5672v.f19201c);
                interfaceC6967M.mo9352o0(c5672v.f19202d);
                interfaceC6967M.mo9358z0(c5672v.f19203e);
                break;
            case 1:
                InterfaceInputConnectionC0988w interfaceInputConnectionC0988w = (InterfaceInputConnectionC0988w) obj;
                interfaceInputConnectionC0988w.mo1708a();
                C21388F0 c21388f0 = (C21388F0) this.f19198b;
                C0212c<C20977O0<InterfaceInputConnectionC0988w>> c0212c = c21388f0.f69479d;
                C20977O0<InterfaceInputConnectionC0988w>[] c20977o0Arr = c0212c.f732a;
                int i10 = c0212c.f734c;
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        i11 = -1;
                    } else if (!C19981l.m26521c(c20977o0Arr[i11], interfaceInputConnectionC0988w)) {
                        i11++;
                    }
                }
                C0212c<C20977O0<InterfaceInputConnectionC0988w>> c0212c2 = c21388f0.f69479d;
                if (i11 >= 0) {
                    c0212c2.m412t(i11);
                }
                if (c0212c2.f734c == 0) {
                    c21388f0.f69477b.invoke();
                }
                break;
            default:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.f19198b).cancel();
                }
                break;
        }
        return Unit.f64582a;
    }
}
