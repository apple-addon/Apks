package p235L1;

import androidx.compose.p555ui.tooling.PreviewActivity;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import p293O.InterfaceC4197b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p822q0.C21787c0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: L1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3437g implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11495a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11496b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f11497c;

    public /* synthetic */ C3437g(Object obj, int i10, Object obj2) {
        this.f11495a = i10;
        this.f11496b = obj;
        this.f11497c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = 0;
        Object obj3 = this.f11497c;
        Object obj4 = this.f11496b;
        switch (this.f11495a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i11 = PreviewActivity.f30615W;
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object[] objArr = (Object[]) obj4;
                    boolean zMo31797C = interfaceC25604n.mo31797C(objArr);
                    Object objMo31795A = interfaceC25604n.mo31795A();
                    if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C3439i((InterfaceC25617r0) obj3, i10, objArr);
                        interfaceC25604n.mo31830t(objMo31795A);
                    }
                    C21787c0.m28480a((InterfaceC21222a) objMo31795A, null, null, 0L, 0L, null, interfaceC25604n, 6);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                ((InterfaceC4197b) obj4).mo6370a(fFloatValue, ((Float) obj2).floatValue());
                ((C19961C) obj3).f64584a = fFloatValue;
                break;
        }
        return Unit.f64582a;
    }
}
