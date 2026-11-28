package p378s7;

import A.c;
import E1.Z;
import H0.h;
import H0.i;
import S.T0;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p446w0.B5;
import p446w0.C6510u5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements q<p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f75383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f75384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.k f75385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f75386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f75387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f75388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f75389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ l<String, Unit> f75390h;

    public k(String str, boolean z10, Q.k kVar, h hVar, C6510u5 c6510u5, int i10, long j10, l lVar) {
        this.f75383a = str;
        this.f75384b = z10;
        this.f75385c = kVar;
        this.f75386d = hVar;
        this.f75387e = c6510u5;
        this.f75388f = i10;
        this.f75389g = j10;
        this.f75390h = lVar;
    }

    @Override // p308oi.q
    public final Unit invoke(p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar, InterfaceC6988n interfaceC6988n, Integer num) {
        p<? super InterfaceC6988n, ? super Integer, ? extends Unit> innerText = pVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(innerText, "innerText");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.C(innerText) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            B5 b10 = B5.f78004a;
            c cVar = Z.a.f3106a;
            float f10 = 0;
            float f11 = n.f75403a;
            T0 t9 = new T0(f10, f11, f10, f11);
            h hVarC = i.c(-283272516, true, new C6290i(this.f75388f, this.f75389g), interfaceC6988n2);
            l<String, Unit> lVar = this.f75390h;
            long j10 = this.f75389g;
            b10.b(this.f75383a, innerText, true, this.f75384b, cVar, this.f75385c, false, null, this.f75386d, hVarC, i.c(1133608970, true, new C6291j(this.f75383a, this.f75384b, lVar, j10), interfaceC6988n2), null, null, this.f75387e, t9, null, interfaceC6988n2, ((iIntValue << 3) & 112) | 805527936, 100663302, 161984);
        }
        return Unit.f62964a;
    }
}
