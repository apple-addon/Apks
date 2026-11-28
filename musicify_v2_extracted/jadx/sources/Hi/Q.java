package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6420a = a.f6421a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f6421a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Ei.C f6422b = new Ei.C("PackageViewDescriptorFactory", 0);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f6423b = new b();

        @Override // Hi.Q
        public final H a(N module, p087dj.c fqName, p408tj.c storageManager) {
            kotlin.jvm.internal.l.g(module, "module");
            kotlin.jvm.internal.l.g(fqName, "fqName");
            kotlin.jvm.internal.l.g(storageManager, "storageManager");
            return new H(module, fqName, storageManager);
        }
    }

    H a(N n10, p087dj.c cVar, p408tj.c cVar2);
}
