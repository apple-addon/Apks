package p708j6;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: j6.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19321g {

    /* JADX INFO: renamed from: c */
    public static final C19321g f61795c;

    /* JADX INFO: renamed from: a */
    public final AbstractC19315a f61796a;

    /* JADX INFO: renamed from: b */
    public final AbstractC19315a f61797b;

    static {
        AbstractC19315a.b bVar = AbstractC19315a.b.f61791a;
        f61795c = new C19321g(bVar, bVar);
    }

    public C19321g(AbstractC19315a abstractC19315a, AbstractC19315a abstractC19315a2) {
        this.f61796a = abstractC19315a;
        this.f61797b = abstractC19315a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19321g)) {
            return false;
        }
        C19321g c19321g = (C19321g) obj;
        return C19981l.m26521c(this.f61796a, c19321g.f61796a) && C19981l.m26521c(this.f61797b, c19321g.f61797b);
    }

    public final int hashCode() {
        return this.f61797b.hashCode() + (this.f61796a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.f61796a + ", height=" + this.f61797b + ')';
    }
}
