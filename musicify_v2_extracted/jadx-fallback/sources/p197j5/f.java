package p197j5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f60195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.AbstractSet f60196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Set<java.lang.String> f60197c;

    public f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public f(java.util.AbstractSet r2, java.util.Set r3) {
            r1 = this;
            java.lang.String r0 = "columns"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.lang.String r0 = "emoji_fts"
            r1.f60195a = r0
            r1.f60196b = r2
            r1.f60197c = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r3 instanceof p197j5.f
            if (r0 != 0) goto L9
            goto L20
        L9:
            j5.f r3 = (p197j5.f) r3
            java.lang.String r0 = r3.f60195a
            java.lang.String r1 = r2.f60195a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L16
            goto L20
        L16:
            java.util.AbstractSet r0 = r2.f60196b
            java.util.AbstractSet r1 = r3.f60196b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L22
        L20:
            r2 = 0
            return r2
        L22:
            java.util.Set<java.lang.String> r2 = r2.f60197c
            java.util.Set<java.lang.String> r3 = r3.f60197c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f60195a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.util.AbstractSet r1 = r2.f60196b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.Set<java.lang.String> r2 = r2.f60197c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\n            |FtsTableInfo {\n            |   name = '"
            r0.<init>(r1)
            java.lang.String r1 = r2.f60195a
            r0.append(r1)
            java.lang.String r1 = "',\n            |   columns = {"
            r0.append(r1)
            java.util.AbstractSet r1 = r2.f60196b
            java.util.List r1 = p042bi.v.D0(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            java.lang.String r1 = p197j5.m.b(r1)
            r0.append(r1)
            java.lang.String r1 = "\n            |   options = {"
            r0.append(r1)
            java.util.Set<java.lang.String> r2 = r2.f60197c
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r2 = p042bi.v.D0(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            java.lang.String r2 = p197j5.m.b(r2)
            r0.append(r2)
            java.lang.String r2 = "\n            |}\n        "
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r2 = Gj.s.m(r2)
            return r2
    }
}
