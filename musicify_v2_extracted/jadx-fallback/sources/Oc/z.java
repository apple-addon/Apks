package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z<Model> implements Oc.r<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Oc.z<?> f15008a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<Model> implements Oc.s<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Oc.z.a<?> f15009a = null;

        static {
                Oc.z$a r0 = new Oc.z$a
                r0.<init>()
                Oc.z.a.f15009a = r0
                return
        }

        @Override // Oc.s
        public final Oc.r<Model, Model> c(Oc.v r1) {
                r0 = this;
                Oc.z<?> r0 = Oc.z.f15008a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<Model> implements com.bumptech.glide.load.data.d<Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Model f15010a;

        public b(Model r1) {
                r0 = this;
                r0.<init>()
                r0.f15010a = r1
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final java.lang.Class<Model> a() {
                r0 = this;
                Model r0 = r0.f15010a
                java.lang.Class r0 = r0.getClass()
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
                r0 = this;
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
                r0 = this;
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
                r0 = this;
                Ic.a r0 = Ic.a.LOCAL
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g r1, com.bumptech.glide.load.data.d.a<? super Model> r2) {
                r0 = this;
                Model r0 = r0.f15010a
                r2.f(r0)
                return
        }
    }

    static {
            Oc.z r0 = new Oc.z
            r0.<init>()
            Oc.z.f15008a = r0
            return
    }

    @Override // Oc.r
    public final boolean a(Model r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a<Model> b(Model r1, int r2, int r3, Ic.i r4) {
            r0 = this;
            Oc.r$a r0 = new Oc.r$a
            dd.d r2 = new dd.d
            r2.<init>(r1)
            Oc.z$b r3 = new Oc.z$b
            r3.<init>(r1)
            r0.<init>(r2, r3)
            return r0
    }
}
