package Rj;

import H.C1151a;
import Nj.G;
import Nj.H;
import Nj.I;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g<T> implements r<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f18474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pj.a f18476c;

    public g(p108ei.e eVar, int i10, Pj.a aVar) {
        this.f18474a = eVar;
        this.f18475b = i10;
        this.f18476c = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // Rj.r
    public final InterfaceC1832g<T> c(p108ei.e eVar, int i10, Pj.a aVar) {
        p108ei.e eVar2 = this.f18474a;
        p108ei.e eVarPlus = eVar.plus(eVar2);
        Pj.a aVar2 = Pj.a.SUSPEND;
        Pj.a aVar3 = this.f18476c;
        int i11 = this.f18475b;
        if (aVar == aVar2) {
            if (i11 != -3) {
                if (i10 == -3) {
                    i10 = i11;
                } else if (i11 != -2) {
                    if (i10 == -2) {
                        i10 = i11;
                    } else {
                        i10 += i11;
                        if (i10 < 0) {
                            i10 = Log.LOG_LEVEL_OFF;
                        }
                    }
                }
            }
            aVar = aVar3;
        }
        return (kotlin.jvm.internal.l.c(eVarPlus, eVar2) && i10 == i11 && aVar == aVar3) ? this : g(eVarPlus, i10, aVar);
    }

    @Override // Qj.InterfaceC1832g
    public Object collect(InterfaceC1833h<? super T> interfaceC1833h, Continuation<? super Unit> continuation) {
        Object objE = H.e(new e(interfaceC1833h, this, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    public String e() {
        return null;
    }

    public abstract Object f(Pj.t<? super T> tVar, Continuation<? super Unit> continuation);

    public abstract g<T> g(p108ei.e eVar, int i10, Pj.a aVar);

    public InterfaceC1832g<T> i() {
        return null;
    }

    public Pj.v<T> j(G g10) {
        int i10 = this.f18475b;
        if (i10 == -3) {
            i10 = -2;
        }
        I i11 = I.ATOMIC;
        p308oi.p fVar = new f(this, null);
        Pj.s sVar = new Pj.s(Nj.A.b(g10, this.f18474a), Pj.k.a(i10, 4, this.f18476c));
        sVar.B0(i11, sVar, fVar);
        return sVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strE = e();
        if (strE != null) {
            arrayList.add(strE);
        }
        p108ei.f fVar = p108ei.f.f57341a;
        p108ei.e eVar = this.f18474a;
        if (eVar != fVar) {
            arrayList.add("context=" + eVar);
        }
        int i10 = this.f18475b;
        if (i10 != -3) {
            arrayList.add("capacity=" + i10);
        }
        Pj.a aVar = Pj.a.SUSPEND;
        Pj.a aVar2 = this.f18476c;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        return C1151a.f(sb2, p042bi.v.j0(arrayList, ", ", null, null, null, 62), ']');
    }
}
