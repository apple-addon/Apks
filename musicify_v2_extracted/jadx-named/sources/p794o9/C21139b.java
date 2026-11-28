package p794o9;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4292f;
import p438V0.C7017y;
import p478X0.C7572i;
import p478X0.C7573j;
import p478X0.InterfaceC7568e;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p920w0.C24239z3;
import p963y0.C25229H;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: o9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C21139b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68771a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f68772b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f68773c;

    public /* synthetic */ C21139b(Object obj, int i10, Object obj2) {
        this.f68771a = i10;
        this.f68772b = obj;
        this.f68773c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f68771a) {
            case 0:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C21140c) this.f68772b).f68775b.insert(_connection, (Object[]) this.f68773c);
                break;
            default:
                InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                float fMo6312A1 = interfaceC7568e.mo6312A1(C24239z3.f81856c);
                InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) this.f68772b;
                float f10 = 2;
                float f11 = fMo6312A1 / f10;
                InterfaceC7568e.m10045k1(interfaceC7568e, ((C7017y) interfaceC25516D1.getValue()).f23614a, interfaceC7568e.mo6312A1(C25229H.f86134a / f10) - f11, 0L, new C7573j(0, 0, fMo6312A1, 0.0f, 30), null, 0, 108);
                InterfaceC25516D1 interfaceC25516D2 = (InterfaceC25516D1) this.f68773c;
                if (C4292f.m6471a(((C4292f) interfaceC25516D2.getValue()).f14580a, 0) > 0) {
                    InterfaceC7568e.m10045k1(interfaceC7568e, ((C7017y) interfaceC25516D1.getValue()).f23614a, interfaceC7568e.mo6312A1(((C4292f) interfaceC25516D2.getValue()).f14580a) - f11, 0L, C7572i.f25725a, null, 0, 108);
                }
                break;
        }
        return Unit.f64582a;
    }
}
