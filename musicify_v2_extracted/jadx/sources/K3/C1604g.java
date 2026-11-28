package K3;

/* JADX INFO: renamed from: K3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1604g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1604g f10342d = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10345c;

    /* JADX INFO: renamed from: K3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f10346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10348c;

        public final C1604g a() {
            if (this.f10346a || !(this.f10347b || this.f10348c)) {
                return new C1604g(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }
    }

    public C1604g(a aVar) {
        this.f10343a = aVar.f10346a;
        this.f10344b = aVar.f10347b;
        this.f10345c = aVar.f10348c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1604g.class != obj.getClass()) {
            return false;
        }
        C1604g c1604g = (C1604g) obj;
        return this.f10343a == c1604g.f10343a && this.f10344b == c1604g.f10344b && this.f10345c == c1604g.f10345c;
    }

    public final int hashCode() {
        return ((this.f10343a ? 1 : 0) << 2) + ((this.f10344b ? 1 : 0) << 1) + (this.f10345c ? 1 : 0);
    }
}
