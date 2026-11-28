package ik;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f59927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f59928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f59929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashMap f59930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap f59931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f59932f;

    public e() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f59927a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f59928b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f59929c = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f59930d = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f59931e = r0
            return
    }

    public static void c(ik.e r2, p445vi.d r3, ik.a r4) {
            r2.getClass()
            java.lang.String r0 = "forClass"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.HashMap r0 = r2.f59927a
            java.lang.Object r1 = r0.get(r3)
            ik.a r1 = (ik.a) r1
            if (r1 == 0) goto L32
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L19
            goto L32
        L19:
            ik.d r2 = new ik.d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Contextual serializer or serializer provider for "
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r3 = " already registered in this module"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3)
            throw r2
        L32:
            r0.put(r3, r4)
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.Class r3 = p287ni.a.h(r3)
            boolean r3 = r3.isInterface()
            if (r3 == 0) goto L47
            r3 = 1
            r2.f59932f = r3
        L47:
            return
    }

    public final ik.c a() {
            r7 = this;
            ik.c r0 = new ik.c
            java.util.HashMap r1 = r7.f59927a
            java.util.HashMap r2 = r7.f59928b
            java.util.HashMap r3 = r7.f59929c
            java.util.HashMap r4 = r7.f59930d
            java.util.HashMap r5 = r7.f59931e
            boolean r6 = r7.f59932f
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final <T> void b(p445vi.d<T> r2, p044bk.c<T> r3) {
            r1 = this;
            java.lang.String r0 = "kClass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r3, r0)
            ik.a$a r0 = new ik.a$a
            r0.<init>(r3)
            c(r1, r2, r0)
            return
    }
}
