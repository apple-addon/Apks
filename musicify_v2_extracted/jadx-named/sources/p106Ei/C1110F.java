package p106Ei;

import dj.C18163b;
import dj.C18164c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p168Hi.C2029u;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p456Vi.C7257h;
import p803oi.InterfaceC21233l;
import p838qj.C22835F;
import p838qj.C22843N;
import p838qj.C22856l;
import p838qj.C22858n;

/* JADX INFO: renamed from: Ei.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1110F implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3409a;

    /* JADX INFO: renamed from: b */
    public final Object f3410b;

    public /* synthetic */ C1110F(Object obj, int i10) {
        this.f3409a = i10;
        this.f3410b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f3409a) {
            case 0:
                C18164c fqName = (C18164c) obj;
                C19981l.m26525g(fqName, "fqName");
                return new C2029u(((C1112H) this.f3410b).f3414b, fqName);
            case 1:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                String str = (String) this.f3410b;
                function.m9707a(str, c7257h);
                function.m9707a(str, c7257h);
                function.m9708b(str, C7237Q.f24587a);
                return Unit.f64582a;
            default:
                int iIntValue = ((Number) obj).intValue();
                C22858n c22858n = ((C22843N) this.f3410b).f76125a;
                C18163b c18163bM29143a = C22835F.m29143a(c22858n.f76177b, iIntValue);
                boolean z10 = c18163bM29143a.f58404c;
                C22856l c22856l = c22858n.f76176a;
                return z10 ? c22856l.m29163b(c18163bM29143a) : C1167u.m1965b(c22856l.f76156b, c18163bM29143a);
        }
    }
}
