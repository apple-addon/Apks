package ik;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: ik.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0712a extends ik.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p044bk.c<?> f59917a;

        public C0712a(p044bk.c<?> r2) {
                r1 = this;
                java.lang.String r0 = "serializer"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f59917a = r2
                return
        }

        @Override // ik.a
        public final p044bk.c<?> a(java.util.List<? extends p044bk.c<?>> r2) {
                r1 = this;
                java.lang.String r0 = "typeArgumentsSerializers"
                kotlin.jvm.internal.l.g(r2, r0)
                bk.c<?> r1 = r1.f59917a
                return r1
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof ik.a.C0712a
                if (r0 == 0) goto L12
                ik.a$a r2 = (ik.a.C0712a) r2
                bk.c<?> r2 = r2.f59917a
                bk.c<?> r1 = r1.f59917a
                boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                bk.c<?> r0 = r0.f59917a
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ik.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p308oi.l<java.util.List<? extends p044bk.c<?>>, p044bk.c<?>> f59918a;

        public b(p308oi.l<? super java.util.List<? extends p044bk.c<?>>, ? extends p044bk.c<?>> r2) {
                r1 = this;
                java.lang.String r0 = "provider"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f59918a = r2
                return
        }

        @Override // ik.a
        public final p044bk.c<?> a(java.util.List<? extends p044bk.c<?>> r2) {
                r1 = this;
                java.lang.String r0 = "typeArgumentsSerializers"
                kotlin.jvm.internal.l.g(r2, r0)
                oi.l<java.util.List<? extends bk.c<?>>, bk.c<?>> r1 = r1.f59918a
                java.lang.Object r1 = r1.invoke(r2)
                bk.c r1 = (p044bk.c) r1
                return r1
        }
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract p044bk.c<?> a(java.util.List<? extends p044bk.c<?>> r1);
}
