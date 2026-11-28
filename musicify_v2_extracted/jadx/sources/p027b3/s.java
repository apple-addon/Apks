package p027b3;

import H0.h;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f35027a;

    public s(ArrayList arrayList) {
        this.f35027a = arrayList;
    }

    @Override // p027b3.u
    public final void a(int i10, l lVar, final h hVar) {
        for (final int i11 = 0; i11 < i10; i11++) {
            b(((Number) lVar.invoke(Integer.valueOf(i11))).longValue(), new h(499182208, new q() { // from class: b3.r
                @Override // p308oi.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    h hVar2 = (h) obj;
                    InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= (iIntValue & 8) == 0 ? interfaceC6988n.O(hVar2) : interfaceC6988n.C(hVar2) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && interfaceC6988n.j()) {
                        interfaceC6988n.I();
                    } else {
                        hVar.invoke(hVar2, Integer.valueOf(i11), interfaceC6988n, Integer.valueOf(iIntValue & 14));
                    }
                    return Unit.f62964a;
                }
            }, true));
        }
    }

    @Override // p027b3.u
    public final void b(long j10, h hVar) {
        if (j10 != Long.MIN_VALUE && j10 <= -4611686018427387904L) {
            throw new IllegalArgumentException("You may not specify item ids less than -4611686018427387904 in a Glance\nwidget. These are reserved.");
        }
        this.f35027a.add(new Pair(Long.valueOf(j10), hVar));
    }
}
