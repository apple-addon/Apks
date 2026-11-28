package I3;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z0 f7190b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.L<Integer> f7191a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Uf.L<Integer> f7192a;
    }

    static {
        a aVar = new a();
        aVar.f7192a = Uf.L.u(2, 1, 5);
        f7190b = new z0(aVar);
    }

    public z0(a aVar) {
        this.f7191a = aVar.f7192a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z0) {
            return this.f7191a.equals(((z0) obj).f7191a);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.f7191a, null, null, bool, bool, bool, bool, bool);
    }
}
