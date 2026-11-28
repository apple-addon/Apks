package vj;

import Ei.D;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import java.util.Collection;
import p426uj.AbstractC6315g;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g extends AbstractC6315g {
    public abstract void d(p087dj.b bVar);

    public abstract void e(D d10);

    public abstract void f(InterfaceC1078k interfaceC1078k);

    public abstract Collection<AbstractC6333z> g(InterfaceC1072e interfaceC1072e);

    @Override // p426uj.AbstractC6315g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC6333z c(p484xj.f fVar);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f77905a = new a();

        @Override // vj.g
        public final void f(InterfaceC1078k descriptor) {
            kotlin.jvm.internal.l.g(descriptor, "descriptor");
        }

        @Override // vj.g
        public final Collection<AbstractC6333z> g(InterfaceC1072e classDescriptor) {
            kotlin.jvm.internal.l.g(classDescriptor, "classDescriptor");
            Collection<AbstractC6333z> collectionB = classDescriptor.i().b();
            kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
            return collectionB;
        }

        @Override // vj.g
        /* JADX INFO: renamed from: h */
        public final AbstractC6333z c(p484xj.f type) {
            kotlin.jvm.internal.l.g(type, "type");
            return (AbstractC6333z) type;
        }

        @Override // vj.g
        public final void d(p087dj.b bVar) {
        }

        @Override // vj.g
        public final void e(D d10) {
        }
    }
}
