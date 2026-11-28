package p168Hi;

import dj.C18167f;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p106Ei.AbstractC1160p;
import p106Ei.AbstractC1164r;
import p106Ei.C1111G;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1156n;
import p127Fi.InterfaceC1441g;
import p903uj.C23590m0;
import p903uj.InterfaceC23563Y;
import sj.C23232w;
import tj.C23360c;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Hi.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2018j extends AbstractC2028t implements InterfaceC1141f0 {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f6567j = {C19965G.f64588a.mo26499g(new C19993x(AbstractC2018j.class, "constructors", "getConstructors()Ljava/util/Collection;", 0))};

    /* JADX INFO: renamed from: e */
    public final C23360c f6568e;

    /* JADX INFO: renamed from: f */
    public final AbstractC1160p f6569f;

    /* JADX INFO: renamed from: g */
    public List<? extends InterfaceC1143g0> f6570g;

    /* JADX INFO: renamed from: h */
    public final C2017i f6571h;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC2018j(C23360c storageManager, InterfaceC1150k containingDeclaration, InterfaceC1441g interfaceC1441g, C18167f c18167f, AbstractC1160p visibilityImpl) {
        InterfaceC1133b0.a aVar = InterfaceC1133b0.f3439a;
        C19981l.m26525g(storageManager, "storageManager");
        C19981l.m26525g(containingDeclaration, "containingDeclaration");
        C19981l.m26525g(visibilityImpl, "visibilityImpl");
        super(containingDeclaration, interfaceC1441g, c18167f, aVar);
        this.f6568e = storageManager;
        this.f6569f = visibilityImpl;
        storageManager.mo29656c(new C2014g(this, 0));
        this.f6571h = new C2017i(this);
    }

    @Override // p106Ei.InterfaceC1146i
    /* JADX INFO: renamed from: A */
    public final boolean mo1216A() {
        return C23590m0.m29945c(((C23232w) this).mo1876s0(), new C1111G(this, 1), null);
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1900l(this, d10);
    }

    /* JADX INFO: renamed from: M0 */
    public abstract List<InterfaceC1143g0> mo3339M0();

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: X */
    public final boolean mo1220X() {
        return false;
    }

    @Override // p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1144h mo1846a() {
        return this;
    }

    @Override // p106Ei.InterfaceC1105A, p106Ei.InterfaceC1158o
    public final AbstractC1164r getVisibility() {
        return this.f6569f;
    }

    @Override // p106Ei.InterfaceC1105A
    /* JADX INFO: renamed from: h0 */
    public final boolean mo1226h0() {
        return false;
    }

    @Override // p106Ei.InterfaceC1144h
    /* JADX INFO: renamed from: i */
    public final InterfaceC23563Y mo1227i() {
        return this.f6571h;
    }

    @Override // p106Ei.InterfaceC1105A
    public final boolean isExternal() {
        return false;
    }

    @Override // p106Ei.InterfaceC1146i
    /* JADX INFO: renamed from: n */
    public final List<InterfaceC1143g0> mo1230n() {
        List list = this.f6570g;
        if (list != null) {
            return list;
        }
        C19981l.m26531m("declaredTypeParametersImpl");
        throw null;
    }

    @Override // p168Hi.AbstractC2027s
    public final String toString() {
        return "typealias " + getName().m24185e();
    }

    @Override // p168Hi.AbstractC2028t, p168Hi.AbstractC2027s, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    public final InterfaceC1150k mo1846a() {
        return this;
    }

    @Override // p168Hi.AbstractC2028t
    /* JADX INFO: renamed from: L0 */
    public final InterfaceC1156n mo1846a() {
        return this;
    }
}
