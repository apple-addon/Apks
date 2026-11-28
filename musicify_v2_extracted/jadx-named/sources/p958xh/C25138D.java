package p958xh;

import bi.C10086y;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.InterfaceC4289c;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20485N0;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: xh.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25138D extends AbstractC19983n implements InterfaceC21237p<InterfaceC20485N0, C4287a, InterfaceC20510b0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f85777a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f85778b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f85779c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4280i f85780d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f85781e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f85782f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1852h f85783g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC4289c f85784h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21222a<Float> f85785j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25138D(C1852h c1852h, C1852h c1852h2, C1852h c1852h3, InterfaceC4280i interfaceC4280i, long j10, long j11, C1852h c1852h4, InterfaceC4289c interfaceC4289c, InterfaceC21222a interfaceC21222a) {
        super(2);
        this.f85777a = c1852h;
        this.f85778b = c1852h2;
        this.f85779c = c1852h3;
        this.f85780d = interfaceC4280i;
        this.f85781e = j10;
        this.f85782f = j11;
        this.f85783g = c1852h4;
        this.f85784h = interfaceC4289c;
        this.f85785j = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final InterfaceC20510b0 invoke(InterfaceC20485N0 interfaceC20485N0, C4287a c4287a) {
        InterfaceC20485N0 SubcomposeLayout = interfaceC20485N0;
        long j10 = c4287a.f14574a;
        C19981l.m26525g(SubcomposeLayout, "$this$SubcomposeLayout");
        int iM6453h = C4287a.m6453h(j10);
        int iM6452g = C4287a.m6452g(j10);
        long jM6446a = C4287a.m6446a(j10, 0, 0, 0, 0, 10);
        AbstractC20556y0 abstractC20556y0Mo27057z = SubcomposeLayout.mo27036S(EnumC25149O.Sheet, new C1852h(-1535260770, new C25137C(this.f85779c, iM6452g), true)).get(0).mo27057z(jM6446a);
        C1852h c1852h = this.f85777a;
        AbstractC20556y0 abstractC20556y0Mo27057z2 = c1852h != null ? SubcomposeLayout.mo27036S(EnumC25149O.TopBar, c1852h).get(0).mo27057z(jM6446a) : null;
        return SubcomposeLayout.mo9770G0(iM6453h, iM6452g, C10086y.f36820a, new C25186z(this.f85785j, iM6453h, abstractC20556y0Mo27057z, SubcomposeLayout.mo27036S(EnumC25149O.Snackbar, this.f85778b).get(0).mo27057z(jM6446a), iM6452g, SubcomposeLayout.mo27036S(EnumC25149O.Body, new C1852h(-574047895, new C25136B(this.f85780d, this.f85781e, this.f85782f, this.f85783g, this.f85784h, abstractC20556y0Mo27057z2 != null ? abstractC20556y0Mo27057z2.f66671b : 0), true)).get(0).mo27057z(C4287a.m6446a(jM6446a, 0, 0, 0, iM6452g, 7)), abstractC20556y0Mo27057z2));
    }
}
