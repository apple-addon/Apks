package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F5.b f5023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f5024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b.C0055b f5025c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5026b = new a("FOLD");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f5027c = new a("HINGE");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5028a;

        public a(String str) {
            this.f5028a = str;
        }

        public final String toString() {
            return this.f5028a;
        }
    }

    public c(F5.b bVar, a aVar, b.C0055b c0055b) {
        this.f5023a = bVar;
        this.f5024b = aVar;
        this.f5025c = c0055b;
        if (bVar.b() == 0 && bVar.a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (bVar.f3877a != 0 && bVar.f3878b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    @Override // G5.b
    public final b.a a() {
        F5.b bVar = this.f5023a;
        return bVar.b() > bVar.a() ? b.a.f5018c : b.a.f5017b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        c cVar = (c) obj;
        return kotlin.jvm.internal.l.c(this.f5023a, cVar.f5023a) && kotlin.jvm.internal.l.c(this.f5024b, cVar.f5024b) && kotlin.jvm.internal.l.c(this.f5025c, cVar.f5025c);
    }

    @Override // G5.b
    public final b.C0055b getState() {
        return this.f5025c;
    }

    public final int hashCode() {
        return this.f5025c.hashCode() + ((this.f5024b.hashCode() + (this.f5023a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return c.class.getSimpleName() + " { " + this.f5023a + ", type=" + this.f5024b + ", state=" + this.f5025c + " }";
    }
}
