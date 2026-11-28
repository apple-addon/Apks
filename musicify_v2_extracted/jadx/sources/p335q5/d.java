package p335q5;

import Ck.v0;
import O.H;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p020ai.l;
import p020ai.m;
import p316p5.b;
import p316p5.e;
import p316p5.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f69371b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f69372c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f69373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f69374e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f69375a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        m mVar = m.NONE;
        f69373d = l.a(mVar, new H(7));
        f69374e = l.a(mVar, new v0(10));
    }

    public d(SQLiteDatabase sQLiteDatabase) {
        this.f69375a = sQLiteDatabase;
    }

    @Override // p316p5.b
    public final Cursor B0(e eVar) {
        final b bVar = new b(eVar);
        Cursor cursorRawQueryWithFactory = this.f69375a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: q5.c
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) bVar.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, eVar.b(), f69372c, null);
        kotlin.jvm.internal.l.f(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // p316p5.b
    public final boolean C0() {
        return this.f69375a.inTransaction();
    }

    @Override // p316p5.b
    public final void D() {
        this.f69375a.beginTransaction();
    }

    @Override // p316p5.b
    public final boolean E0() {
        return this.f69375a.isWriteAheadLoggingEnabled();
    }

    @Override // p316p5.b
    public final void F(String sql) throws SQLException {
        kotlin.jvm.internal.l.g(sql, "sql");
        this.f69375a.execSQL(sql);
    }

    @Override // p316p5.b
    public final int I0(ContentValues contentValues, Object[] objArr) {
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder("UPDATE ");
        sb2.append(f69371b[3]);
        sb2.append("WorkSpec SET ");
        int i10 = 0;
        for (String str : contentValues.keySet()) {
            sb2.append(i10 > 0 ? "," : "");
            sb2.append(str);
            objArr2[i10] = contentValues.get(str);
            sb2.append("=?");
            i10++;
        }
        for (int i11 = size; i11 < length; i11++) {
            objArr2[i11] = objArr[i11 - size];
        }
        if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
            sb2.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
        }
        f fVarG0 = g0(sb2.toString());
        p316p5.a.C0798a.a(fVarG0, objArr2);
        return ((i) fVarG0).f69398b.executeUpdateDelete();
    }

    @Override // p316p5.b
    public final void K() {
        this.f69375a.setTransactionSuccessful();
    }

    @Override // p316p5.b
    public final void M() {
        this.f69375a.beginTransactionNonExclusive();
    }

    @Override // p316p5.b
    public final Cursor O(final e eVar, CancellationSignal cancellationSignal) {
        Cursor cursorRawQueryWithFactory = this.f69375a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: q5.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                kotlin.jvm.internal.l.d(sQLiteQuery);
                eVar.a(new h(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, eVar.b(), f69372c, null, cancellationSignal);
        kotlin.jvm.internal.l.f(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // p316p5.b
    public final void Q() {
        this.f69375a.endTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f69375a.close();
    }

    @Override // p316p5.b
    public final f g0(String sql) {
        kotlin.jvm.internal.l.g(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f69375a.compileStatement(sql);
        kotlin.jvm.internal.l.f(sQLiteStatementCompileStatement, "compileStatement(...)");
        return new i(sQLiteStatementCompileStatement);
    }

    @Override // p316p5.b
    public final boolean isOpen() {
        return this.f69375a.isOpen();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ai.k, java.lang.Object] */
    @Override // p316p5.b
    public final void j0() throws IllegalAccessException, InvocationTargetException {
        ?? r10 = f69374e;
        if (((Method) r10.getValue()) != null) {
            ?? r11 = f69373d;
            if (((Method) r11.getValue()) != null) {
                Method method = (Method) r10.getValue();
                kotlin.jvm.internal.l.d(method);
                Method method2 = (Method) r11.getValue();
                kotlin.jvm.internal.l.d(method2);
                Object objInvoke = method2.invoke(this.f69375a, new Object[0]);
                if (objInvoke == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                method.invoke(objInvoke, 0, null, 0, null);
                return;
            }
        }
        D();
    }

    @Override // p316p5.b
    public final void q0(Object[] objArr) throws SQLException {
        this.f69375a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }
}
