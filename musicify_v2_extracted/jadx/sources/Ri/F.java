package Ri;

import Ei.InterfaceC1072e;
import Vi.C2611h;
import Vi.Z;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.ui.modal.O0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18328b;

    public F(InterfaceC1072e interfaceC1072e, Si.g gVar, p426uj.H h3, Si.a aVar) {
        this.f18327a = 1;
        this.f18328b = interfaceC1072e;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f18328b;
        switch (this.f18327a) {
            case 0:
                p087dj.f name = (p087dj.f) obj;
                kotlin.jvm.internal.l.g(name, "name");
                L l = (L) obj2;
                C2042v c2042v = l.f18338c;
                if (c2042v != null) {
                    return (Collection) ((tj.c.k) c2042v.f18341f).invoke(name);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<Ui.q> it = l.f18340e.invoke().e(name).iterator();
                while (it.hasNext()) {
                    Pi.e eVarT = l.t(it.next());
                    if (l.r(eVarT)) {
                        l.f18337b.f15907a.f15880g.getClass();
                        arrayList.add(eVarT);
                    }
                }
                l.j(name, arrayList);
                return arrayList;
            case 1:
                vj.g kotlinTypeRefiner = (vj.g) obj;
                kotlin.jvm.internal.l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
                p087dj.b bVarF = p232kj.d.f((InterfaceC1072e) obj2);
                if (bVarF != null) {
                    kotlinTypeRefiner.d(bVarF);
                }
                return null;
            case 2:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Vi.Q.f24269b;
                String str = (String) obj2;
                function.a(str, c2611h);
                function.a(str, c2611h);
                function.c(p249lj.c.BOOLEAN);
                return Unit.f62964a;
            default:
                O0 submenuActions = (O0) obj;
                kotlin.jvm.internal.l.g(submenuActions, "submenuActions");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                Yb.f.dismissModalBottomSheet$default(libraryComposeContentFragment, null, 1, null);
                int i10 = LibraryComposeContentFragment.f44381U;
                libraryComposeContentFragment.showModalBottomSheet(submenuActions);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ F(Object obj, int i10) {
        this.f18327a = i10;
        this.f18328b = obj;
    }
}
