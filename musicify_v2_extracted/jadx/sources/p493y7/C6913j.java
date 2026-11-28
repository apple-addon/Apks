package p493y7;

import D7.h;
import D7.n;
import D7.u;
import O0.i;
import Sb.A5;
import Sb.B5;
import Sb.C2332z5;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: y7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6913j implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f84997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f84998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f84999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f85000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P f85001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f85002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f85003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ B5 f85004h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A5 f85005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l<H, Unit> f85006k;

    /* JADX WARN: Multi-variable type inference failed */
    public C6913j(n nVar, i iVar, u uVar, Q q2, P p8, h hVar, C2332z5 c2332z5, B5 b10, A5 a10, l<? super H, Unit> lVar) {
        this.f84997a = nVar;
        this.f84998b = iVar;
        this.f84999c = uVar;
        this.f85000d = q2;
        this.f85001e = p8;
        this.f85002f = hVar;
        this.f85003g = c2332z5;
        this.f85004h = b10;
        this.f85005j = a10;
        this.f85006k = lVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            n nVar = this.f84997a;
            P p8 = this.f85001e;
            Q q2 = this.f85000d;
            if (nVar.f2720j) {
                interfaceC6988n2.P(1130859492);
                C6911h.b(this.f84998b, this.f84999c, q2, p8, this.f85002f, this.f85003g, this.f85004h, this.f85005j, this.f85006k, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(1131246093);
                E.b(this.f84998b, this.f84999c, q2, p8, this.f85002f, this.f85003g, this.f85004h, this.f85005j, this.f85006k, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
