package L1;

import O.InterfaceC1739b;
import androidx.compose.ui.tooling.PreviewActivity;
import kotlin.Unit;
import kotlin.jvm.internal.C;
import p308oi.p;
import p331q0.C5752c0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11371c;

    public /* synthetic */ g(Object obj, int i10, Object obj2) {
        this.f11369a = i10;
        this.f11370b = obj;
        this.f11371c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = 0;
        Object obj3 = this.f11371c;
        Object obj4 = this.f11370b;
        switch (this.f11369a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i11 = PreviewActivity.f30175W;
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object[] objArr = (Object[]) obj4;
                    boolean zC = interfaceC6988n.C(objArr);
                    Object objA = interfaceC6988n.A();
                    if (zC || objA == InterfaceC6988n.a.f86081a) {
                        objA = new i((InterfaceC6996r0) obj3, i10, objArr);
                        interfaceC6988n.t(objA);
                    }
                    C5752c0.a((p308oi.a) objA, null, null, 0L, 0L, null, interfaceC6988n, 6);
                } else {
                    interfaceC6988n.I();
                }
                break;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                ((InterfaceC1739b) obj4).a(fFloatValue, ((Float) obj2).floatValue());
                ((C) obj3).f62966a = fFloatValue;
                break;
        }
        return Unit.f62964a;
    }
}
