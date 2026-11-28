package p157h5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f59056b;

    public a(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f59055a = r1
            r0.f59056b = r2
            return
    }

    public void a(p295o5.a r2) {
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof p137g5.a
            if (r0 == 0) goto L11
            g5.a r2 = (p137g5.a) r2
            p5.b r2 = r2.f58609a
            r1.b(r2)
            return
        L11:
            ai.o r1 = new ai.o
            java.lang.String r2 = "Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function."
            r1.<init>(r2)
            throw r1
    }

    public void b(p316p5.b r1) {
            r0 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r1, r0)
            ai.o r0 = new ai.o
            java.lang.String r1 = "Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function."
            r0.<init>(r1)
            throw r0
    }
}
