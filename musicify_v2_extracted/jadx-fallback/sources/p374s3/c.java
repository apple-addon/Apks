package p374s3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f75179a;

    public c() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f75179a = r0
            return
    }

    public final <T extends androidx.lifecycle.b0> void a(p445vi.d<T> r2, p308oi.l<? super p374s3.a, ? extends T> r3) {
            r1 = this;
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r1 = r1.f75179a
            boolean r0 = r1.containsKey(r2)
            if (r0 != 0) goto L16
            s3.e r0 = new s3.e
            r0.<init>(r2, r3)
            r1.put(r2, r0)
            return
        L16:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "A `initializer` with the same `clazz` has already been added: "
            r1.<init>(r3)
            java.lang.String r2 = r2.h()
            r1.append(r2)
            r2 = 46
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public final p374s3.b b() {
            r2 = this;
            java.util.LinkedHashMap r2 = r2.f75179a
            java.util.Collection r2 = r2.values()
            java.lang.String r0 = "initializers"
            kotlin.jvm.internal.l.g(r2, r0)
            s3.b r0 = new s3.b
            r1 = 0
            s3.e[] r1 = new p374s3.e[r1]
            java.lang.Object[] r2 = r2.toArray(r1)
            s3.e[] r2 = (p374s3.e[]) r2
            int r1 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r1)
            s3.e[] r2 = (p374s3.e[]) r2
            r0.<init>(r2)
            return r0
    }
}
