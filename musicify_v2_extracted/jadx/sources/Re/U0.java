package Re;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.util.HashMap;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class U0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ V0 f17646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ k4 f17647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ C1916g f17648c;

    /* JADX WARN: Code duplicated, block: B:36:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x010d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0113  */
    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
    /* JADX WARN: Code duplicated, block: B:49:0x014a  */
    /* JADX WARN: Code duplicated, block: B:52:0x019b A[Catch: SQLiteException -> 0x01ab, TRY_LEAVE, TryCatch #8 {SQLiteException -> 0x01ab, blocks: (B:50:0x0176, B:52:0x019b), top: B:78:0x0176 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:62:0x01df  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0234  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        h4 h4VarX;
        long j10;
        int iA;
        HashMap map;
        String str;
        int i10;
        c4.c cVar;
        long j11;
        C1956o c1956o;
        R0 r10;
        ContentValues contentValues;
        V0 v9 = this.f17646a;
        v9.f17654f.i0();
        String str2 = this.f17647b.f17942a;
        C5538m.h(str2);
        c4 c4Var = v9.f17654f;
        C1931j c1931jY = c4Var.Y();
        S<Boolean> s10 = I.f17325O0;
        Cursor cursor2 = null;
        if (c1931jY.r(null, s10)) {
            F9.k.f(c4Var);
            C1956o c1956o2 = c4Var.f17760c;
            c4.t(c1956o2);
            C1916g c1916g = this.f17648c;
            long j12 = c1916g.f17837a;
            if (c1956o2.f18141a.f17595g.r(null, s10)) {
                c1956o2.g();
                c1956o2.m();
                try {
                    cursorQuery = c1956o2.p().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "rowId=?", new String[]{String.valueOf(j12)}, null, null, null, "1");
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(1);
                                C5538m.h(string);
                                byte[] blob = cursorQuery.getBlob(2);
                                String string2 = cursorQuery.getString(3);
                                String string3 = cursorQuery.getString(4);
                                int i11 = cursorQuery.getInt(5);
                                int i12 = cursorQuery.getInt(6);
                                cursorQuery.getLong(7);
                                try {
                                    cursor = cursorQuery;
                                    try {
                                        h4VarX = c1956o2.x(string, j12, blob, string2, string3, i11, i12, cursorQuery.getLong(8), cursorQuery.getLong(9));
                                        cursor.close();
                                    } catch (SQLiteException e10) {
                                        e = e10;
                                        cursorQuery = cursor;
                                        try {
                                            c1956o2.j().f17991f.c("Error to querying MeasurementBatch from upload_queue. rowId", Long.valueOf(j12), e);
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            h4VarX = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursorQuery;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor2 = cursor;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    c1956o2.j().f17991f.c("Error to querying MeasurementBatch from upload_queue. rowId", Long.valueOf(j12), e);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    h4VarX = null;
                                    j10 = c1916g.f17837a;
                                    if (h4VarX == null) {
                                        c4Var.j().f17994j.c("[sgtm] Queued batch doesn't exist. appId, rowId", str2, Long.valueOf(j10));
                                        return;
                                    }
                                    iA = C2.SUCCESS.a();
                                    map = c4Var.f17769g0;
                                    str = h4VarX.f17860c;
                                    i10 = c1916g.f17838b;
                                    if (i10 == iA) {
                                        if (i10 == C2.BACKOFF.a()) {
                                            cVar = (c4.c) map.get(str);
                                            if (cVar == null) {
                                                cVar = new c4.c(c4Var);
                                                map.put(str, cVar);
                                            } else {
                                                cVar.f17788b++;
                                                cVar.f17789c = cVar.a();
                                            }
                                            long j13 = cVar.f17789c;
                                            c4Var.b().getClass();
                                            long jCurrentTimeMillis = (j13 - System.currentTimeMillis()) / 1000;
                                            c4Var.j().f17987H.d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str2, str, Long.valueOf(jCurrentTimeMillis));
                                        }
                                        C1956o c1956o3 = c4Var.f17760c;
                                        c4.t(c1956o3);
                                        c1956o3.b0(Long.valueOf(j10));
                                        c4Var.j().f17987H.c("[sgtm] increased batch retry count after failed client upload. appId, rowId", str2, Long.valueOf(j10));
                                        return;
                                    }
                                    if (map.containsKey(str)) {
                                        map.remove(str);
                                    }
                                    C1956o c1956o4 = c4Var.f17760c;
                                    c4.t(c1956o4);
                                    c1956o4.H(Long.valueOf(j10));
                                    c4Var.j().f17987H.c("[sgtm] queued batch deleted after successful client upload. appId, rowId", str2, Long.valueOf(j10));
                                    j11 = c1916g.f17839c;
                                    if (j11 > 0) {
                                        c1956o = c4Var.f17760c;
                                        c4.t(c1956o);
                                        r10 = c1956o.f18141a;
                                        if (r10.f17595g.r(null, I.f17325O0)) {
                                            c1956o.g();
                                            c1956o.m();
                                            contentValues = new ContentValues();
                                            contentValues.put("upload_type", Integer.valueOf(B2.GOOGLE_SIGNAL.a()));
                                            r10.f17572H.getClass();
                                            contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                                            try {
                                                if (c1956o.p().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j11), str2, String.valueOf(B2.GOOGLE_SIGNAL_PENDING.a())}) != 1) {
                                                    c1956o.j().f17994j.c("Google Signal pending batch not updated. appId, rowId", str2, Long.valueOf(j11));
                                                }
                                            } catch (SQLiteException e12) {
                                                c1956o.j().f17991f.d("Failed to update google Signal pending batch. appid, rowId", str2, Long.valueOf(j11), e12);
                                                throw e12;
                                            }
                                        }
                                        c4Var.j().f17987H.c("[sgtm] queued Google Signal batch updated. appId, signalRowId", str2, Long.valueOf(j11));
                                        c4Var.Z(str2);
                                    }
                                }
                            } else {
                                cursorQuery.close();
                                h4VarX = null;
                            }
                        } catch (SQLiteException e13) {
                            e = e13;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cursor = cursorQuery;
                    }
                } catch (SQLiteException e14) {
                    e = e14;
                    cursorQuery = null;
                } catch (Throwable th5) {
                    th = th5;
                }
            } else {
                h4VarX = null;
            }
            j10 = c1916g.f17837a;
            if (h4VarX == null) {
                c4Var.j().f17994j.c("[sgtm] Queued batch doesn't exist. appId, rowId", str2, Long.valueOf(j10));
                return;
            }
            iA = C2.SUCCESS.a();
            map = c4Var.f17769g0;
            str = h4VarX.f17860c;
            i10 = c1916g.f17838b;
            if (i10 == iA) {
                if (i10 == C2.BACKOFF.a()) {
                    cVar = (c4.c) map.get(str);
                    if (cVar == null) {
                        cVar = new c4.c(c4Var);
                        map.put(str, cVar);
                    } else {
                        cVar.f17788b++;
                        cVar.f17789c = cVar.a();
                    }
                    long j14 = cVar.f17789c;
                    c4Var.b().getClass();
                    long jCurrentTimeMillis2 = (j14 - System.currentTimeMillis()) / 1000;
                    c4Var.j().f17987H.d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str2, str, Long.valueOf(jCurrentTimeMillis2));
                }
                C1956o c1956o5 = c4Var.f17760c;
                c4.t(c1956o5);
                c1956o5.b0(Long.valueOf(j10));
                c4Var.j().f17987H.c("[sgtm] increased batch retry count after failed client upload. appId, rowId", str2, Long.valueOf(j10));
                return;
            }
            if (map.containsKey(str)) {
                map.remove(str);
            }
            C1956o c1956o6 = c4Var.f17760c;
            c4.t(c1956o6);
            c1956o6.H(Long.valueOf(j10));
            c4Var.j().f17987H.c("[sgtm] queued batch deleted after successful client upload. appId, rowId", str2, Long.valueOf(j10));
            j11 = c1916g.f17839c;
            if (j11 > 0) {
                c1956o = c4Var.f17760c;
                c4.t(c1956o);
                r10 = c1956o.f18141a;
                if (r10.f17595g.r(null, I.f17325O0)) {
                    c1956o.g();
                    c1956o.m();
                    contentValues = new ContentValues();
                    contentValues.put("upload_type", Integer.valueOf(B2.GOOGLE_SIGNAL.a()));
                    r10.f17572H.getClass();
                    contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                    if (c1956o.p().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j11), str2, String.valueOf(B2.GOOGLE_SIGNAL_PENDING.a())}) != 1) {
                        c1956o.j().f17994j.c("Google Signal pending batch not updated. appId, rowId", str2, Long.valueOf(j11));
                    }
                }
                c4Var.j().f17987H.c("[sgtm] queued Google Signal batch updated. appId, signalRowId", str2, Long.valueOf(j11));
                c4Var.Z(str2);
            }
        }
    }
}
