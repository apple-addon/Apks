package F7;

import Vb.q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4024b;

    public /* synthetic */ w(int i10, int i11, Object obj) {
        this.f4023a = i11;
        this.f4024b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4023a) {
            case 0:
                String id2 = (String) obj;
                D7.u.a state = (D7.u.a) obj2;
                kotlin.jvm.internal.l.g(id2, "id");
                kotlin.jvm.internal.l.g(state, "state");
                x xVar = (x) this.f4024b;
                MediaEntity itemById = xVar.f4027b.getItemById(id2);
                if (itemById == null) {
                    return state;
                }
                xVar.f4028c.getClass();
                return D7.u.a.a(state, E7.g.b(itemById), null, false, false, false, false, 62);
            case 1:
                L0.w wVar = (L0.w) obj;
                List list = (List) ((p308oi.p) this.f4024b).invoke(wVar, obj2);
                List list2 = list;
                int size = list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj3 = list.get(i10);
                    if (obj3 != null && !wVar.a(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i10 + " can't be saved: " + obj3).toString());
                    }
                }
                if (list2.isEmpty()) {
                    return null;
                }
                return new ArrayList(list2);
            case 2:
                ((Integer) obj2).getClass();
                q0.a((O0.i) this.f4024b, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                ((Integer) obj2).getClass();
                p024b0.r.c((H0.h) this.f4024b, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(7));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ w(Object obj, int i10) {
        this.f4023a = i10;
        this.f4024b = obj;
    }
}
