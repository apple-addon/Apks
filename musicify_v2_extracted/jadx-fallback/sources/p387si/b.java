package p387si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p387si.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final si.b.a f75701c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.ThreadLocal<java.util.Random> {
        @Override // java.lang.ThreadLocal
        public final java.util.Random initialValue() {
                r0 = this;
                java.util.Random r0 = new java.util.Random
                r0.<init>()
                return r0
        }
    }

    public b() {
            r1 = this;
            r1.<init>()
            si.b$a r0 = new si.b$a
            r0.<init>()
            r1.f75701c = r0
            return
    }

    @Override // p387si.a
    public final java.util.Random d() {
            r1 = this;
            si.b$a r1 = r1.f75701c
            java.lang.Object r1 = r1.get()
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.util.Random r1 = (java.util.Random) r1
            return r1
    }
}
