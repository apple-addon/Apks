package p024b0;

import com.apple.android.music.library.fragments.C3625h;
import com.apple.android.music.library3.librarypin.o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;
import p331q0.C5788v;
import p331q0.E0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R1 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34354b;

    public /* synthetic */ R1(int i10, int i11, Object obj) {
        this.f34353a = i11;
        this.f34354b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f34353a) {
            case 0:
                ((Integer) obj2).getClass();
                ((T1) this.f34354b).a((InterfaceC6988n) obj, o.m(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((C3625h) this.f34354b).a((InterfaceC6988n) obj, o.m(7));
                break;
            case 2:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                l.g(entitiesInShelf, "entitiesInShelf");
                ((q) this.f34354b).invoke(num, entitiesInShelf, null);
                break;
            case 3:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    E0 e10 = (E0) this.f34354b;
                    l.d(e10);
                    C5788v.f69301a.invoke(e10, interfaceC6988n, 0);
                } else {
                    interfaceC6988n.I();
                }
                break;
            default:
                l.g((String) obj2, "<unused var>");
                ((InterfaceC7000t0) this.f34354b).setValue((String) obj);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ R1(Object obj, int i10) {
        this.f34353a = i10;
        this.f34354b = obj;
    }
}
