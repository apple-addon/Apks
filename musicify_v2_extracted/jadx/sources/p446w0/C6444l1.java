package p446w0;

import I.E0;
import O0.i;
import S.O0;
import java.util.List;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p447w1.C6552g;
import p447w1.v;
import p466x0.M;
import p466x0.P;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.l1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6444l1 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0 f79344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f79345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M f79346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<C6552g> f79347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F0 f79348e;

    public C6444l1(H0 h3, P p8, M m10, List<C6552g> list, F0 f10) {
        this.f79344a = h3;
        this.f79345b = p8;
        this.f79346c = m10;
        this.f79347d = list;
        this.f79348e = f10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            String strA = this.f79344a.a(Long.valueOf(this.f79345b.f82556e), this.f79346c.f82546a);
            if (strA == null) {
                strA = "-";
            }
            i iVarE = O0.e(i.a.f14365a, C6416h1.f79178a);
            List<C6552g> list = this.f79347d;
            boolean zC = interfaceC6988n2.C(list);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new E0(list, 10);
                interfaceC6988n2.t(objA);
            }
            S5.b(strA, v.b(iVarE, false, (l) objA), this.f79348e.f78138e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 262136);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
