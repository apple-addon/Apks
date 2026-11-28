package p106Ei;

import bi.C10083v;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import dj.C18163b;
import dj.C18167f;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p168Hi.AbstractC2018j;
import p292Nj.C4111l;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p456Vi.C7257h;
import p649g1.C18623c;
import p754lj.EnumC20409c;
import p803oi.InterfaceC21233l;
import p838qj.C22835F;
import p838qj.C22843N;
import p838qj.C22858n;
import p903uj.AbstractC23594o0;
import tj.C23360c;

/* JADX INFO: renamed from: Ei.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1111G implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3411a;

    /* JADX INFO: renamed from: b */
    public final Object f3412b;

    public /* synthetic */ C1111G(Object obj, int i10) {
        this.f3411a = i10;
        this.f3412b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0088  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10;
        switch (this.f3411a) {
            case 0:
                C1112H.a aVar = (C1112H.a) obj;
                C19981l.m26525g(aVar, "<destruct>");
                C18163b c18163b = aVar.f3417a;
                if (c18163b.f58404c) {
                    throw new UnsupportedOperationException("Unresolved local class: " + c18163b);
                }
                C18163b c18163bM24163e = c18163b.m24163e();
                List<Integer> list = aVar.f3418b;
                C1112H c1112h = (C1112H) this.f3412b;
                InterfaceC1142g interfaceC1142gM1822a = c18163bM24163e != null ? c1112h.m1822a(c18163bM24163e, C10083v.m14440V(list, 1)) : (InterfaceC1142g) ((C23360c.k) c1112h.f3415c).invoke(c18163b.f58402a);
                boolean zM24165g = c18163b.m24165g();
                C23360c c23360c = c1112h.f3413a;
                C18167f c18167fM24164f = c18163b.m24164f();
                Integer num = (Integer) C10083v.m14448d0(list);
                return new C1112H.b(c23360c, interfaceC1142gM1822a, c18167fM24164f, zM24165g, num != null ? num.intValue() : 0);
            case 1:
                AbstractC23594o0 abstractC23594o0 = (AbstractC23594o0) obj;
                C19981l.m26522d(abstractC23594o0);
                if (C18623c.m24757l(abstractC23594o0)) {
                    z10 = false;
                } else {
                    InterfaceC1144h interfaceC1144hMo1235d = abstractC23594o0.mo25157n0().mo1235d();
                    if (!(interfaceC1144hMo1235d instanceof InterfaceC1143g0) || C19981l.m26521c(((InterfaceC1143g0) interfaceC1144hMo1235d).mo1223d(), (AbstractC2018j) this.f3412b)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 2:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                function.m9707a((String) this.f3412b, c7257h, c7257h);
                function.m9709c(EnumC20409c.BOOLEAN);
                return Unit.f64582a;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                C22858n c22858n = ((C22843N) this.f3412b).f76125a;
                C18163b c18163bM29143a = C22835F.m29143a(c22858n.f76177b, iIntValue);
                if (!c18163bM29143a.f58404c) {
                    InterfaceC1108D interfaceC1108D = c22858n.f76176a.f76156b;
                    C19981l.m26525g(interfaceC1108D, "<this>");
                    InterfaceC1144h interfaceC1144hM1965b = C1167u.m1965b(interfaceC1108D, c18163bM29143a);
                    if (interfaceC1144hM1965b instanceof InterfaceC1141f0) {
                        return (InterfaceC1141f0) interfaceC1144hM1965b;
                    }
                }
                return null;
            default:
                MediaRemoteMessageProtobuf receivedMsg = (MediaRemoteMessageProtobuf) obj;
                C19981l.m26525g(receivedMsg, "receivedMsg");
                ((C4111l) this.f3412b).resumeWith(receivedMsg);
                return Unit.f64582a;
        }
    }
}
