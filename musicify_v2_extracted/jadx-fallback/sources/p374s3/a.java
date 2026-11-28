package p374s3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f75176a;

    /* JADX INFO: renamed from: s3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0822a extends p374s3.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p374s3.a.C0822a f75177b = null;

        static {
                s3.a$a r0 = new s3.a$a
                r0.<init>()
                p374s3.a.C0822a.f75177b = r0
                return
        }

        @Override // p374s3.a
        public final <T> T a(s3.a.b<T> r1) {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
    }

    public a() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f75176a = r0
            return
    }

    public abstract <T> T a(s3.a.b<T> r1);

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p374s3.a
            if (r0 == 0) goto L12
            java.util.LinkedHashMap r1 = r1.f75176a
            s3.a r2 = (p374s3.a) r2
            java.util.LinkedHashMap r2 = r2.f75176a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f75176a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CreationExtras(extras="
            r0.<init>(r1)
            java.util.LinkedHashMap r2 = r2.f75176a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
