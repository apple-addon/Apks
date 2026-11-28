package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z<Model> implements r<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z<?> f15008a = new z<>();

    /* JADX INFO: compiled from: MusicApp */
    public static class a<Model> implements s<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<?> f15009a = new a<>();

        @Override // Oc.s
        public final r<Model, Model> c(v vVar) {
            return z.f15008a;
        }
    }

    @Override // Oc.r
    public final boolean a(Model model) {
        return true;
    }

    @Override // Oc.r
    public final r.a<Model> b(Model model, int i10, int i11, Ic.i iVar) {
        return new r.a<>(new p081dd.d(model), new b(model));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<Model> implements com.bumptech.glide.load.data.d<Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Model f15010a;

        public b(Model model) {
            this.f15010a = model;
        }

        @Override // com.bumptech.glide.load.data.d
        public final Class<Model> a() {
            return (Class<Model>) this.f15010a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
            return Ic.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d.a<? super Model> aVar) {
            aVar.f(this.f15010a);
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
        }
    }
}
