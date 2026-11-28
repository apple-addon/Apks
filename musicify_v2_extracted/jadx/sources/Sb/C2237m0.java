package Sb;

import J4.RunnableC1471u2;
import U.InterfaceC2412l;
import android.os.Handler;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import java.util.Iterator;
import kotlin.Unit;
import p506z0.C7012z0;

/* JADX INFO: renamed from: Sb.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2237m0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20313b;

    public /* synthetic */ C2237m0(Object obj, int i10) {
        this.f20312a = i10;
        this.f20313b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011a  */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        float fI;
        switch (this.f20312a) {
            case 0:
                p173i1.x change = (p173i1.x) obj;
                kotlin.jvm.internal.l.g(change, "change");
                change.a();
                long j10 = ((U0.c) obj2).f21743a;
                S0 s10 = (S0) this.f20313b;
                C7012z0 c7012z0 = s10.f19781h;
                s10.f19781h.o(Float.intBitsToFloat((int) (j10 & 4294967295L)) + c7012z0.a());
                InterfaceC2412l interfaceC2412lB = s10.b();
                if (interfaceC2412lB != null) {
                    float fC = s10.c() + interfaceC2412lB.a();
                    float size = interfaceC2412lB.getSize() + fC;
                    float f10 = ((size - fC) / 2.0f) + fC;
                    U.L l = s10.f19774a;
                    Iterator<T> it = l.j().h().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            InterfaceC2412l interfaceC2412l = (InterfaceC2412l) next;
                            int iA = interfaceC2412l.a();
                            int size2 = interfaceC2412l.getSize() + interfaceC2412l.a();
                            int i10 = (int) f10;
                            if (iA > i10 || i10 > size2 || interfaceC2412lB.getIndex() == interfaceC2412l.getIndex()) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    InterfaceC2412l interfaceC2412l2 = (InterfaceC2412l) next;
                    if (interfaceC2412l2 != null) {
                        if (interfaceC2412lB.getIndex() == l.h() || interfaceC2412l2.getIndex() == l.h()) {
                            l.k(l.h(), l.i());
                        }
                        s10.f19776c.invoke(Integer.valueOf(interfaceC2412lB.getIndex() - 5), Integer.valueOf(interfaceC2412l2.getIndex() - 5));
                        s10.f19779f.setValue(Integer.valueOf(interfaceC2412l2.getIndex()));
                    } else {
                        if (c7012z0.a() > 0.0f) {
                            fI = size - l.j().i();
                            if (fI < 0.0f) {
                                fI = 0.0f;
                            }
                        } else if (c7012z0.a() < 0.0f) {
                            float fM = fC - l.j().m();
                            if (fM > 0.0f) {
                                fI = 0.0f;
                            } else {
                                fI = fM;
                            }
                        } else {
                            fI = 0.0f;
                        }
                        if (fI != 0.0f) {
                            s10.f19780g.e(Float.valueOf(fI));
                        }
                    }
                }
                break;
            default:
                Nj.G g10 = (Nj.G) obj2;
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) this.f20313b;
                Handler handler = playerMainFragment.f46643Y;
                if (handler != null) {
                    handler.post(new RunnableC1471u2(playerMainFragment, 2, g10));
                }
                break;
        }
        return Unit.f62964a;
    }
}
