package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f58944a;

    public z() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f58944a = r0
            return
    }

    public final gk.y a() {
            r1 = this;
            gk.y r0 = new gk.y
            java.util.LinkedHashMap r1 = r1.f58944a
            r0.<init>(r1)
            return r0
    }

    public final gk.l b(gk.l r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r1 = r1.f58944a
            java.lang.Object r1 = r1.put(r3, r2)
            gk.l r1 = (gk.l) r1
            return r1
    }
}
