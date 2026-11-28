package p242la;

import Rb.C1872a;
import U.InterfaceC2404d;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p014ac.c;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;

/* JADX INFO: renamed from: la.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5348j1 implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U0 f64024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C7015c f64025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f64026c;

    public C5348j1(U0 u9, C7015c c7015c, boolean z10) {
        this.f64024a = u9;
        this.f64025b = c7015c;
        this.f64026c = z10;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C5360n1.b(this.f64024a, this.f64025b, C1872a.g(0L, interfaceC6988n2, 1), this.f64026c ? C5360n1.f64094h : c.f28974a, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
