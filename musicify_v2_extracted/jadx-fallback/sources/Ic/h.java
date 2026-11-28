package Ic;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ic.h.a f7589e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f7590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.h.b<T> f7591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f7592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile byte[] f7593d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Ic.h.b<java.lang.Object> {
        @Override // Ic.h.b
        public final void a(byte[] r1, java.lang.Object r2, java.security.MessageDigest r3) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        void a(byte[] r1, T r2, java.security.MessageDigest r3);
    }

    static {
            Ic.h$a r0 = new Ic.h$a
            r0.<init>()
            Ic.h.f7589e = r0
            return
    }

    public h(java.lang.String r2, T r3, Ic.h.b<T> r4) {
            r1 = this;
            r1.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L10
            r1.f7592c = r2
            r1.f7590a = r3
            r1.f7591b = r4
            return
        L10:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Must not be null or empty"
            r1.<init>(r2)
            throw r1
    }

    public static Ic.h a(java.lang.Object r2, java.lang.String r3) {
            Ic.h r0 = new Ic.h
            Ic.h$a r1 = Ic.h.f7589e
            r0.<init>(r3, r2, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ic.h
            if (r0 == 0) goto Lf
            Ic.h r2 = (Ic.h) r2
            java.lang.String r1 = r1.f7592c
            java.lang.String r2 = r2.f7592c
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f7592c
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Option{key='"
            r0.<init>(r1)
            java.lang.String r2 = r2.f7592c
            java.lang.String r1 = "'}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
