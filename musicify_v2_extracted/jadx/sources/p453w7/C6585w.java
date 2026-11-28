package p453w7;

import H0.h;
import U.InterfaceC2404d;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w7.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6585w implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f80566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f80567b;

    public /* synthetic */ C6585w(int i10, p pVar) {
        this.f80566a = i10;
        this.f80567b = pVar;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f80566a) {
            case 0:
                InterfaceC2404d item = (InterfaceC2404d) obj;
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                l.g(item, "$this$item");
                if ((iIntValue & 17) == 16 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    ((h) this.f80567b).invoke(interfaceC6988n, 0);
                }
                break;
            default:
                InterfaceC2404d item2 = (InterfaceC2404d) obj;
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                l.g(item2, "$this$item");
                if ((iIntValue2 & 17) == 16 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                } else {
                    this.f80567b.invoke(interfaceC6988n2, 0);
                }
                break;
        }
        return Unit.f62964a;
    }
}
