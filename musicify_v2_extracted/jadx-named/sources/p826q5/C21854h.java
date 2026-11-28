package p826q5;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.C19981l;
import p812p5.InterfaceC21520d;

/* JADX INFO: renamed from: q5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21854h implements InterfaceC21520d {

    /* JADX INFO: renamed from: a */
    public final SQLiteProgram f71102a;

    public C21854h(SQLiteProgram delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f71102a = delegate;
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: A */
    public final void mo13804A(int i10, byte[] bArr) {
        this.f71102a.bindBlob(i10, bArr);
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: B */
    public final void mo13805B(int i10) {
        this.f71102a.bindNull(i10);
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: b0 */
    public final void mo13806b0(int i10, String value) {
        C19981l.m26525g(value, "value");
        this.f71102a.bindString(i10, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f71102a.close();
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: f */
    public final void mo13807f(int i10, double d10) {
        this.f71102a.bindDouble(i10, d10);
    }

    @Override // p812p5.InterfaceC21520d
    /* JADX INFO: renamed from: y */
    public final void mo13808y(int i10, long j10) {
        this.f71102a.bindLong(i10, j10);
    }
}
