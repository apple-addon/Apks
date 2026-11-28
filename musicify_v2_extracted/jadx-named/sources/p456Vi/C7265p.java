package p456Vi;

import dj.C18164c;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p084Di.C0901x;
import p210Ji.C2935g;
import p803oi.InterfaceC21233l;
import p838qj.AbstractC22846b;
import p838qj.C22856l;
import p859rj.C22998a;
import p859rj.C23000c;
import p859rj.C23001d;

/* JADX INFO: renamed from: Vi.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7265p implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24646a;

    /* JADX INFO: renamed from: b */
    public final Object f24647b;

    public /* synthetic */ C7265p(Object obj, int i10) {
        this.f24646a = i10;
        this.f24647b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws IOException {
        InputStream inputStreamM29333a;
        switch (this.f24646a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) this.f24647b, C7237Q.f24588b);
                return Unit.f64582a;
            default:
                C18164c fqName = (C18164c) obj;
                C19981l.m26525g(fqName, "fqName");
                AbstractC22846b abstractC22846b = (AbstractC22846b) this.f24647b;
                C0901x c0901x = (C0901x) abstractC22846b;
                c0901x.getClass();
                C2935g c2935g = c0901x.f76137b;
                if (fqName.m24170c(C0428s.f1475k)) {
                    C22998a.f76875m.getClass();
                    String strM29331a = C22998a.m29331a(fqName);
                    c2935g.f9527b.getClass();
                    inputStreamM29333a = C23001d.m29333a(strM29331a);
                } else {
                    inputStreamM29333a = null;
                }
                C23000c c23000cM29332a = inputStreamM29333a != null ? C23000c.a.m29332a(fqName, c0901x.f76136a, c0901x.f76138c, inputStreamM29333a) : null;
                if (c23000cM29332a == null) {
                    return null;
                }
                C22856l c22856l = abstractC22846b.f76139d;
                if (c22856l != null) {
                    c23000cM29332a.m29167N0(c22856l);
                    return c23000cM29332a;
                }
                C19981l.m26531m("components");
                throw null;
        }
    }
}
