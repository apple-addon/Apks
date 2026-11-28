package Wi;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25152a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static x a(p065cj.d dVar) {
            if (dVar instanceof cj.d.b) {
                cj.d.b bVar = (cj.d.b) dVar;
                String name = bVar.f37351a;
                kotlin.jvm.internal.l.g(name, "name");
                String desc = bVar.f37352b;
                kotlin.jvm.internal.l.g(desc, "desc");
                return new x(name.concat(desc));
            }
            if (!(dVar instanceof cj.d.a)) {
                throw new p020ai.n();
            }
            cj.d.a aVar = (cj.d.a) dVar;
            String name2 = aVar.f37349a;
            kotlin.jvm.internal.l.g(name2, "name");
            String desc2 = aVar.f37350b;
            kotlin.jvm.internal.l.g(desc2, "desc");
            return new x(name2 + '#' + desc2);
        }
    }

    public x(String str) {
        this.f25152a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && kotlin.jvm.internal.l.c(this.f25152a, ((x) obj).f25152a);
    }

    public final int hashCode() {
        return this.f25152a.hashCode();
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("MemberSignature(signature="), this.f25152a, ')');
    }
}
