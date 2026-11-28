package p215K2;

import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3142q0 implements InterfaceC18310e.a {

    /* JADX INFO: renamed from: a */
    public final C3142q0 f10202a;

    /* JADX INFO: renamed from: b */
    public final C3133m<?> f10203b;

    public C3142q0(C3142q0 c3142q0, C3133m<?> instance) {
        C19981l.m26525g(instance, "instance");
        this.f10202a = c3142q0;
        this.f10203b = instance;
    }

    /* JADX INFO: renamed from: d */
    public final void m4930d(C3133m c3133m) {
        if (this.f10203b == c3133m) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        C3142q0 c3142q0 = this.f10202a;
        if (c3142q0 != null) {
            c3142q0.m4930d(c3133m);
        }
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e.a
    public final InterfaceC18310e.b<?> getKey() {
        return C3140p0.f10199a;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}
