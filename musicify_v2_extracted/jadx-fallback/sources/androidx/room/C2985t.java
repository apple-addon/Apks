package androidx.room;

/* JADX INFO: renamed from: androidx.room.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2985t {
    public static final <T extends androidx.room.w> androidx.room.w.a<T> a(android.content.Context r1, java.lang.Class<T> r2, java.lang.String r3) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = Gj.A.Q(r3)
            if (r0 != 0) goto L21
            java.lang.String r0 = ":memory:"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L19
            androidx.room.w$a r0 = new androidx.room.w$a
            r0.<init>(r1, r2, r3)
            return r0
        L19:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder"
            r1.<init>(r2)
            throw r1
        L21:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder"
            r1.<init>(r2)
            throw r1
    }
}
