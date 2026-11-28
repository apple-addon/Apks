package p446w0;

import A.c;
import H0.h;
import H0.i;
import Q.k;
import V0.f0;
import kotlin.Unit;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6397e3 implements q<p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f79101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f79102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f79103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f79104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f79105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f79106g;

    public C6397e3(String str, boolean z10, c cVar, k kVar, h hVar, C6510u5 c6510u5, f0 f0Var) {
        this.f79100a = str;
        this.f79101b = z10;
        this.f79102c = cVar;
        this.f79103d = kVar;
        this.f79104e = hVar;
        this.f79105f = c6510u5;
        this.f79106g = f0Var;
    }

    @Override // p308oi.q
    public final Unit invoke(p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar, InterfaceC6988n interfaceC6988n, Integer num) {
        p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar2 = pVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.C(pVar2) ? 4 : 2;
        }
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 19) != 18)) {
            Y2 y10 = Y2.f78795a;
            C6510u5 c6510u5 = this.f79105f;
            f0 f0Var = this.f79106g;
            boolean z10 = this.f79101b;
            k kVar = this.f79103d;
            y10.b(this.f79100a, pVar2, z10, false, this.f79102c, kVar, false, null, this.f79104e, null, c6510u5, null, i.c(-656940872, true, new C6390d3(z10, kVar, c6510u5, f0Var), interfaceC6988n2), interfaceC6988n2, (iIntValue << 3) & 112);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
