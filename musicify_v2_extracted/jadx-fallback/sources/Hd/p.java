package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@com.google.auto.value.AutoValue
public abstract class p {

    /* JADX INFO: compiled from: MusicApp */
    @com.google.auto.value.AutoValue.Builder
    public static abstract class a {
        public final void a(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                Hd.j$a r0 = (Hd.j.a) r0
                java.util.HashMap r0 = r0.f6263f
                if (r0 == 0) goto La
                r0.put(r1, r2)
                return
            La:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Property \"autoMetadata\" has not been set"
                r0.<init>(r1)
                throw r0
        }
    }

    public p() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String a(java.lang.String r1) {
            r0 = this;
            java.util.Map r0 = r0.b()
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Le
            java.lang.String r0 = ""
        Le:
            return r0
    }

    public abstract java.util.Map<java.lang.String, java.lang.String> b();

    public abstract java.lang.Integer c();

    public abstract Hd.o d();

    public abstract long e();

    public abstract byte[] f();

    public abstract byte[] g();

    public final int h(java.lang.String r1) {
            r0 = this;
            java.util.Map r0 = r0.b()
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Le
            r0 = 0
            return r0
        Le:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = r0.intValue()
            return r0
    }

    public abstract java.lang.Integer i();

    public abstract java.lang.String j();

    public abstract java.lang.String k();

    public abstract long l();

    public final Hd.j.a m() {
            r3 = this;
            Hd.j$a r0 = new Hd.j$a
            r0.<init>()
            java.lang.String r1 = r3.k()
            if (r1 == 0) goto L5b
            r0.f6258a = r1
            java.lang.Integer r1 = r3.c()
            r0.f6259b = r1
            java.lang.Integer r1 = r3.i()
            r0.f6264g = r1
            java.lang.String r1 = r3.j()
            r0.f6265h = r1
            byte[] r1 = r3.f()
            r0.f6266i = r1
            byte[] r1 = r3.g()
            r0.f6267j = r1
            Hd.o r1 = r3.d()
            if (r1 == 0) goto L53
            r0.f6260c = r1
            long r1 = r3.e()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.f6261d = r1
            long r1 = r3.l()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.f6262e = r1
            java.util.HashMap r1 = new java.util.HashMap
            java.util.Map r3 = r3.b()
            r1.<init>(r3)
            r0.f6263f = r1
            return r0
        L53:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r0 = "Null encodedPayload"
            r3.<init>(r0)
            throw r3
        L5b:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r0 = "Null transportName"
            r3.<init>(r0)
            throw r3
    }
}
