package Z2;

import F7.C1128g;
import Qj.C1827d;
import Qj.InterfaceC1832g;
import android.content.Context;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import kotlin.Unit;
import p242la.B1;
import p242la.M1;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Z2.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2762k implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27791c;

    public /* synthetic */ C2762k(int i10, int i11, Object obj, Object obj2) {
        this.f27789a = i11;
        this.f27790b = obj;
        this.f27791c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f27789a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    Object objA = interfaceC6988n.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    if (objA == c0912a) {
                        objA = C4.f.h(new O1.h(0L));
                        interfaceC6988n.t(objA);
                    }
                    InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
                    Boolean bool = Boolean.FALSE;
                    C2764l c2764l = (C2764l) this.f27790b;
                    boolean zC = interfaceC6988n.C(c2764l);
                    Context context = (Context) this.f27791c;
                    boolean zC2 = zC | interfaceC6988n.C(context);
                    Object objA2 = interfaceC6988n.A();
                    Unit unit = null;
                    if (zC2 || objA2 == c0912a) {
                        objA2 = new C2770o(c2764l, context, interfaceC7000t0, null);
                        interfaceC6988n.t(objA2);
                    }
                    if (((Boolean) C4.f.i(bool, (p308oi.p) objA2, interfaceC6988n).getValue()).booleanValue()) {
                        interfaceC6988n.P(-1541018146);
                        Object objA3 = interfaceC6988n.A();
                        if (objA3 == c0912a) {
                            objA3 = new C1827d(new r(c2764l.f27796e, context, c2764l.f27797f, null), p108ei.f.f57341a, -2, Pj.a.SUSPEND);
                            interfaceC6988n.t(objA3);
                        }
                        p308oi.p pVar = (p308oi.p) C4.f.b((InterfaceC1832g) objA3, null, null, interfaceC6988n, 48, 2).getValue();
                        if (pVar == null) {
                            interfaceC6988n.P(-1540889931);
                            interfaceC6988n.J();
                        } else {
                            interfaceC6988n.P(-1540889930);
                            j1.a(0, ((O1.h) interfaceC7000t0.getValue()).f14399a, c2764l.f27799h, pVar, interfaceC6988n);
                            interfaceC6988n = interfaceC6988n;
                            interfaceC6988n.J();
                            unit = Unit.f62964a;
                        }
                        if (unit == null) {
                            interfaceC6988n.P(-1296630672);
                            C2786w0.a(interfaceC6988n, 0);
                            interfaceC6988n.J();
                        } else {
                            interfaceC6988n.P(-1296636252);
                            interfaceC6988n.J();
                        }
                        interfaceC6988n.J();
                    } else {
                        interfaceC6988n.P(-1540810446);
                        C2786w0.a(interfaceC6988n, 0);
                        interfaceC6988n.J();
                    }
                    boolean zC3 = interfaceC6988n.C(c2764l);
                    Object objA4 = interfaceC6988n.A();
                    if (zC3 || objA4 == c0912a) {
                        objA4 = new O4.B(c2764l, 4);
                        interfaceC6988n.t(objA4);
                    }
                    interfaceC6988n.D((p308oi.a) objA4);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                AccountSettingsSubscriptionFragmentKt.a((String) this.f27790b, (C1128g) this.f27791c, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(1);
                C5525w c5525w = (C5525w) this.f27791c;
                B1.a((M1) this.f27790b, c5525w, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C2762k(C2764l c2764l, Context context) {
        this.f27789a = 0;
        this.f27790b = c2764l;
        this.f27791c = context;
    }
}
