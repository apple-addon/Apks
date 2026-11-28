package S0;

import E1.InterfaceInputConnectionC1063w;
import V0.M;
import android.os.CancellationSignal;
import kotlin.Unit;
import p291o1.O0;
import p312p1.F0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18955b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(Object obj, int i10) {
        super(1);
        this.f18954a = i10;
        this.f18955b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f18954a) {
            case 0:
                M m10 = (M) obj;
                v vVar = (v) this.f18955b;
                m10.Q0(m10.A1(vVar.f18956a));
                m10.B1(vVar.f18957b);
                m10.v0(vVar.f18958c);
                m10.o0(vVar.f18959d);
                m10.z0(vVar.f18960e);
                break;
            case 1:
                InterfaceInputConnectionC1063w interfaceInputConnectionC1063w = (InterfaceInputConnectionC1063w) obj;
                interfaceInputConnectionC1063w.a();
                F0 f10 = (F0) this.f18955b;
                B0.c<O0<InterfaceInputConnectionC1063w>> cVar = f10.f67795d;
                O0<InterfaceInputConnectionC1063w>[] o0Arr = cVar.f755a;
                int i10 = cVar.f757c;
                int i11 = 0;
                while (true) {
                    if (i11 >= i10) {
                        i11 = -1;
                    } else if (!kotlin.jvm.internal.l.c(o0Arr[i11], interfaceInputConnectionC1063w)) {
                        i11++;
                    }
                }
                B0.c<O0<InterfaceInputConnectionC1063w>> cVar2 = f10.f67795d;
                if (i11 >= 0) {
                    cVar2.t(i11);
                }
                if (cVar2.f757c == 0) {
                    f10.f67793b.invoke();
                }
                break;
            default:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) this.f18955b).cancel();
                }
                break;
        }
        return Unit.f62964a;
    }
}
