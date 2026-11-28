package p440vd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77663a = null;

        static {
                hd.A$a[] r0 = hd.A.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                vd.d.a.f77663a = r0
                hd.A$a r1 = hd.A.a.EXISTING_PROPERTY     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = vd.d.a.f77663a     // Catch: java.lang.NoSuchFieldError -> L1d
                hd.A$a r1 = hd.A.a.EXTERNAL_PROPERTY     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = vd.d.a.f77663a     // Catch: java.lang.NoSuchFieldError -> L28
                hd.A$a r1 = hd.A.a.PROPERTY     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = vd.d.a.f77663a     // Catch: java.lang.NoSuchFieldError -> L33
                hd.A$a r1 = hd.A.a.WRAPPER_ARRAY     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = vd.d.a.f77663a     // Catch: java.lang.NoSuchFieldError -> L3e
                hd.A$a r1 = hd.A.a.WRAPPER_OBJECT     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                return
        }
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract p440vd.d a(p303od.c r1);

    public abstract java.lang.String b();

    public abstract hd.A.a c();

    public final p264md.a d(java.lang.Object r2, com.fasterxml.jackson.core.k r3) {
            r1 = this;
            md.a r0 = new md.a
            r0.<init>(r2, r3)
            int[] r2 = vd.d.a.f77663a
            hd.A$a r3 = r1.c()
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto L4a
            r3 = 2
            if (r2 == r3) goto L3f
            r3 = 3
            if (r2 == r3) goto L34
            r1 = 4
            if (r2 == r1) goto L2f
            r1 = 5
            if (r2 != r1) goto L25
            md.a$a r1 = p264md.a.EnumC0774a.WRAPPER_OBJECT
            r0.f65463e = r1
            return r0
        L25:
            int r1 = p282nd.j.f65896a
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Internal error: this code path should never get executed"
            r1.<init>(r2)
            throw r1
        L2f:
            md.a$a r1 = p264md.a.EnumC0774a.WRAPPER_ARRAY
            r0.f65463e = r1
            return r0
        L34:
            md.a$a r2 = p264md.a.EnumC0774a.METADATA_PROPERTY
            r0.f65463e = r2
            java.lang.String r1 = r1.b()
            r0.f65462d = r1
            return r0
        L3f:
            md.a$a r2 = p264md.a.EnumC0774a.PARENT_PROPERTY
            r0.f65463e = r2
            java.lang.String r1 = r1.b()
            r0.f65462d = r1
            return r0
        L4a:
            md.a$a r2 = p264md.a.EnumC0774a.PAYLOAD_PROPERTY
            r0.f65463e = r2
            java.lang.String r1 = r1.b()
            r0.f65462d = r1
            return r0
    }

    public abstract p264md.a e(com.fasterxml.jackson.core.f r1, p264md.a r2) throws java.io.IOException;

    public abstract p264md.a f(com.fasterxml.jackson.core.f r1, p264md.a r2) throws java.io.IOException;
}
