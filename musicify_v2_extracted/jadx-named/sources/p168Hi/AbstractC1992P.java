package p168Hi;

import dj.C18164c;
import dj.C18165d;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p127Fi.InterfaceC1441g;

/* JADX INFO: renamed from: Hi.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1992P extends AbstractC2028t implements InterfaceC1113I {

    /* JADX INFO: renamed from: e */
    public final C18164c f6477e;

    /* JADX INFO: renamed from: f */
    public final String f6478f;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC1992P(InterfaceC1108D module, C18164c fqName) {
        C19981l.m26525g(module, "module");
        C19981l.m26525g(fqName, "fqName");
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        C18165d c18165d = fqName.f58406a;
        super(module, c25963a, c18165d.m24175c() ? C18165d.f58408e : c18165d.m24177f(), InterfaceC1133b0.f3439a);
        this.f6477e = fqName;
        this.f6478f = "package " + fqName + " of " + module;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1893d(this, d10);
    }

    @Override // p106Ei.InterfaceC1113I
    /* JADX INFO: renamed from: c */
    public final C18164c mo1823c() {
        return this.f6477e;
    }

    @Override // p168Hi.AbstractC2028t, p106Ei.InterfaceC1156n
    /* JADX INFO: renamed from: h */
    public InterfaceC1133b0 mo1225h() {
        return InterfaceC1133b0.f3439a;
    }

    @Override // p168Hi.AbstractC2027s
    public String toString() {
        return this.f6478f;
    }

    @Override // p168Hi.AbstractC2028t, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1108D mo1223d() {
        InterfaceC1150k interfaceC1150kMo1223d = super.mo1223d();
        C19981l.m26523e(interfaceC1150kMo1223d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (InterfaceC1108D) interfaceC1150kMo1223d;
    }
}
