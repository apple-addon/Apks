package Hi;

import Ei.AbstractC1083p;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import Ei.InterfaceC1081n;
import java.util.List;
import p426uj.m0;

/* JADX INFO: renamed from: Hi.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1211j extends AbstractC1220t implements Ei.f0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f6504j = {kotlin.jvm.internal.G.f62970a.g(new kotlin.jvm.internal.x(AbstractC1211j.class, "constructors", "getConstructors()Ljava/util/Collection;", 0))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.c f6505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC1083p f6506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<? extends Ei.g0> f6507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1210i f6508h;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC1211j(p408tj.c storageManager, InterfaceC1078k containingDeclaration, Fi.g gVar, p087dj.f fVar, AbstractC1083p visibilityImpl) {
        Ei.b0.a aVar = Ei.b0.f3431a;
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        kotlin.jvm.internal.l.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.g(visibilityImpl, "visibilityImpl");
        super(containingDeclaration, gVar, fVar, aVar);
        this.f6505e = storageManager;
        this.f6506f = visibilityImpl;
        storageManager.c(new C1208g(this, 0));
        this.f6508h = new C1210i(this);
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
        return m0.c(((p388sj.w) this).s0(), new Ei.G(this, 1), null);
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.l(this, d10);
    }

    public abstract List<Ei.g0> M0();

    @Override // Ei.A
    public final boolean X() {
        return false;
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final InterfaceC1075h a() {
        return this;
    }

    @Override // Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        return this.f6506f;
    }

    @Override // Ei.A
    public final boolean h0() {
        return false;
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
        return this.f6508h;
    }

    @Override // Ei.A
    public final boolean isExternal() {
        return false;
    }

    @Override // Ei.InterfaceC1076i
    public final List<Ei.g0> n() {
        List list = this.f6507g;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.l.m("declaredTypeParametersImpl");
        throw null;
    }

    @Override // Hi.AbstractC1219s
    public final String toString() {
        return "typealias " + getName().e();
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final InterfaceC1078k a() {
        return this;
    }

    @Override // Hi.AbstractC1220t
    /* JADX INFO: renamed from: L0 */
    public final InterfaceC1081n a() {
        return this;
    }
}
