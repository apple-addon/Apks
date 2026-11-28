package p163Hd;

import java.util.HashMap;
import p101Ed.C1059a;
import p101Ed.C1060b;
import p101Ed.C1061c;
import p101Ed.InterfaceC1065g;
import p101Ed.InterfaceC1066h;
import p101Ed.InterfaceC1068j;

/* JADX INFO: renamed from: Hd.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1961x<T> implements InterfaceC1066h<T> {

    /* JADX INFO: renamed from: a */
    public final C1949l f6350a;

    /* JADX INFO: renamed from: b */
    public final String f6351b;

    /* JADX INFO: renamed from: c */
    public final C1061c f6352c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1065g<T, byte[]> f6353d;

    /* JADX INFO: renamed from: e */
    public final C1962y f6354e;

    public C1961x(C1949l c1949l, String str, C1061c c1061c, InterfaceC1065g interfaceC1065g, C1962y c1962y) {
        this.f6350a = c1949l;
        this.f6351b = str;
        this.f6352c = c1061c;
        this.f6353d = interfaceC1065g;
        this.f6354e = c1962y;
    }

    /* JADX INFO: renamed from: a */
    public final void m3268a(C1059a c1059a, InterfaceC1068j interfaceC1068j) {
        Integer num;
        C1949l c1949l = this.f6350a;
        String str = this.f6351b;
        InterfaceC1065g<T, byte[]> interfaceC1065g = this.f6353d;
        if (interfaceC1065g == null) {
            throw new NullPointerException("Null transformer");
        }
        C1948k c1948k = new C1948k(c1949l, str, c1059a, interfaceC1065g, this.f6352c);
        C1962y c1962y = this.f6354e;
        C1059a c1059a2 = c1948k.f6324c;
        C1949l c1949lM3266e = c1948k.f6322a.m3266e(c1059a2.f3368c);
        C1947j.a aVar = new C1947j.a();
        aVar.f6317f = new HashMap();
        aVar.f6315d = Long.valueOf(c1962y.f6356a.mo501b());
        aVar.f6316e = Long.valueOf(c1962y.f6357b.mo501b());
        String str2 = c1948k.f6323b;
        if (str2 == null) {
            throw new NullPointerException("Null transportName");
        }
        aVar.f6312a = str2;
        aVar.f6314c = new C1952o(c1948k.f6326e, c1948k.f6325d.apply(c1059a2.f3367b));
        aVar.f6313b = c1059a2.f3366a;
        C1060b c1060b = c1059a2.f3369d;
        if (c1060b != null && (num = c1060b.f3370a) != null) {
            aVar.f6318g = num;
        }
        c1059a2.getClass();
        c1962y.f6358c.mo5724a(c1949lM3266e, aVar.m3248b(), interfaceC1068j);
    }
}
