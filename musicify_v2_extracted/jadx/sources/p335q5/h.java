package p335q5;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.l;
import p316p5.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f69397a;

    public h(SQLiteProgram delegate) {
        l.g(delegate, "delegate");
        this.f69397a = delegate;
    }

    @Override // p316p5.d
    public final void A(int i10, byte[] bArr) {
        this.f69397a.bindBlob(i10, bArr);
    }

    @Override // p316p5.d
    public final void B(int i10) {
        this.f69397a.bindNull(i10);
    }

    @Override // p316p5.d
    public final void b0(int i10, String value) {
        l.g(value, "value");
        this.f69397a.bindString(i10, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f69397a.close();
    }

    @Override // p316p5.d
    public final void f(int i10, double d10) {
        this.f69397a.bindDouble(i10, d10);
    }

    @Override // p316p5.d
    public final void y(int i10, long j10) {
        this.f69397a.bindLong(i10, j10);
    }
}
