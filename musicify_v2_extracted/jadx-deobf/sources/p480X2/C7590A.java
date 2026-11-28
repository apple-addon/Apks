package p480X2;

import bi.C10076o;
import kotlin.Unit;
import p214K1.C3074f;
import p234L0.InterfaceC3430w;
import p803oi.InterfaceC21237p;
import p985z1.C25650H;

/* JADX INFO: renamed from: X2.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7590A implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25839a;

    public /* synthetic */ C7590A(int i10) {
        this.f25839a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25839a) {
            case 0:
                ((C7611n) obj).f25871d = (Float) obj2;
                return Unit.f64582a;
            default:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                C3074f c3074f = (C3074f) obj2;
                return C10076o.m14386p(C25650H.m31963a(new C3074f.a(c3074f.f9977a), C25650H.f88159D, interfaceC3430w), C25650H.m31963a(new C3074f.c(c3074f.f9978b), C25650H.f88160E, interfaceC3430w), C25650H.m31963a(new C3074f.b(c3074f.f9979c), C25650H.f88161F, interfaceC3430w));
        }
    }
}
