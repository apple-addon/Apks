package p446w0;

import O0.i;
import Q.k;
import V0.f0;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6538y5 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f80008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f80009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f80010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f80011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f80012e;

    public C6538y5(boolean z10, boolean z11, k kVar, C6510u5 c6510u5, f0 f0Var) {
        this.f80008a = z10;
        this.f80009b = z11;
        this.f80010c = kVar;
        this.f80011d = c6510u5;
        this.f80012e = f0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            B5.f78004a.a(this.f80008a, this.f80009b, this.f80010c, i.a.f14365a, this.f80011d, this.f80012e, B5.f78008e, B5.f78007d, interfaceC6988n2, 114822144, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
