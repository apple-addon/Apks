package p980yi;

import fj.C18499q;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1157n0;
import p231Ki.C3361f;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: yi.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25478k implements InterfaceC21233l {

    /* JADX INFO: renamed from: b */
    public static final C25478k f87655b = new C25478k(0);

    /* JADX INFO: renamed from: c */
    public static final C25478k f87656c = new C25478k(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f87657a;

    public /* synthetic */ C25478k(int i10) {
        this.f87657a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f87657a) {
            case 0:
                Class cls = (Class) obj;
                C19981l.m26522d(cls);
                return C3361f.m5236b(cls);
            default:
                C18499q c18499q = C25483m0.f87671a;
                AbstractC23607z type = ((InterfaceC1157n0) obj).getType();
                C19981l.m26524f(type, "getType(...)");
                return C25483m0.m31615d(type);
        }
    }
}
