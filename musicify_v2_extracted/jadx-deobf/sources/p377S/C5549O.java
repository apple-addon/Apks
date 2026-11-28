package p377S;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.storeapi.model.Bag;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p610e0.C18219d;
import p710j8.C19329C;
import p731k8.C19694A1;
import p803oi.InterfaceC21237p;
import p929w9.C24445Q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5549O implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18880a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18881b;

    public /* synthetic */ C5549O(C19329C c19329c, int i10) {
        this.f18880a = 2;
        this.f18881b = c19329c;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18880a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((C1852h) this.f18881b).invoke(C5582d0.f18970a, interfaceC25604n, 6);
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            case 1:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                ((Integer) obj2).getClass();
                interfaceC25604n2.mo31810P(666084174);
                String str = ((C18219d) this.f18881b).f58580b;
                interfaceC25604n2.mo31804J();
                return str;
            case 2:
                ((Integer) obj2).getClass();
                C19694A1.m26275a((C19329C) this.f18881b, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                C19981l.m26525g((Bag) obj, "<unused var>");
                ((C24445Q) this.f18881b).m30572G0();
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C5549O(Object obj, int i10) {
        this.f18880a = i10;
        this.f18881b = obj;
    }
}
