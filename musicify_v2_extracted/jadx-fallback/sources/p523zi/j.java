package p523zi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j implements p523zi.h<java.lang.reflect.Method> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Method f87562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<java.lang.reflect.Type> f87563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Class f87564c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p523zi.j implements p523zi.g {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.Object f87565d;

        public a(java.lang.reflect.Method r2, java.lang.Object r3) {
                r1 = this;
                bi.x r0 = p042bi.x.f36258a
                r1.<init>(r2, r0)
                r1.f87565d = r3
                return
        }

        @Override // p523zi.h
        public final java.lang.Object call(java.lang.Object[] r2) {
                r1 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r2, r0)
                zi.h.a.a(r1, r2)
                int r0 = r2.length
                java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
                java.lang.reflect.Method r0 = r1.f87562a
                java.lang.Object r1 = r1.f87565d
                java.lang.Object r1 = r0.invoke(r1, r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p523zi.j {
        @Override // p523zi.h
        public final java.lang.Object call(java.lang.Object[] r5) {
                r4 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r5, r0)
                zi.h.a.a(r4, r5)
                r0 = 0
                r1 = r5[r0]
                int r2 = r5.length
                r3 = 1
                if (r2 > r3) goto L12
                java.lang.Object[] r5 = new java.lang.Object[r0]
                goto L17
            L12:
                int r0 = r5.length
                java.lang.Object[] r5 = p242la.C5335f0.n(r5, r3, r0)
            L17:
                int r0 = r5.length
                java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r0)
                java.lang.reflect.Method r4 = r4.f87562a
                java.lang.Object r4 = r4.invoke(r1, r5)
                return r4
        }
    }

    public j(java.lang.reflect.Method r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f87562a = r1
            r0.f87563b = r2
            java.lang.Class r1 = r1.getReturnType()
            java.lang.String r2 = "getReturnType(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.f87564c = r1
            return
    }

    @Override // p523zi.h
    public final /* bridge */ /* synthetic */ java.lang.reflect.Member a() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p523zi.h
    public final java.util.List<java.lang.reflect.Type> b() {
            r0 = this;
            java.util.List<java.lang.reflect.Type> r0 = r0.f87563b
            return r0
    }

    @Override // p523zi.h
    public final boolean c() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p523zi.h
    public final java.lang.reflect.Type getReturnType() {
            r0 = this;
            java.lang.Class r0 = r0.f87564c
            return r0
    }
}
