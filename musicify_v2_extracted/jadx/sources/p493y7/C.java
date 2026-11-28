package p493y7;

import D7.h;
import D7.u;
import Sb.B5;
import Sb.C2332z5;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f84893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f84894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F f84895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f84896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f84897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B5 f84898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l<H, Unit> f84899g;

    /* JADX WARN: Multi-variable type inference failed */
    public C(h hVar, u uVar, F f10, C2332z5 c2332z5, boolean z10, B5 b10, l<? super H, Unit> lVar) {
        this.f84893a = hVar;
        this.f84894b = uVar;
        this.f84895c = f10;
        this.f84896d = c2332z5;
        this.f84897e = z10;
        this.f84898f = b10;
        this.f84899g = lVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            boolean zA = this.f84898f.a();
            E.d(null, this.f84893a, this.f84894b, this.f84895c, this.f84896d, this.f84897e, zA, this.f84899g, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
