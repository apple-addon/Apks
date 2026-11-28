package p838qj;

import dj.C18163b;
import dj.C18164c;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p106Ei.InterfaceC1138e;
import p129G.C1477b;
import p231Ki.C3369n;
import tj.InterfaceC23365h;

/* JADX INFO: renamed from: qj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22854j {

    /* JADX INFO: renamed from: c */
    public static final Set<C18163b> f76149c;

    /* JADX INFO: renamed from: a */
    public final C22856l f76150a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23365h f76151b;

    /* JADX INFO: renamed from: qj.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C18163b f76152a;

        /* JADX INFO: renamed from: b */
        public final C22852h f76153b;

        public a(C18163b classId, C22852h c22852h) {
            C19981l.m26525g(classId, "classId");
            this.f76152a = classId;
            this.f76153b = c22852h;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return C19981l.m26521c(this.f76152a, ((a) obj).f76152a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f76152a.hashCode();
        }
    }

    static {
        C18164c c18164cM24178g = C0428s.a.f1512c.m24178g();
        f76149c = C1477b.m2539m(new C18163b(c18164cM24178g.m24169b(), c18164cM24178g.f58406a.m24177f()));
    }

    public C22854j(C22856l components) {
        C19981l.m26525g(components, "components");
        this.f76150a = components;
        this.f76151b = components.f76155a.m29659f(new C3369n(this, 3));
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1138e m29161a(C18163b classId, C22852h c22852h) {
        C19981l.m26525g(classId, "classId");
        return (InterfaceC1138e) this.f76151b.invoke(new a(classId, c22852h));
    }
}
