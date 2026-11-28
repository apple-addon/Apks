package p216K3;

/* JADX INFO: renamed from: K3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3182g {

    /* JADX INFO: renamed from: d */
    public static final C3182g f10461d = new a().m5026a();

    /* JADX INFO: renamed from: a */
    public final boolean f10462a;

    /* JADX INFO: renamed from: b */
    public final boolean f10463b;

    /* JADX INFO: renamed from: c */
    public final boolean f10464c;

    /* JADX INFO: renamed from: K3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public boolean f10465a;

        /* JADX INFO: renamed from: b */
        public boolean f10466b;

        /* JADX INFO: renamed from: c */
        public boolean f10467c;

        /* JADX INFO: renamed from: a */
        public final C3182g m5026a() {
            if (this.f10465a || !(this.f10466b || this.f10467c)) {
                return new C3182g(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }
    }

    public C3182g(a aVar) {
        this.f10462a = aVar.f10465a;
        this.f10463b = aVar.f10466b;
        this.f10464c = aVar.f10467c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3182g.class != obj.getClass()) {
            return false;
        }
        C3182g c3182g = (C3182g) obj;
        return this.f10462a == c3182g.f10462a && this.f10463b == c3182g.f10463b && this.f10464c == c3182g.f10464c;
    }

    public final int hashCode() {
        return ((this.f10462a ? 1 : 0) << 2) + ((this.f10463b ? 1 : 0) << 1) + (this.f10464c ? 1 : 0);
    }
}
