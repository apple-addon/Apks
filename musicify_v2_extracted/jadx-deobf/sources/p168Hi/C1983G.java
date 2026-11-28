package p168Hi;

import bi.C10055G;
import bi.C10077p;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p106Ei.InterfaceC1113I;
import p127Fi.EnumC1450p;
import p312Oi.C4523d;
import p312Oi.C4525f;
import p312Oi.C4530k;
import p375Ri.AbstractC5448L;
import p435Ui.InterfaceC6841b;
import p435Ui.InterfaceC6852m;
import p508Yb.AbstractC7972f;
import p699ij.C19230j;
import p782nj.C20887b;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import p980yi.C25499y;

/* JADX INFO: renamed from: Hi.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1983G implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6442a;

    /* JADX INFO: renamed from: b */
    public final Object f6443b;

    public /* synthetic */ C1983G(Object obj, int i10) {
        this.f6442a = i10;
        this.f6443b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, java.util.Map] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C19230j c19230j;
        EnumC1450p enumC1450p;
        Object obj = this.f6443b;
        switch (this.f6442a) {
            case 0:
                C1984H c1984h = (C1984H) obj;
                if (c1984h.isEmpty()) {
                    return InterfaceC20897l.b.f67795b;
                }
                List<InterfaceC1113I> listMo1839f0 = c1984h.mo1839f0();
                ArrayList arrayList = new ArrayList(C10077p.m14397A(listMo1839f0, 10));
                Iterator<T> it = listMo1839f0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC1113I) it.next()).mo1554l());
                }
                C1990N c1990n = c1984h.f6445c;
                C18164c c18164c = c1984h.f6446d;
                return C20887b.a.m27458a("package view scope for " + c18164c + " in " + c1990n.getName(), C10083v.m14466v0(new C2000Y(c1990n, c18164c), arrayList));
            case 1:
                Object obj2 = C4525f.f15364a;
                InterfaceC6841b interfaceC6841b = ((C4530k) obj).f15357d;
                InterfaceC6852m interfaceC6852m = interfaceC6841b instanceof InterfaceC6852m ? (InterfaceC6852m) interfaceC6841b : null;
                if (interfaceC6852m == null || (enumC1450p = (EnumC1450p) C4525f.f15365b.get(interfaceC6852m.mo5265d().m24185e())) == null) {
                    c19230j = null;
                } else {
                    C18164c topLevelFqName = C0428s.a.f1533v;
                    C19981l.m26525g(topLevelFqName, "topLevelFqName");
                    c19230j = new C19230j(new C18163b(topLevelFqName.m24169b(), topLevelFqName.f58406a.m24177f()), C18167f.m24182o(enumC1450p.name()));
                }
                Map mapM14318o = c19230j != null ? C10055G.m14318o(new Pair(C4523d.f15361c, c19230j)) : null;
                return mapM14318o == null ? C10086y.f36820a : mapM14318o;
            case 2:
                return ((AbstractC5448L) obj).mo8068k();
            case 3:
                AbstractC7972f.dismissModalBottomSheet$default((LibraryComposeContentFragment) obj, null, 1, null);
                return Unit.f64582a;
            default:
                C25499y c25499y = (C25499y) obj;
                if (c25499y.f87702b.isAnonymousClass()) {
                    return null;
                }
                C18163b c18163bM31635A = c25499y.m31635A();
                if (c18163bM31635A.f58404c) {
                    return null;
                }
                return c18163bM31635A.m24160a().f58406a.f58409a;
        }
    }
}
