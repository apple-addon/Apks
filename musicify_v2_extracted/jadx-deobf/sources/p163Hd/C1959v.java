package p163Hd;

import java.util.Set;
import p101Ed.C1061c;
import p101Ed.InterfaceC1065g;
import p101Ed.InterfaceC1067i;

/* JADX INFO: renamed from: Hd.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1959v implements InterfaceC1067i {

    /* JADX INFO: renamed from: a */
    public final Set<C1061c> f6346a;

    /* JADX INFO: renamed from: b */
    public final C1949l f6347b;

    /* JADX INFO: renamed from: c */
    public final C1962y f6348c;

    public C1959v(Set set, C1949l c1949l, C1962y c1962y) {
        this.f6346a = set;
        this.f6347b = c1949l;
        this.f6348c = c1962y;
    }

    @Override // p101Ed.InterfaceC1067i
    /* JADX INFO: renamed from: a */
    public final C1961x mo1788a(String str, C1061c c1061c, InterfaceC1065g interfaceC1065g) {
        Set<C1061c> set = this.f6346a;
        if (set.contains(c1061c)) {
            return new C1961x(this.f6347b, str, c1061c, interfaceC1065g, this.f6348c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c1061c, set));
    }
}
