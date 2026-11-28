package Rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rh.f.a f18301a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        @Override // java.lang.Throwable
        public final java.lang.Throwable fillInStackTrace() {
                r0 = this;
                return r0
        }
    }

    static {
            Rh.f$a r0 = new Rh.f$a
            java.lang.String r1 = "No further exceptions"
            r0.<init>(r1)
            Rh.f.f18301a = r0
            return
    }

    public static java.lang.NullPointerException a(java.lang.String r2) {
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = " Null values are generally not allowed in 3.x operators and sources."
            java.lang.String r2 = r2.concat(r1)
            r0.<init>(r2)
            return r0
    }

    public static void b(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = a(r1)
            throw r0
    }

    public static java.lang.RuntimeException c(java.lang.Throwable r1) {
            boolean r0 = r1 instanceof java.lang.Error
            if (r0 != 0) goto L11
            boolean r0 = r1 instanceof java.lang.RuntimeException
            if (r0 == 0) goto Lb
            java.lang.RuntimeException r1 = (java.lang.RuntimeException) r1
            return r1
        Lb:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            return r0
        L11:
            java.lang.Error r1 = (java.lang.Error) r1
            throw r1
    }
}
