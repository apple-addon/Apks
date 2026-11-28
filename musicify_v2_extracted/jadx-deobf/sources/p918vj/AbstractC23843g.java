package p918vj;

import dj.C18163b;
import java.util.Collection;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p903uj.AbstractC23577g;
import p903uj.AbstractC23607z;
import p960xj.InterfaceC25195f;

/* JADX INFO: renamed from: vj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23843g extends AbstractC23577g {
    /* JADX INFO: renamed from: d */
    public abstract void mo30238d(C18163b c18163b);

    /* JADX INFO: renamed from: e */
    public abstract void mo30239e(InterfaceC1108D interfaceC1108D);

    /* JADX INFO: renamed from: f */
    public abstract void mo30240f(InterfaceC1150k interfaceC1150k);

    /* JADX INFO: renamed from: g */
    public abstract Collection<AbstractC23607z> mo30241g(InterfaceC1138e interfaceC1138e);

    @Override // p903uj.AbstractC23577g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC23607z mo29925c(InterfaceC25195f interfaceC25195f);

    /* JADX INFO: renamed from: vj.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC23843g {

        /* JADX INFO: renamed from: a */
        public static final a f79670a = new a();

        @Override // p918vj.AbstractC23843g
        /* JADX INFO: renamed from: f */
        public final void mo30240f(InterfaceC1150k descriptor) {
            C19981l.m26525g(descriptor, "descriptor");
        }

        @Override // p918vj.AbstractC23843g
        /* JADX INFO: renamed from: g */
        public final Collection<AbstractC23607z> mo30241g(InterfaceC1138e classDescriptor) {
            C19981l.m26525g(classDescriptor, "classDescriptor");
            Collection<AbstractC23607z> collectionMo3337b = classDescriptor.mo1227i().mo3337b();
            C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
            return collectionMo3337b;
        }

        @Override // p918vj.AbstractC23843g
        /* JADX INFO: renamed from: h */
        public final AbstractC23607z mo29925c(InterfaceC25195f type) {
            C19981l.m26525g(type, "type");
            return (AbstractC23607z) type;
        }

        @Override // p918vj.AbstractC23843g
        /* JADX INFO: renamed from: d */
        public final void mo30238d(C18163b c18163b) {
        }

        @Override // p918vj.AbstractC23843g
        /* JADX INFO: renamed from: e */
        public final void mo30239e(InterfaceC1108D interfaceC1108D) {
        }
    }
}
