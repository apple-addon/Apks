package p446w0;

import Q.k;
import V0.f0;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6411g3 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f79161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f79162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f79163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f79164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f79165e;

    public C6411g3(boolean z10, boolean z11, k kVar, C6510u5 c6510u5, f0 f0Var) {
        this.f79161a = z10;
        this.f79162b = z11;
        this.f79163c = kVar;
        this.f79164d = c6510u5;
        this.f79165e = f0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            Y2.f78795a.a(this.f79161a, this.f79162b, this.f79163c, null, this.f79164d, this.f79165e, 0.0f, 0.0f, interfaceC6988n2, 100663296, 200);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
