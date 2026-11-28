package p938wj;

import bi.C10085x;
import bi.C10087z;
import dj.C18167f;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p127Fi.InterfaceC1441g;
import p129G.C1477b;
import p150H.C1787a;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p782nj.C20889d;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: wj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C24719g implements InterfaceC20897l {

    /* JADX INFO: renamed from: b */
    public final String f84194b;

    public C24719g(EnumC24720h kind, String... formatParams) {
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(formatParams, "formatParams");
        String strM30711a = kind.m30711a();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f84194b = String.format(strM30711a, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: a */
    public Set<C18167f> mo3364a() {
        return C10087z.f36821a;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: c */
    public Set<C18167f> mo3366c() {
        return C10087z.f36821a;
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        return C10085x.f36819a;
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public Set<C18167f> mo3319e() {
        return C10087z.f36821a;
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return new C24713a(C18167f.m24184q(String.format(EnumC24714b.ERROR_CLASS.m30708a(), Arrays.copyOf(new Object[]{name}, 1))));
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set mo3367f(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        C24713a containingDeclaration = C24724l.f84207c;
        C19981l.m26525g(containingDeclaration, "containingDeclaration");
        C24715c c24715c = new C24715c(containingDeclaration, null, InterfaceC1441g.a.f4468a, C18167f.m24184q(EnumC24714b.ERROR_FUNCTION.m30708a()), InterfaceC1132b.a.DECLARATION, InterfaceC1133b0.f3439a);
        C10085x c10085x = C10085x.f36819a;
        c24715c.mo3278Q0(null, null, c10085x, c10085x, c10085x, C24724l.m30716c(EnumC24723k.RETURN_TYPE_FOR_FUNCTION, new String[0]), EnumC1106B.OPEN, C1162q.f3464e);
        return C1477b.m2539m(c24715c);
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return C24724l.f84210f;
    }

    public String toString() {
        return C1787a.m3020f(new StringBuilder("ErrorScope{"), this.f84194b, '}');
    }
}
