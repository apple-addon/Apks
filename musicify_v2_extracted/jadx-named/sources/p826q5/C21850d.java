package p826q5;

import ai.C8535l;
import ai.EnumC8536m;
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
import kotlin.jvm.internal.C19981l;
import p064Ck.C0721v0;
import p293O.C4157H;
import p812p5.C21517a;
import p812p5.InterfaceC21518b;
import p812p5.InterfaceC21521e;
import p812p5.InterfaceC21522f;

/* JADX INFO: renamed from: q5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21850d implements InterfaceC21518b {

    /* JADX INFO: renamed from: b */
    public static final String[] f71076b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: c */
    public static final String[] f71077c = new String[0];

    /* JADX INFO: renamed from: d */
    public static final Object f71078d;

    /* JADX INFO: renamed from: e */
    public static final Object f71079e;

    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase f71080a;

    /* JADX INFO: renamed from: q5.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        f71078d = C8535l.m11030a(enumC8536m, new C4157H(7));
        f71079e = C8535l.m11030a(enumC8536m, new C0721v0(10));
    }

    public C21850d(SQLiteDatabase sQLiteDatabase) {
        this.f71080a = sQLiteDatabase;
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: B0 */
    public final Cursor mo28208B0(InterfaceC21521e interfaceC21521e) {
        final C21848b c21848b = new C21848b(interfaceC21521e);
        Cursor cursorRawQueryWithFactory = this.f71080a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: q5.c
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) c21848b.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, interfaceC21521e.mo13810b(), f71077c, null);
        C19981l.m26524f(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: C0 */
    public final boolean mo28209C0() {
        return this.f71080a.inTransaction();
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: D */
    public final void mo28210D() {
        this.f71080a.beginTransaction();
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: E0 */
    public final boolean mo28211E0() {
        return this.f71080a.isWriteAheadLoggingEnabled();
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: F */
    public final void mo28212F(String sql) throws SQLException {
        C19981l.m26525g(sql, "sql");
        this.f71080a.execSQL(sql);
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: I0 */
    public final int mo28213I0(ContentValues contentValues, Object[] objArr) {
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder("UPDATE ");
        sb2.append(f71076b[3]);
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
        InterfaceC21522f interfaceC21522fMo28218g0 = mo28218g0(sb2.toString());
        C21517a.a.m28207a(interfaceC21522fMo28218g0, objArr2);
        return ((C21855i) interfaceC21522fMo28218g0).f71103b.executeUpdateDelete();
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: K */
    public final void mo28214K() {
        this.f71080a.setTransactionSuccessful();
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: M */
    public final void mo28215M() {
        this.f71080a.beginTransactionNonExclusive();
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: O */
    public final Cursor mo28216O(final InterfaceC21521e interfaceC21521e, CancellationSignal cancellationSignal) {
        Cursor cursorRawQueryWithFactory = this.f71080a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: q5.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                C19981l.m26522d(sQLiteQuery);
                interfaceC21521e.mo13809a(new C21854h(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, interfaceC21521e.mo13810b(), f71077c, null, cancellationSignal);
        C19981l.m26524f(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: Q */
    public final void mo28217Q() {
        this.f71080a.endTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f71080a.close();
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: g0 */
    public final InterfaceC21522f mo28218g0(String sql) {
        C19981l.m26525g(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f71080a.compileStatement(sql);
        C19981l.m26524f(sQLiteStatementCompileStatement, "compileStatement(...)");
        return new C21855i(sQLiteStatementCompileStatement);
    }

    @Override // p812p5.InterfaceC21518b
    public final boolean isOpen() {
        return this.f71080a.isOpen();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [ai.k, java.lang.Object] */
    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: j0 */
    public final void mo28219j0() throws IllegalAccessException, InvocationTargetException {
        ?? r10 = f71079e;
        if (((Method) r10.getValue()) != null) {
            ?? r11 = f71078d;
            if (((Method) r11.getValue()) != null) {
                Method method = (Method) r10.getValue();
                C19981l.m26522d(method);
                Method method2 = (Method) r11.getValue();
                C19981l.m26522d(method2);
                Object objInvoke = method2.invoke(this.f71080a, new Object[0]);
                if (objInvoke == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                method.invoke(objInvoke, 0, null, 0, null);
                return;
            }
        }
        mo28210D();
    }

    @Override // p812p5.InterfaceC21518b
    /* JADX INFO: renamed from: q0 */
    public final void mo28220q0(Object[] objArr) throws SQLException {
        this.f71080a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }
}
