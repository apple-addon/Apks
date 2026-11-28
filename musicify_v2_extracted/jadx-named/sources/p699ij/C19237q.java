package p699ij;

import ai.C8535l;
import ai.C8543t;
import bi.C10083v;
import bi.C10085x;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p127Fi.C1444j;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23561W;
import p903uj.InterfaceC23563Y;
import p938wj.C24724l;
import p938wj.EnumC24720h;

/* JADX INFO: renamed from: ij.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19237q implements InterfaceC23563Y {

    /* JADX INFO: renamed from: a */
    public final Set<AbstractC23607z> f61480a;

    /* JADX INFO: renamed from: b */
    public final C8543t f61481b;

    public C19237q() {
        throw null;
    }

    public C19237q(Set set) {
        C23561W.f78775b.getClass();
        C23561W attributes = C23561W.f78776c;
        C19981l.m26525g(attributes, "attributes");
        C23542C.m29871d(C10085x.f36819a, C24724l.m30714a(EnumC24720h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"), attributes, this, false);
        this.f61481b = C8535l.m11031b(new C1444j(this, 1));
        this.f61480a = set;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: b */
    public final Collection<AbstractC23607z> mo3337b() {
        return (List) this.f61481b.getValue();
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: d */
    public final InterfaceC1144h mo1235d() {
        return null;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: e */
    public final boolean mo1236e() {
        return false;
    }

    @Override // p903uj.InterfaceC23563Y
    public final List<InterfaceC1143g0> getParameters() {
        return C10085x.f36819a;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: j */
    public final AbstractC0422m mo3338j() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntegerLiteralType");
        sb2.append("[" + C10083v.m14454j0(this.f61480a, ",", null, null, C19234n.f61478a, 30) + ']');
        return sb2.toString();
    }
}
