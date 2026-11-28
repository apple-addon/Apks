package p503yi;

/* JADX INFO: renamed from: yi.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6934g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p146ge.o f85737a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p146ge.o f85738b = null;

    static {
            yi.b r0 = p503yi.C6929b.f85716a
            int r1 = p503yi.C6928a.f85703a
            ge.o r1 = new ge.o
            r1.<init>(r0)
            p503yi.C6934g.f85737a = r1
            yi.c r0 = p503yi.C6930c.f85717a
            ge.o r1 = new ge.o
            r1.<init>(r0)
            p503yi.C6934g.f85738b = r1
            yi.d r0 = p503yi.C6931d.f85720a
            ge.o r1 = new ge.o
            r1.<init>(r0)
            yi.e r0 = p503yi.C6932e.f85724a
            ge.o r1 = new ge.o
            r1.<init>(r0)
            yi.f r0 = p503yi.C6933f.f85731a
            ge.o r1 = new ge.o
            r1.<init>(r0)
            return
    }

    public static final <T> p503yi.C6951y<T> a(java.lang.Class<T> r3) {
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r3, r0)
            ge.o r0 = p503yi.C6934g.f85737a
            r0.getClass()
            java.lang.Object r1 = r0.f58793b
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r2 = r1.get(r3)
            if (r2 != 0) goto L24
            java.lang.Object r0 = r0.f58792a
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r2 = r0.invoke(r3)
            java.lang.Object r3 = r1.putIfAbsent(r3, r2)
            if (r3 != 0) goto L23
            goto L24
        L23:
            r2 = r3
        L24:
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>"
            kotlin.jvm.internal.l.e(r2, r3)
            yi.y r2 = (p503yi.C6951y) r2
            return r2
    }
}
