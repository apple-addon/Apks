package p446w0;

import Q.k;
import V0.f0;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6390d3 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f79057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f79058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f79059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f79060d;

    public C6390d3(boolean z10, k kVar, C6510u5 c6510u5, f0 f0Var) {
        this.f79057a = z10;
        this.f79058b = kVar;
        this.f79059c = c6510u5;
        this.f79060d = f0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            Y2.f78795a.a(this.f79057a, false, this.f79058b, null, this.f79059c, this.f79060d, 0.0f, 0.0f, interfaceC6988n2, 100663296, 200);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
