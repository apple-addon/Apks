package p480X2;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p131G1.C1482b;
import p131G1.C1483c;
import p234L0.InterfaceC3430w;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p927w7.C24323C;
import p984z0.InterfaceC25604n;
import p985z1.C25650H;

/* JADX INFO: renamed from: X2.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7621x implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25892a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25892a) {
            case 0:
                ((C7611n) obj).f25869b = (InterfaceC7594E) obj2;
                return Unit.f64582a;
            case 1:
                String acc = (String) obj;
                InterfaceC18310e.a element = (InterfaceC18310e.a) obj2;
                C19981l.m26525g(acc, "acc");
                C19981l.m26525g(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            case 2:
                ((Integer) obj2).getClass();
                C24323C.m30535d((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                List<C1482b> list = ((C1483c) obj2).f4558a;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(C25650H.m31963a(list.get(i10), C25650H.f88157B, interfaceC3430w));
                }
                return arrayList;
        }
    }

    public /* synthetic */ C7621x(int i10, byte b10) {
        this.f25892a = i10;
    }
}
