package p174I3;

import java.util.Objects;
import p434Uf.AbstractC6772L;

/* JADX INFO: renamed from: I3.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2257z0 {

    /* JADX INFO: renamed from: b */
    public static final C2257z0 f7264b;

    /* JADX INFO: renamed from: a */
    public final AbstractC6772L<Integer> f7265a;

    /* JADX INFO: renamed from: I3.z0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public AbstractC6772L<Integer> f7266a;
    }

    static {
        a aVar = new a();
        aVar.f7266a = AbstractC6772L.m9152u(2, 1, 5);
        f7264b = new C2257z0(aVar);
    }

    public C2257z0(a aVar) {
        this.f7265a = aVar.f7266a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2257z0) {
            return this.f7265a.equals(((C2257z0) obj).f7265a);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.f7265a, null, null, bool, bool, bool, bool, bool);
    }
}
