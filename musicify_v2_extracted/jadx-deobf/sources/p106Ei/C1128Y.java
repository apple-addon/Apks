package p106Ei;

import p168Hi.C1984H;
import p168Hi.C1990N;
import p168Hi.C2026r;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import p980yi.C25489p0;
import p980yi.C25499y;

/* JADX INFO: renamed from: Ei.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1128Y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3431a;

    /* JADX INFO: renamed from: b */
    public final Object f3432b;

    public /* synthetic */ C1128Y(Object obj, int i10) {
        this.f3431a = i10;
        this.f3432b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f3431a) {
            case 0:
                C1129Z c1129z = (C1129Z) this.f3432b;
                return (InterfaceC20897l) c1129z.f3436b.invoke(c1129z.f3437c);
            case 1:
                C1984H c1984h = (C1984H) this.f3432b;
                C1990N c1990n = c1984h.f6445c;
                c1990n.m3290L0();
                return C1118N.m1834g((C2026r) c1990n.f6469l.getValue(), c1984h.f6446d);
            default:
                return C25489p0.m31625d(((C25499y.a) this.f3432b).m31638b());
        }
    }
}
