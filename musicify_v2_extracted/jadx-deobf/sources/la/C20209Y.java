package la;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.C3932d;
import p368Rb.C5046A;
import p389Sb.C5883I4;
import p418U.InterfaceC6518d;
import p466W8.EnumC7426c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20209Y implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C20227d f65449H;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3932d f65450a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65451b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f65452c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f65453d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f65454e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Relationship f65455f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Relationship f65456g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f65457h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Map<String, List<String>> f65458j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List<MediaEntity> f65459k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ EnumC7426c f65460l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ int f65461x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ Object f65462y;

    /* JADX WARN: Multi-variable type inference failed */
    public C20209Y(C3932d c3932d, String str, int i10, String str2, String str3, Relationship relationship, Relationship relationship2, String str4, Map<String, ? extends List<String>> map, List<? extends MediaEntity> list, EnumC7426c enumC7426c, int i11, List<? extends MediaEntity> list2, C20227d c20227d) {
        this.f65450a = c3932d;
        this.f65451b = str;
        this.f65452c = i10;
        this.f65453d = str2;
        this.f65454e = str3;
        this.f65455f = relationship;
        this.f65456g = relationship2;
        this.f65457h = str4;
        this.f65458j = map;
        this.f65459k = list;
        this.f65460l = enumC7426c;
        this.f65461x = i11;
        this.f65462y = list2;
        this.f65449H = c20227d;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            String str = this.f65451b;
            C20162I.m26687f(this.f65450a, str == null ? "" : str, this.f65452c, this.f65453d, interfaceC25604n2, 0);
            interfaceC25604n2.mo31810P(766414760);
            final String str2 = this.f65454e;
            boolean zMo31809O = interfaceC25604n2.mo31809O(str2);
            final Relationship relationship = this.f65455f;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(relationship) | interfaceC25604n2.mo31809O(this.f65456g);
            final String str3 = this.f65453d;
            boolean zMo31809O3 = zMo31809O2 | interfaceC25604n2.mo31809O(str3);
            String str4 = this.f65457h;
            boolean zMo31809O4 = zMo31809O3 | interfaceC25604n2.mo31809O(str4);
            Map<String, List<String>> map = this.f65458j;
            boolean zMo31809O5 = zMo31809O4 | interfaceC25604n2.mo31809O(map);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O5 || objMo31795A == c26305a) {
                final Relationship relationship2 = this.f65456g;
                final String str5 = this.f65453d;
                final C20227d c20227d = this.f65449H;
                final Relationship relationship3 = this.f65455f;
                final String str6 = this.f65457h;
                final Map<String, List<String>> map2 = this.f65458j;
                objMo31795A = new InterfaceC21222a() { // from class: la.V
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        c20227d.f65532g.m26709a(str2, relationship3, relationship2, str5, str6, map2);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(766423887);
            boolean zMo31809O6 = interfaceC25604n2.mo31809O(str2) | interfaceC25604n2.mo31809O(str3);
            final int i10 = this.f65452c;
            boolean zMo31815e = zMo31809O6 | interfaceC25604n2.mo31815e(i10);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            final C20227d c20227d2 = this.f65449H;
            if (zMo31815e || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21238q() { // from class: la.W
                    @Override // p803oi.InterfaceC21238q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Integer num2 = (Integer) obj;
                        num2.getClass();
                        List list = (List) obj2;
                        C19981l.m26525g(list, "list");
                        C19981l.m26525g((ClickEvent.ClickTargetType) obj3, "<unused var>");
                        c20227d2.f65533h.mo3070k(str2, str3, list, Integer.valueOf(i10), num2);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21238q interfaceC21238q = (InterfaceC21238q) objMo31795A2;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(766433342);
            boolean zMo31815e2 = interfaceC25604n2.mo31815e(i10) | interfaceC25604n2.mo31809O(relationship);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31815e2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21237p() { // from class: la.X
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        Integer num2 = (Integer) obj;
                        int iIntValue2 = num2.intValue();
                        List list = (List) obj2;
                        C19981l.m26525g(list, "list");
                        c20227d2.f65534i.invoke(Integer.valueOf(i10), relationship, list.get(iIntValue2), num2);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A3;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(766442116);
            boolean zMo31809O7 = interfaceC25604n2.mo31809O(str2) | interfaceC25604n2.mo31809O(map);
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (zMo31809O7 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C5046A(str2, map);
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            C5046A c5046a = (C5046A) objMo31795A4;
            interfaceC25604n2.mo31804J();
            boolean zEquals = str2.equals("MORE_TO_HEAR");
            String str7 = str == null ? str2 : str;
            List<MediaEntity> list = this.f65459k;
            if (!C20162I.m26693l(relationship, str4, list.size(), this.f65462y.size())) {
                interfaceC21222a = null;
            }
            C5883I4.m8336a(null, this.f65453d, null, list, this.f65460l, this.f65461x, zEquals, false, false, str7, c5046a, interfaceC21222a, interfaceC21238q, interfaceC21237p, false, interfaceC25604n2, 100663296, 0, 33293);
        }
        return Unit.f64582a;
    }
}
