package p838qj;

import ai.InterfaceC8527d;
import bi.C10076o;
import bi.C10087z;
import dj.C18164c;
import dj.C18167f;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p040Bi.C0428s;
import p084Di.C0901x;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1119O;
import p106Ei.InterfaceC1150k;
import p168Hi.C1990N;
import p210Ji.C2935g;
import p456Vi.C7265p;
import p803oi.InterfaceC21233l;
import p859rj.C22998a;
import p859rj.C23000c;
import p859rj.C23001d;
import tj.C23360c;
import tj.InterfaceC23365h;

/* JADX INFO: renamed from: qj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC22846b implements InterfaceC1119O {

    /* JADX INFO: renamed from: a */
    public final C23360c f76136a;

    /* JADX INFO: renamed from: b */
    public final C2935g f76137b;

    /* JADX INFO: renamed from: c */
    public final C1990N f76138c;

    /* JADX INFO: renamed from: d */
    public C22856l f76139d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23365h<C18164c, InterfaceC1113I> f76140e;

    public AbstractC22846b(C23360c c23360c, C2935g c2935g, C1990N c1990n) {
        this.f76136a = c23360c;
        this.f76137b = c2935g;
        this.f76138c = c1990n;
        this.f76140e = c23360c.m29659f(new C7265p(this, 1));
    }

    @Override // p106Ei.InterfaceC1119O
    /* JADX INFO: renamed from: a */
    public final boolean mo1826a(C18164c fqName) throws IOException {
        InputStream inputStreamM29333a;
        InterfaceC1150k interfaceC1150kM29332a;
        C19981l.m26525g(fqName, "fqName");
        InterfaceC23365h<C18164c, InterfaceC1113I> interfaceC23365h = this.f76140e;
        Object obj = ((C23360c.j) interfaceC23365h).f78057b.get(fqName);
        if (obj == null || obj == C23360c.l.COMPUTING) {
            C0901x c0901x = (C0901x) this;
            C2935g c2935g = c0901x.f76137b;
            if (fqName.m24170c(C0428s.f1475k)) {
                C22998a.f76875m.getClass();
                String strM29331a = C22998a.m29331a(fqName);
                c2935g.f9527b.getClass();
                inputStreamM29333a = C23001d.m29333a(strM29331a);
            } else {
                inputStreamM29333a = null;
            }
            interfaceC1150kM29332a = inputStreamM29333a != null ? C23000c.a.m29332a(fqName, c0901x.f76136a, c0901x.f76138c, inputStreamM29333a) : null;
        } else {
            interfaceC1150kM29332a = (InterfaceC1113I) interfaceC23365h.invoke(fqName);
        }
        return interfaceC1150kM29332a == null;
    }

    @Override // p106Ei.InterfaceC1114J
    @InterfaceC8527d
    /* JADX INFO: renamed from: b */
    public final List<InterfaceC1113I> mo1824b(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        return C10076o.m14391u(this.f76140e.invoke(fqName));
    }

    @Override // p106Ei.InterfaceC1119O
    /* JADX INFO: renamed from: c */
    public final void mo1827c(C18164c fqName, ArrayList arrayList) {
        C19981l.m26525g(fqName, "fqName");
        C0236h.m484e(arrayList, this.f76140e.invoke(fqName));
    }

    @Override // p106Ei.InterfaceC1114J
    /* JADX INFO: renamed from: s */
    public final Collection<C18164c> mo1825s(C18164c fqName, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(fqName, "fqName");
        return C10087z.f36821a;
    }
}
