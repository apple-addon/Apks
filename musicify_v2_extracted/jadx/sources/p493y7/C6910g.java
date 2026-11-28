package p493y7;

import D7.h;
import D7.u;
import Sb.B5;
import Sb.C2332z5;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: y7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6910g implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f84976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f84977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f84978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f84979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f84980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B5 f84981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l<H, Unit> f84982g;

    /* JADX WARN: Multi-variable type inference failed */
    public C6910g(h hVar, u uVar, F f10, C2332z5 c2332z5, boolean z10, B5 b10, l<? super H, Unit> lVar) {
        this.f84976a = hVar;
        this.f84977b = uVar;
        this.f84978c = f10;
        this.f84979d = c2332z5;
        this.f84980e = z10;
        this.f84981f = b10;
        this.f84982g = lVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            boolean zA = this.f84981f.a();
            E.d(null, this.f84976a, this.f84977b, this.f84978c, this.f84979d, this.f84980e, zA, this.f84982g, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
