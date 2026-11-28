package p446w0;

import T0.A;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p425ui.f;
import p466x0.M;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6423i1 implements q<C6534y1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Long f79226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Long f79227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f79228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p<Long, Long, Unit> f79229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<Long, Unit> f79230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ M f79231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f79232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ H0 f79233h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Z3 f79234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ F0 f79235k;
    public final /* synthetic */ A l;

    /* JADX WARN: Multi-variable type inference failed */
    public C6423i1(Long l, Long l10, long j10, p<? super Long, ? super Long, Unit> pVar, l<? super Long, Unit> lVar, M m10, f fVar, H0 h3, Z3 z10, F0 f10, A a10) {
        this.f79226a = l;
        this.f79227b = l10;
        this.f79228c = j10;
        this.f79229d = pVar;
        this.f79230e = lVar;
        this.f79231f = m10;
        this.f79232g = fVar;
        this.f79233h = h3;
        this.f79234j = z10;
        this.f79235k = f10;
        this.l = a10;
    }

    @Override // p308oi.q
    public final Unit invoke(C6534y1 c6534y1, InterfaceC6988n interfaceC6988n, Integer num) {
        int i10 = c6534y1.f79991a;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.e(i10) ? 4 : 2;
        }
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 19) != 18)) {
            F0 f10 = this.f79235k;
            if (i10 == 0) {
                interfaceC6988n2.P(-619517270);
                C6416h1.b(this.f79226a, this.f79227b, this.f79228c, this.f79229d, this.f79230e, this.f79231f, this.f79232g, this.f79233h, this.f79234j, f10, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else if (i10 == 1) {
                interfaceC6988n2.P(-619495944);
                Z0.a(this.f79226a, this.f79227b, this.f79229d, this.f79231f, this.f79232g, this.f79233h, this.f79234j, f10, this.l, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-2023979101);
                interfaceC6988n2.J();
            }
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
