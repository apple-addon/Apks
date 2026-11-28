package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Field f22860a;

        public a(java.lang.reflect.Field r1) {
                r0 = this;
                r0.<init>()
                r0.f22860a = r1
                r0 = 1
                r1.setAccessible(r0)
                return
        }
    }

    public static <T> Uf.r0.a<T> a(java.lang.Class<T> r0, java.lang.String r1) {
            java.lang.reflect.Field r0 = r0.getDeclaredField(r1)     // Catch: java.lang.NoSuchFieldException -> La
            Uf.r0$a r1 = new Uf.r0$a     // Catch: java.lang.NoSuchFieldException -> La
            r1.<init>(r0)     // Catch: java.lang.NoSuchFieldException -> La
            return r1
        La:
            r0 = move-exception
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>(r0)
            throw r1
    }

    public static void b(Uf.AbstractC2484j r2, java.io.ObjectOutputStream r3) throws java.io.IOException {
            java.util.Map r0 = r2.b()
            int r0 = r0.size()
            r3.writeInt(r0)
            java.util.Map r2 = r2.b()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L17:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            r3.writeObject(r1)
            java.lang.Object r1 = r0.getValue()
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r3.writeInt(r1)
            java.lang.Object r0 = r0.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r0 = r0.iterator()
        L41:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L17
            java.lang.Object r1 = r0.next()
            r3.writeObject(r1)
            goto L41
        L4f:
            return
    }
}
