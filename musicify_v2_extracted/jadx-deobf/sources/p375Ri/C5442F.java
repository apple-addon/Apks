package p375Ri;

import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.p586ui.modal.C15390O0;
import dj.C18163b;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p333Pi.C4672e;
import p395Si.C6208a;
import p395Si.C6214g;
import p435Ui.InterfaceC6856q;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p456Vi.C7257h;
import p508Yb.AbstractC7972f;
import p738kj.C19955d;
import p754lj.EnumC20409c;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23547H;
import p918vj.AbstractC23843g;
import tj.C23360c;

/* JADX INFO: renamed from: Ri.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5442F implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18564a;

    /* JADX INFO: renamed from: b */
    public final Object f18565b;

    public C5442F(InterfaceC1138e interfaceC1138e, C6214g c6214g, AbstractC23547H abstractC23547H, C6208a c6208a) {
        this.f18564a = 1;
        this.f18565b = interfaceC1138e;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f18565b;
        switch (this.f18564a) {
            case 0:
                C18167f name = (C18167f) obj;
                C19981l.m26525g(name, "name");
                AbstractC5448L abstractC5448L = (AbstractC5448L) obj2;
                C5479v c5479v = abstractC5448L.f18575c;
                if (c5479v != null) {
                    return (Collection) ((C23360c.k) c5479v.f18578f).invoke(name);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<InterfaceC6856q> it = abstractC5448L.f18577e.invoke().mo8087e(name).iterator();
                while (it.hasNext()) {
                    C4672e c4672eM8081t = abstractC5448L.m8081t(it.next());
                    if (abstractC5448L.mo8079r(c4672eM8081t)) {
                        abstractC5448L.f18574b.f16106a.f16077g.getClass();
                        arrayList.add(c4672eM8081t);
                    }
                }
                abstractC5448L.mo8076j(name, arrayList);
                return arrayList;
            case 1:
                AbstractC23843g kotlinTypeRefiner = (AbstractC23843g) obj;
                C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
                C18163b c18163bM26452f = C19955d.m26452f((InterfaceC1138e) obj2);
                if (c18163bM26452f != null) {
                    kotlinTypeRefiner.mo30238d(c18163bM26452f);
                }
                return null;
            case 2:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                String str = (String) obj2;
                function.m9707a(str, c7257h);
                function.m9707a(str, c7257h);
                function.m9709c(EnumC20409c.BOOLEAN);
                return Unit.f64582a;
            default:
                C15390O0 submenuActions = (C15390O0) obj;
                C19981l.m26525g(submenuActions, "submenuActions");
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                AbstractC7972f.dismissModalBottomSheet$default(libraryComposeContentFragment, null, 1, null);
                int i10 = LibraryComposeContentFragment.f45610U;
                libraryComposeContentFragment.showModalBottomSheet(submenuActions);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C5442F(Object obj, int i10) {
        this.f18564a = i10;
        this.f18565b = obj;
    }
}
