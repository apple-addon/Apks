package p476Wi;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p583cj.AbstractC10370d;

/* JADX INFO: renamed from: Wi.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7510x {

    /* JADX INFO: renamed from: a */
    public final String f25489a;

    /* JADX INFO: renamed from: Wi.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C7510x m9960a(AbstractC10370d abstractC10370d) {
            if (abstractC10370d instanceof AbstractC10370d.b) {
                AbstractC10370d.b bVar = (AbstractC10370d.b) abstractC10370d;
                String name = bVar.f37934a;
                C19981l.m26525g(name, "name");
                String desc = bVar.f37935b;
                C19981l.m26525g(desc, "desc");
                return new C7510x(name.concat(desc));
            }
            if (!(abstractC10370d instanceof AbstractC10370d.a)) {
                throw new C8537n();
            }
            AbstractC10370d.a aVar = (AbstractC10370d.a) abstractC10370d;
            String name2 = aVar.f37932a;
            C19981l.m26525g(name2, "name");
            String desc2 = aVar.f37933b;
            C19981l.m26525g(desc2, "desc");
            return new C7510x(name2 + '#' + desc2);
        }
    }

    public C7510x(String str) {
        this.f25489a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7510x) && C19981l.m26521c(this.f25489a, ((C7510x) obj).f25489a);
    }

    public final int hashCode() {
        return this.f25489a.hashCode();
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("MemberSignature(signature="), this.f25489a, ')');
    }
}
