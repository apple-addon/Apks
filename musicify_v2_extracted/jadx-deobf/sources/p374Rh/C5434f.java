package p374Rh;

/* JADX INFO: renamed from: Rh.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5434f {

    /* JADX INFO: renamed from: a */
    public static final a f18538a = new a("No further exceptions");

    /* JADX INFO: renamed from: a */
    public static NullPointerException m8060a(String str) {
        return new NullPointerException(str.concat(" Null values are generally not allowed in 3.x operators and sources."));
    }

    /* JADX INFO: renamed from: b */
    public static void m8061b(Object obj, String str) {
        if (obj == null) {
            throw m8060a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static RuntimeException m8062c(Throwable th2) {
        if (th2 instanceof Error) {
            throw ((Error) th2);
        }
        return th2 instanceof RuntimeException ? (RuntimeException) th2 : new RuntimeException(th2);
    }

    /* JADX INFO: renamed from: Rh.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }
}
