package p446w0;

import A.c;
import Q.k;
import V0.f0;
import kotlin.Unit;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G5 implements q<p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f78215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f78216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f78217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f78218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f78219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f78220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f78221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f78222h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f78223j;

    public G5(String str, boolean z10, boolean z11, c cVar, k kVar, boolean z12, p pVar, f0 f0Var, C6510u5 c6510u5) {
        this.f78215a = str;
        this.f78216b = z10;
        this.f78217c = z11;
        this.f78218d = cVar;
        this.f78219e = kVar;
        this.f78220f = z12;
        this.f78221g = pVar;
        this.f78222h = f0Var;
        this.f78223j = c6510u5;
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
            B5.f78004a.b(this.f78215a, pVar2, this.f78216b, this.f78217c, this.f78218d, this.f78219e, this.f78220f, null, this.f78221g, null, null, null, this.f78222h, this.f78223j, null, null, interfaceC6988n2, (iIntValue << 3) & 112, 100663296, 196608);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
