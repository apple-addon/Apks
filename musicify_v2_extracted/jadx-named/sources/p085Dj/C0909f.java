package p085Dj;

/* JADX INFO: renamed from: Dj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0909f {

    /* JADX INFO: renamed from: a */
    public static final a f2993a = new a();

    /* JADX INFO: renamed from: Dj.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public final String toString() {
            return "NULL_VALUE";
        }
    }

    /* JADX INFO: renamed from: Dj.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Throwable f2994a;

        public b(Throwable th2) {
            this.f2994a = th2;
        }

        public final String toString() {
            return this.f2994a.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1569a(Object obj) throws Throwable {
        if (obj instanceof b) {
            throw ((b) obj).f2994a;
        }
    }
}
