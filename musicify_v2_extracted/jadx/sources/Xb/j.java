package Xb;

import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f26250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f26251b;

    public j(String str, X x10) {
        this.f26250a = str;
        this.f26251b = x10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            S5.b(this.f26250a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f26251b, interfaceC6988n2, 0, 0, 131070);
        }
        return Unit.f62964a;
    }
}
