package p116F7;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0815u;
import p095E7.C1010g;
import p151H0.C1852h;
import p234L0.InterfaceC3430w;
import p294O0.InterfaceC4280i;
import p449Vb.C7154q0;
import p558b0.C9713r;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: F7.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1340w implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4037b;

    public /* synthetic */ C1340w(int i10, int i11, Object obj) {
        this.f4036a = i11;
        this.f4037b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4036a) {
            case 0:
                String id2 = (String) obj;
                InterfaceC0815u.a state = (InterfaceC0815u.a) obj2;
                C19981l.m26525g(id2, "id");
                C19981l.m26525g(state, "state");
                C1341x c1341x = (C1341x) this.f4037b;
                MediaEntity itemById = c1341x.f4040b.getItemById(id2);
                if (itemById == null) {
                    return state;
                }
                c1341x.f4041c.getClass();
                return InterfaceC0815u.a.m1461a(state, C1010g.m1734b(itemById), null, false, false, false, false, 62);
            case 1:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                List list = (List) ((InterfaceC21237p) this.f4037b).invoke(interfaceC3430w, obj2);
                List list2 = list;
                int size = list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj3 = list.get(i10);
                    if (obj3 != null && !interfaceC3430w.mo5324a(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i10 + " can't be saved: " + obj3).toString());
                    }
                }
                if (list2.isEmpty()) {
                    return null;
                }
                return new ArrayList(list2);
            case 2:
                ((Integer) obj2).getClass();
                C7154q0.m9639a((InterfaceC4280i) this.f4037b, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                ((Integer) obj2).getClass();
                C9713r.m14037c((C1852h) this.f4037b, (InterfaceC25604n) obj, C13017o.m16738m(7));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C1340w(Object obj, int i10) {
        this.f4036a = i10;
        this.f4037b = obj;
    }
}
