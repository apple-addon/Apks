package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends p082de.AbstractC4927f implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient p422ud.D f76770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient L4.h f76771c;

    public g(p422ud.D r3, L4.h r4) {
            r2 = this;
            r0 = 0
            r1 = 27
            r2.<init>(r0, r1)
            r2.f76770b = r3
            r2.f76771c = r4
            return
    }

    @Override // p082de.AbstractC4927f
    public final <A extends java.lang.annotation.Annotation> A P0(java.lang.Class<A> r1) {
            r0 = this;
            L4.h r0 = r0.f76771c
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            java.lang.annotation.Annotation r0 = r0.a(r1)
            return r0
    }

    public abstract java.lang.Class<?> h1();

    public java.lang.String i1() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.h1()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = "#"
            r0.append(r1)
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public abstract java.lang.reflect.Member j1();

    public abstract java.lang.Object k1(java.lang.Object r1) throws java.lang.UnsupportedOperationException, java.lang.IllegalArgumentException;

    public final boolean l1(java.lang.Class<?> r2) {
            r1 = this;
            r0 = 0
            L4.h r1 = r1.f76771c
            if (r1 != 0) goto L6
            return r0
        L6:
            java.lang.Object r1 = r1.f11578b
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 != 0) goto Ld
            return r0
        Ld:
            boolean r1 = r1.containsKey(r2)
            return r1
    }

    public final boolean m1(java.lang.Class<? extends java.lang.annotation.Annotation>[] r6) {
            r5 = this;
            L4.h r5 = r5.f76771c
            if (r5 != 0) goto L6
            r5 = 0
            return r5
        L6:
            java.lang.Object r0 = r5.f11578b
            java.util.HashMap r0 = (java.util.HashMap) r0
            r1 = 0
            if (r0 == 0) goto L22
            int r0 = r6.length
            r2 = r1
        Lf:
            if (r2 >= r0) goto L22
            java.lang.Object r3 = r5.f11578b
            java.util.HashMap r3 = (java.util.HashMap) r3
            r4 = r6[r2]
            boolean r3 = r3.containsKey(r4)
            if (r3 == 0) goto L1f
            r1 = 1
            goto L22
        L1f:
            int r2 = r2 + 1
            goto Lf
        L22:
            return r1
    }

    public abstract p082de.AbstractC4927f n1(L4.h r1);
}
