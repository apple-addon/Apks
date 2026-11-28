package X2;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25547a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25547a) {
            case 0:
                ((n) obj).f25524b = (E) obj2;
                return Unit.f62964a;
            case 1:
                String acc = (String) obj;
                ei.e.a element = (ei.e.a) obj2;
                kotlin.jvm.internal.l.g(acc, "acc");
                kotlin.jvm.internal.l.g(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            case 2:
                ((Integer) obj2).getClass();
                p453w7.C.d((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                L0.w wVar = (L0.w) obj;
                List<G1.b> list = ((G1.c) obj2).f4538a;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(p507z1.H.a(list.get(i10), p507z1.H.f86242B, wVar));
                }
                return arrayList;
        }
    }

    public /* synthetic */ x(int i10, byte b10) {
        this.f25547a = i10;
    }
}
