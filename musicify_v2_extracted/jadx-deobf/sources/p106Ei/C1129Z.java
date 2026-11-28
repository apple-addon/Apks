package p106Ei;

import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19993x;
import p067D1.C0767v;
import p168Hi.AbstractC2008d;
import p738kj.C19955d;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;
import p918vj.AbstractC23843g;
import tj.C23360c;
import tj.InterfaceC23366i;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Ei.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1129Z<T extends InterfaceC20897l> {

    /* JADX INFO: renamed from: a */
    public final AbstractC2008d f3435a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<AbstractC23843g, T> f3436b;

    /* JADX INFO: renamed from: c */
    public final AbstractC23843g f3437c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23366i f3438d;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f3434f = {C19965G.f64588a.mo26499g(new C19993x(C1129Z.class, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: e */
    public static final a f3433e = new a();

    /* JADX INFO: renamed from: Ei.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C1129Z() {
        throw null;
    }

    public C1129Z(AbstractC2008d abstractC2008d, C23360c c23360c, InterfaceC21233l interfaceC21233l, AbstractC23843g abstractC23843g) {
        this.f3435a = abstractC2008d;
        this.f3436b = interfaceC21233l;
        this.f3437c = abstractC23843g;
        C1128Y c1128y = new C1128Y(this, 0);
        c23360c.getClass();
        this.f3438d = new C23360c.h(c23360c, c1128y);
    }

    /* JADX INFO: renamed from: a */
    public final T m1851a(AbstractC23843g kotlinTypeRefiner) {
        C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlinTypeRefiner.mo30239e(C19955d.m26456j(this.f3435a));
        return (T) C0767v.m1395f(this.f3438d, f3434f[0]);
    }
}
