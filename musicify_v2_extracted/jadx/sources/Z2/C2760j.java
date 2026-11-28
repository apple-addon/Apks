package Z2;

import android.content.Context;
import android.os.Bundle;
import kotlin.Unit;
import p331q0.C5797z0;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Z2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2760j implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27777c;

    public /* synthetic */ C2760j(Object obj, int i10, Object obj2) {
        this.f27775a = i10;
        this.f27776b = obj;
        this.f27777c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f27775a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                if ((iIntValue & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    E1 e10 = X2.j.f25517b;
                    Context context = (Context) this.f27776b;
                    p506z0.P0 p0B = e10.b(context);
                    E1 e11 = X2.j.f25519d;
                    C2764l c2764l = (C2764l) this.f27777c;
                    p506z0.P0 p0B2 = e11.b(c2764l.f27797f);
                    p506z0.T t9 = D.f27626a;
                    Bundle bundle = (Bundle) c2764l.f27802k.getValue();
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    p506z0.F.b(new p506z0.P0[]{p0B, p0B2, t9.b(bundle), X2.j.f25518c.b(c2764l.f27801j.getValue())}, H0.i.c(-1811403166, true, new C2762k(c2764l, context), interfaceC6988n), interfaceC6988n, 56);
                }
                break;
            default:
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    p506z0.F.a(C5797z0.f69348a.b((p331q0.S) this.f27776b), (H0.h) this.f27777c, interfaceC6988n, 8);
                } else {
                    interfaceC6988n.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
