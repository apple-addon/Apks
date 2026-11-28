package Od;

import J3.C1366x;
import J3.C1368z;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import com.apple.android.music.mediaapi.models.RadioStation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
public final class m implements d, Pd.b, c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ed.c f15037f = new Ed.c("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f15038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qd.a f15039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qd.a f15040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f15041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zh.a<String> f15042e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a<T, U> {
        U apply(T t9);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f15044b;

        public b(String str, String str2) {
            this.f15043a = str;
            this.f15044b = str2;
        }
    }

    @Inject
    public m(Qd.a aVar, Qd.a aVar2, e eVar, v vVar, @Named Zh.a<String> aVar3) {
        this.f15038a = vVar;
        this.f15039b = aVar;
        this.f15040c = aVar2;
        this.f15041d = eVar;
        this.f15042e = aVar3;
    }

    public static Long j(SQLiteDatabase sQLiteDatabase, Hd.l lVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(lVar.f6273a, String.valueOf(Rd.a.a(lVar.f6275c))));
        byte[] bArr = lVar.f6274b;
        if (bArr != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb2.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String m(Iterable<f> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<f> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().b());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static <T> T n(Cursor cursor, a<Cursor, T> aVar) {
        try {
            return aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // Od.d
    public final void E(Iterable<f> iterable) {
        if (iterable.iterator().hasNext()) {
            i().compileStatement("DELETE FROM events WHERE _id in " + m(iterable)).execute();
        }
    }

    @Override // Od.d
    public final long G0(Hd.u uVar) {
        Cursor cursorRawQuery = i().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{uVar.b(), String.valueOf(Rd.a.a(uVar.d()))});
        try {
            return (cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L).longValue();
        } finally {
            cursorRawQuery.close();
        }
    }

    @Override // Od.d
    public final void H(final long j10, final Hd.l lVar) {
        k(new a() { // from class: Od.i
            @Override // Od.m.a
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(j10));
                Hd.l lVar2 = lVar;
                Ed.e eVar = lVar2.f6275c;
                String strValueOf = String.valueOf(Rd.a.a(eVar));
                String str = lVar2.f6273a;
                if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, strValueOf}) < 1) {
                    contentValues.put("backend_name", str);
                    contentValues.put("priority", Integer.valueOf(Rd.a.a(eVar)));
                    sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                return null;
            }
        });
    }

    @Override // Od.d
    public final Iterable<Hd.u> I() {
        return (Iterable) k(new C1366x());
    }

    @Override // Od.d
    public final boolean U(Hd.l lVar) {
        Boolean bool;
        SQLiteDatabase sQLiteDatabaseI = i();
        sQLiteDatabaseI.beginTransaction();
        try {
            Long lJ = j(sQLiteDatabaseI, lVar);
            if (lJ == null) {
                bool = Boolean.FALSE;
            } else {
                Cursor cursorRawQuery = i().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lJ.toString()});
                try {
                    Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    bool = boolValueOf;
                } catch (Throwable th2) {
                    cursorRawQuery.close();
                    throw th2;
                }
            }
            sQLiteDatabaseI.setTransactionSuccessful();
            sQLiteDatabaseI.endTransaction();
            return bool.booleanValue();
        } catch (Throwable th3) {
            sQLiteDatabaseI.endTransaction();
            throw th3;
        }
    }

    @Override // Od.d
    public final Iterable V(Hd.l lVar) {
        return (Iterable) k(new h(this, lVar));
    }

    @Override // Od.d
    public final void Y(Iterable<f> iterable) {
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m(iterable);
            SQLiteDatabase sQLiteDatabaseI = i();
            sQLiteDatabaseI.beginTransaction();
            try {
                sQLiteDatabaseI.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseI.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        h(cursorRawQuery.getInt(0), Kd.c.a.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseI.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseI.setTransactionSuccessful();
                sQLiteDatabaseI.endTransaction();
            } catch (Throwable th3) {
                sQLiteDatabaseI.endTransaction();
                throw th3;
            }
        }
    }

    @Override // Od.c
    public final void a() {
        SQLiteDatabase sQLiteDatabaseI = i();
        sQLiteDatabaseI.beginTransaction();
        try {
            sQLiteDatabaseI.compileStatement("DELETE FROM log_event_dropped").execute();
            sQLiteDatabaseI.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f15039b.b()).execute();
            sQLiteDatabaseI.setTransactionSuccessful();
        } finally {
            sQLiteDatabaseI.endTransaction();
        }
    }

    @Override // Pd.b
    public final <T> T b(Pd.b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseI = i();
        Qd.a aVar2 = this.f15040c;
        long jB = aVar2.b();
        while (true) {
            try {
                sQLiteDatabaseI.beginTransaction();
                try {
                    T tD = aVar.d();
                    sQLiteDatabaseI.setTransactionSuccessful();
                    return tD;
                } finally {
                    sQLiteDatabaseI.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar2.b() >= ((long) this.f15041d.a()) + jB) {
                    throw new Pd.a("Timed out while trying to acquire the lock.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // Od.c
    public final Kd.a c() {
        int i10 = Kd.a.f10961e;
        Kd.a.C0096a c0096a = new Kd.a.C0096a();
        c0096a.f10966a = null;
        c0096a.f10967b = new ArrayList();
        c0096a.f10968c = null;
        c0096a.f10969d = "";
        HashMap map = new HashMap();
        SQLiteDatabase sQLiteDatabaseI = i();
        sQLiteDatabaseI.beginTransaction();
        try {
            Kd.a aVar = (Kd.a) n(sQLiteDatabaseI.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new l(this, map, c0096a));
            sQLiteDatabaseI.setTransactionSuccessful();
            return aVar;
        } finally {
            sQLiteDatabaseI.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f15038a.close();
    }

    @Override // Od.d
    public final int e() {
        long jB = this.f15039b.b() - this.f15041d.b();
        SQLiteDatabase sQLiteDatabaseI = i();
        sQLiteDatabaseI.beginTransaction();
        try {
            String[] strArr = {String.valueOf(jB)};
            Cursor cursorRawQuery = sQLiteDatabaseI.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
            while (cursorRawQuery.moveToNext()) {
                try {
                    h(cursorRawQuery.getInt(0), Kd.c.a.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                } catch (Throwable th2) {
                    cursorRawQuery.close();
                    throw th2;
                }
            }
            cursorRawQuery.close();
            int iDelete = sQLiteDatabaseI.delete(RadioStation.Relationship.EVENTS, "timestamp_ms < ?", strArr);
            sQLiteDatabaseI.setTransactionSuccessful();
            sQLiteDatabaseI.endTransaction();
            return iDelete;
        } catch (Throwable th3) {
            sQLiteDatabaseI.endTransaction();
            throw th3;
        }
    }

    @Override // Od.c
    public final void h(final long j10, final Kd.c.a aVar, final String str) {
        k(new a() { // from class: Od.j
            @Override // Od.m.a
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                Kd.c.a aVar2 = aVar;
                String string = Integer.toString(aVar2.getNumber());
                String str2 = str;
                boolean zBooleanValue = ((Boolean) m.n(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str2, string}), new C1368z(1))).booleanValue();
                long j11 = j10;
                if (zBooleanValue) {
                    sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j11 + " WHERE log_source = ? AND reason = ?", new String[]{str2, Integer.toString(aVar2.getNumber())});
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("log_source", str2);
                    contentValues.put("reason", Integer.valueOf(aVar2.getNumber()));
                    contentValues.put("events_dropped_count", Long.valueOf(j11));
                    sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                }
                return null;
            }
        });
    }

    public final SQLiteDatabase i() {
        v vVar = this.f15038a;
        Objects.requireNonNull(vVar);
        Qd.a aVar = this.f15040c;
        long jB = aVar.b();
        while (true) {
            try {
                return vVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e10) {
                if (aVar.b() >= ((long) this.f15041d.a()) + jB) {
                    throw new Pd.a("Timed out while trying to open db.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final <T> T k(a<SQLiteDatabase, T> aVar) {
        SQLiteDatabase sQLiteDatabaseI = i();
        sQLiteDatabaseI.beginTransaction();
        try {
            T tApply = aVar.apply(sQLiteDatabaseI);
            sQLiteDatabaseI.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseI.endTransaction();
        }
    }

    public final ArrayList l(SQLiteDatabase sQLiteDatabase, Hd.l lVar, int i10) {
        ArrayList arrayList = new ArrayList();
        Long lJ = j(sQLiteDatabase, lVar);
        if (lJ == null) {
            return arrayList;
        }
        n(sQLiteDatabase.query(RadioStation.Relationship.EVENTS, new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lJ.toString()}, null, null, null, String.valueOf(i10)), new k(this, arrayList, lVar, 0));
        return arrayList;
    }

    @Override // Od.d
    public final Od.b u0(final Hd.l lVar, final Hd.p pVar) {
        pVar.k();
        if (Log.isLoggable("TRuntime.".concat("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(lVar.f6275c);
        }
        long jLongValue = ((Long) k(new a() { // from class: Od.g
            @Override // Od.m.a
            public final Object apply(Object obj) {
                long jInsert;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                m mVar = this.f15020a;
                long jSimpleQueryForLong = mVar.i().compileStatement("PRAGMA page_size").simpleQueryForLong() * mVar.i().compileStatement("PRAGMA page_count").simpleQueryForLong();
                e eVar = mVar.f15041d;
                long jE = eVar.e();
                Hd.p pVar2 = pVar;
                if (jSimpleQueryForLong >= jE) {
                    mVar.h(1L, Kd.c.a.CACHE_FULL, pVar2.k());
                    return -1L;
                }
                Hd.l lVar2 = lVar;
                Long lJ = m.j(sQLiteDatabase, lVar2);
                if (lJ != null) {
                    jInsert = lJ.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", lVar2.f6273a);
                    contentValues.put("priority", Integer.valueOf(Rd.a.a(lVar2.f6275c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = lVar2.f6274b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int iD = eVar.d();
                byte[] bArr2 = pVar2.d().f6287b;
                boolean z10 = bArr2.length <= iD;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", pVar2.k());
                contentValues2.put("timestamp_ms", Long.valueOf(pVar2.e()));
                contentValues2.put("uptime_ms", Long.valueOf(pVar2.l()));
                contentValues2.put("payload_encoding", pVar2.d().f6286a.f3365a);
                contentValues2.put("code", pVar2.c());
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z10));
                contentValues2.put("payload", z10 ? bArr2 : new byte[0]);
                contentValues2.put("product_id", pVar2.i());
                contentValues2.put("pseudonymous_id", pVar2.j());
                contentValues2.put("experiment_ids_clear_blob", pVar2.f());
                contentValues2.put("experiment_ids_encrypted_blob", pVar2.g());
                long jInsert2 = sQLiteDatabase.insert(RadioStation.Relationship.EVENTS, null, contentValues2);
                if (!z10) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) iD));
                    for (int i10 = 1; i10 <= iCeil; i10++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i10 - 1) * iD, Math.min(i10 * iD, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i10));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(pVar2.b()).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return new Od.b(jLongValue, lVar, pVar);
    }
}
