package Sb;

import U.InterfaceC2404d;
import V0.C2558y;
import android.app.RemoteAction;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2190f2 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20154b;

    public /* synthetic */ C2190f2(Object obj, int i10) {
        this.f20153a = i10;
        this.f20154b = obj;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f20153a) {
            case 0:
                InterfaceC2404d item = (InterfaceC2404d) obj;
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                kotlin.jvm.internal.l.g(item, "$this$item");
                if ((iIntValue & 17) == 16 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    ((H0.h) this.f20154b).invoke(interfaceC6988n, 0);
                }
                break;
            default:
                long j10 = ((C2558y) obj).f23313a;
                InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if (interfaceC6988n2.s(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    p132g0.B.f58386a.b(((RemoteAction) this.f20154b).getIcon(), interfaceC6988n2, 48);
                } else {
                    interfaceC6988n2.I();
                }
                break;
        }
        return Unit.f62964a;
    }
}
