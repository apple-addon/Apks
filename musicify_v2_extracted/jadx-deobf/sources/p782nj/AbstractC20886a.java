package p782nj;

import dj.C18167f;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: nj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20886a implements InterfaceC20897l {
    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: a */
    public final Set<C18167f> mo3364a() {
        return mo27457i().mo3364a();
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return mo27457i().mo3365b(name, location);
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: c */
    public final Set<C18167f> mo3366c() {
        return mo27457i().mo3366c();
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        return mo27457i().mo3318d(kindFilter, interfaceC21233l);
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: e */
    public final Set<C18167f> mo3319e() {
        return mo27457i().mo3319e();
    }

    @Override // p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public Collection<InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return mo27457i().mo3367f(name, location);
    }

    @Override // p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return mo27457i().mo8065g(name, location);
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC20897l m27456h() {
        if (!(mo27457i() instanceof AbstractC20886a)) {
            return mo27457i();
        }
        InterfaceC20897l interfaceC20897lMo27457i = mo27457i();
        C19981l.m26523e(interfaceC20897lMo27457i, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((AbstractC20886a) interfaceC20897lMo27457i).m27456h();
    }

    /* JADX INFO: renamed from: i */
    public abstract InterfaceC20897l mo27457i();
}
