package la;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1330m;
import p118F9.C1357c;
import p282N8.C3932d;
import p418U.InterfaceC6518d;
import p424U5.C6623G;
import p520Z2.C8106c;
import p548a9.C8460q;
import p581cb.C10223b1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20171L implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C20227d f65243H;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f65244a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3932d f65245b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f65246c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f65247d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Relationship f65248e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f65249f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f65250g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ MediaEntity f65251h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ MediaEntity f65252j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Relationship f65253k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Relationship f65254l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ String f65255x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ Map<String, List<String>> f65256y;

    /* JADX WARN: Multi-variable type inference failed */
    public C20171L(boolean z10, C3932d c3932d, int i10, String str, Relationship relationship, int i11, String str2, MediaEntity mediaEntity, MediaEntity mediaEntity2, Relationship relationship2, Relationship relationship3, String str3, Map<String, ? extends List<String>> map, C20227d c20227d) {
        this.f65244a = z10;
        this.f65245b = c3932d;
        this.f65246c = i10;
        this.f65247d = str;
        this.f65248e = relationship;
        this.f65249f = i11;
        this.f65250g = str2;
        this.f65251h = mediaEntity;
        this.f65252j = mediaEntity2;
        this.f65253k = relationship2;
        this.f65254l = relationship3;
        this.f65255x = str3;
        this.f65256y = map;
        this.f65243H = c20227d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [la.K] */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21222a interfaceC21222a;
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-50613124);
            boolean z10 = this.f65244a;
            int i10 = this.f65246c;
            if (z10) {
                C20162I.m26687f(this.f65245b, C1357c.m2282a(i10, "featured/FEATURED_CONTENT#"), this.f65246c, this.f65247d, interfaceC25604n2, 0);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-50604092);
            Relationship relationship = this.f65248e;
            boolean zM26690i = C20162I.m26690i(relationship);
            final int i11 = this.f65249f;
            if (zM26690i) {
                C20162I.m26687f(this.f65245b, C20162I.m26695n(i11), this.f65249f, this.f65250g, interfaceC25604n2, 0);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-50594888);
            boolean zMo31809O = interfaceC25604n2.mo31809O(this.f65251h) | interfaceC25604n2.mo31809O(this.f65252j) | interfaceC25604n2.mo31815e(i10) | interfaceC25604n2.mo31815e(i11);
            Relationship relationship2 = this.f65253k;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(relationship) | zMo31809O | interfaceC25604n2.mo31809O(relationship2) | interfaceC25604n2.mo31809O(this.f65254l) | interfaceC25604n2.mo31809O(this.f65255x);
            final Map<String, List<String>> map = this.f65256y;
            boolean zMo31809O3 = zMo31809O2 | interfaceC25604n2.mo31809O(map);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O3 || objMo31795A == InterfaceC25604n.a.f87992a) {
                final Relationship relationship3 = this.f65248e;
                final String str = this.f65255x;
                boolean zM26693l = C20162I.m26693l(relationship3, str, 0, 0);
                final C20227d c20227d = this.f65243H;
                final String str2 = this.f65250g;
                if (zM26693l) {
                    final Relationship relationship4 = this.f65254l;
                    interfaceC21222a = new InterfaceC21222a() { // from class: la.J
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            c20227d.f65532g.m26709a("TOP_SONGS", relationship3, relationship4, str2, str, map);
                            return Unit.f64582a;
                        }
                    };
                } else {
                    interfaceC21222a = null;
                }
                C20165J c20165j = interfaceC21222a;
                C20258k2 c20258k2 = new C20258k2(this.f65251h, this.f65252j, new C8460q(c20227d, this.f65247d, i10), new C10223b1(c20227d, i10, relationship2), new C6623G(c20227d, 10), new C1330m(c20227d, 12), new C8106c(i11, 2, c20227d, str2), new InterfaceC21237p() { // from class: la.K
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        Integer num2 = (Integer) obj;
                        int iIntValue2 = num2.intValue();
                        List list = (List) obj2;
                        C19981l.m26525g(list, "list");
                        c20227d.f65534i.invoke(Integer.valueOf(i11), relationship3, list.get(iIntValue2), num2);
                        return Unit.f64582a;
                    }
                }, c20165j, C20162I.m26695n(i11));
                interfaceC25604n2.mo31830t(c20258k2);
                objMo31795A = c20258k2;
            }
            interfaceC25604n2.mo31804J();
            C20238f2.m26749e((C20258k2) objMo31795A, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
