package Xb;

import E1.Z;
import S.T0;
import kotlin.Unit;
import p446w0.B5;
import p446w0.C6510u5;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements p308oi.q<p308oi.p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f26252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f26253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f26255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z f26256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q.k f26257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<InterfaceC6988n, Integer, Unit> f26258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f26259h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f26260j;

    public k(String str, H0.h hVar, String str2, boolean z10, Z z11, Q.k kVar, p308oi.p pVar, C6510u5 c6510u5, X x10) {
        this.f26252a = str;
        this.f26253b = hVar;
        this.f26254c = str2;
        this.f26255d = z10;
        this.f26256e = z11;
        this.f26257f = kVar;
        this.f26258g = pVar;
        this.f26259h = c6510u5;
        this.f26260j = x10;
    }

    @Override // p308oi.q
    public final Unit invoke(p308oi.p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar, InterfaceC6988n interfaceC6988n, Integer num) {
        p308oi.p<? super InterfaceC6988n, ? super Integer, ? extends Unit> it = pVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(it, "it");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.C(it) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            B5 b10 = B5.f78004a;
            interfaceC6988n2.P(-124199299);
            String str = this.f26252a;
            H0.h hVarC = str != null ? H0.i.c(533367769, true, new j(str, this.f26260j), interfaceC6988n2) : this.f26253b;
            interfaceC6988n2.J();
            float f10 = 0;
            b10.b(this.f26254c, it, true, this.f26255d, this.f26256e, this.f26257f, false, null, hVarC, null, this.f26258g, null, null, this.f26259h, new T0(f10, f10, f10, f10), null, interfaceC6988n2, ((iIntValue << 3) & 112) | 196992, 100663296, 162496);
        }
        return Unit.f62964a;
    }
}
