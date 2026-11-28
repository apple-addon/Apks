package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f25136a = new c(p249lj.c.BOOLEAN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f25137b = new c(p249lj.c.CHAR);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f25138c = new c(p249lj.c.BYTE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f25139d = new c(p249lj.c.SHORT);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f25140e = new c(p249lj.c.INT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f25141f = new c(p249lj.c.FLOAT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f25142g = new c(p249lj.c.LONG);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f25143h = new c(p249lj.c.DOUBLE);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends q {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final q f25144i;

        public a(q elementType) {
            kotlin.jvm.internal.l.g(elementType, "elementType");
            this.f25144i = elementType;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends q {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f25145i;

        public b(String internalName) {
            kotlin.jvm.internal.l.g(internalName, "internalName");
            this.f25145i = internalName;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends q {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final p249lj.c f25146i;

        public c(p249lj.c cVar) {
            this.f25146i = cVar;
        }
    }

    public final String toString() {
        return r.b(this);
    }
}
