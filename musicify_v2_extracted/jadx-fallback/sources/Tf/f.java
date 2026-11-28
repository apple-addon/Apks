package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f21487a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Tf.f f21488a;

        public a(Tf.f r1) {
                r0 = this;
                r0.<init>()
                r0.f21488a = r1
                return
        }

        public final void a(java.lang.StringBuilder r4, java.util.Iterator r5) throws java.io.IOException {
                r3 = this;
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L54
                java.lang.Object r0 = r5.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                Tf.f r3 = r3.f21488a
                java.lang.CharSequence r1 = Tf.f.b(r1)
                r4.append(r1)
                java.lang.String r1 = "="
                r4.append(r1)
                java.lang.Object r0 = r0.getValue()
                java.lang.CharSequence r0 = Tf.f.b(r0)
                r4.append(r0)
            L29:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L54
                java.lang.String r0 = r3.f21487a
                r4.append(r0)
                java.lang.Object r0 = r5.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r2 = r0.getKey()
                java.lang.CharSequence r2 = Tf.f.b(r2)
                r4.append(r2)
                r4.append(r1)
                java.lang.Object r0 = r0.getValue()
                java.lang.CharSequence r0 = Tf.f.b(r0)
                r4.append(r0)
                goto L29
            L54:
                return
        }
    }

    public f(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r0.f21487a = r1
            return
    }

    public static java.lang.CharSequence b(java.lang.Object r1) {
            java.util.Objects.requireNonNull(r1)
            boolean r0 = r1 instanceof java.lang.CharSequence
            if (r0 == 0) goto La
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            return r1
        La:
            java.lang.String r1 = r1.toString()
            return r1
    }

    public final void a(java.lang.StringBuilder r2, java.util.Iterator r3) {
            r1 = this;
            boolean r0 = r3.hasNext()     // Catch: java.io.IOException -> L29
            if (r0 == 0) goto L28
            java.lang.Object r0 = r3.next()     // Catch: java.io.IOException -> L29
            java.lang.CharSequence r0 = b(r0)     // Catch: java.io.IOException -> L29
            r2.append(r0)     // Catch: java.io.IOException -> L29
        L11:
            boolean r0 = r3.hasNext()     // Catch: java.io.IOException -> L29
            if (r0 == 0) goto L28
            java.lang.String r0 = r1.f21487a     // Catch: java.io.IOException -> L29
            r2.append(r0)     // Catch: java.io.IOException -> L29
            java.lang.Object r0 = r3.next()     // Catch: java.io.IOException -> L29
            java.lang.CharSequence r0 = b(r0)     // Catch: java.io.IOException -> L29
            r2.append(r0)     // Catch: java.io.IOException -> L29
            goto L11
        L28:
            return
        L29:
            r1 = move-exception
            java.lang.AssertionError r2 = new java.lang.AssertionError
            r2.<init>(r1)
            throw r2
    }
}
