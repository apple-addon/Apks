package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface D {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p422ud.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ad.n f76723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ad.m f76724b;

        public a(Ad.n r1, Ad.m r2) {
                r0 = this;
                r0.<init>()
                r0.f76723a = r1
                r0.f76724b = r2
                return
        }

        @Override // p422ud.D
        public final p303od.g J(java.lang.reflect.Type r3) {
                r2 = this;
                r0 = 0
                Ad.n r1 = r2.f76723a
                Ad.m r2 = r2.f76724b
                od.g r2 = r1.b(r0, r3, r2)
                return r2
        }
    }

    p303od.g J(java.lang.reflect.Type r1);
}
