package p335q5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class h implements p316p5.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.database.sqlite.SQLiteProgram f69397a;

    public h(android.database.sqlite.SQLiteProgram r2) {
            r1 = this;
            java.lang.String r0 = "delegate"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f69397a = r2
            return
    }

    @Override // p316p5.d
    public final void A(int r1, byte[] r2) {
            r0 = this;
            android.database.sqlite.SQLiteProgram r0 = r0.f69397a
            r0.bindBlob(r1, r2)
            return
    }

    @Override // p316p5.d
    public final void B(int r1) {
            r0 = this;
            android.database.sqlite.SQLiteProgram r0 = r0.f69397a
            r0.bindNull(r1)
            return
    }

    @Override // p316p5.d
    public final void b0(int r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            android.database.sqlite.SQLiteProgram r1 = r1.f69397a
            r1.bindString(r2, r3)
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            android.database.sqlite.SQLiteProgram r0 = r0.f69397a
            r0.close()
            return
    }

    @Override // p316p5.d
    public final void f(int r1, double r2) {
            r0 = this;
            android.database.sqlite.SQLiteProgram r0 = r0.f69397a
            r0.bindDouble(r1, r2)
            return
    }

    @Override // p316p5.d
    public final void y(int r1, long r2) {
            r0 = this;
            android.database.sqlite.SQLiteProgram r0 = r0.f69397a
            r0.bindLong(r1, r2)
            return
    }
}
