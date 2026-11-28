package p307Od;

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
import p101Ed.C1061c;
import p101Ed.EnumC1063e;
import p163Hd.AbstractC1953p;
import p163Hd.AbstractC1958u;
import p163Hd.C1949l;
import p195J3.C2533x;
import p195J3.C2537z;
import p226Kd.C3286a;
import p226Kd.C3288c;
import p328Pd.C4611a;
import p328Pd.InterfaceC4612b;
import p349Qd.InterfaceC4786a;
import p370Rd.C5112a;
import p535Zh.InterfaceC8343a;

/* JADX INFO: renamed from: Od.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
public final class C4482m implements InterfaceC4473d, InterfaceC4612b, InterfaceC4472c {

    /* JADX INFO: renamed from: f */
    public static final C1061c f15226f = new C1061c("proto");

    /* JADX INFO: renamed from: a */
    public final C4491v f15227a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4786a f15228b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4786a f15229c;

    /* JADX INFO: renamed from: d */
    public final AbstractC4474e f15230d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC8343a<String> f15231e;

    /* JADX INFO: renamed from: Od.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T, U> {
        U apply(T t9);
    }

    /* JADX INFO: renamed from: Od.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f15232a;

        /* JADX INFO: renamed from: b */
        public final String f15233b;

        public b(String str, String str2) {
            this.f15232a = str;
            this.f15233b = str2;
        }
    }

    @Inject
    public C4482m(InterfaceC4786a interfaceC4786a, InterfaceC4786a interfaceC4786a2, AbstractC4474e abstractC4474e, C4491v c4491v, @Named InterfaceC8343a<String> interfaceC8343a) {
        this.f15227a = c4491v;
        this.f15228b = interfaceC4786a;
        this.f15229c = interfaceC4786a2;
        this.f15230d = abstractC4474e;
        this.f15231e = interfaceC8343a;
    }

    /* JADX INFO: renamed from: j */
    public static Long m6816j(SQLiteDatabase sQLiteDatabase, C1949l c1949l) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c1949l.f6327a, String.valueOf(C5112a.m7408a(c1949l.f6329c))));
        byte[] bArr = c1949l.f6328b;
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

    /* JADX INFO: renamed from: m */
    public static String m6817m(Iterable<AbstractC4475f> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<AbstractC4475f> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().mo6802b());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: n */
    public static <T> T m6818n(Cursor cursor, a<Cursor, T> aVar) {
        try {
            return aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // p307Od.InterfaceC4473d
    /* JADX INFO: renamed from: E */
    public final void mo6807E(Iterable<AbstractC4475f> iterable) {
        if (iterable.iterator().hasNext()) {
            m6820i().compileStatement("DELETE FROM events WHERE _id in " + m6817m(iterable)).execute();
        }
    }

    @Override // p307Od.InterfaceC4473d
    /* JADX INFO: renamed from: G0 */
    public final long mo6808G0(AbstractC1958u abstractC1958u) {
        Cursor cursorRawQuery = m6820i().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{abstractC1958u.mo3254b(), String.valueOf(C5112a.m7408a(abstractC1958u.mo3256d()))});
        try {
            return (cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L).longValue();
        } finally {
            cursorRawQuery.close();
        }
    }

    @Override // p307Od.InterfaceC4473d
    /* JADX INFO: renamed from: H */
    public final void mo6809H(final long j10, final C1949l c1949l) {
        m6821k(new a() { // from class: Od.i
            @Override // p307Od.C4482m.a
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(j10));
                C1949l c1949l2 = c1949l;
                EnumC1063e enumC1063e = c1949l2.f6329c;
                String strValueOf = String.valueOf(C5112a.m7408a(enumC1063e));
                String str = c1949l2.f6327a;
                if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, strValueOf}) < 1) {
                    contentValues.put("backend_name", str);
                    contentValues.put("priority", Integer.valueOf(C5112a.m7408a(enumC1063e)));
                    sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                return null;
            }
        });
    }

    @Override // p307Od.InterfaceC4473d
    /* JADX INFO: renamed from: I */
    public final Iterable<AbstractC1958u> mo6810I() {
        return (Iterable) m6821k(new C2533x());
    }

    @Override // p307Od.InterfaceC4473d
    /* JADX INFO: renamed from: U */
    public final boolean mo6811U(C1949l c1949l) {
        Boolean bool;
        SQLiteDatabase sQLiteDatabaseM6820i = m6820i();
        sQLiteDatabaseM6820i.beginTransaction();
        try {
            Long lM6816j = m6816j(sQLiteDatabaseM6820i, c1949l);
            if (lM6816j == null) {
                bool = Boolean.FALSE;
            } else {
                Cursor cursorRawQuery = m6820i().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM6816j.toString()});
                try {
                    Boolean boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                    cursorRawQuery.close();
                    bool = boolValueOf;
                } catch (Throwable th2) {
                    cursorRawQuery.close();
                    throw th2;
                }
            }
            sQLiteDatabaseM6820i.setTransactionSuccessful();
            sQLiteDatabaseM6820i.endTransaction();
            return bool.booleanValue();
        } catch (Throwable th3) {
            sQLiteDatabaseM6820i.endTransaction();
            throw th3;
        }
    }

    @Override // p307Od.InterfaceC4473d
    /* JADX INFO: renamed from: V */
    public final Iterable mo6812V(C1949l c1949l) {
        return (Iterable) m6821k(new C4477h(this, c1949l));
    }

    @Override // p307Od.InterfaceC4473d
    /* JADX INFO: renamed from: Y */
    public final void mo6813Y(Iterable<AbstractC4475f> iterable) {
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m6817m(iterable);
            SQLiteDatabase sQLiteDatabaseM6820i = m6820i();
            sQLiteDatabaseM6820i.beginTransaction();
            try {
                sQLiteDatabaseM6820i.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseM6820i.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        mo6806h(cursorRawQuery.getInt(0), C3288c.a.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseM6820i.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseM6820i.setTransactionSuccessful();
                sQLiteDatabaseM6820i.endTransaction();
            } catch (Throwable th3) {
                sQLiteDatabaseM6820i.endTransaction();
                throw th3;
            }
        }
    }

    @Override // p307Od.InterfaceC4472c
    /* JADX INFO: renamed from: a */
    public final void mo6804a() {
        SQLiteDatabase sQLiteDatabaseM6820i = m6820i();
        sQLiteDatabaseM6820i.beginTransaction();
        try {
            sQLiteDatabaseM6820i.compileStatement("DELETE FROM log_event_dropped").execute();
            sQLiteDatabaseM6820i.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f15228b.mo501b()).execute();
            sQLiteDatabaseM6820i.setTransactionSuccessful();
        } finally {
            sQLiteDatabaseM6820i.endTransaction();
        }
    }

    @Override // p328Pd.InterfaceC4612b
    /* JADX INFO: renamed from: b */
    public final <T> T mo6819b(InterfaceC4612b.a<T> aVar) {
        SQLiteDatabase sQLiteDatabaseM6820i = m6820i();
        InterfaceC4786a interfaceC4786a = this.f15229c;
        long jMo501b = interfaceC4786a.mo501b();
        while (true) {
            try {
                sQLiteDatabaseM6820i.beginTransaction();
                try {
                    T tMo4207d = aVar.mo4207d();
                    sQLiteDatabaseM6820i.setTransactionSuccessful();
                    return tMo4207d;
                } finally {
                    sQLiteDatabaseM6820i.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e10) {
                if (interfaceC4786a.mo501b() >= ((long) this.f15230d.mo6796a()) + jMo501b) {
                    throw new C4611a("Timed out while trying to acquire the lock.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // p307Od.InterfaceC4472c
    /* JADX INFO: renamed from: c */
    public final C3286a mo6805c() {
        int i10 = C3286a.f11086e;
        C3286a.a aVar = new C3286a.a();
        aVar.f11091a = null;
        aVar.f11092b = new ArrayList();
        aVar.f11093c = null;
        aVar.f11094d = "";
        HashMap map = new HashMap();
        SQLiteDatabase sQLiteDatabaseM6820i = m6820i();
        sQLiteDatabaseM6820i.beginTransaction();
        try {
            C3286a c3286a = (C3286a) m6818n(sQLiteDatabaseM6820i.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new C4481l(this, map, aVar));
            sQLiteDatabaseM6820i.setTransactionSuccessful();
            return c3286a;
        } finally {
            sQLiteDatabaseM6820i.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f15227a.close();
    }

    @Override // p307Od.InterfaceC4473d
    /* JADX INFO: renamed from: e */
    public final int mo6814e() {
        long jMo501b = this.f15228b.mo501b() - this.f15230d.mo6797b();
        SQLiteDatabase sQLiteDatabaseM6820i = m6820i();
        sQLiteDatabaseM6820i.beginTransaction();
        try {
            String[] strArr = {String.valueOf(jMo501b)};
            Cursor cursorRawQuery = sQLiteDatabaseM6820i.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
            while (cursorRawQuery.moveToNext()) {
                try {
                    mo6806h(cursorRawQuery.getInt(0), C3288c.a.MESSAGE_TOO_OLD, cursorRawQuery.getString(1));
                } catch (Throwable th2) {
                    cursorRawQuery.close();
                    throw th2;
                }
            }
            cursorRawQuery.close();
            int iDelete = sQLiteDatabaseM6820i.delete(RadioStation.Relationship.EVENTS, "timestamp_ms < ?", strArr);
            sQLiteDatabaseM6820i.setTransactionSuccessful();
            sQLiteDatabaseM6820i.endTransaction();
            return iDelete;
        } catch (Throwable th3) {
            sQLiteDatabaseM6820i.endTransaction();
            throw th3;
        }
    }

    @Override // p307Od.InterfaceC4472c
    /* JADX INFO: renamed from: h */
    public final void mo6806h(final long j10, final C3288c.a aVar, final String str) {
        m6821k(new a() { // from class: Od.j
            @Override // p307Od.C4482m.a
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                C3288c.a aVar2 = aVar;
                String string = Integer.toString(aVar2.getNumber());
                String str2 = str;
                boolean zBooleanValue = ((Boolean) C4482m.m6818n(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str2, string}), new C2537z(1))).booleanValue();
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

    /* JADX INFO: renamed from: i */
    public final SQLiteDatabase m6820i() {
        C4491v c4491v = this.f15227a;
        Objects.requireNonNull(c4491v);
        InterfaceC4786a interfaceC4786a = this.f15229c;
        long jMo501b = interfaceC4786a.mo501b();
        while (true) {
            try {
                return c4491v.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e10) {
                if (interfaceC4786a.mo501b() >= ((long) this.f15230d.mo6796a()) + jMo501b) {
                    throw new C4611a("Timed out while trying to open db.", e10);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final <T> T m6821k(a<SQLiteDatabase, T> aVar) {
        SQLiteDatabase sQLiteDatabaseM6820i = m6820i();
        sQLiteDatabaseM6820i.beginTransaction();
        try {
            T tApply = aVar.apply(sQLiteDatabaseM6820i);
            sQLiteDatabaseM6820i.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseM6820i.endTransaction();
        }
    }

    /* JADX INFO: renamed from: l */
    public final ArrayList m6822l(SQLiteDatabase sQLiteDatabase, C1949l c1949l, int i10) {
        ArrayList arrayList = new ArrayList();
        Long lM6816j = m6816j(sQLiteDatabase, c1949l);
        if (lM6816j == null) {
            return arrayList;
        }
        m6818n(sQLiteDatabase.query(RadioStation.Relationship.EVENTS, new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lM6816j.toString()}, null, null, null, String.valueOf(i10)), new C4480k(this, arrayList, c1949l, 0));
        return arrayList;
    }

    @Override // p307Od.InterfaceC4473d
    /* JADX INFO: renamed from: u0 */
    public final C4471b mo6815u0(final C1949l c1949l, final AbstractC1953p abstractC1953p) {
        abstractC1953p.mo3246k();
        if (Log.isLoggable("TRuntime.".concat("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(c1949l.f6329c);
        }
        long jLongValue = ((Long) m6821k(new a() { // from class: Od.g
            @Override // p307Od.C4482m.a
            public final Object apply(Object obj) {
                long jInsert;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                C4482m c4482m = this.f15209a;
                long jSimpleQueryForLong = c4482m.m6820i().compileStatement("PRAGMA page_size").simpleQueryForLong() * c4482m.m6820i().compileStatement("PRAGMA page_count").simpleQueryForLong();
                AbstractC4474e abstractC4474e = c4482m.f15230d;
                long jMo6800e = abstractC4474e.mo6800e();
                AbstractC1953p abstractC1953p2 = abstractC1953p;
                if (jSimpleQueryForLong >= jMo6800e) {
                    c4482m.mo6806h(1L, C3288c.a.CACHE_FULL, abstractC1953p2.mo3246k());
                    return -1L;
                }
                C1949l c1949l2 = c1949l;
                Long lM6816j = C4482m.m6816j(sQLiteDatabase, c1949l2);
                if (lM6816j != null) {
                    jInsert = lM6816j.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", c1949l2.f6327a);
                    contentValues.put("priority", Integer.valueOf(C5112a.m7408a(c1949l2.f6329c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = c1949l2.f6328b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int iMo6799d = abstractC4474e.mo6799d();
                byte[] bArr2 = abstractC1953p2.mo3240d().f6341b;
                boolean z10 = bArr2.length <= iMo6799d;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", abstractC1953p2.mo3246k());
                contentValues2.put("timestamp_ms", Long.valueOf(abstractC1953p2.mo3241e()));
                contentValues2.put("uptime_ms", Long.valueOf(abstractC1953p2.mo3247l()));
                contentValues2.put("payload_encoding", abstractC1953p2.mo3240d().f6340a.f3371a);
                contentValues2.put("code", abstractC1953p2.mo3239c());
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z10));
                contentValues2.put("payload", z10 ? bArr2 : new byte[0]);
                contentValues2.put("product_id", abstractC1953p2.mo3244i());
                contentValues2.put("pseudonymous_id", abstractC1953p2.mo3245j());
                contentValues2.put("experiment_ids_clear_blob", abstractC1953p2.mo3242f());
                contentValues2.put("experiment_ids_encrypted_blob", abstractC1953p2.mo3243g());
                long jInsert2 = sQLiteDatabase.insert(RadioStation.Relationship.EVENTS, null, contentValues2);
                if (!z10) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) iMo6799d));
                    for (int i10 = 1; i10 <= iCeil; i10++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i10 - 1) * iMo6799d, Math.min(i10 * iMo6799d, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i10));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(abstractC1953p2.mo3238b()).entrySet()) {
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
        return new C4471b(jLongValue, c1949l, abstractC1953p);
    }
}
