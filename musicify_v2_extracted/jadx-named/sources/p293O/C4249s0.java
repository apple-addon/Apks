package p293O;

import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p389Sb.C5847D3;
import p437V.C6911L;
import p437V.InterfaceC6912M;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: O.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4249s0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14412a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14413b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14414c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Serializable f14415d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f14416e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f14417f;

    public /* synthetic */ C4249s0(int i10, Serializable serializable, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f14412a = i10;
        this.f14413b = obj;
        this.f14414c = obj2;
        this.f14415d = serializable;
        this.f14416e = obj3;
        this.f14417f = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [O.o0$a, T] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f14412a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                C4237o0 c4237o0 = (C4237o0) this.f14413b;
                C4237o0.a aVarM6406e = C4237o0.m6406e(c4237o0.f14328e);
                if (aVarM6406e != null) {
                    c4237o0.m6409f(aVarM6406e);
                    C19964F c19964f = (C19964F) this.f14414c;
                    ?? M6411a = ((C4237o0.a) c19964f.f64587a).m6411a(aVarM6406e);
                    c19964f.f64587a = M6411a;
                    C4232m1 c4232m1 = (C4232m1) this.f14416e;
                    float fM6394i = c4232m1.m6394i(c4232m1.m6390e(M6411a.f14332a));
                    ((C19961C) this.f14415d).f64584a = fM6394i;
                    ((C19960B) this.f14417f).f64583a = !C4231m0.m6385a(fM6394i - fFloatValue);
                }
                return Boolean.valueOf(aVarM6406e != null);
            default:
                InterfaceC6912M LazyVerticalGrid = (InterfaceC6912M) obj;
                C19981l.m26525g(LazyVerticalGrid, "$this$LazyVerticalGrid");
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f14413b;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(LazyVerticalGrid);
                }
                List list = (List) this.f14414c;
                LazyVerticalGrid.mo9303h(list.size(), null, null, C6911L.f23337a, new C1852h(-400696223, new C5847D3(list, (String) this.f14415d, (InterfaceC21238q) this.f14416e, (InterfaceC21237p) this.f14417f), true));
                return Unit.f64582a;
        }
    }
}
