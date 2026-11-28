package p291Ni;

import bi.C10083v;
import bi.C10085x;
import ci.C10359b;
import dj.C18164c;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p659gj.C18782a;
import p659gj.C18783b;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import p838qj.C22835F;
import p838qj.C22856l;
import p838qj.C22858n;
import p980yi.AbstractC25459a0;
import p980yi.C25461b0;
import sj.C23219j;

/* JADX INFO: renamed from: Ni.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4038y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13725a;

    /* JADX INFO: renamed from: b */
    public final Object f13726b;

    public /* synthetic */ C4038y(Object obj, int i10) {
        this.f13725a = i10;
        this.f13726b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f13725a) {
            case 0:
                C10359b c10359bM565i = C0354c.m565i();
                C4039z c4039z = (C4039z) this.f13726b;
                c10359bM565i.add(c4039z.f13727a.getDescription());
                EnumC4007F enumC4007F = c4039z.f13728b;
                if (enumC4007F != null) {
                    c10359bM565i.add("under-migration:" + enumC4007F.getDescription());
                }
                for (Map.Entry<C18164c, EnumC4007F> entry : c4039z.f13729c.entrySet()) {
                    c10359bM565i.add("@" + entry.getKey() + ':' + entry.getValue().getDescription());
                }
                return (String[]) C0354c.m560d(c10359bM565i).toArray(new String[0]);
            case 1:
                C23219j c23219j = (C23219j) this.f13726b;
                c23219j.getClass();
                EnumC1106B enumC1106B = EnumC1106B.SEALED;
                C10085x c10085x = C10085x.f36819a;
                EnumC1106B enumC1106B2 = c23219j.f77471j;
                if (enumC1106B2 != enumC1106B) {
                    return c10085x;
                }
                List<Integer> list = c23219j.f77467e.f27414W;
                C19981l.m26522d(list);
                if (list.isEmpty()) {
                    if (enumC1106B2 != enumC1106B) {
                        return c10085x;
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    InterfaceC1150k interfaceC1150k = c23219j.f77459Q;
                    if (interfaceC1150k instanceof InterfaceC1113I) {
                        C18783b.m24908h1(c23219j, linkedHashSet, ((InterfaceC1113I) interfaceC1150k).mo1554l(), false);
                    }
                    InterfaceC20897l interfaceC20897lMo1869S = c23219j.mo1869S();
                    C19981l.m26524f(interfaceC20897lMo1869S, "getUnsubstitutedInnerClassesScope(...)");
                    C18783b.m24908h1(c23219j, linkedHashSet, interfaceC20897lMo1869S, true);
                    return C10083v.m14418E0(linkedHashSet, new C18782a());
                }
                ArrayList arrayList = new ArrayList();
                for (Integer num : list) {
                    C22858n c22858n = c23219j.f77474x;
                    C22856l c22856l = c22858n.f76176a;
                    C19981l.m26522d(num);
                    InterfaceC1138e interfaceC1138eM29163b = c22856l.m29163b(C22835F.m29143a(c22858n.f76177b, num.intValue()));
                    if (interfaceC1138eM29163b != null) {
                        arrayList.add(interfaceC1138eM29163b);
                    }
                }
                return arrayList;
            default:
                return C25461b0.m31600a((AbstractC25459a0.b) this.f13726b, true);
        }
    }
}
