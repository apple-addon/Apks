package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Class<?>[] f76824c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f76825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Class<?>[] f76826b;

    static {
            r0 = 0
            java.lang.Class[] r0 = new java.lang.Class[r0]
            p422ud.t.f76824c = r0
            return
    }

    public t(java.lang.String r1, java.lang.Class<?>[] r2) {
            r0 = this;
            r0.<init>()
            r0.f76825a = r1
            if (r2 != 0) goto L9
            java.lang.Class<?>[] r2 = p422ud.t.f76824c
        L9:
            r0.f76826b = r2
            return
    }

    public t(java.lang.reflect.Constructor<?> r2) {
            r1 = this;
            java.lang.String r0 = ""
            java.lang.Class[] r2 = r2.getParameterTypes()
            r1.<init>(r0, r2)
            return
    }

    public t(java.lang.reflect.Method r2) {
            r1 = this;
            java.lang.String r0 = r2.getName()
            java.lang.Class[] r2 = r2.getParameterTypes()
            r1.<init>(r0, r2)
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<ud.t> r3 = p422ud.t.class
            if (r2 == r3) goto L11
            return r1
        L11:
            ud.t r7 = (p422ud.t) r7
            java.lang.String r2 = r6.f76825a
            java.lang.String r3 = r7.f76825a
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1e
            return r1
        L1e:
            java.lang.Class<?>[] r6 = r6.f76826b
            int r2 = r6.length
            java.lang.Class<?>[] r7 = r7.f76826b
            int r3 = r7.length
            if (r3 == r2) goto L27
            return r1
        L27:
            r3 = r1
        L28:
            if (r3 >= r2) goto L34
            r4 = r7[r3]
            r5 = r6[r3]
            if (r4 != r5) goto L33
            int r3 = r3 + 1
            goto L28
        L33:
            return r1
        L34:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f76825a
            int r0 = r0.hashCode()
            java.lang.Class<?>[] r1 = r1.f76826b
            int r1 = r1.length
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f76825a
            r0.append(r1)
            java.lang.String r1 = "("
            r0.append(r1)
            java.lang.Class<?>[] r2 = r2.f76826b
            int r2 = r2.length
            java.lang.String r1 = "-args)"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
