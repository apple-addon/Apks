package p375Ri;

import bi.C10056H;
import dj.C18167f;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import p291Ni.C4003B;
import p435Ui.InterfaceC6841b;
import p699ij.AbstractC19227g;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ri.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5465h implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18624a;

    /* JADX INFO: renamed from: b */
    public final Object f18625b;

    public /* synthetic */ C5465h(Object obj, int i10) {
        this.f18624a = i10;
        this.f18625b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f18624a) {
            case 0:
                C5466i c5466i = (C5466i) this.f18625b;
                ArrayList<InterfaceC6841b> arguments = c5466i.f18628b.getArguments();
                ArrayList arrayList = new ArrayList();
                for (InterfaceC6841b interfaceC6841b : arguments) {
                    C18167f name = interfaceC6841b.getName();
                    if (name == null) {
                        name = C4003B.f13624b;
                    }
                    AbstractC19227g<?> abstractC19227gM8091d = c5466i.m8091d(interfaceC6841b);
                    Pair pair = abstractC19227gM8091d != null ? new Pair(name, abstractC19227gM8091d) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return C10056H.m14330y(arrayList);
            default:
                ((InterfaceC21222a) this.f18625b).invoke();
                return Unit.f64582a;
        }
    }
}
