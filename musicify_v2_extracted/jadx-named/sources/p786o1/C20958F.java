package p786o1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import p022B0.C0212c;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p921w1.C24276q;

/* JADX INFO: renamed from: o1.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20958F extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20956E f68184a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19964F<C24276q> f68185b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20958F(C20956E c20956e, C19964F<C24276q> c19964f) {
        super(0);
        this.f68184a = c20956e;
        this.f68185b = c19964f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [B0.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v7, types: [T, w1.q] */
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        C20991b0 c20991b0 = this.f68184a.f68163i0;
        if ((c20991b0.f68354f.f14552d & 8) != 0) {
            for (InterfaceC4280i.c cVar = c20991b0.f68353e; cVar != null; cVar = cVar.f14553e) {
                if ((cVar.f14551c & 8) != 0) {
                    ?? M27765b = cVar;
                    ?? c0212c = 0;
                    while (M27765b != 0) {
                        if (M27765b instanceof InterfaceC20961G0) {
                            InterfaceC20961G0 interfaceC20961G0 = (InterfaceC20961G0) M27765b;
                            boolean zMo27617T = interfaceC20961G0.mo27617T();
                            C19964F<C24276q> c19964f = this.f68185b;
                            if (zMo27617T) {
                                ?? c24276q = new C24276q();
                                c19964f.f64587a = c24276q;
                                c24276q.f82008d = true;
                            }
                            if (interfaceC20961G0.mo4828X1()) {
                                c19964f.f64587a.f82007c = true;
                            }
                            interfaceC20961G0.mo4787I0(c19964f.f64587a);
                        } else if ((M27765b.f14551c & 8) != 0 && (M27765b instanceof AbstractC21012m)) {
                            InterfaceC4280i.c cVar2 = ((AbstractC21012m) M27765b).f68456M;
                            int i10 = 0;
                            M27765b = M27765b;
                            c0212c = c0212c;
                            while (cVar2 != null) {
                                if ((cVar2.f14551c & 8) != 0) {
                                    i10++;
                                    c0212c = c0212c;
                                    if (i10 == 1) {
                                        M27765b = cVar2;
                                    } else {
                                        if (c0212c == 0) {
                                            c0212c = new C0212c(0, new InterfaceC4280i.c[16]);
                                        }
                                        if (M27765b != 0) {
                                            c0212c.m403e(M27765b);
                                            M27765b = 0;
                                        }
                                        c0212c.m403e(cVar2);
                                    }
                                }
                                cVar2 = cVar2.f14554f;
                                M27765b = M27765b;
                                c0212c = c0212c;
                            }
                            if (i10 == 1) {
                            }
                        }
                        M27765b = C21008k.m27765b(c0212c);
                    }
                }
            }
        }
        return Unit.f64582a;
    }
}
