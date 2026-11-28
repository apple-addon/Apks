package p948x7;

import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.collection2.fragment.C11201k;
import com.apple.android.music.collection2.fragment.C11202l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0314f0;
import p051C7.C0564a;
import p112F3.C1255m;
import p129G.C1477b;
import p212K.C3058w;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p368Rb.C5046A;
import p368Rb.C5054I;
import p368Rb.C5057c;
import p368Rb.C5058d;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p388Sa.C5788Z;
import p389Sb.C5883I4;
import p389Sb.C6157v;
import p418U.InterfaceC6518d;
import p438V0.C6981a0;
import p438V0.C7017y;
import p466W8.EnumC7426c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p807p0.C21302F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: x7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24917b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0564a f84864a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f84865b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f84866c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0314f0 f84867d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C11201k f84868e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C11202l f84869f;

    public C24917b(C0564a c0564a, int i10, ArrayList arrayList, C0314f0 c0314f0, C11201k c11201k, C11202l c11202l) {
        this.f84864a = c0564a;
        this.f84865b = i10;
        this.f84866c = arrayList;
        this.f84867d = c0314f0;
        this.f84868e = c11201k;
        this.f84869f = c11202l;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        C5559T0 c5559t0M19299e;
        InterfaceC21222a interfaceC21222a;
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            final C0564a c0564a = this.f84864a;
            StringBuilder sb2 = new StringBuilder();
            String str = c0564a.f1911a;
            sb2.append(str);
            sb2.append("#");
            final int i10 = this.f84865b;
            sb2.append(i10);
            final String string = sb2.toString();
            final C3932d f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
            Integer numValueOf = Integer.valueOf(i10);
            interfaceC25604n2.mo31810P(-1060383047);
            boolean zMo31815e = interfaceC25604n2.mo31815e(i10) | interfaceC25604n2.mo31797C(c0564a);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31815e || objMo31795A == c26305a) {
                objMo31795A = new C21302F(i10, c0564a);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1060380026);
            boolean zMo31809O = interfaceC25604n2.mo31809O(string) | interfaceC25604n2.mo31815e(i10) | interfaceC25604n2.mo31797C(c0564a) | interfaceC25604n2.mo31797C(f27290a);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: x7.a
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        C5054I.m7347c(string, i10, "shelf", 0, null, c0564a.f1912b, null, null, false, null, f27290a, null, null, 7128);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C1477b.m2528b(f27290a, string, numValueOf, interfaceC21222a2, (InterfaceC21222a) objMo31795A2, null, interfaceC25604n2, 0, 32);
            interfaceC25604n2.mo31810P(-1899557199);
            C5058d c5058dM7359b = C5057c.m7359b(interfaceC25604n2);
            interfaceC25604n2.mo31810P(1867570226);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(c5058dM7359b);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C7017y(C1255m.m2189c(C15493F.m19332l(0.04f, C1255m.m2187L(c5058dM7359b.f17208b), C1255m.m2187L(C7017y.f23605b))));
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            long j10 = ((C7017y) objMo31795A3).f23614a;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            ArrayList arrayList = c0564a.f1913c;
            int contentType = ((MediaEntity) C10083v.m14446b0(arrayList)).getContentType();
            EnumC7426c enumC7426c = (contentType == 6 || contentType == 37) ? EnumC7426c.f25139c : EnumC7426c.f25137b;
            ArrayList arrayList2 = this.f84866c;
            if (arrayList2.size() == 1) {
                interfaceC25604n2.mo31810P(1489059335);
                C6157v.f20766a.getClass();
                C5559T0 c5559t0M8444d = C6157v.m8444d(0.0f, interfaceC25604n2, 48, 1);
                c5559t0M19299e = ExtensionsKt.m19299e(c5559t0M8444d, 0.0f, C24918c.f84871b, 0.0f, C24918c.f84870a + c5559t0M8444d.f18914e, interfaceC25604n2, 5);
                interfaceC25604n2.mo31804J();
            } else if (i10 == C10076o.m14389s(arrayList2)) {
                interfaceC25604n2.mo31810P(1489471232);
                C6157v.f20766a.getClass();
                C5559T0 c5559t0M8444d2 = C6157v.m8444d(0.0f, interfaceC25604n2, 48, 1);
                c5559t0M19299e = ExtensionsKt.m19299e(c5559t0M8444d2, 0.0f, 0, 0.0f, C24918c.f84870a + c5559t0M8444d2.f18914e, interfaceC25604n2, 5);
                interfaceC25604n2.mo31804J();
            } else if (i10 == 0) {
                interfaceC25604n2.mo31810P(1489804234);
                interfaceC25604n2.mo31804J();
                c5559t0M19299e = C5550O0.m8144b(0.0f, C24918c.f84871b, 0.0f, C24918c.f84870a, 5);
            } else {
                interfaceC25604n2.mo31810P(1490049351);
                C6157v.f20766a.getClass();
                c5559t0M19299e = ExtensionsKt.m19299e(C6157v.m8444d(0.0f, interfaceC25604n2, 48, 1), 0.0f, 0, 0.0f, C24918c.f84870a, interfaceC25604n2, 5);
                interfaceC25604n2.mo31804J();
            }
            InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(C3058w.m4886b(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), j10, C6981a0.f23513a), c5559t0M19299e);
            C5046A c5046a = new C5046A(str, 2);
            interfaceC25604n2.mo31810P(-1060291761);
            if (c0564a.f1914d) {
                interfaceC25604n2.mo31810P(-1060290394);
                C0314f0 c0314f0 = this.f84867d;
                boolean zMo31809O3 = interfaceC25604n2.mo31809O(c0314f0) | interfaceC25604n2.mo31797C(c0564a);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31809O3 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C5788Z(c0314f0, c0564a, 1);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC21222a = (InterfaceC21222a) objMo31795A4;
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC21222a = null;
            }
            InterfaceC21222a interfaceC21222a3 = interfaceC21222a;
            interfaceC25604n2.mo31804J();
            C5883I4.m8336a(interfaceC4280iM8147e, c0564a.f1912b, null, arrayList, enumC7426c, 0, false, false, false, string, c5046a, interfaceC21222a3, this.f84868e, this.f84869f, false, interfaceC25604n2, 0, 0, 33740);
        }
        return Unit.f64582a;
    }
}
