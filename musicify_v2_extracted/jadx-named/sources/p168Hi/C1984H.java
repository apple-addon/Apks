package p168Hi;

import dj.C18164c;
import dj.C18165d;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p067D1.C0767v;
import p106Ei.C1128Y;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1120P;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p127Fi.InterfaceC1441g;
import p155H4.C1893a;
import p782nj.C20895j;
import p782nj.InterfaceC20897l;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Hi.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1984H extends AbstractC2027s implements InterfaceC1120P {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f6444h;

    /* JADX INFO: renamed from: c */
    public final C1990N f6445c;

    /* JADX INFO: renamed from: d */
    public final C18164c f6446d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC23366i f6447e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC23366i f6448f;

    /* JADX INFO: renamed from: g */
    public final C20895j f6449g;

    static {
        C19993x c19993x = new C19993x(C1984H.class, "fragments", "getFragments()Ljava/util/List;", 0);
        C19966H c19966h = C19965G.f64588a;
        f6444h = new InterfaceC23823l[]{c19966h.mo26499g(c19993x), C1893a.m3195c(C1984H.class, "empty", "getEmpty()Z", 0, c19966h)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1984H(C1990N module, C18164c fqName, C23360c storageManager) {
        C19981l.m26525g(module, "module");
        C19981l.m26525g(fqName, "fqName");
        C19981l.m26525g(storageManager, "storageManager");
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        C18165d c18165d = fqName.f58406a;
        super(c25963a, c18165d.m24175c() ? C18165d.f58408e : c18165d.m24177f());
        this.f6445c = module;
        this.f6446d = fqName;
        this.f6447e = new C23360c.h(storageManager, new C1128Y(this, 1));
        this.f6448f = new C23360c.h(storageManager, new C1982F(this));
        this.f6449g = new C20895j(storageManager, new C1983G(this, 0));
    }

    @Override // p106Ei.InterfaceC1120P
    /* JADX INFO: renamed from: A0 */
    public final C1990N mo1837A0() {
        return this.f6445c;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1894f(this, d10);
    }

    @Override // p106Ei.InterfaceC1120P
    /* JADX INFO: renamed from: c */
    public final C18164c mo1838c() {
        return this.f6446d;
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        C18164c c18164c = this.f6446d;
        if (c18164c.f58406a.m24175c()) {
            return null;
        }
        return this.f6445c.mo1817o0(c18164c.m24169b());
    }

    public final boolean equals(Object obj) {
        InterfaceC1120P interfaceC1120P = obj instanceof InterfaceC1120P ? (InterfaceC1120P) obj : null;
        if (interfaceC1120P == null) {
            return false;
        }
        if (C19981l.m26521c(this.f6446d, interfaceC1120P.mo1838c())) {
            return C19981l.m26521c(this.f6445c, interfaceC1120P.mo1837A0());
        }
        return false;
    }

    @Override // p106Ei.InterfaceC1120P
    /* JADX INFO: renamed from: f0 */
    public final List<InterfaceC1113I> mo1839f0() {
        return (List) C0767v.m1395f(this.f6447e, f6444h[0]);
    }

    public final int hashCode() {
        return this.f6446d.hashCode() + (this.f6445c.hashCode() * 31);
    }

    @Override // p106Ei.InterfaceC1120P
    public final boolean isEmpty() {
        return ((Boolean) C0767v.m1395f(this.f6448f, f6444h[1])).booleanValue();
    }

    @Override // p106Ei.InterfaceC1120P
    /* JADX INFO: renamed from: l */
    public final InterfaceC20897l mo1840l() {
        return this.f6449g;
    }
}
