package p298O4;

import android.os.Bundle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1364j;
import p361R4.C5018o;
import p361R4.C5020q;

/* JADX INFO: renamed from: O4.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@AbstractC4361S.b("navigation")
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m26487d2 = {"LO4/I;", "LO4/S;", "LO4/H;", "navigation-common_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public class C4352I extends AbstractC4361S<C4351H> {

    /* JADX INFO: renamed from: c */
    public final C4362T f14832c;

    public C4352I(C4362T navigatorProvider) {
        C19981l.m26525g(navigatorProvider, "navigatorProvider");
        this.f14832c = navigatorProvider;
    }

    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: a */
    public final C4350G mo5671a() {
        return new C4351H(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.os.Bundle] */
    @Override // p298O4.AbstractC4361S
    /* JADX INFO: renamed from: d */
    public final void mo5672d(List<C4386s> list, C4355L c4355l, AbstractC4361S.a aVar) {
        for (C4386s c4386s : list) {
            C4350G c4350g = c4386s.f14909b;
            C19981l.m26523e(c4350g, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            C4351H c4351h = (C4351H) c4350g;
            C19964F c19964f = new C19964F();
            c19964f.f64587a = c4386s.f14915h.m7299a();
            C5020q c5020q = c4351h.f14831g;
            int i10 = c5020q.f17142c;
            if (i10 == 0) {
                C5018o c5018o = c4351h.f14820b;
                String superName = c5018o.f17132b;
                if (superName == null) {
                    superName = String.valueOf(c5018o.f17135e);
                }
                C19981l.m26525g(superName, "superName");
                if (c5020q.f17140a.f14820b.f17135e == 0) {
                    superName = "the root navigation";
                }
                throw new IllegalStateException("no start destination defined via app:startDestination for ".concat(superName).toString());
            }
            C4350G c4350gM2104e = c5020q.f17141b.m2104e(i10);
            if (c4350gM2104e == null) {
                if (c5020q.f17143d == null) {
                    c5020q.f17143d = String.valueOf(c5020q.f17142c);
                }
                String str = c5020q.f17143d;
                C19981l.m26522d(str);
                throw new IllegalArgumentException(C1364j.m2297c("navigation destination ", str, " is not a direct child of this NavGraph"));
            }
            this.f14832c.m6697b(c4350gM2104e.f14819a).mo5672d(C0354c.m568l(m6691b().mo6699a(c4350gM2104e, c4350gM2104e.m6662d((Bundle) c19964f.f64587a))), c4355l, aVar);
        }
    }
}
